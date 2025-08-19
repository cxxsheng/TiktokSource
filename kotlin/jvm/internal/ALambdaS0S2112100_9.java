package kotlin.jvm.internal;

import X.C500380Jd3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S2112100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public long j6;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2112100_9 aLambdaS0S2112100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS0S2112100_9.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S2112100_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS0S2112100_9.s1);
        creativeMobEvent.appendParam("ab_group", aLambdaS0S2112100_9.i4);
        creativeMobEvent.appendParam("use_cache", Boolean.valueOf(aLambdaS0S2112100_9.z3));
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS0S2112100_9.j6);
        creativeMobEvent.appendParam("error_code", aLambdaS0S2112100_9.i5);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2112100_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2112100_9 aLambdaS0S2112100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS0S2112100_9.l2).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS0S2112100_9.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS0S2112100_9.s1);
        creativeMobEvent.appendParam("ab_group", aLambdaS0S2112100_9.i4);
        creativeMobEvent.appendParam("use_cache", Boolean.valueOf(aLambdaS0S2112100_9.z3));
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS0S2112100_9.j6);
        creativeMobEvent.appendParam("error_code", aLambdaS0S2112100_9.i5);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2112100_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2112100_9(RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, String str, int i, boolean z, long j, int i2, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = refactorEditBeautyMobImpl;
        this.s1 = str;
        this.i4 = i;
        this.z3 = z;
        this.j6 = j;
        this.i5 = i2;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2112100_9(CreationData creationData, String str, int i, boolean z, long j, int i2, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = creationData;
        this.s1 = str;
        this.i4 = i;
        this.z3 = z;
        this.j6 = j;
        this.i5 = i2;
        this.s0 = str2;
    }
}
