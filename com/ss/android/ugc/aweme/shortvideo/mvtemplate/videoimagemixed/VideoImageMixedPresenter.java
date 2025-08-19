package com.ss.android.ugc.aweme.shortvideo.mvtemplate.videoimagemixed;

import X.C0S1H;
import X.C1900810zSG;
import X.C429380Glp;
import X.C676810QZw;
import X.C715310Ruw;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.filterparam.VEImageTransformFilterParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class VideoImageMixedPresenter {
    public C0S1H LIZ;
    public boolean LIZIZ;
    public final List<Integer> LIZJ = new ArrayList();

    public static VEImageTransformFilterParam LIZ(int i) {
        VEImageTransformFilterParam vEImageTransformFilterParam = new VEImageTransformFilterParam();
        if (i == VEClipAlgorithmParam.BINGO_EFFECT_ZOOMIN) {
            vEImageTransformFilterParam.beginScale = 1.0f;
            vEImageTransformFilterParam.endScale = 1.1f;
            return vEImageTransformFilterParam;
        }
        if (i == VEClipAlgorithmParam.BINGO_EFFECT_ZOOMOUT) {
            vEImageTransformFilterParam.beginScale = 1.1f;
            vEImageTransformFilterParam.endScale = 1.0f;
            return vEImageTransformFilterParam;
        }
        return null;
    }

    public final void LIZJ(VideoSegment videoSegment) {
        VEImageTransformFilterParam vEImageTransformFilterParamLIZ;
        String str = C1900810zSG.LIZ;
        C0S1H c0s1h = this.LIZ;
        if (c0s1h != null) {
            Intrinsics.checkNotNull(c0s1h);
            C715310Ruw.LIZLLL("", c0s1h, new ALambdaS901S0100000_17(this, 159));
            if (this.LIZIZ && FileAdapterUtils.LJIJ(videoSegment.LJI(false), false) && (vEImageTransformFilterParamLIZ = LIZ(videoSegment.s)) != null) {
                C0S1H c0s1h2 = this.LIZ;
                Intrinsics.checkNotNull(c0s1h2);
                C715310Ruw.LIZLLL("VideoImageMixedPresenter.updateVEImageTransParamsSingleVideo", c0s1h2, new ALambdaS490S0200000_17(videoSegment, vEImageTransformFilterParamLIZ, 77));
            }
        }
    }

    public final void LIZIZ(List<? extends VideoSegment> list) {
        String str = C1900810zSG.LIZ;
        if (this.LIZ != null && !C676810QZw.LIZ(list)) {
            C0S1H c0s1h = this.LIZ;
            Intrinsics.checkNotNull(c0s1h);
            C715310Ruw.LIZLLL("", c0s1h, new ALambdaS901S0100000_17(this, 158));
            if (!this.LIZIZ) {
                return;
            }
            if (C676810QZw.LIZ(list)) {
                if (list == null) {
                    return;
                }
            } else {
                Intrinsics.checkNotNull(list);
                for (VideoSegment videoSegment : list) {
                    if (!videoSegment.j && !C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false))) {
                        Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = VEClipAlgorithmParam.BINGO_EFFECT_ZOOMIN;
                        Ref.LongRef longRef = new Ref.LongRef();
                        C0S1H c0s1h2 = this.LIZ;
                        Intrinsics.checkNotNull(c0s1h2);
                        C715310Ruw.LIZLLL("VideoImageMixedPresenter#updateVEImageTransParam", c0s1h2, new ALambdaS95S0400000_17((List) list, (List<? extends VideoSegment>) intRef, (Ref.IntRef) this, (VideoImageMixedPresenter) longRef, (Ref.LongRef) 0));
                        return;
                    }
                }
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((VideoSegment) it.next()).s = VEClipAlgorithmParam.BINGO_EFFECT_NULL;
            }
        }
    }
}
