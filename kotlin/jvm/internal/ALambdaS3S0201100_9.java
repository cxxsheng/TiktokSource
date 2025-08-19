package kotlin.jvm.internal;

import X.C0GFD;
import X.C0SRQ;
import X.C423110Gbi;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tools.external.profile.model.EffectTemplateCollectionModel$getCollectedList$2$1$1;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public class ALambdaS3S0201100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0201100_9 aLambdaS3S0201100_9, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", aLambdaS3S0201100_9.j3);
        creativeMobEvent.appendParam("position", (Integer) aLambdaS3S0201100_9.l1);
        creativeMobEvent.appendParam("status", 0);
        Effect effect = (Effect) aLambdaS3S0201100_9.l0;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        creativeMobEvent.appendParam("hit_cache", aLambdaS3S0201100_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0201100_9 aLambdaS3S0201100_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EffectTemplateCollectionModel$getCollectedList$2$1$1(execute, aLambdaS3S0201100_9.j3, aLambdaS3S0201100_9.i2, (C423110Gbi) aLambdaS3S0201100_9.l1, (CancellableContinuation) aLambdaS3S0201100_9.l0, null), 3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0201100_9 aLambdaS3S0201100_9, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", aLambdaS3S0201100_9.j3);
        creativeMobEvent.appendParam("position", (Integer) aLambdaS3S0201100_9.l1);
        creativeMobEvent.appendParam("status", 0);
        Effect effect = (Effect) aLambdaS3S0201100_9.l0;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        creativeMobEvent.appendParam("hit_cache", aLambdaS3S0201100_9.i2);
        C0SRQ.LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0201100_9 aLambdaS3S0201100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("task_id", ((C0GFD) aLambdaS3S0201100_9.l0).LJFF());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C0GFD) aLambdaS3S0201100_9.l0).LIZLLL().LIZ);
        creativeMobEvent.appendParam("status", aLambdaS3S0201100_9.i2);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS3S0201100_9.j3);
        for (Map.Entry entry : ((Map) aLambdaS3S0201100_9.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapLIZIZ = ((C0GFD) aLambdaS3S0201100_9.l0).LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry<String, Object> entry2 : mapLIZIZ.entrySet()) {
                creativeMobEvent.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS3S0201100_9) (LINE:84017155) kotlin.jvm.internal.ALambdaS3S0201100_9.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:int), (r1 I:kotlin.jvm.internal.ALambdaS3S0201100_9) (LINE:84017157) kotlin.jvm.internal.ALambdaS3S0201100_9.i2 int, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS3S0201100_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS3S0201100_9(long j, long j2, int i, C423110Gbi c423110Gbi, CancellableContinuation<? super InspireListResponse> cancellableContinuation) {
        long j3;
        int i2;
        lambda.$t = cancellableContinuation;
        lambda.j3 = j3;
        lambda.i2 = i2;
        lambda.l1 = i;
        lambda.l0 = c423110Gbi;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0201100_9(long j, Integer num, Effect effect, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j3 = j;
        this.l1 = num;
        this.l0 = effect;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S0201100_9) (LINE:84148233) kotlin.jvm.internal.ALambdaS3S0201100_9.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S0201100_9(C0GFD c0gfd, C0GFD c0gfd2, int i, long j, Map<String, ? extends Object> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l0 = c0gfd;
        this.i2 = c0gfd2;
        this.j3 = i;
        this.l1 = obj;
    }
}
