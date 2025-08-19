package kotlin.jvm.internal;

import X.C425370GfM;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueMobParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueDialog;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS3S1300100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1300100_9 aLambdaS3S1300100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("api_type", "effect_post_download");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS3S1300100_9.l3).F);
        creativeMobEvent.appendParam("enter_from", "enter_video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS3S1300100_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("duration", aLambdaS3S1300100_9.j4);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("try_prop_id", aLambdaS3S1300100_9.s0);
        List list = (List) aLambdaS3S1300100_9.l2;
        if (list != null) {
            creativeMobEvent.appendParam("fetch_prop_ids_origin", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            creativeMobEvent.appendParam("fetch_list_size", list.size());
        }
        List list2 = (List) aLambdaS3S1300100_9.l1;
        if (list2 != null) {
            creativeMobEvent.appendParam("fetch_fail_prop_ids", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1300100_9 aLambdaS3S1300100_9, Object obj) {
        String aiType;
        String propId;
        String shootWay;
        String shootEnterFrom;
        String enterFrom;
        CreativeRecommendMobModel recommendMobModel;
        String lastGroupId;
        String fromGroupId;
        String tabName;
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("page", ((QueueState) aLambdaS3S1300100_9.l2).getLabel());
        pairArr[1] = TuplesKt.to("click_type", aLambdaS3S1300100_9.s0);
        AICreationQueueMobParams aICreationQueueMobParams = ((AICreationQueueDialog) aLambdaS3S1300100_9.l3).mobParams;
        String str3 = null;
        if (aICreationQueueMobParams != null) {
            aiType = aICreationQueueMobParams.getAiType();
        } else {
            aiType = null;
        }
        pairArr[2] = TuplesKt.to("aigc_type", aiType);
        AICreationQueueMobParams aICreationQueueMobParams2 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams2 != null) {
            propId = aICreationQueueMobParams2.getPropId();
        } else {
            propId = null;
        }
        pairArr[3] = TuplesKt.to("prop_id", propId);
        AICreationQueueMobParams aICreationQueueMobParams3 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams3 != null) {
            shootWay = aICreationQueueMobParams3.getShootWay();
        } else {
            shootWay = null;
        }
        pairArr[4] = TuplesKt.to("shoot_way", shootWay);
        AICreationQueueMobParams aICreationQueueMobParams4 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams4 != null) {
            shootEnterFrom = aICreationQueueMobParams4.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        pairArr[5] = TuplesKt.to("shoot_enter_from", shootEnterFrom);
        AICreationQueueMobParams aICreationQueueMobParams5 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams5 != null) {
            enterFrom = aICreationQueueMobParams5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        pairArr[6] = TuplesKt.to("enter_from", enterFrom);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        CreativeBizCoreMobEventName creativeBizCoreMobEventName = CreativeBizCoreMobEventName.EXIT_AI_CREATE_QUEUE;
        AICreationQueueMobParams aICreationQueueMobParams6 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams6 != null) {
            recommendMobModel = aICreationQueueMobParams6.getRecommendMobModel();
        } else {
            recommendMobModel = null;
        }
        C425370GfM.LIZ(creativeMobEvent, creativeBizCoreMobEventName, recommendMobModel);
        Pair[] pairArr2 = new Pair[2];
        AICreationQueueMobParams aICreationQueueMobParams7 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams7 != null) {
            lastGroupId = aICreationQueueMobParams7.getLastGroupId();
        } else {
            lastGroupId = null;
        }
        pairArr2[0] = TuplesKt.to("group_id", lastGroupId);
        AICreationQueueMobParams aICreationQueueMobParams8 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams8 != null) {
            fromGroupId = aICreationQueueMobParams8.getFromGroupId();
        } else {
            fromGroupId = null;
        }
        pairArr2[1] = TuplesKt.to("from_group_id", fromGroupId);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr2));
        AICreationQueueMobParams aICreationQueueMobParams9 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams9 != null) {
            tabName = aICreationQueueMobParams9.getTabName();
        } else {
            tabName = null;
        }
        creativeMobEvent.appendParam("tab_name", tabName);
        AICreationQueueMobParams aICreationQueueMobParams10 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams10 != null) {
            str = aICreationQueueMobParams10.l;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("ai_entrance", str);
        creativeMobEvent.appendParam("duration", aLambdaS3S1300100_9.j4);
        AICreationQueueMobParams aICreationQueueMobParams11 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams11 != null) {
            str3 = aICreationQueueMobParams11.u;
        }
        creativeMobEvent.appendParam("is_default_prop", str3);
        AICreationQueueMobParams aICreationQueueMobParams12 = (AICreationQueueMobParams) aLambdaS3S1300100_9.l1;
        if (aICreationQueueMobParams12 != null && (str2 = aICreationQueueMobParams12.v) != null) {
            creativeMobEvent.appendParam("effect_extra", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1300100_9(QueueState queueState, String str, AICreationQueueDialog aICreationQueueDialog, AICreationQueueMobParams aICreationQueueMobParams, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = queueState;
        this.s0 = str;
        this.l3 = aICreationQueueDialog;
        this.l1 = aICreationQueueMobParams;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS3S1300100_9) (LINE:100925447) kotlin.jvm.internal.ALambdaS3S1300100_9.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS3S1300100_9(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, long j, String str, List<String> list, List<String> list2) {
        String str2;
        super(1);
        this.$t = list2;
        this.l3 = shortVideoContext;
        this.j4 = shortVideoContext2;
        this.s0 = str2;
        this.l2 = str;
        this.l1 = list;
    }
}
