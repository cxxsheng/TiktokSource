package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS6S1101100_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1101100_16 aLambdaS6S1101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS6S1101100_16.l1).LJFF().builder());
        creativeMobEvent.appendParam(EditEffectPanelPerfMonitor.LJI((EditEffectPanelPerfMonitor) aLambdaS6S1101100_16.l1, Integer.valueOf(aLambdaS6S1101100_16.i2), aLambdaS6S1101100_16.s0, 8).builder());
        ((EditEffectPanelPerfMonitor) aLambdaS6S1101100_16.l1).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1101100_16 aLambdaS6S1101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS6S1101100_16.l1).LJFF().builder());
        creativeMobEvent.appendParam(EditEffectPanelPerfMonitor.LJI((EditEffectPanelPerfMonitor) aLambdaS6S1101100_16.l1, Integer.valueOf(aLambdaS6S1101100_16.i2), aLambdaS6S1101100_16.s0, 8).builder());
        ((EditEffectPanelPerfMonitor) aLambdaS6S1101100_16.l1).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1101100_16 aLambdaS6S1101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("from", aLambdaS6S1101100_16.s0);
        creativeMobEvent.appendParam("duration", aLambdaS6S1101100_16.j3);
        creativeMobEvent.appendParam("position", aLambdaS6S1101100_16.i2);
        creativeMobEvent.appendParam("shoot_way", ((InfiniWindow) aLambdaS6S1101100_16.l1).LJIILL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((InfiniWindow) aLambdaS6S1101100_16.l1).LJIILL().getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", ((InfiniWindow) aLambdaS6S1101100_16.l1).LJIILL().getEditReportModel().getContentType());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1101100_16(String str, long j, int i, InfiniWindow infiniWindow, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.j3 = j;
        this.i2 = i;
        this.l1 = infiniWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1101100_16(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, long j, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = editEffectPanelPerfMonitor;
        this.j3 = j;
        this.i2 = i;
        this.s0 = str;
    }
}
