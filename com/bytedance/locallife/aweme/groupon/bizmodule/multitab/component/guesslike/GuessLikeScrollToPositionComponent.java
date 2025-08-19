package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike;

import X.AbstractC982660bZN;
import X.C972830bJW;
import X.C980830bWQ;
import X.C980950bWc;
import X.C982670bZO;
import X.C983220baH;
import X.C989900bl3;
import X.C995430bty;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class GuessLikeScrollToPositionComponent extends AbstractC982660bZN {
    public final Lazy h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeScrollToPositionComponent(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.h = LazyKt__LazyJVMKt.lazy((GuessLikeScrollToPositionComponent$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.GuessLikeScrollToPositionComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "GuessLikeScrollToPositionComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (C980830bWQ.LIZ() && !StringsKt__StringsJVMKt.endsWith$default(str, "DitoPoiDetailActivity", false, 2, null) && event.LIZIZ == GoodsDialogState.CLOSE && (nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.e)) != null && nearbyOpenSubPageHandlerLJIIJ.LJ) {
            nearbyOpenSubPageHandlerLJIIJ.LJ = false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPoiHalfContainerStateChanged(C995430bty event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C980830bWQ.LIZ() && event.LIZ == PoiState.CLOSE) {
            NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.e);
            if (nearbyOpenSubPageHandlerLJIIJ != null && nearbyOpenSubPageHandlerLJIIJ.LJ) {
                nearbyOpenSubPageHandlerLJIIJ.LJ = false;
            }
            C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
            NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.e);
            if (nearbyHalfScreenFmpManagerLIZ != null) {
                NearbyHalfScreenFmpManager.LJ(nearbyHalfScreenFmpManagerLIZ, NearbyHalfType.POI_HALF);
            }
        }
    }
}
