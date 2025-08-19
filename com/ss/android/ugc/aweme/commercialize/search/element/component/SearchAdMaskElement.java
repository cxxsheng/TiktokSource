package com.ss.android.ugc.aweme.commercialize.search.element.component;

import X.C0YOX;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21403418ij;
import X.C875460YFx;
import X.C877570YOa;
import X.C879260YUn;
import X.C960403iR;
import Y.AObjectS159S0100000_21;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdPerfOptimizationAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdMaskElement extends C877570YOa {
    public final ICommercializeFlowFeedCallback LJ;
    public final Lazy LJFF;
    public int LJI;

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZJ() {
        C879260YUn c879260YUn = (C879260YUn) this.LJFF.getValue();
        if (c879260YUn != null) {
            c879260YUn.LIZJ(false, true);
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZLLL() {
        int showOutflowMaskTimes;
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL != null) {
            showOutflowMaskTimes = awemeRawAdLJIILLIIL.getShowOutflowMaskTimes();
        } else {
            showOutflowMaskTimes = 0;
        }
        this.LJI = showOutflowMaskTimes;
    }

    @Override // X.C877570YOa
    public final Pair<Boolean, Long> LJIJ() {
        boolean z = true;
        if (((SearchAdPerfOptimizationAB.LIZ() >> 8) & 1) == 0) {
            z = false;
        }
        return TuplesKt.to(Boolean.valueOf(z), 1000L);
    }

    public final void LJIJJ() {
        long videoLength;
        String creativeIdStr;
        Video video;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIILLIIL(), "play", null);
        Aweme aweme = this.LIZJ;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            videoLength = video.getVideoLength();
        } else {
            videoLength = 0;
        }
        c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength), "video_length");
        c19818112ZcLJ.LIZJ(Integer.valueOf(this.LJ.LJJIJIIJI() + 2), "play_order");
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        if (awemeRawAdLJIILLIIL == null || (creativeIdStr = awemeRawAdLJIILLIIL.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null && aweme2.isMultiImage() && this.LJ.LJJIJIIJI() >= 0) {
            c19818112ZcLJ.LIZLLL("replay", "refer");
        }
        c19818112ZcLJ.LJIIIZ();
        AwemeRawAd awemeRawAdLJIILLIIL2 = LJIILLIIL();
        if (awemeRawAdLJIILLIIL2 != null) {
            C875460YFx.LIZIZ(awemeRawAdLJIILLIIL2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x012a, code lost:
    
        if (r1 == 1) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayCompleted() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdMaskElement.onPlayCompleted():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdMaskElement(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
        this.LJ = searchAdElementParam.LIZLLL;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 151));
        C960403iR c960403iR = this.LIZIZ;
        if (c960403iR != null) {
            c960403iR.LIZ("mask_click", new AObjectS159S0100000_21(this, 136));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x043c A[PHI: r3
      0x043c: PHI (r3v9 java.lang.String) = (r3v6 java.lang.String), (r3v10 java.lang.String) binds: [B:212:0x0425, B:217:0x043a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0588 A[PHI: r3
      0x0588: PHI (r3v7 java.lang.String) = (r3v6 java.lang.String), (r3v8 java.lang.String) binds: [B:312:0x0571, B:317:0x0586] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x05c0  */
    @Override // X.C877570YOa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdMaskElement.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C879260YUn c879260YUn = (C879260YUn) this.LJFF.getValue();
        if (c879260YUn != null) {
            c879260YUn.LIZJ(false, false);
        }
    }
}
