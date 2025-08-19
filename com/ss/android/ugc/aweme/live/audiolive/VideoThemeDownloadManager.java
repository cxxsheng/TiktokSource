package com.ss.android.ugc.aweme.live.audiolive;

import X.C648230PNy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VideoThemeDownloadManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(229));
    public static final HashMap<String, C648230PNy> LIZIZ = new HashMap<>();

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) LIZ.getValue());
        String str = File.separator;
        sb.append(str);
        sb.append("theme");
        sb.append(str);
        sb.append(UGCMonitor.TYPE_VIDEO);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        return strRelease;
    }

    public static String LIZIZ(String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(String.valueOf(videoUrl.hashCode()));
        return StringBuilderCache.release(sb);
    }
}
