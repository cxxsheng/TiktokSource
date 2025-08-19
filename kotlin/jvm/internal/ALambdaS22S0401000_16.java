package kotlin.jvm.internal;

import X.C0QQ5;
import X.C1879630yu6;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS22S0401000_16 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0401000_16 aLambdaS22S0401000_16) {
        ((VideoImageMixedController) aLambdaS22S0401000_16.l3).LJJII((MyMediaModel) aLambdaS22S0401000_16.l1, aLambdaS22S0401000_16.i4, (C1879630yu6) ((C0QQ5) aLambdaS22S0401000_16.l2).getResult());
        ((Function0) aLambdaS22S0401000_16.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0401000_16 aLambdaS22S0401000_16) {
        ((VideoImageMixedController) aLambdaS22S0401000_16.l3).LJJII((MyMediaModel) aLambdaS22S0401000_16.l1, aLambdaS22S0401000_16.i4, (C1879630yu6) ((C0QQ5) aLambdaS22S0401000_16.l2).getResult());
        ((Function0) aLambdaS22S0401000_16.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0401000_16(VideoImageMixedController videoImageMixedController, VideoImageMixedController videoImageMixedController2, MyMediaModel myMediaModel, int i, C0QQ5<C1879630yu6> c0qq5, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = videoImageMixedController;
        this.l1 = videoImageMixedController2;
        this.i4 = myMediaModel;
        this.l2 = i;
        this.l0 = c0qq5;
    }
}
