package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS9S0101100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0101100_9 aLambdaS9S0101100_9, Object obj) {
        String strLJJIII;
        String strLJJI;
        String strLJJ;
        String strLJLZ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS9S0101100_9.l0;
        Integer numValueOf = null;
        if (awemeDraft != null) {
            strLJJIII = awemeDraft.LJJIII();
        } else {
            strLJJIII = null;
        }
        creativeMobEvent.appendParam("creation_id", strLJJIII);
        AwemeDraft awemeDraft2 = (AwemeDraft) aLambdaS9S0101100_9.l0;
        if (awemeDraft2 != null) {
            strLJJI = awemeDraft2.LJJI();
        } else {
            strLJJI = null;
        }
        creativeMobEvent.appendParam("content_type", strLJJI);
        AwemeDraft awemeDraft3 = (AwemeDraft) aLambdaS9S0101100_9.l0;
        if (awemeDraft3 != null) {
            strLJJ = awemeDraft3.LJJ();
        } else {
            strLJJ = null;
        }
        creativeMobEvent.appendParam("content_source", strLJJ);
        AwemeDraft awemeDraft4 = (AwemeDraft) aLambdaS9S0101100_9.l0;
        if (awemeDraft4 != null) {
            strLJLZ = awemeDraft4.LJLZ();
        } else {
            strLJLZ = null;
        }
        creativeMobEvent.appendParam("shoot_way", strLJLZ);
        creativeMobEvent.appendParam("status", aLambdaS9S0101100_9.i1);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS9S0101100_9.j2);
        AwemeDraft awemeDraft5 = (AwemeDraft) aLambdaS9S0101100_9.l0;
        if (awemeDraft5 != null) {
            numValueOf = Integer.valueOf(awemeDraft5.LJJIJIL());
        }
        creativeMobEvent.appendParam("draft_type", numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0101100_9 aLambdaS9S0101100_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", String.valueOf(aLambdaS9S0101100_9.i1));
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS9S0101100_9.j2);
        if (aLambdaS9S0101100_9.i1 == 1) {
            ExceptionResult exceptionResult = (ExceptionResult) aLambdaS9S0101100_9.l0;
            String string = null;
            if (exceptionResult != null) {
                str = exceptionResult.LIZIZ;
            } else {
                str = null;
            }
            creativeMobEvent.appendParam("error_msg", str);
            ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS9S0101100_9.l0;
            if (exceptionResult2 != null) {
                string = Integer.valueOf(exceptionResult2.LIZ).toString();
            }
            creativeMobEvent.appendParam("error_code", string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0101100_9 aLambdaS9S0101100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS9S0101100_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS9S0101100_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS9S0101100_9.l0));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS9S0101100_9.l0));
        MobUtilsKt.LJJIJLIJ((VideoPublishEditModel) aLambdaS9S0101100_9.l0, creativeMobEvent);
        creativeMobEvent.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ((VideoPublishEditModel) aLambdaS9S0101100_9.l0));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS9S0101100_9.l0));
        creativeMobEvent.appendParam("enter_method", ((VideoPublishEditModel) aLambdaS9S0101100_9.l0).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("text_count", aLambdaS9S0101100_9.i1);
        creativeMobEvent.appendParam("duration", aLambdaS9S0101100_9.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0101100_9(AwemeDraft awemeDraft, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = awemeDraft;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0101100_9(VideoPublishEditModel videoPublishEditModel, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = videoPublishEditModel;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0101100_9(int i, long j, ExceptionResult exceptionResult, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = exceptionResult;
    }
}
