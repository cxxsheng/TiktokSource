package com.ss.android.ugc.aweme.detail.ultra.component.arch.navigation;

import X.C0LOT;
import X.C0LOU;
import X.C0LOW;
import X.C0LP3;
import X.C0LP4;
import X.C1345300l0H;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TopNavigationManager extends C0LOU implements InterfaceC551290Lcy, C0LP3 {
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 220));
    public final Lazy e = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 218));
    public final Lazy f = FeedDescExternalKt.LIZLLL(AFLambdaS310S0000000_13.get$arr$(80));
    public final Lazy g = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 219));

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJJI();
    }

    @Override // X.InterfaceC546360LOd
    public final View getView() {
        return LJIJJLI();
    }

    @Override // X.C0LP3
    public final C0LP4 LJFF() {
        return (C0LP4) this.g.getValue();
    }

    @Override // X.C0LOU
    public final ViewGroup LJIJJLI() {
        return (ViewGroup) this.e.getValue();
    }

    @Override // X.C0LOU
    public final C0LOT LJIL() {
        return (C0LOT) this.f.getValue();
    }

    @Override // X.C0LOU
    public final C0LOW LJJ() {
        return (C0LOW) this.d.getValue();
    }

    @Override // X.InterfaceC546360LOd
    public final void hide() {
        ViewGroup viewGroupLJIJJLI = LJIJJLI();
        if (viewGroupLJIJJLI != null) {
            viewGroupLJIJJLI.setVisibility(8);
        }
    }

    @Override // X.InterfaceC546360LOd
    public final void show() {
        ViewGroup viewGroupLJIJJLI = LJIJJLI();
        if (viewGroupLJIJJLI != null) {
            viewGroupLJIJJLI.setVisibility(0);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fym).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C1345300l0H.LIZ();
    }
}
