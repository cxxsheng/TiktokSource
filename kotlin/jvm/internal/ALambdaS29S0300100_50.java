package kotlin.jvm.internal;

import X.C1919380zwD;
import X.C1F58;
import X.C1F5J;
import X.C1FF6;
import X.C937270aOA;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class ALambdaS29S0300100_50 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0300100_50 aLambdaS29S0300100_50, Object obj) {
        ((PadTabRedPointTimeManager) aLambdaS29S0300100_50.l2).LJI(((Number) obj).intValue(), aLambdaS29S0300100_50.j3, ((Ref.LongRef) aLambdaS29S0300100_50.l1).element, (C1FF6) ((Ref.ObjectRef) aLambdaS29S0300100_50.l0).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0300100_50 aLambdaS29S0300100_50, Object obj) {
        ((PadTabRedPointTimeManager) aLambdaS29S0300100_50.l2).LJI(((Number) obj).intValue(), aLambdaS29S0300100_50.j3, ((Ref.LongRef) aLambdaS29S0300100_50.l1).element, (C1FF6) ((Ref.ObjectRef) aLambdaS29S0300100_50.l0).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S0300100_50 aLambdaS29S0300100_50, Object obj) {
        ((PadTabRedPointTimeManager) aLambdaS29S0300100_50.l2).LJI(((Number) obj).intValue(), aLambdaS29S0300100_50.j3, ((Ref.LongRef) aLambdaS29S0300100_50.l1).element, (C1FF6) ((Ref.ObjectRef) aLambdaS29S0300100_50.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0300100_50 aLambdaS29S0300100_50, Object obj) {
        C1919380zwD it = (C1919380zwD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS29S0300100_50.j3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1F58) aLambdaS29S0300100_50.l2).getClass().getSimpleName());
        sb.append(" hit ");
        sb.append((C1F5J) aLambdaS29S0300100_50.l1);
        sb.append(", elapse ");
        sb.append(jUptimeMillis);
        sb.append(" ms");
        C937270aOA.LIZ("processor", StringBuilderCache.release(sb));
        ((ObservableEmitter) aLambdaS29S0300100_50.l0).onNext(it);
        ((ObservableEmitter) aLambdaS29S0300100_50.l0).onComplete();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS29S0300100_50) (LINE:84017159) kotlin.jvm.internal.ALambdaS29S0300100_50.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS29S0300100_50(PadTabRedPointTimeManager padTabRedPointTimeManager, PadTabRedPointTimeManager padTabRedPointTimeManager2, long j, Ref.LongRef longRef, Ref.ObjectRef<C1FF6> objectRef) {
        Object obj;
        super(1);
        this.$t = objectRef;
        this.l2 = padTabRedPointTimeManager;
        this.j3 = padTabRedPointTimeManager2;
        this.l1 = obj;
        this.l0 = longRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS29S0300100_50) (LINE:84082691) kotlin.jvm.internal.ALambdaS29S0300100_50.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS29S0300100_50) (LINE:84082693) kotlin.jvm.internal.ALambdaS29S0300100_50.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS29S0300100_50, kotlin.jvm.internal.Lambda] */
    public ALambdaS29S0300100_50(long j, long j2, C1F58 c1f58, C1F5J c1f5j, ObservableEmitter<C1919380zwD> observableEmitter) {
        long j3;
        Object obj;
        lambda.$t = observableEmitter;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = c1f58;
        lambda.l0 = c1f5j;
        ?? lambda = new Lambda(1);
    }
}
