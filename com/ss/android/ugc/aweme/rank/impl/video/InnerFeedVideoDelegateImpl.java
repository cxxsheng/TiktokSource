package com.ss.android.ugc.aweme.rank.impl.video;

import X.C0LN6;
import X.InterfaceC20023513Gc;
import X.InterfaceC890620Yq1;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.IDetailFeedCommerceService;
import com.ss.android.ugc.aweme.detail.DetailFeedCommerceService;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoInnerFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService;
import com.ss.android.ugc.aweme.rank.api.video.InnerFeedVideoDelegate;
import com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService;
import com.ss.android.ugc.aweme.rank.impl.video.InnerFeedVideoDelegateImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class InnerFeedVideoDelegateImpl implements InnerFeedVideoDelegate {
    public static volatile InnerFeedVideoDelegateImpl LIZLLL;
    public final IUniversalFeedRankService LIZ = UniversalFeedRankService.LJI();
    public final TransmitHandler LIZIZ;
    public final InterfaceC890620Yq1 LIZJ;

    public static InnerFeedVideoDelegateImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (InnerFeedVideoDelegateImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new InnerFeedVideoDelegateImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onDestroy() {
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onPause() {
        LIZ();
    }

    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
        this.LIZ.LIZLLL("hotsoon_inner_feed");
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.InnerFeedVideoDelegate
    public final void LIZIZ() {
        LIZ();
        this.LIZ.LIZJ(0, this.LIZJ);
        LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onLoadMore() {
        LIZ();
        this.LIZ.LIZJ(3, this.LIZJ);
        LIZLLL();
    }

    public final void LIZLLL() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.13Gk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InnerFeedVideoDelegateImpl innerFeedVideoDelegateImpl = this.a;
                innerFeedVideoDelegateImpl.LIZ.LIZJ(2, innerFeedVideoDelegateImpl.LIZJ);
                this.a.LIZLLL();
            }
        }, HotsoonVideoInnerFeedReRankAb.LIZ().LJFF() * 1000);
    }

    public InnerFeedVideoDelegateImpl() {
        C0LN6 c0ln6;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InnerFeedVideoDelegateImpl_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        IDetailFeedCommerceService iDetailFeedCommerceServiceLIZIZ = DetailFeedCommerceService.LIZIZ();
        if (iDetailFeedCommerceServiceLIZIZ != null) {
            iDetailFeedCommerceServiceLIZIZ.LIZ();
            c0ln6 = C0LN6.LIZ;
        } else {
            c0ln6 = null;
        }
        this.LIZJ = c0ln6;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onInit(InterfaceC20023513Gc panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        new WeakReference(panel);
    }
}
