package kotlin.jvm.internal;

import X.C0SRQ;
import X.C420570GUi;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S0301100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0301100_9 aLambdaS2S0301100_9, Object obj) {
        String effectId;
        int errorCode;
        String msg;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", aLambdaS2S0301100_9.j4);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("position", (Integer) aLambdaS2S0301100_9.l2);
        Effect effect = (Effect) aLambdaS2S0301100_9.l1;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        Lazy lazy = EffectPlatformExtension.LIZ;
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS2S0301100_9.l0;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 10080824;
        }
        creativeMobEvent.appendParam("error_code", errorCode);
        ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS2S0301100_9.l0;
        if (exceptionResult2 == null || (msg = exceptionResult2.getMsg()) == null) {
            msg = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", msg);
        creativeMobEvent.appendParam("hit_cache", aLambdaS2S0301100_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0301100_9 aLambdaS2S0301100_9, Object obj) {
        String effectId;
        int errorCode;
        String msg;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", aLambdaS2S0301100_9.j4);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("position", (Integer) aLambdaS2S0301100_9.l2);
        Effect effect = (Effect) aLambdaS2S0301100_9.l1;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        Lazy lazy = EffectPlatformExtension.LIZ;
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS2S0301100_9.l0;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 10080824;
        }
        creativeMobEvent.appendParam("error_code", errorCode);
        ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS2S0301100_9.l0;
        if (exceptionResult2 == null || (msg = exceptionResult2.getMsg()) == null) {
            msg = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", msg);
        creativeMobEvent.appendParam("hit_cache", aLambdaS2S0301100_9.i3);
        C0SRQ.LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0301100_9 aLambdaS2S0301100_9, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", aLambdaS2S0301100_9.j4);
        creativeMobEvent.appendParam("position", (Integer) aLambdaS2S0301100_9.l1);
        creativeMobEvent.appendParam("status", 0);
        Effect effect = (Effect) aLambdaS2S0301100_9.l0;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        creativeMobEvent.appendParam("hit_cache", aLambdaS2S0301100_9.i3);
        creativeMobEvent.appendParam("from", ((C420570GUi) aLambdaS2S0301100_9.l2).LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0301100_9(long j, Integer num, Effect effect, int i, C420570GUi c420570GUi, int i2) {
        super(1);
        this.$t = i2;
        this.j4 = j;
        this.l1 = num;
        this.l0 = effect;
        this.i3 = i;
        this.l2 = c420570GUi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0301100_9(long j, Integer num, Effect effect, ExceptionResult exceptionResult, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j4 = j;
        this.l2 = num;
        this.l1 = effect;
        this.l0 = exceptionResult;
        this.i3 = i;
    }
}
