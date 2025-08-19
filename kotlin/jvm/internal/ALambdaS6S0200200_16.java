package kotlin.jvm.internal;

import X.C0RLW;
import X.InterfaceC698430RLa;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanEffectMsgHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS6S0200200_16 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0200200_16 aLambdaS6S0200200_16, Object obj) {
        String str = (String) obj;
        if (FileUtils.LIZJ(str)) {
            ((ScanEffectMsgHandler) aLambdaS6S0200200_16.l1).LIZLLL().LIZIZ();
            ScanMobHelper.LIZ.LJJII(0, 0, System.currentTimeMillis() - aLambdaS6S0200200_16.j3);
            ScanEffectMsgHandler.LJII((ScanEffectMsgHandler) aLambdaS6S0200200_16.l1, aLambdaS6S0200200_16.j2, str, (CommonScanItem) aLambdaS6S0200200_16.l0);
        }
        ((ScanEffectMsgHandler) aLambdaS6S0200200_16.l1).j = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0200200_16 aLambdaS6S0200200_16, Object obj) {
        String str = (String) obj;
        if (FileUtils.LIZJ(str)) {
            C0RLW c0rlw = (C0RLW) aLambdaS6S0200200_16.l1;
            ((InterfaceC698430RLa) c0rlw.l.getValue(c0rlw, C0RLW.r[4])).LIZIZ();
            ScanMobHelper.LIZ.LJJII(0, 0, System.currentTimeMillis() - aLambdaS6S0200200_16.j3);
            C0RLW.t0((C0RLW) aLambdaS6S0200200_16.l1, aLambdaS6S0200200_16.j2, str, (CommonScanItem) aLambdaS6S0200200_16.l0);
        }
        ((C0RLW) aLambdaS6S0200200_16.l1).p = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0200200_16 aLambdaS6S0200200_16, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS6S0200200_16.j2 - aLambdaS6S0200200_16.j3);
        creativeMobEvent.appendParam("ts_start", aLambdaS6S0200200_16.j3);
        creativeMobEvent.appendParam("ts_end", aLambdaS6S0200200_16.j2);
        creativeMobEvent.appendParam("use_cache", ObjectExtKt.toInt(((Ref.BooleanRef) aLambdaS6S0200200_16.l1).element));
        Effect effect = (Effect) aLambdaS6S0200200_16.l0;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("id", effectId);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0200200_16(long j, long j2, Ref.BooleanRef booleanRef, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.j3 = j2;
        this.l1 = booleanRef;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0200200_16(ScanEffectMsgHandler scanEffectMsgHandler, long j, CommonScanItem commonScanItem, long j2, int i) {
        super(1);
        this.$t = i;
        this.l1 = scanEffectMsgHandler;
        this.j3 = j;
        this.l0 = commonScanItem;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0200200_16(C0RLW c0rlw, long j, CommonScanItem commonScanItem, long j2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0rlw;
        this.j3 = j;
        this.l0 = commonScanItem;
        this.j2 = j2;
    }
}
