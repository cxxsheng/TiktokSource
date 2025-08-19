package kotlin.jvm.internal;

import X.InterfaceC2199061AvF;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS12S0000001_46 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0000001_46(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0000001_46 aLambdaS12S0000001_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onBufferingUpdate(aLambdaS12S0000001_46.f0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0000001_46 aLambdaS12S0000001_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(Float.valueOf(aLambdaS12S0000001_46.f0), setState.speedVisible, setState.speedChecked, setState.rotateVisible, setState.deleteVisible, setState.rotateEnable, setState.speedEnable, setState.deleteEnable);
    }
}
