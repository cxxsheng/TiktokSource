package com.google.ar.core.exceptions;

/* loaded from: classes.dex */
public class LocationPermissionNotGrantedException extends SecurityException {
    public LocationPermissionNotGrantedException() {
        this("");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocationPermissionNotGrantedException(String str) {
        String str2;
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            str2 = "The Android permission ACCESS_FINE_LOCATION has not been granted prior to calling Session.configure() with Earth location estimation enabled (Config.EarthMode.ENABLED). ".concat(strValueOf);
        } else {
            str2 = new String("The Android permission ACCESS_FINE_LOCATION has not been granted prior to calling Session.configure() with Earth location estimation enabled (Config.EarthMode.ENABLED). ");
        }
        super(str2);
    }
}
