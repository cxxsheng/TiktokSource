package kotlin.jvm.internal;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.game.player.RoomGamePlayerHelper;
import com.bytedance.android.livesdk.message.model.PullStreamChangeMessage;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes34.dex */
public class ALambdaS6S0300100_3 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0300100_3 aLambdaS6S0300100_3, Object obj) {
        RoomGamePlayerHelper.LIZIZ(aLambdaS6S0300100_3.j3, (PullStreamChangeMessage) aLambdaS6S0300100_3.l2, (LifecycleOwner) aLambdaS6S0300100_3.l1, (DataCenter) aLambdaS6S0300100_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0300100_3 aLambdaS6S0300100_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.setOnStart(new ALambdaS528S0200000_3((View) aLambdaS6S0300100_3.l2, aLambdaS6S0300100_3.l0, (Object) 8));
        quickAnimate.setOnEnd(new ALambdaS276S0300000_1((View) aLambdaS6S0300100_3.l2, (View) aLambdaS6S0300100_3.l0, (Function2) aLambdaS6S0300100_3.l1, (Function2<Object, Object, Unit>) 0));
        quickAnimate.sequence(new ALambdaS21S0200100_3(aLambdaS6S0300100_3.j3, (long) aLambdaS6S0300100_3.l2, aLambdaS6S0300100_3.l0, (Object) 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0300100_3(long j, PullStreamChangeMessage pullStreamChangeMessage, LifecycleOwner lifecycleOwner, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = pullStreamChangeMessage;
        this.l1 = lifecycleOwner;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS6S0300100_3) (LINE:84082688) kotlin.jvm.internal.ALambdaS6S0300100_3.$t int, block:B:2:0x0000 */
    public ALambdaS6S0300100_3(View view, Object obj, Object obj2, Function2<Object, Object, Unit> function2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l0 = obj;
        this.l1 = obj2;
        this.j3 = function2;
    }
}
