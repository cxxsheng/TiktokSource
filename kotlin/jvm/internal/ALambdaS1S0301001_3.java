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
public class ALambdaS1S0301001_3 extends Lambda implements Function0 {
    public final int $t;
    public float f4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0301001_3 aLambdaS1S0301001_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = ((LandscapeSpiltControllerWidget) aLambdaS1S0301001_3.l2).b.get();
        if (landscapeRootViewChangeManager != null) {
            landscapeRootViewChangeManager.LJIILLIIL = true;
        }
        ((View) aLambdaS1S0301001_3.l1).setTranslationX(aLambdaS1S0301001_3.f4);
        ((View) aLambdaS1S0301001_3.l1).setVisibility(aLambdaS1S0301001_3.i3);
        ((C06OO) aLambdaS1S0301001_3.l0).LIZIZ(ILandscapeSpiltManager.State.SHOW_ANIMATING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0301001_3 aLambdaS1S0301001_3) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager;
        InterfaceC1144304Sw<LandscapeRootViewChangeManager> interfaceC1144304Sw = ((LandscapeVisibilityControllerWidget) aLambdaS1S0301001_3.l2).c;
        if (interfaceC1144304Sw != null && (landscapeRootViewChangeManager = interfaceC1144304Sw.get()) != null) {
            landscapeRootViewChangeManager.LJIILLIIL = true;
        }
        ((View) aLambdaS1S0301001_3.l1).setTranslationX(aLambdaS1S0301001_3.f4);
        ((View) aLambdaS1S0301001_3.l1).setVisibility(aLambdaS1S0301001_3.i3);
        ((C06OO) aLambdaS1S0301001_3.l0).LIZIZ(ILandscapeSpiltManager.State.SHOW_ANIMATING);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0301001_3(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, View view, float f, int i, C06OO c06oo, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = landscapeVisibilityControllerWidget;
        this.l1 = view;
        this.f4 = f;
        this.i3 = i;
        this.l0 = c06oo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0301001_3(LandscapeSpiltControllerWidget landscapeSpiltControllerWidget, View view, float f, int i, C06OO c06oo, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = landscapeSpiltControllerWidget;
        this.l1 = view;
        this.f4 = f;
        this.i3 = i;
        this.l0 = c06oo;
    }
}
