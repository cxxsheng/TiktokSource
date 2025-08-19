package kotlin.jvm.internal;

import X.InterfaceC756550TfG;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS0S1202001_46 extends Lambda implements Function0 {
    public final int $t;
    public float f5;
    public int i3;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1202001_46 aLambdaS0S1202001_46) {
        ((InterfaceC756550TfG) aLambdaS0S1202001_46.l1).onCompileError(aLambdaS0S1202001_46.i3, aLambdaS0S1202001_46.i4, aLambdaS0S1202001_46.f5, aLambdaS0S1202001_46.s0);
        ASVEEditor aSVEEditor = ((VECutVideoPresenter) aLambdaS0S1202001_46.l2).n;
        if (aSVEEditor != null) {
            aSVEEditor.prepare();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1202001_46 aLambdaS0S1202001_46) {
        ((InterfaceC756550TfG) aLambdaS0S1202001_46.l1).onCompileError(aLambdaS0S1202001_46.i3, aLambdaS0S1202001_46.i4, aLambdaS0S1202001_46.f5, aLambdaS0S1202001_46.s0);
        ((VECutVideoPresenter) aLambdaS0S1202001_46.l2).LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1202001_46 aLambdaS0S1202001_46) {
        ((InterfaceC756550TfG) aLambdaS0S1202001_46.l1).onCompileError(aLambdaS0S1202001_46.i3, aLambdaS0S1202001_46.i4, aLambdaS0S1202001_46.f5, aLambdaS0S1202001_46.s0);
        ASVEEditor aSVEEditor = ((VECutVideoPresenter) aLambdaS0S1202001_46.l2).n;
        if (aSVEEditor != null) {
            aSVEEditor.prepare();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1202001_46(InterfaceC756550TfG interfaceC756550TfG, int i, int i2, float f, String str, VECutVideoPresenter vECutVideoPresenter, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = interfaceC756550TfG;
        this.i3 = i;
        this.i4 = i2;
        this.f5 = f;
        this.s0 = str;
        this.l2 = vECutVideoPresenter;
    }
}
