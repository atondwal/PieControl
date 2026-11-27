package com.example.piecontrol;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;

public class AppIcons {
    /**
     * The app's own icon, read from its resources. PackageManager.getApplicationIcon
     * returns the icon-pack replacement when a launcher theme (e.g. Theme Park) is applied.
     */
    public static Drawable load(Context context, String packageName)
            throws PackageManager.NameNotFoundException {
        PackageManager pm = context.getPackageManager();
        ApplicationInfo app = pm.getApplicationInfo(packageName, 0);
        int density = context.getResources().getDisplayMetrics().densityDpi;
        return pm.getResourcesForApplication(app).getDrawableForDensity(app.icon, density, null);
    }
}
