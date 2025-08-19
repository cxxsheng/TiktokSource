package kotlin.jvm.internal;

import X.C0GE0;
import X.C0R93;
import X.C1G59;
import X.C418540GMn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AIGCDownloadEffectTask;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AIGCDownloadUgcEffectTask;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS5S1200100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1200100_9 aLambdaS5S1200100_9, Object obj) {
        ((Function1) aLambdaS5S1200100_9.l2).invoke(Long.valueOf(System.currentTimeMillis() - aLambdaS5S1200100_9.j3));
        C0R93 c0r93 = (C0R93) aLambdaS5S1200100_9.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS5S1200100_9.s0);
        sb.append(" Failed, 识别结果为空");
        c0r93.LIZJ(-10001, new Throwable(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1200100_9 aLambdaS5S1200100_9, Object obj) {
        Integer numValueOf;
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        String str = aLambdaS5S1200100_9.s0;
        String strLJIIJ = C418540GMn.LJIIJ(effect);
        if (strLJIIJ != null) {
            numValueOf = Integer.valueOf(EditReportModelKt.aigcType(strLJIIJ));
        } else {
            numValueOf = null;
        }
        AICreationQueueMobHelper.LJIIIZ(true, str, numValueOf, System.currentTimeMillis() - aLambdaS5S1200100_9.j3, null, null);
        ((AIGCDownloadEffectTask) aLambdaS5S1200100_9.l2).LIZLLL(effect, (C0R93) aLambdaS5S1200100_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S1200100_9 aLambdaS5S1200100_9, Object obj) {
        Integer numValueOf;
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        String str = aLambdaS5S1200100_9.s0;
        String strLJIIJ = C418540GMn.LJIIJ(effect);
        if (strLJIIJ != null) {
            numValueOf = Integer.valueOf(EditReportModelKt.aigcType(strLJIIJ));
        } else {
            numValueOf = null;
        }
        AICreationQueueMobHelper.LJIIIZ(true, str, numValueOf, System.currentTimeMillis() - aLambdaS5S1200100_9.j3, null, null);
        AIGCDownloadUgcEffectTask aIGCDownloadUgcEffectTask = (AIGCDownloadUgcEffectTask) aLambdaS5S1200100_9.l2;
        C0R93 c0r93 = (C0R93) aLambdaS5S1200100_9.l1;
        aIGCDownloadUgcEffectTask.c.LIZ.invoke(0, effect, null);
        c0r93.LIZIZ(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S1200100_9 aLambdaS5S1200100_9, Object obj) {
        Integer numValueOf;
        String msg;
        ExceptionResult exceptionResult = (ExceptionResult) obj;
        String str = aLambdaS5S1200100_9.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS5S1200100_9.j3;
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            msg = exceptionResult.getMsg();
        } else {
            numValueOf = null;
            msg = null;
        }
        AICreationQueueMobHelper.LJIIIZ(false, str, null, jCurrentTimeMillis, numValueOf, msg);
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download effect failed ");
        sb.append(aLambdaS5S1200100_9.s0);
        sb.append(": ");
        sb.append(exceptionResult);
        C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
        ((AIGCDownloadEffectTask) aLambdaS5S1200100_9.l2).LIZLLL(null, (C0R93) aLambdaS5S1200100_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS5S1200100_9 aLambdaS5S1200100_9, Object obj) {
        Integer numValueOf;
        String msg;
        ExceptionResult exceptionResult = (ExceptionResult) obj;
        String str = aLambdaS5S1200100_9.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS5S1200100_9.j3;
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            msg = exceptionResult.getMsg();
        } else {
            numValueOf = null;
            msg = null;
        }
        AICreationQueueMobHelper.LJIIIZ(false, str, null, jCurrentTimeMillis, numValueOf, msg);
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download effect failed ");
        sb.append(aLambdaS5S1200100_9.s0);
        sb.append(": ");
        sb.append(exceptionResult);
        C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
        AIGCDownloadUgcEffectTask aIGCDownloadUgcEffectTask = (AIGCDownloadUgcEffectTask) aLambdaS5S1200100_9.l2;
        C0R93 c0r93 = (C0R93) aLambdaS5S1200100_9.l1;
        aIGCDownloadUgcEffectTask.c.LIZ.invoke(0, null, null);
        c0r93.LIZIZ(null, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1200100_9(String str, long j, AIGCDownloadUgcEffectTask aIGCDownloadUgcEffectTask, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j3 = j;
        this.l2 = aIGCDownloadUgcEffectTask;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1200100_9(String str, long j, AIGCDownloadEffectTask aIGCDownloadEffectTask, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j3 = j;
        this.l2 = aIGCDownloadEffectTask;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S1200100_9) (LINE:84148231) kotlin.jvm.internal.ALambdaS5S1200100_9.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS5S1200100_9(Function1 function1, Function1<? super Long, Unit> function12, long j, C0R93 c0r93, String str) {
        Object obj;
        super(1);
        this.$t = str;
        this.l2 = function1;
        this.j3 = function12;
        this.l1 = obj;
        this.s0 = c0r93;
    }
}
