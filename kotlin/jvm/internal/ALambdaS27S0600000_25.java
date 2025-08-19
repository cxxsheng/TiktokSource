package kotlin.jvm.internal;

import X.AbstractC1156890g6O;
import X.C1156840g6J;
import X.C1156880g6N;
import X.C1156900g6P;
import X.C1160410gC4;
import X.C778320UYh;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.lynx.Statistics;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0600000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ALambdaS27S0600000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(final ALambdaS27S0600000_25 aLambdaS27S0600000_25, Object obj) {
        final int iIntValue = ((Number) obj).intValue();
        C1156880g6N c1156880g6N = (C1156880g6N) aLambdaS27S0600000_25.l5;
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.ug.sdk.luckycat.impl.lynx.queue.LynxWaitQueue$doStartLocked$$inlined$forEach$lambda$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ALambdaS27S0600000_25 aLambdaS27S0600000_252 = this.this$0;
                C778320UYh c778320UYh = ((C1156880g6N) aLambdaS27S0600000_252.l5).LIZJ;
                c778320UYh.LIZ.put(((AbstractC1156890g6O) aLambdaS27S0600000_252.l1).LIZJ(), Integer.valueOf(iIntValue));
                int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(((LinkedHashMap) c778320UYh.LIZ).values()) / c778320UYh.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("total progress : ");
                sb.append(iSumOfInt);
                C1160410gC4.LIZJ("WaitTask", StringBuilderCache.release(sb));
                Function1<Integer, Unit> function1 = c778320UYh.LIZJ;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(iSumOfInt));
                }
                return Unit.INSTANCE;
            }
        };
        c1156880g6N.getClass();
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            c1156880g6N.LJ.post(new Runnable() { // from class: X.07nd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0600000_25 aLambdaS27S0600000_25, Object obj) {
        C1156840g6J c1156840g6J = (C1156840g6J) obj;
        if (((AtomicBoolean) aLambdaS27S0600000_25.l2).compareAndSet(false, true)) {
            ((C1156880g6N) aLambdaS27S0600000_25.l5).LIZIZ.set(false);
            Statistics statistics = (Statistics) aLambdaS27S0600000_25.l3;
            statistics.LIZJ.put(((AbstractC1156890g6O) aLambdaS27S0600000_25.l1).LIZJ(), c1156840g6J);
            ((C1156880g6N) aLambdaS27S0600000_25.l5).LIZJ(Statistics.Action.ERROR);
            Iterator<T> it = ((C1156880g6N) aLambdaS27S0600000_25.l5).LJII.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(c1156840g6J);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0600000_25(AbstractC1156890g6O abstractC1156890g6O, C1156880g6N c1156880g6N, Statistics statistics, C1156900g6P c1156900g6P, AtomicBoolean atomicBoolean, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1156890g6O;
        this.l5 = c1156880g6N;
        this.l3 = statistics;
        this.l0 = c1156900g6P;
        this.l2 = atomicBoolean;
        this.l4 = obj;
    }
}
