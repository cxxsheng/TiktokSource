package kotlin.jvm.internal;

import X.C06OO;
import X.InterfaceC1144304Sw;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS14S0202000_3 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0202000_3 aLambdaS14S0202000_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = ((LandscapeSpiltControllerWidget) aLambdaS14S0202000_3.l1).b.get();
        if (landscapeRootViewChangeManager != null) {
            landscapeRootViewChangeManager.LJIILLIIL = false;
        }
        ((C06OO) aLambdaS14S0202000_3.l0).LIZJ(aLambdaS14S0202000_3.i2, aLambdaS14S0202000_3.i3);
        ((C06OO) aLambdaS14S0202000_3.l0).LIZIZ(ILandscapeSpiltManager.State.SHOW);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0202000_3 aLambdaS14S0202000_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager;
        InterfaceC1144304Sw<LandscapeRootViewChangeManager> interfaceC1144304Sw = ((LandscapeVisibilityControllerWidget) aLambdaS14S0202000_3.l1).c;
        if (interfaceC1144304Sw != null && (landscapeRootViewChangeManager = interfaceC1144304Sw.get()) != null) {
            landscapeRootViewChangeManager.LJIILLIIL = false;
        }
        ((C06OO) aLambdaS14S0202000_3.l0).LIZJ(aLambdaS14S0202000_3.i2, aLambdaS14S0202000_3.i3);
        ((C06OO) aLambdaS14S0202000_3.l0).LIZIZ(ILandscapeSpiltManager.State.SHOW);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0202000_3(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, C06OO c06oo, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = landscapeVisibilityControllerWidget;
        this.l0 = c06oo;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0202000_3(LandscapeSpiltControllerWidget landscapeSpiltControllerWidget, C06OO c06oo, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = landscapeSpiltControllerWidget;
        this.l0 = c06oo;
        this.i2 = i;
        this.i3 = i2;
    }
}
