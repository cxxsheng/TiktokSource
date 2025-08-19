package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C972830bJW;
import X.C975920bOV;
import X.C981240bX5;
import X.C981400bXL;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.NearbyC2SwitchButton;
import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2SwitchButtonComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2SwitchButtonComponentFactory LIZJ() {
        return new NearbyC2SwitchButtonComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2SwitchButtonComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        if (!C975920bOV.LIZ(nearbyC2Context.getPageType()) || nearbyC2Context.getPageType() != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        C972830bJW<NearbyTripGuideManager> c972830bJW = NearbyTripGuideManager.LJIIIZ;
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(nearbyC2Context.getPageType());
        if (nearbyTripGuideManagerLIZ == null || !nearbyTripGuideManagerLIZ.LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bVQ
            public InterfaceC981130bWu i;
            public FrameLayout j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onViewCreated(View view, Bundle bundle) {
                InterfaceC981130bWu interfaceC981130bWuLJ;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
                if (interfaceC981650bXkLIZ != null) {
                    interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ();
                } else {
                    interfaceC981130bWuLJ = null;
                }
                Intrinsics.checkNotNull(interfaceC981130bWuLJ);
                this.i = interfaceC981130bWuLJ;
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i26);
                this.j = frameLayout;
                if (frameLayout != null) {
                    new NearbyC2SwitchButton(this.a, frameLayout);
                }
            }
        };
    }
}
