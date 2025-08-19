package kotlin.jvm.internal;

import X.C20300814Ot;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public class ALambdaS264S0300000_41 extends Lambda implements Function1 {
    public final int $t;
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

    /* JADX WARN: Type inference failed for: r3v1, types: [T, X.14Ot] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS264S0300000_41 aLambdaS264S0300000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        KProperty[] kPropertyArr = ActionTaskManager.a;
        LuckyDogLogger.i(ActionTaskManager.b, "发生 globalTaskId冲突, 忽略新任务 继续老任务");
        ((BaseActionTaskExecutor) aLambdaS264S0300000_41.l1).onNewTaskIgnoredByIdConflict((ActionTaskModel) aLambdaS264S0300000_41.l0);
        ((Ref.ObjectRef) aLambdaS264S0300000_41.l2).element = new C20300814Ot(false, 100004, "same_task_conflict");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, X.14Ot] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS264S0300000_41 aLambdaS264S0300000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        KProperty[] kPropertyArr = ActionTaskManager.a;
        LuckyDogLogger.i(ActionTaskManager.b, "发生unique冲突, 忽略新任务, 继续老任务");
        ((BaseActionTaskExecutor) aLambdaS264S0300000_41.l2).onNewTaskIgnoredByUniqueConflict((ActionTaskModel) aLambdaS264S0300000_41.l0);
        ((Ref.ObjectRef) aLambdaS264S0300000_41.l1).element = new C20300814Ot(false, 100005, "unique_conflict");
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS264S0300000_41(com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor r3, com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel r4, kotlin.jvm.internal.Ref.ObjectRef r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS264S0300000_41.<init>(com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor, com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
