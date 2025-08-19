package com.google.ar.core.exceptions;

/* loaded from: classes30.dex */
public class GooglePlayServicesLocationLibraryNotLinkedException extends UnsupportedConfigurationException {
    public GooglePlayServicesLocationLibraryNotLinkedException() {
        this("");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GooglePlayServicesLocationLibraryNotLinkedException(String str) {
        String str2;
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            str2 = "The Google Play Services location classes must be linked into the app's binary when calling Session.configure() with Config.EarthMode.ENABLED. ".concat(strValueOf);
        } else {
            str2 = new String("The Google Play Services location classes must be linked into the app's binary when calling Session.configure() with Config.EarthMode.ENABLED. ");
        }
        super(str2);
    }
}
