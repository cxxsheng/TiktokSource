package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.helper;

import X.C1900090zR6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMEditVideoPlayHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(252));
    public String LIZIZ;

    public final TTVideoPlayerManager LIZ() {
        return (TTVideoPlayerManager) this.LIZ.getValue();
    }

    public final void LIZIZ(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        if (Intrinsics.areEqual(this.LIZIZ, videoPath)) {
            LIZ().LJIIJ();
        }
    }

    public final void LIZJ(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        if (!Intrinsics.areEqual(videoPath, this.LIZIZ)) {
            if (C1900090zR6.LJIILL(videoPath)) {
                TTVideoPlayerManager tTVideoPlayerManagerLIZ = LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(videoPath);
                tTVideoPlayerManagerLIZ.LJIL(null, StringBuilderCache.release(sb));
            } else {
                LIZ().LJIL(null, videoPath);
            }
            this.LIZIZ = videoPath;
        }
        LIZ().LJIIJJI();
    }
}
