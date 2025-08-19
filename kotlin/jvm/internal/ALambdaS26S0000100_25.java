package kotlin.jvm.internal;

import X.C1110040esp;
import X.C1127440fKt;
import X.C1127490fKy;
import X.C1127530fL2;
import X.C21031085q;
import Y.ACallableS412S0100000_25;
import bolts.Task;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTaskManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS26S0000100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0000100_25(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0000100_25 aLambdaS26S0000100_25, Object obj) {
        long jCurrentTimeMillis;
        long j;
        String preloadKey = (String) obj;
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        ConcurrentHashMap<String, C1110040esp> concurrentHashMap = LoadResourceAbility.LIZIZ;
        if (!concurrentHashMap.containsKey(preloadKey)) {
            return null;
        }
        C1110040esp c1110040esp = concurrentHashMap.get(preloadKey);
        if (c1110040esp != null) {
            jCurrentTimeMillis = c1110040esp.LIZ;
            j = c1110040esp.LIZIZ;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            j = aLambdaS26S0000100_25.j0;
        }
        if (System.currentTimeMillis() >= jCurrentTimeMillis + (j * 60 * 1000) || c1110040esp == null) {
            return null;
        }
        return c1110040esp.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0000100_25 aLambdaS26S0000100_25, Object obj) {
        C1127530fL2 c1127530fL2 = (C1127530fL2) obj;
        Intrinsics.checkNotNull(c1127530fL2);
        if (c1127530fL2.LIZIZ.getExpire()) {
            PayTributeTaskManager.LIZIZ(c1127530fL2.LIZ, c1127530fL2.LIZIZ);
        } else {
            String str = c1127530fL2.LIZ;
            PayTributeTaskConfData payTributeTaskConfData = c1127530fL2.LIZIZ;
            ConcurrentHashMap<String, String> concurrentHashMap = PayTributeTaskManager.LIZJ;
            String timerTaskKey = payTributeTaskConfData.getTimerTaskKey();
            if (timerTaskKey == null) {
                timerTaskKey = "";
            }
            String str2 = concurrentHashMap.get(timerTaskKey);
            if (str2 == null) {
                str2 = "";
            }
            if (!Intrinsics.areEqual(str2, str)) {
                PayTributeTaskManager.LIZIZ(str2, payTributeTaskConfData);
            }
            ConcurrentHashMap<String, PayTributeTask> concurrentHashMap2 = PayTributeTaskManager.LIZIZ;
            if (concurrentHashMap2.get(str) == null) {
                PayTributeTask payTributeTask = new PayTributeTask(str, payTributeTaskConfData);
                concurrentHashMap2.put(str, payTributeTask);
                String timerTaskKey2 = payTributeTaskConfData.getTimerTaskKey();
                if (timerTaskKey2 == null) {
                    timerTaskKey2 = "";
                }
                concurrentHashMap.put(timerTaskKey2, str);
                if (concurrentHashMap2.size() >= 1) {
                    C1127490fKy.LIZ();
                }
                Task.callInBackground(new ACallableS412S0100000_25(payTributeTask, 20));
            } else {
                C1127440fKt c1127440fKt = C1127440fKt.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createTask but token:");
                sb.append(str);
                sb.append(" is in task list");
                c1127440fKt.LIZIZ("PayTributeTaskManager", StringBuilderCache.release(sb));
            }
        }
        C21031085q.LIZ(0, System.currentTimeMillis() - aLambdaS26S0000100_25.j0, "/luckycat/crossover/v1/general_get_timer_task_conf/", "");
        return Unit.INSTANCE;
    }
}
