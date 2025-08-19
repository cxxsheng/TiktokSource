package kotlin.jvm.internal;

import X.C500380Jd3;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS4S0111000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0111000_9 aLambdaS4S0111000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((DraftBoxFragment) aLambdaS4S0111000_9.l0).getEnterFrom());
        creativeMobEvent.appendParam("position_cnt", aLambdaS4S0111000_9.i2);
        if (aLambdaS4S0111000_9.z1) {
            str = "select";
        } else {
            str = "unselect";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0111000_9 aLambdaS4S0111000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS4S0111000_9.i2);
        creativeMobEvent.appendParam("need_restore", Boolean.valueOf(aLambdaS4S0111000_9.z1));
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS4S0111000_9.l0;
        if (awemeDraft != null) {
            creativeMobEvent.appendParam("creation_id", awemeDraft.LJJIII());
            creativeMobEvent.appendParam("shoot_way", awemeDraft.LJLZ());
            creativeMobEvent.appendParam("content_source", awemeDraft.LJJ());
            creativeMobEvent.appendParam("content_type", awemeDraft.LJJI());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0111000_9 aLambdaS4S0111000_9, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS4S0111000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS4S0111000_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS4S0111000_9.l0));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS4S0111000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS4S0111000_9.l0).getEditReportModel().getEnterFrom());
        int i = aLambdaS4S0111000_9.i2;
        if (i != 0) {
            if (i != 2) {
                str = "涂抹消除";
            } else {
                str = "马赛克";
            }
        } else {
            str = "点选消除";
        }
        creativeMobEvent.appendParam("tab_name", str);
        if (aLambdaS4S0111000_9.z1) {
            str2 = "auto";
        } else {
            str2 = "manual";
        }
        creativeMobEvent.appendParam("enter_method", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S0111000_9 aLambdaS4S0111000_9, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS4S0111000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS4S0111000_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS4S0111000_9.l0));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS4S0111000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS4S0111000_9.l0).getEditReportModel().getEnterFrom());
        int i = aLambdaS4S0111000_9.i2;
        if (i != 0) {
            if (i != 2) {
                str = "涂抹消除";
            } else {
                str = "马赛克";
            }
        } else {
            str = "点选消除";
        }
        creativeMobEvent.appendParam("tab_name", str);
        if (aLambdaS4S0111000_9.z1) {
            str2 = "auto";
        } else {
            str2 = "manual";
        }
        creativeMobEvent.appendParam("enter_method", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0111000_9(DraftBoxFragment draftBoxFragment, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = draftBoxFragment;
        this.i2 = i;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0111000_9(CreationData creationData, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.i2 = i;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0111000_9(int i, boolean z, AwemeDraft awemeDraft, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.z1 = z;
        this.l0 = awemeDraft;
    }
}
