package kotlin.jvm.internal;

import X.C533880Kpz;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS4S0110001_12 extends Lambda implements Function0 {
    public final int $t;
    public float f2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0110001_12 aLambdaS4S0110001_12) {
        ((IMRecognizeSenseEditComponent) aLambdaS4S0110001_12.l0).l.setValue(new C533880Kpz(aLambdaS4S0110001_12.z1, aLambdaS4S0110001_12.f2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0110001_12 aLambdaS4S0110001_12) {
        IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = (IMRecognizeSenseEditComponent) aLambdaS4S0110001_12.l0;
        MapModeKtxKt.runOnUiThread(iMRecognizeSenseEditComponent, 0L, new ALambdaS4S0110001_12(iMRecognizeSenseEditComponent, aLambdaS4S0110001_12.z1, aLambdaS4S0110001_12.f2, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0110001_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, boolean z, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMRecognizeSenseEditComponent;
        this.z1 = z;
        this.f2 = f;
    }
}
