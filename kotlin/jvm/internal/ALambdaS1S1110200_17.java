package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S1110200_17 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public long j4;
    public Object l1;
    public String s0;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1110200_17 aLambdaS1S1110200_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS1S1110200_17.l1);
        eventMapBuilderLJIIIIZZ.appendParam("text_template_id", aLambdaS1S1110200_17.s0);
        eventMapBuilderLJIIIIZZ.appendParam("user_cost_time", aLambdaS1S1110200_17.j3);
        eventMapBuilderLJIIIIZZ.appendParam("download_time", aLambdaS1S1110200_17.j4);
        eventMapBuilderLJIIIIZZ.appendParam("is_download", Boolean.valueOf(aLambdaS1S1110200_17.z2));
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1110200_17 aLambdaS1S1110200_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS1S1110200_17.l1).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("text_template_id", aLambdaS1S1110200_17.s0);
        eventMapBuilderLIZIZ.appendParam("user_cost_time", aLambdaS1S1110200_17.j3);
        eventMapBuilderLIZIZ.appendParam("download_time", aLambdaS1S1110200_17.j4);
        eventMapBuilderLIZIZ.appendParam("is_download", Boolean.valueOf(aLambdaS1S1110200_17.z2));
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1110200_17(NewCoverMob newCoverMob, String str, long j, long j2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = newCoverMob;
        this.s0 = str;
        this.j3 = j;
        this.j4 = j2;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1110200_17(CreationData creationData, String str, long j, long j2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.j3 = j;
        this.j4 = j2;
        this.z2 = z;
    }
}
