package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondLifecycleComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2DiamondLifecycleComponentFactory LIZJ() {
        return new NearbyC2DiamondLifecycleComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2DiamondLifecycleComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return C975920bOV.LIZ(nearbyC2Context.getPageType());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bVV
            public NearbyDiamondVM i;

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageResume(boolean z) {
                MutableLiveData<Integer> mutableLiveData;
                this.f = true;
                NearbyDiamondVM nearbyDiamondVM = this.i;
                if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
                    mutableLiveData.setValue(5);
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageStop(boolean z) {
                MutableLiveData<Integer> mutableLiveData;
                this.f = false;
                NearbyDiamondVM nearbyDiamondVM = this.i;
                if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
                    mutableLiveData.setValue(6);
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void LIZJ(C981220bX3 params) {
                NearbyDiamondVM nearbyDiamondVM;
                MutableLiveData<Integer> mutableLiveData;
                FragmentActivity fragmentActivity;
                MutableLiveData<Boolean> mutableLiveData2;
                Intrinsics.checkNotNullParameter(params, "params");
                super.LIZJ(params);
                Context contextLJIILIIL = LJIILIIL();
                if ((contextLJIILIIL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIILIIL) != null && (mutableLiveData2 = ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).g) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                if (this.e == NearbyPageType.PAGE_GROUP_BUY && (nearbyDiamondVM = this.i) != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
                    mutableLiveData.setValue(3);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                this.i = C976240bP1.LIZ(this.c);
            }
        };
    }
}
