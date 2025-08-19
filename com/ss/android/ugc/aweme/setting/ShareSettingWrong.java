package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes18.dex */
public class ShareSettingWrong {
    public static void log(String str) {
    }

    public static void logNotice(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NOTICE:");
        sb.append(str);
        log(StringBuilderCache.release(sb));
    }
}
