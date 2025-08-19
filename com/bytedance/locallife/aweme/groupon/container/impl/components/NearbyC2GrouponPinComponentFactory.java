package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate.LifeGrouponPinTopDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate.NearbyPinDelegateLifeCycle;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2GrouponPinComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2GrouponPinComponentFactory LIZJ() {
        return new NearbyC2GrouponPinComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2GrouponPinComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        if (C975920bOV.LIZ(nearbyC2Context.getPageType())) {
            if (nearbyC2Context.getPageType() == NearbyPageType.TAB_NEARBY || nearbyC2Context.getPageType() == NearbyPageType.TAB_GROUP_BUY) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bY6
            public LifeGrouponPinTopDelegate i;

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onDestroy() {
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.i;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZLLL();
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onResume() {
                super.onResume();
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.i;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZIZ();
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onPause() {
                super.onPause();
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.i;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZJ.a.setValue(NearbyPinDelegateLifeCycle.PAUSEP);
                    Log.d("Craig", "进入二级页面");
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onCreate() {
                NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = null;
                CommonResourceAbility commonResourceAbility = null;
                if (nearbyContainerViewModelLJII != null) {
                    NearbyPageType nearbyPageType = this.e;
                    C1B2O c1b2o = this.c;
                    InterfaceC980030bV8 interfaceC980030bV8LJFF = this.a.LJFF();
                    if (interfaceC980030bV8LJFF instanceof CommonResourceAbility) {
                        commonResourceAbility = (CommonResourceAbility) interfaceC980030bV8LJFF;
                    }
                    lifeGrouponPinTopDelegate = new LifeGrouponPinTopDelegate(nearbyPageType, c1b2o, nearbyContainerViewModelLJII, commonResourceAbility);
                }
                this.i = lifeGrouponPinTopDelegate;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZJ();
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageResume(boolean z) {
                this.f = true;
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.i;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZIZ();
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePageStop(boolean z) {
                this.f = false;
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.i;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZ();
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
                LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.i;
                if (lifeGrouponPinTopDelegate != null) {
                    lifeGrouponPinTopDelegate.LIZJ();
                }
            }
        };
    }
}
