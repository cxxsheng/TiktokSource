package com.ss.cast.plugin.dy.utils;

import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* loaded from: classes43.dex */
public final class PlatformUtil {
    public static boolean isDouYin() {
        if (AppContextManager.INSTANCE.getClientType() == 0) {
            return true;
        }
        return false;
    }

    public static boolean isDouYinLite() {
        if (AppContextManager.INSTANCE.getClientType() == 3) {
            return true;
        }
        return false;
    }
}
