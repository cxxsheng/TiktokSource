package com.bytedance.ies.ugc.aweme.novelapi;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class AudioPlayMgr {
    public static boolean LJFF;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(25));
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(23));
    public static final Map<String, Integer> LIZLLL = new LinkedHashMap();
    public static String LJ = "";
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(24));

    public static ISimPlayer LIZ() {
        return (ISimPlayer) LIZJ.getValue();
    }

    public static ISimPlayer LIZIZ() {
        return (ISimPlayer) LIZ.getValue();
    }

    public static void LIZJ(String str) {
        int currentPosition;
        if (LJFF) {
            int currentPosition2 = 0;
            if (StringsKt__StringsJVMKt.startsWith$default(LJ, str, false, 2, null)) {
                LJFF = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release key=");
                sb.append(str);
                ALog.d("AudioPlayMgr", StringBuilderCache.release(sb));
                Map<String, Integer> map = LIZIZ;
                ISimPlayer.IVideoInfoProvider videoInfoProvider = LIZIZ().getVideoInfoProvider();
                if (videoInfoProvider != null) {
                    currentPosition = (int) videoInfoProvider.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                map.put(str, Integer.valueOf(currentPosition));
                LIZIZ().release();
                Map<String, Integer> map2 = LIZLLL;
                ISimPlayer.IVideoInfoProvider videoInfoProvider2 = LIZ().getVideoInfoProvider();
                if (videoInfoProvider2 != null) {
                    currentPosition2 = (int) videoInfoProvider2.getCurrentPosition();
                }
                map2.put(str, Integer.valueOf(currentPosition2));
                LIZ().release();
                LJ = "";
            }
        }
    }
}
