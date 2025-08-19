package kotlin.jvm.internal;

import X.C418180GLd;
import X.C418190GLe;
import X.C500380Jd3;
import X.C620802Nn;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS4S2100100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2100100_9 aLambdaS4S2100100_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C620802Nn.LIZ(new ALambdaS1S2200100_9((C418190GLe) aLambdaS4S2100100_9.l2, aLambdaS4S2100100_9.s1, it, aLambdaS4S2100100_9.j3, aLambdaS4S2100100_9.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2100100_9 aLambdaS4S2100100_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C620802Nn.LIZ(new ALambdaS1S2200100_9((C418180GLd) aLambdaS4S2100100_9.l2, aLambdaS4S2100100_9.s1, it, aLambdaS4S2100100_9.j3, aLambdaS4S2100100_9.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2100100_9 aLambdaS4S2100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS4S2100100_9.l2).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS4S2100100_9.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS4S2100100_9.s0);
        creativeMobEvent.appendParam("interaction_type", aLambdaS4S2100100_9.s1);
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS4S2100100_9.j3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2100100_9(C418190GLe c418190GLe, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c418190GLe;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2100100_9(C418180GLd c418180GLd, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c418180GLd;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2100100_9(RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = refactorEditBeautyMobImpl;
        this.s0 = str;
        this.s1 = str2;
        this.j3 = j;
    }
}
