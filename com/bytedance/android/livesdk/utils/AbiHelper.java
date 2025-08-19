package com.bytedance.android.livesdk.utils;

import android.text.TextUtils;

/* loaded from: classes16.dex */
public class AbiHelper {
    public static volatile AbiHelper LIZJ;
    public String LIZ = "";
    public boolean LIZIZ;

    public boolean isHostAbi32() {
        return this.LIZIZ;
    }

    public static AbiHelper inst() {
        if (LIZJ == null) {
            synchronized (AbiHelper.class) {
                if (LIZJ == null) {
                    LIZJ = new AbiHelper();
                }
            }
        }
        return LIZJ;
    }

    public void setHostAbi(String str) {
        this.LIZ = str;
        boolean z = false;
        if (!TextUtils.isEmpty(str) && (TextUtils.equals(this.LIZ, "armeabi") || TextUtils.equals(this.LIZ, "armeabi-v7a"))) {
            z = true;
        }
        this.LIZIZ = z;
    }
}
