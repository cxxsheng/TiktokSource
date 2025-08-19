package kotlin.jvm.internal;

import X.C500380Jd3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S2101100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2101100_9 aLambdaS1S2101100_9, Object obj) {
        String stickerId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", 1);
        creativeMobEvent.appendParam("total_duration", aLambdaS1S2101100_9.j4);
        AIGCStickerModel aIGCStickerModel = (AIGCStickerModel) aLambdaS1S2101100_9.l2;
        if (aIGCStickerModel == null || (stickerId = aIGCStickerModel.getStickerId()) == null) {
            stickerId = "";
        }
        creativeMobEvent.appendParam("sticker_id", stickerId);
        creativeMobEvent.appendParam("task_id", aLambdaS1S2101100_9.s1);
        creativeMobEvent.appendParam("errorCode", aLambdaS1S2101100_9.i3);
        creativeMobEvent.appendParam("errorMsg", aLambdaS1S2101100_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S2101100_9 aLambdaS1S2101100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS1S2101100_9.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS1S2101100_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", aLambdaS1S2101100_9.s0);
        creativeMobEvent.appendParam("item_type", aLambdaS1S2101100_9.i3);
        creativeMobEvent.appendParam("interaction_type", aLambdaS1S2101100_9.s1);
        creativeMobEvent.appendParam("timestamp", System.currentTimeMillis());
        creativeMobEvent.appendParam("duration", aLambdaS1S2101100_9.j4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2101100_9 aLambdaS1S2101100_9, Object obj) {
        String creationId;
        String shootWay;
        String enterFrom;
        String str;
        String shootEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BizData bizData = ((Creation) aLambdaS1S2101100_9.l2).getBizData();
        String str2 = "";
        if (bizData == null || (creationId = bizData.getCreationId()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        BizData bizData2 = ((Creation) aLambdaS1S2101100_9.l2).getBizData();
        if (bizData2 == null || (shootWay = bizData2.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        BizData bizData3 = ((Creation) aLambdaS1S2101100_9.l2).getBizData();
        if (bizData3 == null || (enterFrom = bizData3.getEnterFrom()) == null) {
            enterFrom = "";
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("success_status", aLambdaS1S2101100_9.i3);
        creativeMobEvent.appendParam("msg", aLambdaS1S2101100_9.s0);
        creativeMobEvent.appendParam("start_page", aLambdaS1S2101100_9.s1);
        creativeMobEvent.appendParam("duration", aLambdaS1S2101100_9.j4);
        if (((Creation) aLambdaS1S2101100_9.l2).getFeatureConfig() == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("publish", str);
        BizData bizData4 = ((Creation) aLambdaS1S2101100_9.l2).getBizData();
        if (bizData4 != null && (shootEnterFrom = bizData4.getShootEnterFrom()) != null) {
            str2 = shootEnterFrom;
        }
        creativeMobEvent.appendParam("shoot_enter_from", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2101100_9(long j, AIGCStickerModel aIGCStickerModel, String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.j4 = j;
        this.l2 = aIGCStickerModel;
        this.s1 = str;
        this.i3 = i;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2101100_9(Creation creation, int i, String str, String str2, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creation;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2101100_9(CreationData creationData, String str, int i, String str2, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.s0 = str;
        this.i3 = i;
        this.s1 = str2;
        this.j4 = j;
    }
}
