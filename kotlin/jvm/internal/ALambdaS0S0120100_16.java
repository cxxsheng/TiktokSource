package kotlin.jvm.internal;

import X.C683330QkS;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0120100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0120100_16 aLambdaS0S0120100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((RecommendMusicComponent) aLambdaS0S0120100_16.l0).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS0S0120100_16.j3);
        creativeMobEvent.appendParam("status", aLambdaS0S0120100_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam("hint_cache", aLambdaS0S0120100_16.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0120100_16 aLambdaS0S0120100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PerfStepMonitorAddParamHelperKt.LJFF(creativeMobEvent, ((C683330QkS) aLambdaS0S0120100_16.l0).LIZIZ);
        creativeMobEvent.appendParam("virtual_key", Boolean.valueOf(aLambdaS0S0120100_16.z1));
        creativeMobEvent.appendParam("from_previous", Boolean.valueOf(aLambdaS0S0120100_16.z2));
        creativeMobEvent.appendParam("time", aLambdaS0S0120100_16.j3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0120100_16(C683330QkS c683330QkS, boolean z, boolean z2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c683330QkS;
        this.z1 = z;
        this.z2 = z2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0120100_16(RecommendMusicComponent recommendMusicComponent, long j, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendMusicComponent;
        this.j3 = j;
        this.z2 = z;
        this.z1 = z2;
    }
}
