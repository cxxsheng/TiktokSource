package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C1744300vNp;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;

/* loaded from: classes29.dex */
public final class Constants {
    public static String LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wss://");
        sb.append("toutiao-frontier.snssdk.com");
        sb.append("/ws/v2");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(PlatformAbility.LIZIZ.getApplication().LJIIIZ());
        sb2.append("/aweme/v1/");
        LIZ = StringBuilderCache.release(sb2);
        LIZIZ = C1744300vNp.LIZIZ;
        LIZJ = C1744300vNp.LIZJ;
        LIZLLL = C1744300vNp.LIZLLL;
    }
}
