package com.bytedance.forest.utils;

/* loaded from: classes.dex */
public final class LoaderUtils {
    public static final LoaderUtils INSTANCE = new LoaderUtils();

    public final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }
}
