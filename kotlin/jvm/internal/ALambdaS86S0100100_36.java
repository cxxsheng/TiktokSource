package kotlin.jvm.internal;

import X.C1821510xOM;
import X.InterfaceC1811550x8I;
import X.InterfaceC1820960xNT;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.business.XrEffectGameView;
import com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher;
import com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS86S0100100_36 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS86S0100100_36 aLambdaS86S0100100_36) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S0100100_36 aLambdaS86S0100100_36) {
        boolean z;
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = ((AvCallViewDelegate) aLambdaS86S0100100_36.l0).LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            if (aLambdaS86S0100100_36.j1 == XrUserManager.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1811550x8ILJJJ.LJIIJJI(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S0100100_36 aLambdaS86S0100100_36) {
        boolean z;
        XrEffectGameView xrEffectGameView = (XrEffectGameView) aLambdaS86S0100100_36.l0;
        InterfaceC1820960xNT interfaceC1820960xNT = xrEffectGameView.g;
        if (interfaceC1820960xNT != null) {
            if (aLambdaS86S0100100_36.j1 == 0) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1820960xNT.LIZIZ(new ALambdaS920S0100000_36(xrEffectGameView, 23), z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S0100100_36 aLambdaS86S0100100_36) {
        Object next;
        List<C1821510xOM> list = ((XrVoipFloatWindowSceneDispatcher) aLambdaS86S0100100_36.l0).c;
        long j = aLambdaS86S0100100_36.j1;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1821510xOM) next).LIZ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TypeIntrinsics.asMutableCollection(((XrVoipFloatWindowSceneDispatcher) aLambdaS86S0100100_36.l0).c).remove(next);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0100100_36(XrEffectGameView xrEffectGameView, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrEffectGameView;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0100100_36(XrtcSdkServiceImpl xrtcSdkServiceImpl, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrtcSdkServiceImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0100100_36(XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrVoipFloatWindowSceneDispatcher;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0100100_36(AvCallViewDelegate avCallViewDelegate, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = avCallViewDelegate;
        this.j1 = j;
    }
}
