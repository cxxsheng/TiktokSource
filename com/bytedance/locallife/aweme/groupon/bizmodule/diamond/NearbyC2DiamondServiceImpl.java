package com.bytedance.locallife.aweme.groupon.bizmodule.diamond;

import X.C788130Up6;
import X.C976240bP1;
import X.C981140bWv;
import X.C990460blx;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC983710bb4;
import X.InterfaceC988490bim;
import X.InterfaceC989220bjx;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondServiceImpl implements INearbyC2DiamondService {
    public static volatile NearbyC2DiamondServiceImpl LIZ;

    public static NearbyC2DiamondServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (NearbyC2DiamondServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2DiamondServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService
    public final InterfaceC988490bim LIZ(InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = pageContext.getLifecycleOwner();
        c788130Up6.getClass();
        return (InterfaceC988490bim) C788130Up6.LJFF(InterfaceC988490bim.class, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService
    public final InterfaceC983710bb4 LIZJ(InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = pageContext.getLifecycleOwner();
        c788130Up6.getClass();
        return (InterfaceC983710bb4) C788130Up6.LJFF(InterfaceC983710bb4.class, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService
    public final InterfaceC988490bim LIZIZ(final C981140bWv pageContext, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        NearbyC2Diamond nearbyC2Diamond = new NearbyC2Diamond(pageContext, pageAbility);
        C976240bP1.LIZ(pageContext.getFragment()).Yk1(new InterfaceC989220bjx() { // from class: X.0bjT
            @Override // X.InterfaceC989220bjx
            public final void er0(C993750brG requestModel) {
                Intrinsics.checkNotNullParameter(requestModel, "requestModel");
            }

            @Override // X.InterfaceC989220bjx
            public final void U10(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC989220bjx
            public final void Ls0(NearbySettingResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                response.isLifeDual = C1002590c5W.LIZIZ(pageContext.getPageType()).LIZ();
            }
        });
        pageContext.getLifecycleOwner().c.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0K41
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
            }
        });
        nearbyC2Diamond.LJIL();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = pageContext.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC988490bim.class, nearbyC2Diamond, lifecycleOwner);
        return nearbyC2Diamond;
    }
}
