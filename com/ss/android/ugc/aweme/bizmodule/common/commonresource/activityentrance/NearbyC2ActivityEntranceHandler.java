package com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance;

import X.C978870bTG;
import X.C982030bYM;
import X.InterfaceC973680bKt;
import X.InterfaceC979920bUx;
import X.InterfaceC980140bVJ;
import X.InterfaceC987320bgt;
import android.os.Handler;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ResourceType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2ActivityEntranceHandler implements InterfaceC979920bUx, InterfaceC980140bVJ {
    public final InterfaceC973680bKt a;
    public NearbyC2ActivityEntranceView b;
    public ViewGroup c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final C978870bTG g;

    @Override // X.InterfaceC979920bUx
    public final void LIZ() {
    }

    @Override // X.InterfaceC979920bUx
    public final void LIZJ() {
    }

    @Override // X.InterfaceC979920bUx
    public final Map<String, String> LJIILIIL() {
        return null;
    }

    @Override // X.InterfaceC979920bUx
    public final void onRequestFail() {
    }

    @Override // X.InterfaceC979920bUx
    public final void LIZLLL() {
        NearbyC2ActivityEntranceView nearbyC2ActivityEntranceView = this.b;
        if (nearbyC2ActivityEntranceView != null) {
            nearbyC2ActivityEntranceView.LJII();
        }
    }

    @Override // X.InterfaceC980140bVJ
    public final void LJ() {
        LJI(true);
    }

    @Override // X.InterfaceC979920bUx
    public final void handlePageResume() {
        NearbyC2ActivityEntranceView nearbyC2ActivityEntranceView = this.b;
        if (nearbyC2ActivityEntranceView != null) {
            nearbyC2ActivityEntranceView.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC979920bUx
    public final void onDestroy() {
        LJI(false);
    }

    @Override // X.InterfaceC979920bUx
    public final ResourceType[] getResourceType() {
        return new ResourceType[]{ResourceType.ACTIVITY_ENTRANCE};
    }

    @Override // X.InterfaceC979920bUx
    public final List<RefreshType> LJIJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new RefreshType[]{RefreshType.INIT, RefreshType.PULL_DOWN, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.JSB_TRIGGER_FEED_RESOURCE, RefreshType.JSB_TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING, RefreshType.JSB_TRIGGER_RESOURCE_SETTING});
    }

    public NearbyC2ActivityEntranceHandler(InterfaceC973680bKt nearbyContext) {
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
        this.a = nearbyContext;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, ReportExperiment.MASK_REPORT));
        this.f = LazyKt__LazyJVMKt.lazy((NearbyC2ActivityEntranceHandler$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.NearbyC2ActivityEntranceHandler$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NearbyC2ActivityEntranceHandler$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.g = new C978870bTG(nearbyContext.getPageType());
    }

    public final void LJI(boolean z) {
        if (z) {
            InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.a.getLifecycleOwner());
            if (interfaceC987320bgtLIZ != null) {
                interfaceC987320bgtLIZ.Yo();
            }
            this.d = false;
        }
        QmiHandler.removeCallbacks2((Handler) this.f.getValue(), (Runnable) this.e.getValue());
        NearbyC2ActivityEntranceView nearbyC2ActivityEntranceView = this.b;
        if (nearbyC2ActivityEntranceView != null) {
            nearbyC2ActivityEntranceView.LJFF();
            nearbyC2ActivityEntranceView.setVisibility(8);
            nearbyC2ActivityEntranceView.e = false;
            nearbyC2ActivityEntranceView.c = null;
            nearbyC2ActivityEntranceView.g = false;
        }
    }

    @Override // X.InterfaceC979920bUx
    public final void LJIIL(InterfaceC973680bKt context) {
        FrameLayout frameLayoutDS0;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.a.getLifecycleOwner());
        NearbyC2ActivityEntranceView nearbyC2ActivityEntranceView = null;
        if (interfaceC987320bgtLIZ != null) {
            frameLayoutDS0 = interfaceC987320bgtLIZ.dS0();
        } else {
            frameLayoutDS0 = null;
        }
        this.c = frameLayoutDS0;
        if (frameLayoutDS0 != null) {
            nearbyC2ActivityEntranceView = (NearbyC2ActivityEntranceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutDS0, R.id.i2p);
        }
        this.b = nearbyC2ActivityEntranceView;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    @Override // X.InterfaceC979920bUx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILZ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct r18) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.NearbyC2ActivityEntranceHandler.LLILZ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct):void");
    }

    @Override // X.InterfaceC980140bVJ
    public final void LIZIZ(Map map, boolean z) {
        final C978870bTG c978870bTG = this.g;
        final Boolean boolValueOf = Boolean.valueOf(z);
        c978870bTG.getClass();
        final HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            }
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bTH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1002310c54.LIZJ("show_header_entry_button", c978870bTG.LIZ(boolValueOf, map2));
            }
        });
        HashMap map3 = new HashMap(map2);
        map3.put("resource_name", "groupon_tab_activity_entrance_1");
        c978870bTG.LIZIZ.LIZ(0, "resource_entrance_show", null, map3);
        this.d = true;
    }

    @Override // X.InterfaceC980140bVJ
    public final void LJFF(boolean z, Map<Object, ? extends Object> map, final NearbyC2ActivityEntranceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final C978870bTG c978870bTG = this.g;
        final Boolean boolValueOf = Boolean.valueOf(z);
        c978870bTG.getClass();
        final HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<Object, ? extends Object> entry : map.entrySet()) {
                map2.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            }
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bVF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapLIZ = c978870bTG.LIZ(boolValueOf, map2);
                C1015870cQw.LIZIZ(mapLIZ, view, "c77925.d584727", false, true, 10);
                C1002310c54.LIZJ("click_header_entry_button", mapLIZ);
            }
        });
        HashMap map3 = new HashMap(map2);
        map3.put("resource_name", "groupon_tab_activity_entrance_1");
        c978870bTG.LIZIZ.LIZ(0, "resource_entrance_click", null, map3);
    }
}
