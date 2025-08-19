package com.ss.android.ugc.aweme.longvideoplus.ad.ability.data;

import X.AnonymousClass1450;
import X.C145A;
import X.C145D;
import X.C145E;
import X.C145J;
import X.C202492144x;
import X.C202493144y;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MLVideoMidAdDataAbility {
    public final AnonymousClass1450 LIZ;
    public final C145D LIZIZ;
    public final C145E LIZJ;
    public final C145J LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public boolean LJI;
    public Disposable LJII;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f0 A[PHI: r0
      0x00f0: PHI (r0v25 java.lang.String) = (r0v39 java.lang.String), (r0v40 java.lang.String), (r0v41 java.lang.String) binds: [B:22:0x0098, B:24:0x009e, B:26:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.ad.ability.data.MLVideoMidAdDataAbility.LIZIZ():void");
    }

    public static Float LIZ(Aweme aweme) {
        Video video;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            Integer numValueOf = Integer.valueOf(video.getWidth());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    if (Integer.valueOf(video2.getHeight()).intValue() > 0) {
                        return Float.valueOf(iIntValue / r1.intValue());
                    }
                }
            }
        }
        return null;
    }

    public MLVideoMidAdDataAbility(AnonymousClass1450 midAdParam, C202493144y requestListener, C202492144x cacheDataProvider, C145A interceptor) {
        Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        Intrinsics.checkNotNullParameter(cacheDataProvider, "cacheDataProvider");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ = midAdParam;
        this.LIZIZ = requestListener;
        this.LIZJ = cacheDataProvider;
        this.LIZLLL = interceptor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLVideoMidAdDataAbility_");
        sb.append(midAdParam.LJ);
        this.LJ = StringBuilderCache.release(sb);
    }
}
