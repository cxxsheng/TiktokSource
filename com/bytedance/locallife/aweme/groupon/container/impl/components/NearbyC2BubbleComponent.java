package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1000430c22;
import X.C1690660tzJ;
import X.C1B2O;
import X.C861603Id;
import X.C989900bl3;
import X.C999180c01;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2BubbleComponent extends AbstractC981210bX2 {
    public C1000430c22 i;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onStop() {
        super.onStop();
        if (C989900bl3.LJIIJ(this.e) != null) {
            C999180c01.LIZ.LIZIZ = true;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        C1B2O fragment;
        FragmentActivity activity;
        C1000430c22 c1000430c22;
        super.onResume();
        if (this.f) {
            InterfaceC973680bKt interfaceC973680bKt = this.a;
            if (interfaceC973680bKt != null && (fragment = interfaceC973680bKt.getFragment()) != null && (activity = fragment.getActivity()) != null && (c1000430c22 = this.i) != null) {
                c1000430c22.LIZJ(activity, "from_on_resume");
            }
            C999180c01.LIZ.LIZIZ = false;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        if (this.i != null) {
            C1000430c22.LIZLLL = false;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        C1B2O fragment;
        FragmentActivity activity;
        C1000430c22 c1000430c22;
        super.handleResumeP(c1690660tzJ);
        if (C989900bl3.LJIIJ(this.e) != null) {
            C999180c01.LIZ.LIZ = true;
        }
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (fragment = interfaceC973680bKt.getFragment()) != null && (activity = fragment.getActivity()) != null && (c1000430c22 = this.i) != null) {
            c1000430c22.LIZJ(activity, "from_set_user_visible_hint");
        }
        C999180c01.LIZ.LIZ = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2BubbleComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<Boolean> onEnterNearby;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1000430c22 c1000430c22 = new C1000430c22(this.a.getPageType());
        c1000430c22.LIZIZ(C999180c01.LIZ);
        this.i = c1000430c22;
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (onEnterNearby = nearbyContainerViewModelLJII.getOnEnterNearby()) != null) {
            onEnterNearby.observe(this.c, new C861603Id(new ALambdaS907S0100000_23(this, 113)));
        }
    }
}
