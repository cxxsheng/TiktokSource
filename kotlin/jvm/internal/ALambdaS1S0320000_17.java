package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S0320000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0320000_17 aLambdaS1S0320000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = SubtitleMobExtKt.LIZ((VideoPublishEditModel) aLambdaS1S0320000_17.l1, false);
        eventMapBuilderLIZ.appendParam("is_success", aLambdaS1S0320000_17.z3 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", (Integer) aLambdaS1S0320000_17.l2);
        eventMapBuilderLIZ.appendParam("status", aLambdaS1S0320000_17.z4 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("duration", (Long) aLambdaS1S0320000_17.l0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0320000_17 aLambdaS1S0320000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS1S0320000_17.l0);
        eventMapBuilderLIZ.appendParam("is_success", aLambdaS1S0320000_17.z3 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", (Integer) aLambdaS1S0320000_17.l2);
        eventMapBuilderLIZ.appendParam("status", aLambdaS1S0320000_17.z4 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("duration", (Long) aLambdaS1S0320000_17.l1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0320000_17(CreationData creationData, boolean z, Integer num, boolean z2, Long l, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.z3 = z;
        this.l2 = num;
        this.z4 = z2;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0320000_17(VideoPublishEditModel videoPublishEditModel, boolean z, Integer num, boolean z2, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.z3 = z;
        this.l2 = num;
        this.z4 = z2;
        this.l0 = l;
    }
}
