package kotlin.jvm.internal;

import X.C1367820lab;
import X.C1367840lad;
import X.C1370250leW;
import X.C1376660lor;
import X.C1376800lp5;
import X.C1376850lpA;
import X.C1376910lpG;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effect.download.MobEventFetchEffectListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectProgressListener;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes24.dex */
public class ALambdaS18S0300100_29 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0300100_29 aLambdaS18S0300100_29, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ(((MobEventFetchEffectListener) aLambdaS18S0300100_29.l2).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS18S0300100_29.j3);
        creativeMobEvent.appendParam("status", 1);
        Effect effect = (Effect) aLambdaS18S0300100_29.l1;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        creativeMobEvent.appendParam("error_code", ((ExceptionResult) aLambdaS18S0300100_29.l0).getErrorCode());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0300100_29 aLambdaS18S0300100_29, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ(((MobEventFetchEffectProgressListener) aLambdaS18S0300100_29.l2).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS18S0300100_29.j3);
        creativeMobEvent.appendParam("status", 1);
        Effect effect = (Effect) aLambdaS18S0300100_29.l1;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        creativeMobEvent.appendParam("error_code", ((ExceptionResult) aLambdaS18S0300100_29.l0).getErrorCode());
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((MobEventFetchEffectProgressListener) aLambdaS18S0300100_29.l2).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S0300100_29 aLambdaS18S0300100_29, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1376800lp5) aLambdaS18S0300100_29.l2).Zk1(-1, aLambdaS18S0300100_29.j3);
        ((C1376800lp5) aLambdaS18S0300100_29.l2).al1(null, th, aLambdaS18S0300100_29.j3);
        C1376850lpA c1376850lpA = ((C1376800lp5) aLambdaS18S0300100_29.l2).c;
        if (c1376850lpA != null) {
            c1376850lpA.LIZIZ("enter_group");
        }
        C1376910lpG.LIZLLL("enter_group", th);
        float f = C1376660lor.LIZ;
        C1376660lor.LIZIZ((Context) aLambdaS18S0300100_29.l1, "");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        Function2 function2 = (Function2) aLambdaS18S0300100_29.l0;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S0300100_29 aLambdaS18S0300100_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, new C1367820lab(true, aLambdaS18S0300100_29.j3), null, null, null, null, (InfiniFilterApi.ShowPanelFrom) aLambdaS18S0300100_29.l1, null, ((InfiniFilterUIComponent) aLambdaS18S0300100_29.l2).P0((FilterApplyMode) aLambdaS18S0300100_29.l0), ((InfiniFilterUIComponent) aLambdaS18S0300100_29.l2).F0((InfiniFilterApi.ShowPanelFrom) aLambdaS18S0300100_29.l1), false, 0, 0.0f, null, null, null, null, null, 130654);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0300100_29(long j, InfiniFilterApi.ShowPanelFrom showPanelFrom, InfiniFilterUIComponent infiniFilterUIComponent, FilterApplyMode filterApplyMode, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l1 = showPanelFrom;
        this.l2 = infiniFilterUIComponent;
        this.l0 = filterApplyMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0300100_29(MobEventFetchEffectListener mobEventFetchEffectListener, long j, Effect effect, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l2 = mobEventFetchEffectListener;
        this.j3 = j;
        this.l1 = effect;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0300100_29(MobEventFetchEffectProgressListener mobEventFetchEffectProgressListener, long j, Effect effect, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l2 = mobEventFetchEffectProgressListener;
        this.j3 = j;
        this.l1 = effect;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS18S0300100_29) (LINE:84213767) kotlin.jvm.internal.ALambdaS18S0300100_29.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS18S0300100_29(C1376800lp5 c1376800lp5, C1376800lp5 c1376800lp52, long j, Context context, Function2<? super Boolean, ? super String, Unit> function2) {
        Object obj;
        super(1);
        this.$t = function2;
        this.l2 = c1376800lp5;
        this.j3 = c1376800lp52;
        this.l1 = obj;
        this.l0 = context;
    }
}
