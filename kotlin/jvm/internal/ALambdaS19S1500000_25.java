package kotlin.jvm.internal;

import X.C01XP;
import X.C0E3G;
import X.C1104600ek3;
import X.C112J;
import X.C1143210fkK;
import X.C1830310xcY;
import X.C856600XcF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class ALambdaS19S1500000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1500000_25 aLambdaS19S1500000_25) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行更新");
        sb.append(aLambdaS19S1500000_25.s0);
        sb.append("  adjust merge 失败，整条adjust返回失败");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S1500000_25 aLambdaS19S1500000_25) {
        ALog.i("TaskSubmitter", "on submit retry");
        TaskSubmitter taskSubmitter = (TaskSubmitter) aLambdaS19S1500000_25.l5;
        HashMap map = (HashMap) aLambdaS19S1500000_25.l3;
        Function1 function1 = (Function1) aLambdaS19S1500000_25.l4;
        Function2 function2 = (Function2) aLambdaS19S1500000_25.l1;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(taskSubmitter, (TaskSubmitter) aLambdaS19S1500000_25.l2, (Function2<? super Integer, ? super String, Unit>) 51);
        String str = aLambdaS19S1500000_25.s0;
        TaskSubmitter.ITaskSubmitterApi iTaskSubmitterApi = ((TaskSubmitter) aLambdaS19S1500000_25.l5).LJI;
        Intrinsics.checkNotNullExpressionValue(iTaskSubmitterApi, "access$getSpi$p(...)");
        taskSubmitter.getClass();
        TaskSubmitter.LIZIZ(map, function1, function2, aLambdaS550S0200000_25, str, iTaskSubmitterApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S1500000_25 aLambdaS19S1500000_25) {
        TaskSubmitter taskSubmitter = (TaskSubmitter) aLambdaS19S1500000_25.l5;
        HashMap map = (HashMap) aLambdaS19S1500000_25.l3;
        Function1 function1 = (Function1) aLambdaS19S1500000_25.l4;
        Function2 function2 = (Function2) aLambdaS19S1500000_25.l1;
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(taskSubmitter, (TaskSubmitter) aLambdaS19S1500000_25.l2, (Function2<? super Integer, ? super String, Unit>) 53);
        String str = aLambdaS19S1500000_25.s0;
        TaskSubmitter.ITaskSubmitterApi iTaskSubmitterApi = ((TaskSubmitter) aLambdaS19S1500000_25.l5).LJI;
        Intrinsics.checkNotNullExpressionValue(iTaskSubmitterApi, "access$getSpi$p(...)");
        taskSubmitter.getClass();
        TaskSubmitter.LIZIZ(map, function1, function2, aLambdaS550S0200000_25, str, iTaskSubmitterApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S1500000_25 aLambdaS19S1500000_25) {
        ALog.i("TaskSubmitter", "on submit downgrade");
        TaskSubmitter taskSubmitter = (TaskSubmitter) aLambdaS19S1500000_25.l5;
        HashMap map = (HashMap) aLambdaS19S1500000_25.l3;
        Function1 function1 = (Function1) aLambdaS19S1500000_25.l4;
        Function2 function2 = (Function2) aLambdaS19S1500000_25.l1;
        ALambdaS19S1500000_25 aLambdaS19S1500000_252 = new ALambdaS19S1500000_25(taskSubmitter, (TaskSubmitter) map, (HashMap<String, Object>) function1, (Function1<? super C1104600ek3, Unit>) function2, (Function2<? super Integer, ? super String, Unit>) aLambdaS19S1500000_25.s0, (String) aLambdaS19S1500000_25.l2, (Function2<? super Integer, ? super String, Unit>) 3);
        String str = aLambdaS19S1500000_25.s0;
        TaskSubmitter.ITaskSubmitterApi iTaskSubmitterApi = ((TaskSubmitter) aLambdaS19S1500000_25.l5).LJI;
        Intrinsics.checkNotNullExpressionValue(iTaskSubmitterApi, "access$getSpi$p(...)");
        taskSubmitter.getClass();
        TaskSubmitter.LIZIZ(map, function1, function2, aLambdaS19S1500000_252, str, iTaskSubmitterApi);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS19S1500000_25 r17) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S1500000_25.invoke$1(kotlin.jvm.internal.ALambdaS19S1500000_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S1500000_25(TaskSubmitter taskSubmitter, TaskSubmitter taskSubmitter2, HashMap<String, Object> map, Function1<? super C1104600ek3, Unit> function1, Function2<? super Integer, ? super String, Unit> function2, String str, Function2<? super Integer, ? super String, Unit> function22) {
        super(0);
        this.$t = function22;
        this.l5 = taskSubmitter;
        this.l3 = taskSubmitter2;
        this.l4 = map;
        this.l1 = function1;
        this.s0 = function2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1500000_25(String str, C01XP c01xp, Ref.BooleanRef booleanRef, List list, C1830310xcY c1830310xcY, C0E3G c0e3g, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = c01xp;
        this.l2 = booleanRef;
        this.l4 = list;
        this.l5 = c1830310xcY;
        this.l1 = c0e3g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1500000_25(ActivityPopupTask activityPopupTask, C1143210fkK c1143210fkK, FragmentActivity fragmentActivity, C112J c112j, C856600XcF c856600XcF, String str, int i) {
        super(0);
        this.$t = i;
        this.l5 = activityPopupTask;
        this.l3 = c1143210fkK;
        this.l1 = fragmentActivity;
        this.l2 = c112j;
        this.l4 = c856600XcF;
        this.s0 = str;
    }
}
