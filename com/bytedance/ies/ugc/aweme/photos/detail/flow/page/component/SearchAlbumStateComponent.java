package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.component;

import X.C03IU;
import X.C1071640dst;
import X.C1072310dty;
import X.C1079290e5E;
import X.C861580XkH;
import X.InterfaceC1071960dtP;
import X.InterfaceC1072110dte;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class SearchAlbumStateComponent extends AbsFlowPageComponent {
    public final Lazy d;
    public final Lazy e;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1072050dtY
    public final void onFinish() {
        int i;
        String awemeId = LIZIZ().getAwemeId();
        C1072310dty c1072310dtyZk1 = ((C1071640dst) this.d.getValue()).Zk1(LIZJ().getAid());
        if (c1072310dtyZk1 != null) {
            i = c1072310dtyZk1.LIZLLL;
        } else {
            i = LIZJ().photosCurPos;
        }
        EventBusWrapper.postSticky(new C861580XkH("general_search", awemeId, i, LIZJ().getSearchPosition(), null, null, 112));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAlbumStateComponent(InterfaceC1071960dtP pageContext) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Fragment fragment = this.a.getFragment();
        this.d = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24(new ALambdaS855S0100000_24(fragment, 130), 131), null);
        this.e = C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1072110dte.class), new ALambdaS855S0100000_24(this, 129));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
    public final void onViewCreated(View view, Bundle bundle) {
        ((InterfaceC1072110dte) this.e.getValue()).LLLILZLLLI().LIZLLL(this.b, new C03IU(AFLambdaS382S0000000_24.get$arr$(12)));
    }
}
