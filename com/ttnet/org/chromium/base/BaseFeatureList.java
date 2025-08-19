package com.ttnet.org.chromium.base;

/* loaded from: classes50.dex */
public final class BaseFeatureList {

    public interface Natives {
        boolean isEnabled(String str);
    }

    public static boolean isEnabled(String str) {
        return BaseFeatureListJni.get().isEnabled(str);
    }
}
