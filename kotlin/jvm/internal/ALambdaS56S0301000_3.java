package kotlin.jvm.internal;

import X.C06OO;
import X.InterfaceC1144304Sw;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS56S0301000_3 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S0301000_3 aLambdaS56S0301000_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = ((LandscapeSpiltControllerWidget) aLambdaS56S0301000_3.l2).b.get();
        if (landscapeRootViewChangeManager != null) {
            landscapeRootViewChangeManager.LJIILLIIL = false;
        }
        ((View) aLambdaS56S0301000_3.l1).setVisibility(aLambdaS56S0301000_3.i3);
        ((C06OO) aLambdaS56S0301000_3.l0).LIZLLL(0);
        ((C06OO) aLambdaS56S0301000_3.l0).LIZIZ(ILandscapeSpiltManager.State.HIDE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S0301000_3 aLambdaS56S0301000_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager;
        InterfaceC1144304Sw<LandscapeRootViewChangeManager> interfaceC1144304Sw = ((LandscapeVisibilityControllerWidget) aLambdaS56S0301000_3.l2).c;
        if (interfaceC1144304Sw != null && (landscapeRootViewChangeManager = interfaceC1144304Sw.get()) != null) {
            landscapeRootViewChangeManager.LJIILLIIL = false;
        }
        ((View) aLambdaS56S0301000_3.l1).setVisibility(aLambdaS56S0301000_3.i3);
        ((C06OO) aLambdaS56S0301000_3.l0).LIZLLL(0);
        ((C06OO) aLambdaS56S0301000_3.l0).LIZIZ(ILandscapeSpiltManager.State.HIDE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0301000_3(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, View view, int i, C06OO c06oo, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = landscapeVisibilityControllerWidget;
        this.l1 = view;
        this.i3 = i;
        this.l0 = c06oo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0301000_3(LandscapeSpiltControllerWidget landscapeSpiltControllerWidget, View view, int i, C06OO c06oo, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = landscapeSpiltControllerWidget;
        this.l1 = view;
        this.i3 = i;
        this.l0 = c06oo;
    }
}
