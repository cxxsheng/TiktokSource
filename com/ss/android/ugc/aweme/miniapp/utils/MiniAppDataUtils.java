package com.ss.android.ugc.aweme.miniapp.utils;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes40.dex */
public class MiniAppDataUtils {
    public static String LIZ(Aweme aweme) {
        if (aweme == null || aweme.getMicroAppInfo() == null) {
            return "";
        }
        return aweme.getMicroAppInfo().getSchema();
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null || aweme.getMicroAppInfo() == null || aweme.getMicroAppInfo().getMiniAppCard() == null) {
            return false;
        }
        return true;
    }
}
