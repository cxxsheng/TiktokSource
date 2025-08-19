package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1166804ad;
import X.C1690660tzJ;
import X.C1B2O;
import X.C988270biQ;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.gesture.NearbyC2GestureView;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2GestureComponent extends AbstractC981210bX2 {
    public NearbyC2GestureView i;
    public FrameLayout j;
    public final C988270biQ k;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJJJZ(this.k);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onStop() {
        NearbyC2GestureView nearbyC2GestureView;
        NearbyC2GestureView nearbyC2GestureView2;
        super.onStop();
        if (!Intrinsics.areEqual(ActivityStack.getTopActivity(), ActivityStack.getMainActivity()) && (nearbyC2GestureView2 = this.i) != null) {
            nearbyC2GestureView2.LIZLLL(7);
        }
        if (AppStatusManager.getInstance().isAppBackground() && (nearbyC2GestureView = this.i) != null) {
            nearbyC2GestureView.LIZLLL(4);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        NearbyC2GestureView nearbyC2GestureView;
        super.handlePauseP(c1690660tzJ);
        if (c1690660tzJ != null) {
            if ((c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5 || c1690660tzJ.LIZ == 8) && (nearbyC2GestureView = this.i) != null) {
                nearbyC2GestureView.LIZLLL(3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0biQ] */
    public NearbyC2GestureComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.k = new InterfaceC565180LzN() { // from class: X.0biQ
            @Override // X.InterfaceC565180LzN
            public final void onClose() {
            }

            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
                NearbyC2GestureView nearbyC2GestureView = this.a.i;
                if (nearbyC2GestureView != null) {
                    nearbyC2GestureView.LIZLLL(3);
                }
            }
        };
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> tryShowGuideUp;
        MutableLiveData<Integer> hideGuideUp;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i21);
        this.j = frameLayout;
        if (frameLayout != null) {
            C1B2O c1b2o = this.c;
            if (c1b2o != null) {
                activity = c1b2o.getActivity();
            } else {
                activity = null;
            }
            this.i = new NearbyC2GestureView(activity, this.a, frameLayout);
        }
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJIJJLI(this.a.getLifecycleOwner(), this.k);
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (hideGuideUp = nearbyContainerViewModelLJII.getHideGuideUp()) != null) {
            hideGuideUp.observe(this.c, new C1166804ad(new ALambdaS907S0100000_23(this, BuildConfig.VERSION_CODE)));
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII2 = this.a.LJII();
        if (nearbyContainerViewModelLJII2 != null && (tryShowGuideUp = nearbyContainerViewModelLJII2.getTryShowGuideUp()) != null) {
            tryShowGuideUp.observe(this.c, new C1166804ad(new ALambdaS907S0100000_23(this, 122)));
        }
    }
}
