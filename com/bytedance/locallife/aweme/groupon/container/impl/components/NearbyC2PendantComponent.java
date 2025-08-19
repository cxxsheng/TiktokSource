package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1127590fL8;
import X.C507230Jo6;
import X.C847503Cs;
import X.C976240bP1;
import X.C980750bWI;
import X.C982170bYa;
import X.C988420bif;
import X.C997300bwz;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.InterfaceC987890bho;
import X.RunnableC989230bjy;
import X.RunnableC989250bk0;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PendantComponent;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantFloatLayer;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2PendantComponent extends AbstractC981210bX2 {
    public final Lazy i;
    public NearbyPendantFloatLayer j;
    public C1127590fL8 k;
    public NearbyDiamondVM l;

    /* renamed from: m, reason: collision with root package name */
    public final C988420bif f7950m;
    public final RunnableC989230bjy n;
    public final RunnableC989250bk0 o;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        C1127590fL8 c1127590fL8;
        FloatLayerService floatLayerServiceLJI;
        NearbyPendantFloatLayer nearbyPendantFloatLayer = this.j;
        if (nearbyPendantFloatLayer != null) {
            nearbyPendantFloatLayer.onDestroy();
        }
        if (C982170bYa.LIZ() && (c1127590fL8 = this.k) != null && (floatLayerServiceLJI = FloatLayerServiceImpl.LJI()) != null) {
            floatLayerServiceLJI.LIZLLL(c1127590fL8.getName());
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LIZ(this.f7950m.d);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.a.LIZ();
        if (interfaceC981650bXkLIZ2 != null) {
            interfaceC981650bXkLIZ2.LIZIZ(this.f7950m);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0bif] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bjy] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bk0] */
    public NearbyC2PendantComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 122));
        final NearbyC2HomepageScrollListener.ScrollType scrollType = NearbyC2HomepageScrollListener.ScrollType.PAGE_SCROLL;
        this.f7950m = new NearbyC2HomepageScrollListener(scrollType) { // from class: X.0bif
            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener, X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                C1002040c4d c1002040c4d;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                NearbyC2PendantComponent nearbyC2PendantComponent = this.e;
                NearbyPendantFloatLayer nearbyPendantFloatLayer = nearbyC2PendantComponent.j;
                if (nearbyPendantFloatLayer != null && (c1002040c4d = nearbyPendantFloatLayer.h) != null) {
                    if (i == 0) {
                        TimonTransmit.android_view_View_postDelayed(c1002040c4d, nearbyC2PendantComponent.n, 1000L);
                    } else {
                        TimonTransmit.android_view_View_removeCallbacks(c1002040c4d, nearbyC2PendantComponent.n);
                        TimonTransmit.android_view_View_post(c1002040c4d, this.e.o);
                    }
                }
            }
        };
        this.n = new Runnable() { // from class: X.0bjy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyPendantFloatLayer nearbyPendantFloatLayer = this.a.j;
                if (nearbyPendantFloatLayer != null) {
                    nearbyPendantFloatLayer.LLZZ();
                }
            }
        };
        this.o = new Runnable() { // from class: X.0bk0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyPendantFloatLayer nearbyPendantFloatLayer = this.a.j;
                if (nearbyPendantFloatLayer != null) {
                    nearbyPendantFloatLayer.LLZZJLIL();
                }
            }
        };
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveDataIsAppBarHeaderTouchScrolling;
        NearbyC2DialogHelper nearbyC2DialogHelperOY;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        LiveData<NearbyPendantStruct> nearbyActivityPendant;
        NearbyPendantFloatLayer nearbyPendantFloatLayer;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.k = new C1127590fL8(C997300bwz.LIZIZ(this.e), (Pair) this.i.getValue());
        this.j = new NearbyPendantFloatLayer(this.d, NearbyFeedStyle.DUAL, C997300bwz.LIZIZ(this.e), this.e, (Pair) this.i.getValue());
        this.l = C976240bP1.LIZ(this.c);
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LJIIIIZZ(this.f7950m.d);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.a.LIZ();
        if (interfaceC981650bXkLIZ2 != null) {
            interfaceC981650bXkLIZ2.LIZLLL(this.f7950m);
        }
        FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
        if (floatLayerServiceLJI != null) {
            floatLayerServiceLJI.initService();
            C1127590fL8 c1127590fL8 = this.k;
            if (c1127590fL8 != null && (nearbyPendantFloatLayer = this.j) != null) {
                floatLayerServiceLJI.LJFF(true, c1127590fL8, new ALambdaS907S0100000_23(nearbyPendantFloatLayer, 140));
            }
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (nearbyActivityPendant = nearbyContainerViewModelLJII.getNearbyActivityPendant()) != null) {
            nearbyActivityPendant.observe(this.a.getLifecycleOwner(), new C507230Jo6(new ALambdaS907S0100000_23(this, 141)));
        }
        ((C980750bWI) ViewModelProviders.of(this.c).get(C980750bWI.class)).e.observe(this.a.getLifecycleOwner(), new C507230Jo6(new ALambdaS907S0100000_23(this, 142)));
        NearbyDiamondVM nearbyDiamondVM = this.l;
        if (nearbyDiamondVM != null && (mutableLiveData2 = nearbyDiamondVM.k) != null) {
            mutableLiveData2.observe(this.a.getLifecycleOwner(), new C507230Jo6(new ALambdaS907S0100000_23(this, 144)));
        }
        InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.a.getLifecycleOwner());
        if (interfaceC987890bhoLIZ != null && (nearbyC2DialogHelperOY = interfaceC987890bhoLIZ.OY()) != null && (mutableLiveData = nearbyC2DialogHelperOY.LJI) != null) {
            mutableLiveData.observe(this.a.getLifecycleOwner(), new C507230Jo6(new ALambdaS907S0100000_23(this, 145)));
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII2 = this.a.LJII();
        if (nearbyContainerViewModelLJII2 != null && (mutableLiveDataIsAppBarHeaderTouchScrolling = nearbyContainerViewModelLJII2.isAppBarHeaderTouchScrolling()) != null) {
            mutableLiveDataIsAppBarHeaderTouchScrolling.observe(this.a.getLifecycleOwner(), new C507230Jo6(new ALambdaS907S0100000_23(this, 146)));
        }
    }
}
