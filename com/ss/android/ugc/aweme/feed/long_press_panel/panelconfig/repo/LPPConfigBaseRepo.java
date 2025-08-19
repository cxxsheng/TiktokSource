package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo;

import X.InterfaceC1091370eOi;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LPPConfigBaseRepo implements InterfaceC1091370eOi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(572));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(570));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(573));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(571));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(568));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(569));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(574));

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZJ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZLLL() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJII() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJIIIZ() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJIIJ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1091370eOi
    public final String LIZIZ(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        return "";
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJFF(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        return false;
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJI(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        return false;
    }

    @Override // X.InterfaceC1091370eOi
    public final void LJIIIIZZ(LPPConfigResponse response, String requestHash, String requestScene) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestHash, "requestHash");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
    }
}
