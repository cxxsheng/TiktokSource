package com.google.vr.dynamite.client;

/* loaded from: classes30.dex */
public final class d extends Exception {
    public final int a = 1;

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        if (this.a != 1) {
            str = "Unknown error";
        } else {
            str = "Package not available";
        }
        StringBuilder sb = new StringBuilder(str.length() + 17);
        sb.append("LoaderException{");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
