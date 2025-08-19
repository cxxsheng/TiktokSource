package com.bytedance.android.livesdk.player.game.layout;

import X.C0ZPH;
import X.C2064907wC;
import X.C903140ZOj;
import X.InterfaceC903090ZOe;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GameMultiRenderLayout implements InterfaceC903090ZOe {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(59));

    @Override // X.InterfaceC903090ZOe
    public final void reset() {
    }

    @Override // X.InterfaceC903090ZOe
    public final List<Integer> LIZIZ() {
        return ((C2064907wC) this.LIZ.getValue()).LIZIZ();
    }

    @Override // X.InterfaceC903090ZOe
    public final C903140ZOj LIZJ(C903140ZOj display, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        if (!layoutContext.isPortrait()) {
            return display;
        }
        int i = display.LIZ;
        if ((i / 100) % 10 != 2) {
            return display;
        }
        int i2 = display.LIZIZ;
        int i3 = display.LIZJ;
        int i4 = display.LIZLLL;
        Map<Integer, C0ZPH> outputs = display.LJFF;
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        return new C903140ZOj(i, i2, i3, i4, 2, outputs);
    }

    @Override // X.InterfaceC903090ZOe
    public final C903140ZOj LIZ(MultiRenderSeiFrame seiFrame, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(seiFrame, "seiFrame");
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        C903140ZOj c903140ZOjLIZJ = seiFrame.LIZJ(layoutContext.isPortrait());
        if (layoutContext.isPortrait() && c903140ZOjLIZJ != null && seiFrame.LIZLLL() != null && c903140ZOjLIZJ.LIZJ / c903140ZOjLIZJ.LIZIZ > (layoutContext.getContainerHeight() / layoutContext.getContainerWidth()) * ((C2064907wC) this.LIZ.getValue()).LIZJ()) {
            return seiFrame.LIZLLL();
        }
        return c903140ZOjLIZJ;
    }
}
