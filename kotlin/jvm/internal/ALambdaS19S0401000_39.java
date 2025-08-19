package kotlin.jvm.internal;

import X.C197326122f;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ALambdaS19S0401000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0401000_39 aLambdaS19S0401000_39, Object obj) {
        ((List) aLambdaS19S0401000_39.l2).add(Integer.valueOf(((Number) obj).intValue()));
        TransmitHandler transmitHandler = ((C197326122f) aLambdaS19S0401000_39.l3).f;
        if (transmitHandler != null) {
            final C197326122f c197326122f = (C197326122f) aLambdaS19S0401000_39.l3;
            final List list = (List) aLambdaS19S0401000_39.l0;
            final int i = aLambdaS19S0401000_39.i4;
            final List list2 = (List) aLambdaS19S0401000_39.l2;
            final Function1 function1 = (Function1) aLambdaS19S0401000_39.l1;
            transmitHandler.post(new Runnable() { // from class: X.122i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c197326122f.LJJJZ(i, list, list2, function1);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0401000_39 aLambdaS19S0401000_39, Object obj) {
        ((List) aLambdaS19S0401000_39.l2).add(Integer.valueOf(((Number) obj).intValue()));
        TransmitHandler transmitHandler = ((C197326122f) aLambdaS19S0401000_39.l3).f;
        if (transmitHandler != null) {
            final C197326122f c197326122f = (C197326122f) aLambdaS19S0401000_39.l3;
            final List list = (List) aLambdaS19S0401000_39.l0;
            final int i = aLambdaS19S0401000_39.i4;
            final List list2 = (List) aLambdaS19S0401000_39.l2;
            final Function1 function1 = (Function1) aLambdaS19S0401000_39.l1;
            transmitHandler.post(new Runnable() { // from class: X.122j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c197326122f.LJJJZ(i, list, list2, function1);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S0401000_39 aLambdaS19S0401000_39, Object obj) {
        ((List) aLambdaS19S0401000_39.l2).add(Integer.valueOf(((Number) obj).intValue()));
        TransmitHandler transmitHandler = ((C197326122f) aLambdaS19S0401000_39.l3).f;
        if (transmitHandler != null) {
            final C197326122f c197326122f = (C197326122f) aLambdaS19S0401000_39.l3;
            final List list = (List) aLambdaS19S0401000_39.l0;
            final int i = aLambdaS19S0401000_39.i4;
            final List list2 = (List) aLambdaS19S0401000_39.l2;
            final Function1 function1 = (Function1) aLambdaS19S0401000_39.l1;
            transmitHandler.post(new Runnable() { // from class: X.122k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c197326122f.LJJJZ(i, list, list2, function1);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S0401000_39(List list, List<Integer> list2, C197326122f c197326122f, List<String> list3, int i, Function1<? super List<Integer>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = list;
        this.l3 = list2;
        this.l0 = c197326122f;
        this.i4 = list3;
        this.l1 = i;
    }
}
