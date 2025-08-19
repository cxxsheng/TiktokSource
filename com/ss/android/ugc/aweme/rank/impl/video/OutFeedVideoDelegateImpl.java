package com.ss.android.ugc.aweme.rank.impl.video;

import X.InterfaceC20023513Gc;
import X.RunnableC20024113Gi;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoOutFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService;
import com.ss.android.ugc.aweme.rank.api.video.OutFeedVideoDelegate;
import com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OutFeedVideoDelegateImpl implements OutFeedVideoDelegate {
    public static volatile OutFeedVideoDelegateImpl LIZLLL;
    public WeakReference<InterfaceC20023513Gc> LIZ;
    public final IUniversalFeedRankService LIZIZ = UniversalFeedRankService.LJI();
    public final TransmitHandler LIZJ;

    public static OutFeedVideoDelegateImpl LIZ() {
        if (LIZLLL == null) {
            synchronized (OutFeedVideoDelegateImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new OutFeedVideoDelegateImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
        this.LIZIZ.LIZLLL("hotsoon_out_feed");
        this.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onPause() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
        this.LIZIZ.LIZLLL("hotsoon_out_feed");
    }

    public OutFeedVideoDelegateImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OutFeedVideoDelegateImpl_<init>_mainHandler");
        this.LIZJ = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onLoadMore() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
        this.LIZIZ.LIZLLL("hotsoon_out_feed");
        LIZJ(3);
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
        this.LIZJ.postDelayed(new RunnableC20024113Gi(this), HotsoonVideoOutFeedReRankAb.LIZ().LJFF() * 1000);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.video.IDoubleRowFeedDelegate
    public final void onInit(InterfaceC20023513Gc panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = new WeakReference<>(panel);
    }

    public final void LIZJ(int i) {
        List listEmptyList;
        InterfaceC20023513Gc interfaceC20023513Gc;
        InterfaceC20023513Gc interfaceC20023513Gc2;
        List<Aweme> listLIZ;
        IUniversalFeedRankService iUniversalFeedRankService = this.LIZIZ;
        WeakReference<InterfaceC20023513Gc> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC20023513Gc2 = weakReference.get()) != null && (listLIZ = interfaceC20023513Gc2.LIZ()) != null) {
            listEmptyList = new ArrayList(listLIZ);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        WeakReference<InterfaceC20023513Gc> weakReference2 = this.LIZ;
        if (weakReference2 != null) {
            interfaceC20023513Gc = weakReference2.get();
        } else {
            interfaceC20023513Gc = null;
        }
        iUniversalFeedRankService.LJ(i, listEmptyList, interfaceC20023513Gc);
    }
}
