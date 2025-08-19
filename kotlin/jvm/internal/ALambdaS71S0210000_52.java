package kotlin.jvm.internal;

import X.C0T5O;
import android.app.Activity;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS71S0210000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0210000_52 aLambdaS71S0210000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNode.this.LJ.LJII(aLambdaS71S0210000_52.l0, aLambdaS71S0210000_52.z2, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0210000_52 aLambdaS71S0210000_52, Object obj) {
        ((MomentPageShareAnimServiceImp) aLambdaS71S0210000_52.l1).LJFF.LIZIZ(false, aLambdaS71S0210000_52.z2);
        ((Activity) aLambdaS71S0210000_52.l0).finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0210000_52(MomentPageShareAnimServiceImp momentPageShareAnimServiceImp, boolean z, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = momentPageShareAnimServiceImp;
        this.z2 = z;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0210000_52(WaveNode.StartNodeCallback startNodeCallback, Object obj, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = startNodeCallback;
        this.l0 = obj;
        this.z2 = z;
    }
}
