package com.conreo.couchytv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/** Android 17 local network permission: RTSP cameras and the SSH/SFTP server use the LAN. */
public final class OwnLocalNetwork {
    public static final String PERMISSION = "android.permission.ACCESS_LOCAL_NETWORK";

    private OwnLocalNetwork() {}

    /** Android 16 and older keep LAN access through INTERNET; Android 17+ needs the grant. */
    public static boolean granted(Context context) {
        return Build.VERSION.SDK_INT < 37
                || context.checkSelfPermission(PERMISSION) == PackageManager.PERMISSION_GRANTED;
    }
}
