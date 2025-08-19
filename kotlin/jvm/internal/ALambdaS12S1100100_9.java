package kotlin.jvm.internal;

import X.C0GK2;
import X.C500380Jd3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS12S1100100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1100100_9 aLambdaS12S1100100_9, Object obj) {
        C0GK2 reportOnly = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(reportOnly, "$this$reportOnly");
        Function1 function1 = (Function1) aLambdaS12S1100100_9.l1;
        if (function1 != null) {
            function1.invoke(reportOnly);
        }
        reportOnly.param("status", -1);
        reportOnly.param("step_name", aLambdaS12S1100100_9.s0);
        reportOnly.param("timestamp", aLambdaS12S1100100_9.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1100100_9 aLambdaS12S1100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS12S1100100_9.l1).LJJIII());
        creativeMobEvent.appendParam("duration", aLambdaS12S1100100_9.j2);
        String str = aLambdaS12S1100100_9.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("error_msg", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S1100100_9 aLambdaS12S1100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS12S1100100_9.j2);
        creativeMobEvent.appendParam("media_id", aLambdaS12S1100100_9.s0);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS12S1100100_9.l1).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S1100100_9 aLambdaS12S1100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS12S1100100_9.j2);
        creativeMobEvent.appendParam("media_id", aLambdaS12S1100100_9.s0);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS12S1100100_9.l1).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S1100100_9 aLambdaS12S1100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS12S1100100_9.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS12S1100100_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS12S1100100_9.s0);
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS12S1100100_9.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS12S1100100_9 aLambdaS12S1100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS12S1100100_9.l1).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS12S1100100_9.l1).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS12S1100100_9.s0);
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS12S1100100_9.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1100100_9(RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = refactorEditBeautyMobImpl;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1100100_9(AwemeDraft awemeDraft, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS12S1100100_9) (LINE:67371008) kotlin.jvm.internal.ALambdaS12S1100100_9.$t int, block:B:2:0x0000 */
    public ALambdaS12S1100100_9(Function1 function1, Function1<? super C0GK2, Unit> function12, String str, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.s0 = function12;
        this.j2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1100100_9(CreationData creationData, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1100100_9(long j, String str, ImageTemplateScene imageTemplateScene, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = imageTemplateScene;
    }
}
