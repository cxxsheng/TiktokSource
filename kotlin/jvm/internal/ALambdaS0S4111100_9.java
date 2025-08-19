package kotlin.jvm.internal;

import X.C500380Jd3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S4111100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i6;
    public long j7;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4111100_9 aLambdaS0S4111100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS0S4111100_9.l4).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S4111100_9.l4).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS0S4111100_9.s1);
        creativeMobEvent.appendParam("item_id", aLambdaS0S4111100_9.s2);
        creativeMobEvent.appendParam("item_name", aLambdaS0S4111100_9.s3);
        creativeMobEvent.appendParam("use_cache", Boolean.valueOf(aLambdaS0S4111100_9.z5));
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS0S4111100_9.j7);
        creativeMobEvent.appendParam("error_code", aLambdaS0S4111100_9.i6);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S4111100_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4111100_9 aLambdaS0S4111100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS0S4111100_9.l4).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS0S4111100_9.l4).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS0S4111100_9.s1);
        creativeMobEvent.appendParam("item_id", aLambdaS0S4111100_9.s2);
        creativeMobEvent.appendParam("item_name", aLambdaS0S4111100_9.s3);
        creativeMobEvent.appendParam("use_cache", Boolean.valueOf(aLambdaS0S4111100_9.z5));
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS0S4111100_9.j7);
        creativeMobEvent.appendParam("error_code", aLambdaS0S4111100_9.i6);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S4111100_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4111100_9(CreationData creationData, String str, String str2, String str3, boolean z, long j, int i, String str4, int i2) {
        super(1);
        this.$t = i2;
        this.l4 = creationData;
        this.s1 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.z5 = z;
        this.j7 = j;
        this.i6 = i;
        this.s0 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4111100_9(RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, String str, String str2, String str3, boolean z, long j, int i, String str4, int i2) {
        super(1);
        this.$t = i2;
        this.l4 = refactorEditBeautyMobImpl;
        this.s1 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.z5 = z;
        this.j7 = j;
        this.i6 = i;
        this.s0 = str4;
    }
}
