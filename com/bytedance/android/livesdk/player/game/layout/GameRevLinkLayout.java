package com.bytedance.android.livesdk.player.game.layout;

import X.C903140ZOj;
import X.C903470ZPq;
import X.InterfaceC903090ZOe;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GameRevLinkLayout implements InterfaceC903090ZOe {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(539));

    @Override // X.InterfaceC903090ZOe
    public final void reset() {
    }

    @Override // X.InterfaceC903090ZOe
    public final List<Integer> LIZIZ() {
        return ((C903470ZPq) this.LIZ.getValue()).LIZLLL();
    }

    @Override // X.InterfaceC903090ZOe
    public final C903140ZOj LIZJ(C903140ZOj display, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return display;
    }

    @Override // X.InterfaceC903090ZOe
    public final C903140ZOj LIZ(MultiRenderSeiFrame seiFrame, LivePlayerLayoutContext layoutContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(seiFrame, "seiFrame");
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        if (!layoutContext.isPortrait() && !layoutContext.isPad()) {
            z = false;
        } else {
            z = true;
        }
        return seiFrame.LIZJ(z);
    }
}
