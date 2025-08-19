package kotlin.jvm.internal;

import X.C1877020ypt;
import X.C500380Jd3;
import X.C757910ThS;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS8S1500000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S1500000_16 aLambdaS8S1500000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS8S1500000_16.l5).LIZJ((Effect) aLambdaS8S1500000_16.l1, (C1877020ypt) aLambdaS8S1500000_16.l4).builder());
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS8S1500000_16.l5).LIZLLL((Effect) aLambdaS8S1500000_16.l1, (C1877020ypt) aLambdaS8S1500000_16.l4, (Integer) aLambdaS8S1500000_16.l2, aLambdaS8S1500000_16.s0, null).builder());
        Map<? extends String, ? extends String> map = (Map) aLambdaS8S1500000_16.l3;
        if (map != null) {
            creativeMobEvent.appendParam(map);
        }
        ((EditEffectPanelPerfMonitor) aLambdaS8S1500000_16.l5).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1500000_16 aLambdaS8S1500000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(((AVStickerMobHelper) aLambdaS8S1500000_16.l5).b, TuplesKt.to("prop_impr_position", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS8S1500000_16.l1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)), TuplesKt.to("prop_selected_from", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS8S1500000_16.l4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS141S1100000_16((AVStickerMobHelper) aLambdaS8S1500000_16.l5, aLambdaS8S1500000_16.s0, 46), 30, null)), TuplesKt.to("prop_list", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS8S1500000_16.l3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(402), 30, null)), TuplesKt.to("prop_req_id", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS8S1500000_16.l3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(369), 30, null)), TuplesKt.to("tab_type", aLambdaS8S1500000_16.s0), TuplesKt.to("skip_cnt", String.valueOf(((List) aLambdaS8S1500000_16.l2).size()))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1500000_16 aLambdaS8S1500000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS8S1500000_16.s0);
        creativeMobEvent.appendParam("beautify_name_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l5));
        creativeMobEvent.appendParam("beautify_id_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l4));
        creativeMobEvent.appendParam("beautify_name_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l2));
        creativeMobEvent.appendParam("beautify_id_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l1));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS8S1500000_16.l3));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS8S1500000_16.l3));
        String creationId = ((CreationData) aLambdaS8S1500000_16.l3).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS8S1500000_16.l3).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S1500000_16 aLambdaS8S1500000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS8S1500000_16.s0);
        creativeMobEvent.appendParam("beautify_name_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l4));
        creativeMobEvent.appendParam("beautify_id_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l3));
        creativeMobEvent.appendParam("beautify_name_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l2));
        creativeMobEvent.appendParam("beautify_id_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS8S1500000_16.l1));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS8S1500000_16.l5).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS8S1500000_16.l5).LIZ));
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS8S1500000_16.l5).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS8S1500000_16.l5).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1500000_16(String str, String str2, List<String> list, List<String> list2, List<String> list3, List<String> list4, CreationData creationData) {
        super(1);
        this.$t = creationData;
        this.s0 = str;
        this.l5 = str2;
        this.l4 = list;
        this.l2 = list2;
        this.l1 = list3;
        this.l3 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1500000_16(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2, Effect effect, C1877020ypt c1877020ypt, Integer num, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l5 = editEffectPanelPerfMonitor;
        this.l1 = editEffectPanelPerfMonitor2;
        this.l4 = effect;
        this.l2 = c1877020ypt;
        this.s0 = num;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1500000_16(String str, String str2, List<String> list, List<String> list2, List<String> list3, List<String> list4, RefactorEditBeautyMobImpl refactorEditBeautyMobImpl) {
        super(1);
        this.$t = refactorEditBeautyMobImpl;
        this.s0 = str;
        this.l4 = str2;
        this.l3 = list;
        this.l2 = list2;
        this.l1 = list3;
        this.l5 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1500000_16(AVStickerMobHelper aVStickerMobHelper, AVStickerMobHelper aVStickerMobHelper2, List<Integer> list, List<String> list2, List<? extends Effect> list3, String str, List<? extends Effect> list4) {
        super(1);
        this.$t = list4;
        this.l5 = aVStickerMobHelper;
        this.l1 = aVStickerMobHelper2;
        this.l4 = list;
        this.l3 = list2;
        this.s0 = list3;
        this.l2 = str;
    }
}
