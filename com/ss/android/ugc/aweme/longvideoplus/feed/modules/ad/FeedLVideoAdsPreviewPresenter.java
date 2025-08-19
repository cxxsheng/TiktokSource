package com.ss.android.ugc.aweme.longvideoplus.feed.modules.ad;

import X.C09EF;
import X.C0XIK;
import X.C1328480kZ9;
import X.C1679780thl;
import X.C1684500tpN;
import X.C1684710tpi;
import X.C1692470u2E;
import X.C1694220u53;
import X.C1695330u6q;
import X.C1695390u6w;
import X.C1695730u7U;
import X.C960790b06;
import X.C960800b07;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC20106713f4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.ad.FeedLVideoAdsPreviewPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsPreviewPresenter extends AbsLVideoAdsPaymentPresenter {
    public final C1684500tpN E = new InterfaceC20106713f4() { // from class: X.0tpN
        @Override // X.InterfaceC20106713f4
        public final float LIZLLL(Aweme aweme) {
            return -1.0f;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJI(String str) {
            return false;
        }

        @Override // X.InterfaceC20106713f4
        public final String LJIIIIZZ(Aweme aweme, String str) {
            return null;
        }

        @Override // X.InterfaceC20106713f4
        public final String LJIILL(Aweme aweme, String str) {
            return null;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJIJ() {
            return true;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJJIIZI(String str) {
            return false;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJJJ(Aweme aweme) {
            return false;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
            return true;
        }

        @Override // X.InterfaceC20106713f4
        public final void LJJJJJL() {
        }

        @Override // X.InterfaceC20106713f4
        public final String m7() {
            return "FeedLVideoAdsPreview";
        }

        @Override // X.InterfaceC20106713f4
        public final boolean t6() {
            return false;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJIILIIL() {
            LVideoAdChargeInfo lVideoAdChargeInfo;
            LVideoAdChargeInfo lVideoAdChargeInfo2;
            FeedLVideoAdsPreviewPresenter feedLVideoAdsPreviewPresenter = this.LIZ;
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = feedLVideoAdsPreviewPresenter.LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ == null || !interfaceC1685090tqKLJJJJZ.LIZ()) {
                Aweme aweme = feedLVideoAdsPreviewPresenter.u;
                if (aweme == null || (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || lVideoAdChargeInfo.unlockType != 2) {
                    return true;
                }
                if (aweme != null && (lVideoAdChargeInfo2 = aweme.lvideoAdChargeConfig) != null && lVideoAdChargeInfo2.remainedCanWatchDuration > 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // X.InterfaceC20106713f4
        public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            return -1;
        }

        @Override // X.InterfaceC20106713f4
        public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            return false;
        }
    };

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJIL() {
        super.LJJJIL();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 516));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 517));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJL() {
        super.LJJJJL();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 518));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return super.getFeedPlayerContextFlags() | FeedPlayContextObserver.D0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJJL() {
        super.LJJJJJL();
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = LJJJJZ();
        if (interfaceC1685090tqKLJJJJZ != null) {
            interfaceC1685090tqKLJJJJZ.onPause();
        }
        LJJJJLI(" onFragmentPause");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIZ() {
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = LJJJJZ();
        if (interfaceC1685090tqKLJJJJZ != null) {
            interfaceC1685090tqKLJJJJZ.onHide();
        }
        super.LJJIZ();
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ2 = LJJJJZ();
        if (interfaceC1685090tqKLJJJJZ2 != null) {
            interfaceC1685090tqKLJJJJZ2.release();
        }
        Fragment fragment = this.g.fragment;
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, this.E);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJLIIL(false);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJI(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onUnlockDuration: ");
        sb.append(l);
        LJJJJLI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1679780thl c1679780thlLJJJJI = LJJJJI();
        if (c1679780thlLJJJJI != null) {
            c1679780thlLJJJJI.i = true;
        }
        LJJJLIIL(true);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" updateOriginData: ");
        sb.append(paymentData);
        LJJJJLI(StringBuilderCache.release(sb));
        Aweme aweme = this.u;
        if (aweme != null) {
            C1695390u6w.LJ(aweme, paymentData);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void j9(FeedFirstFrameParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onRenderFirstFrame: ");
        sb.append(param.LIZJ());
        LJJJJLI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJII(C960790b06 params) {
        MutableLiveData<Pair<Long, Long>> mutableLiveData;
        C1679780thl c1679780thlLJJJJI;
        MutableLiveData<Pair<Long, Long>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(params, "params");
        C1679780thl c1679780thlLJJJJI2 = LJJJJI();
        if (c1679780thlLJJJJI2 != null && (mutableLiveData = c1679780thlLJJJJI2.h) != null && mutableLiveData.getValue() != null && (c1679780thlLJJJJI = LJJJJI()) != null && (mutableLiveData2 = c1679780thlLJJJJI.h) != null) {
            mutableLiveData2.setValue(null);
        }
        C1679780thl c1679780thlLJJJJI3 = LJJJJI();
        if (c1679780thlLJJJJI3 != null) {
            c1679780thlLJJJJI3.i = false;
        }
        LJJJLIIL(false);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Aweme aweme;
        MutableLiveData<Pair<Long, Long>> mutableLiveData;
        C1679780thl c1679780thlLJJJJI;
        MutableLiveData<Pair<Long, Long>> mutableLiveData2;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJJLI(" onHasFullRight");
        Aweme aweme2 = this.u;
        if (aweme2 != null && (lVideoAdChargeInfo = aweme2.lvideoAdChargeConfig) != null) {
            lVideoAdChargeInfo.unlockType = 1L;
        }
        C1679780thl c1679780thlLJJJJI2 = LJJJJI();
        if (c1679780thlLJJJJI2 != null && (mutableLiveData = c1679780thlLJJJJI2.h) != null && mutableLiveData.getValue() != null && (c1679780thlLJJJJI = LJJJJI()) != null && (mutableLiveData2 = c1679780thlLJJJJI.h) != null) {
            mutableLiveData2.setValue(null);
        }
        C1679780thl c1679780thlLJJJJI3 = LJJJJI();
        if (c1679780thlLJJJJI3 != null) {
            c1679780thlLJJJJI3.i = false;
        }
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            C0XIK.LIZ(getQContext().activity()).uN(C1695730u7U.LJIIZILJ(aweme));
        }
        LJJJLIIL(false);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!this.v) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onPlayProgressChanged: ");
        sb.append(param.LJ());
        LJJJJLL(StringBuilderCache.release(sb));
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = LJJJJZ();
        if (interfaceC1685090tqKLJJJJZ != null) {
            interfaceC1685090tqKLJJJJZ.LJIIIZ(param.LJFF(), param.LJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        Aweme aweme;
        Aweme aweme2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        Aweme originalAweme;
        FeedParam feedParamLJJ;
        String operatorClzName = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (C1692470u2E.LJII(aweme)) {
            if (videoItemParams != null) {
                aweme2 = videoItemParams.getAweme();
            } else {
                aweme2 = null;
            }
            if (!C1692470u2E.LIZIZ(aweme2)) {
                super.LJJIL(view, videoItemParams);
                if (C09EF.LIZIZ(this.i)) {
                    VideoItemParams videoItemParams2 = this.g;
                    if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                        operatorClzName = feedParamLJJ.getOperatorClzName();
                    }
                    if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator") && (interfaceC1659530tB6 = this.g.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (originalAweme = currentViewHolderP.getOriginalAweme()) != null) {
                        originalAweme.isForwardAweme();
                    }
                }
                Fragment fragment = this.g.fragment;
                if (fragment != null) {
                    C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, this.E);
                    return;
                }
                return;
            }
        }
        LJJJJLI("onAsyncBind return because hasLVideoAdPaid");
    }
}
