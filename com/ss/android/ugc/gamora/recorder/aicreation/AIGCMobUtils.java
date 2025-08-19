package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GJ5;
import X.C0GJP;
import X.C0T61;
import X.C424650GeC;
import X.C687760Qrb;
import X.InterfaceC687550QrG;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingConfig;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S0320000_16;
import kotlin.jvm.internal.ALambdaS0S10100000_9;
import kotlin.jvm.internal.ALambdaS0S1011000_9;
import kotlin.jvm.internal.ALambdaS0S2002000_9;
import kotlin.jvm.internal.ALambdaS0S3001000_9;
import kotlin.jvm.internal.ALambdaS0S6401000_9;
import kotlin.jvm.internal.ALambdaS0S8510000_9;
import kotlin.jvm.internal.ALambdaS11S1001000_9;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.ALambdaS1S2001000_9;
import kotlin.jvm.internal.ALambdaS1S4000000_9;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS2S0002000_9;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS3S1102000_9;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes2.dex */
public final class AIGCMobUtils implements IAIGCMobService {
    public static final AIGCMobUtils LIZ = new AIGCMobUtils();

    public static void LJJJLIIL() {
        CreativeMonitorExperiment.LJII("modify_aigc_create_prompt", AFLambdaS362S0000000_9.get$arr$(603));
    }

    public static void LJJIFFI(int i) {
        CreativeMonitorExperiment.LJII("aigc_role_reshoot", new ALambdaS24S0001000_9(i, 17));
    }

    public static void LJJIIZ(boolean z) {
        CreativeMonitorExperiment.LJII("ai_lora_ugc_banner_show", new ALambdaS20S0010000_9(z, 15));
    }

    public static void LJJJLL(int i) {
        CreativeMonitorExperiment.LJII("notification_message_inner_message", new ALambdaS24S0001000_9(i, 18));
    }

    public static void LJJLI(int i) {
        CreativeMonitorExperiment.LJII("reference_image_show", new ALambdaS24S0001000_9(i, 19));
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LJ(long j) {
        CreativeMonitorExperiment.LJII("cancel_aigc_generate_task_without_task_id", new ALambdaS16S0000100_9(j, 9));
    }

    public static void LJJL(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("reference_image_click", new ALambdaS60S1000000_9(clickType, 59));
    }

    public static void LJJLIIIJL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("role_delete_check_show", new ALambdaS60S1000000_9(enterFrom, 60));
    }

    public static void LJJLIIJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("click_resetrole_toast_show", new ALambdaS60S1000000_9(enterFrom, 61));
    }

    public static int LJIIJ(Integer num) {
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getGetConfig().get("prop");
        if (unifyLoadingTimeConsumingModel == null) {
            unifyLoadingTimeConsumingModel = new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false);
        }
        if (num == null) {
            return -1;
        }
        if (RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) new LongRange(0L, unifyLoadingTimeConsumingModel.getLowConsuming()), num.intValue())) {
            return 1;
        }
        if (RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) RangesKt___RangesKt.until(unifyLoadingTimeConsumingModel.getLowConsuming(), unifyLoadingTimeConsumingModel.getHighConsuming()), num.intValue())) {
            return 2;
        }
        return 3;
    }

    public static String LJIIL(AICreationLoraBusinessParams aICreationLoraBusinessParams) {
        AiPortraitModelListResponse aiPortraitModelListResponse;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        AiPortraitModelListResponse aiPortraitModelListResponse2;
        AiPortraitUserModelStruct modelInfoImpl2;
        List<AiPortraitModelStruct> modelListImpl2;
        if (aICreationLoraBusinessParams != null) {
            AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = aICreationLoraBusinessParams.e;
            if (aICreationLoraCreatePortraitOnly != null) {
                if (aICreationLoraCreatePortraitOnly.a) {
                    return "resets_role";
                }
                AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = aICreationLoraBusinessParams.f;
                if (aICreationLoraCustomBusinessParams != null && (aiPortraitModelListResponse2 = aICreationLoraCustomBusinessParams.j) != null && (modelInfoImpl2 = aiPortraitModelListResponse2.getModelInfoImpl()) != null && (modelListImpl2 = modelInfoImpl2.getModelListImpl()) != null && !modelListImpl2.isEmpty()) {
                    return "create_role_more";
                }
                return "create_role";
            }
            AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams2 = aICreationLoraBusinessParams.f;
            if (aICreationLoraCustomBusinessParams2 != null && (aiPortraitModelListResponse = aICreationLoraCustomBusinessParams2.j) != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null && !modelListImpl.isEmpty()) {
                return "create_role_more";
            }
        }
        return "create_effect";
    }

    public static void LJIILJJIL(String str, String str2) {
        CreativeMonitorExperiment.LJII("role_suggestion_panel_click", new ALambdaS21S2000000_9(str2, str, 21));
    }

    public static void LJIILL(String str, String str2) {
        CreativeMonitorExperiment.LJII("role_suggestion_panel_show", new ALambdaS21S2000000_9(str2, str, 22));
    }

    public static void LJIJ(String str, String str2) {
        CreativeMonitorExperiment.LJII("role_manage_panel_show", new ALambdaS21S2000000_9(str2, str, 23));
    }

    public static void LJJI(String str, String str2) {
        CreativeMonitorExperiment.LJII("aigc_role_entrance_show", new ALambdaS21S2000000_9(str, str2, 24));
    }

    public static void LJL(final long j, final boolean z) {
        CreativeMonitorExperiment.LJII("aweme_aigc_fetch_recommend_keywords", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$monitorFetchRecommendKeywords$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", j);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LJII(int i, int i2) {
        CreativeMonitorExperiment.LJII("preload_lora_local_check_model", new ALambdaS2S0002000_9(i, i2, 3));
    }

    public static void LJIILIIL(String type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("lora_ugc_choose_type_click", new ALambdaS21S2000000_9(type, str, 20));
    }

    public static void LJJII(int i, String iconType) {
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        CreativeMonitorExperiment.LJII("aigc_role_shoot_finish", new ALambdaS11S1001000_9(i, iconType, 6));
    }

    public static void LJJIIZI(String shootWay, String aigcCreateWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("aigc_image_reference_click", new ALambdaS21S2000000_9(shootWay, aigcCreateWay, 25));
    }

    public static void LJJIJ(String shootWay, String aigcCreateWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("aigc_image_reference_upload", new ALambdaS21S2000000_9(shootWay, aigcCreateWay, 26));
    }

    public static void LJJIZ(String shootWay, String aigcCreateWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("click_aigc_type_words", new ALambdaS21S2000000_9(shootWay, aigcCreateWay, 27));
    }

    public static void LJJJ(String enterFrom, String clickContent) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("click_aigc_role_manage_page", new ALambdaS21S2000000_9(enterFrom, clickContent, 28));
    }

    public static void LJJJJI(String shootWay, String aigcCreateWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("create_role_ai_write_notice_show", new ALambdaS21S2000000_9(shootWay, aigcCreateWay, 29));
    }

    public static void LJJLIIIIJ(String shootWay, String creationId) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CreativeMonitorExperiment.LJII("click_change_aigc_effect_word", new ALambdaS21S2000000_9(shootWay, creationId, 31));
    }

    public static void LJJLIIIJ(String shootWay, String creationId) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CreativeMonitorExperiment.LJII("click_remove_aigc_effect_bar", new ALambdaS21S2000000_9(shootWay, creationId, 32));
    }

    public static void LJJLIIIJJIZ(String enterFrom, String clickContent) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("role_delete_check_click", new ALambdaS21S2000000_9(enterFrom, clickContent, 33));
    }

    public static void LJJLIIIJLLLLLLLZ(String enterFrom, String clickContent) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("click_resetrole_toast_click", new ALambdaS21S2000000_9(enterFrom, clickContent, 34));
    }

    public static String LJIIJJI(String str, String str2) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAIGCPropFrom: plusIconType: ");
        sb.append(str);
        sb.append("  enterFrom: ");
        sb.append(str2);
        log.d("wht", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, "fast_cross_trigger")) {
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return str;
    }

    public static void LJIILLIIL(String str, String str2, String str3) {
        CreativeMonitorExperiment.LJII("role_choose", new ALambdaS2S3000000_9(str2, str, str3, 7));
    }

    public static void LJIIZILJ(String str, String str2, List list) {
        CreativeMonitorExperiment.LJII("role_choose_finish", new ALambdaS33S2100000_9(str2, str, (String) list, (List<String>) 28));
    }

    public static void LJIJI(final int i, final int i2, final boolean z) {
        final String str = "inspiration_tab";
        CreativeMonitorExperiment.LJII("aigc_record_entrance_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCRecordEntranceShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("ai_role_status", i);
                creativeMobEvent.appendParam("is_red_point", z ? 1 : 0);
                creativeMobEvent.appendParam("notice_check_num", i2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJJZ(int i, String str, boolean z) {
        CreativeMonitorExperiment.LJII("lora_ai_role_card_show", new ALambdaS0S1011000_9(i, str, z, 2));
    }

    public static void LJJLIIIJILLIZJL(String str, String str2, String str3) {
        CreativeMonitorExperiment.LJII("role_choose", new ALambdaS2S3000000_9(str, str2, str3, 10));
    }

    public static void LJJLIIIJJI(String str, String str2, String str3) {
        CreativeMonitorExperiment.LJII("role_choose_finish", new ALambdaS2S3000000_9(str, str2, str3, 11));
    }

    public static void LJJLIIIJLJLI(String str, String str2, String str3) {
        CreativeMonitorExperiment.LJII("role_manage_panel_show", new ALambdaS2S3000000_9(str, str2, str3, 12));
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LIZ(final int i, final int i2, final boolean z) {
        CreativeMonitorExperiment.LJII("unify_loading_view_show_image_event", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobLoadUnifyLoadingImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("has_image", Boolean.valueOf(z));
                creativeMobEvent.appendParam("result_from", i);
                creativeMobEvent.appendParam("error_code", i2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIJIIJI(int i, String roleType, String propId) {
        Intrinsics.checkNotNullParameter(roleType, "roleType");
        Intrinsics.checkNotNullParameter(propId, "propId");
        CreativeMonitorExperiment.LJII("aigc_inspiration_cover_notice_show", new ALambdaS1S2001000_9(roleType, propId, i, 5));
    }

    public static void LJJJJ(String shootWay, String aigcCreateWay, String keywords) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        CreativeMonitorExperiment.LJII("aigc_create_prompt_show", new ALambdaS2S3000000_9(shootWay, aigcCreateWay, keywords, 8));
    }

    public static void LJJJJZI(int i, int i2, List modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        CreativeMonitorExperiment.LJII("lora_duet_task_finish", new ALambdaS3S1102000_9("lora_ai", (String) modelId, (List<String>) i, i2, 4));
    }

    public static void LJJIII(int i, String str, String str2, String str3) {
        CreativeMonitorExperiment.LJII("ai_photograph_agreement_click", new ALambdaS0S3001000_9(i, str2, str3, str, 1));
    }

    public static void LJJLL(int i, Integer num, String str, String str2) {
        CreativeMonitorExperiment.LJII("show_aigc_role_manage_page", new ALambdaS4S2101000_9(str, i, str2, num, 6));
    }

    public static void LJJIIJ(String str, String str2, String str3, String str4) {
        CreativeMonitorExperiment.LJII("ai_photograph_agreement_show", new ALambdaS1S4000000_9(str, str2, str3, str4, 9));
    }

    public static void LJJIJIL(int i, String shootWay, String aigcCreateWay, String str) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("choose_aigc_create_model", new ALambdaS0S3001000_9(shootWay, aigcCreateWay, str, i, 2));
    }

    public static void LJJJJJ(int i, int i2, String shootWay, String aigcCreateWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("create_role_choose_card_show", new ALambdaS0S2002000_9(shootWay, aigcCreateWay, i, i2, 1));
    }

    public static void LJJJJJL(int i, String shootWay, String aigcCreateWay, String roleType) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(roleType, "roleType");
        CreativeMonitorExperiment.LJII("create_role_material_click", new ALambdaS0S3001000_9(shootWay, aigcCreateWay, roleType, i, 3));
    }

    public static void LJJJJL(int i, String shootWay, String aigcCreateWay, String roleType) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(roleType, "roleType");
        CreativeMonitorExperiment.LJII("create_role_material_show", new ALambdaS0S3001000_9(shootWay, aigcCreateWay, roleType, i, 4));
    }

    public static void LJJLIL(String str, String str2, Effect effect, String str3) {
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS8S3100000_9(str, str2, str3, effect, 8));
    }

    public static void LJJIIJZLJL(String shootWay, String aigcCreateWay, String roleType, String clickType) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(roleType, "roleType");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("ai_help_write_click", new ALambdaS1S4000000_9(shootWay, aigcCreateWay, roleType, clickType, 10));
    }

    public static void LJJIJIIJIL(String shootWay, String aigcCreateWay, String toStatus, String fromStatus) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        CreativeMonitorExperiment.LJII("change_aigc_generate_type", new ALambdaS1S4000000_9(shootWay, aigcCreateWay, toStatus, fromStatus, 11));
    }

    public static void LJIJJ(final int i, final String str, final String str2, final String flashMode, final String str3) {
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        CreativeMonitorExperiment.LJII("aigc_role_create_record", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCRoleCreateRecord$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("prop_id", str2);
                creativeMobEvent.appendParam("pic_position", i);
                creativeMobEvent.appendParam("flash_mode", flashMode);
                creativeMobEvent.appendParam("tab_name", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJJIZL(final int i, final int i2, final String shootWay, final String aigcCreateWay, final String closeType) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        CreativeMonitorExperiment.LJII("create_role_choose_card_close", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobCreateRoleChooseCardClose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shootWay);
                creativeMobEvent.appendParam("aigc_create_way", aigcCreateWay);
                creativeMobEvent.appendParam("aigc_role_cnt", i);
                creativeMobEvent.appendParam("album_pic_cnt", i2);
                creativeMobEvent.appendParam("close_type", closeType);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJZ(ShortVideoContext shortVideoContext, boolean z, boolean z2, InterfaceC687550QrG cameraApiComponent, Boolean bool) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        CreativeMonitorExperiment.LJII("record_video", new ALambdaS0S0320000_16(shortVideoContext, z, z2, cameraApiComponent, bool, 4));
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LIZJ(final String type, final Integer num, final long j, final String modelIds, final String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(modelIds, "modelIds");
        CreativeMonitorExperiment.LJII("aigc_multi_lora_net_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCMultiLoraNetRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int i;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str);
                Integer num2 = num;
                if (num2 != null && num2.intValue() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                creativeMobEvent.appendParam("success", i);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("err_code", num);
                creativeMobEvent.appendParam("type", type);
                creativeMobEvent.appendParam("lora_id_list", modelIds);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LJFF(final int i, final int i2, final String str, final String str2, final String str3) {
        final String str4 = "upload";
        CreativeMonitorExperiment.LJII("create_role", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobCreateRole$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("ai_entrance", str);
                creativeMobEvent.appendParam("enter_method", str3);
                creativeMobEvent.appendParam("pic_cnt", i);
                creativeMobEvent.appendParam("create_role_rank", i2);
                creativeMobEvent.appendParam("source_from", str4);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJJLL(final String str, final int i, final boolean z, final int i2, final int i3, final boolean z2) {
        CreativeMonitorExperiment.LJII("enter_ai_record_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobEnterAIRecordPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("ai_role_status", z ? 1 : 0);
                creativeMobEvent.appendParam("is_ai_role_generating", z2 ? 1 : 0);
                creativeMobEvent.appendParam("ai_role_num", i);
                creativeMobEvent.appendParam("ai_record_cnt", i2);
                creativeMobEvent.appendParam("no_look_cnt", i3);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LIZIZ(final Integer num, final Integer num2, final String str, final String str2, final int i, final String str3) {
        CreativeMonitorExperiment.LJII("aigc_create_model_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCCreateModel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("count", num);
                creativeMobEvent.appendParam("camera_count", num2);
                creativeMobEvent.appendParam("main_uri", str);
                creativeMobEvent.appendParam("uri_list", str2);
                creativeMobEvent.appendParam("type", i);
                creativeMobEvent.appendParam("effect_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJJLI(final String shootWay, final String str, final String aigcCreateWay, final String str2, final String str3, final String str4, final String str5) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        CreativeMonitorExperiment.LJII("enter_aigc_create_edit_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobEnterAIGCCreateEditPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shootWay);
                creativeMobEvent.appendParam("original_prop_id", str2);
                creativeMobEvent.appendParam("prop_id", str3);
                creativeMobEvent.appendParamIfNotNull("aigc_type", str4);
                creativeMobEvent.appendParamIfNotNull("tab_name", str5);
                creativeMobEvent.appendParamIfNotNull("enter_from", str);
                creativeMobEvent.appendParam("aigc_create_way", aigcCreateWay);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJZ(final int i, final String taskId, final int i2, final int i3, final long j, final String aigcMediaEnum, final String aigcType) {
        final String str = "record";
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(aigcMediaEnum, "aigcMediaEnum");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        CreativeMonitorExperiment.LJII("tools_aigc_core_preprocess", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobToolsAigcCorePreprocess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("task_id", taskId);
                creativeMobEvent.appendParam("status", i2);
                creativeMobEvent.appendParam("error_code", i3);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("aigc_media_enum", aigcMediaEnum);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                creativeMobEvent.appendParam("from_panel", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIJJLI(final Integer num, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8) {
        CreativeMonitorExperiment.LJII("aigc_role_create_shoot", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCRoleCreateShoot$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str7);
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("prop_id", str2);
                creativeMobEvent.appendParam("tab_name", str3);
                creativeMobEvent.appendParam("aigc_type", str4);
                creativeMobEvent.appendParam("original_prop_id", str5);
                creativeMobEvent.appendParam("ai_entrance", str6);
                creativeMobEvent.appendParam("enter_method", str8);
                creativeMobEvent.appendParam("lora_ai_material_type", num);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJLJLI(final String str, final int i, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8) {
        CreativeMonitorExperiment.LJII("show_aigc_role_create_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobShowAIGCRoleCreatePage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("prop_id", str2);
                creativeMobEvent.appendParam("tab_name", str3);
                creativeMobEvent.appendParam("enter_method", str4);
                creativeMobEvent.appendParam("aigc_type", str5);
                creativeMobEvent.appendParam("original_prop_id", str6);
                creativeMobEvent.appendParam("ai_entrance", str7);
                creativeMobEvent.appendParam("enter_from", str8);
                creativeMobEvent.appendParam("lora_ai_material_type", i);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJI(final String str, final String str2, final Integer num, final ShortVideoContext shortVideoContext, final Boolean bool, final String str3, final String str4, final Integer num2, final String str5, final String str6) {
        CreativeMonitorExperiment.LJII("click_screen_record", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobClickScreenRecord$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str7;
                String shootWay;
                String str8;
                String enterFrom;
                Integer numValueOf;
                EditReportModel editReportModel;
                EditReportModel editReportModel2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("prop_id", str);
                creativeMobEvent.appendParam("prop_req_id", str2);
                creativeMobEvent.appendParam("impr_position", num);
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                String str9 = null;
                if (shortVideoContext2 != null) {
                    str7 = shortVideoContext2.F;
                } else {
                    str7 = null;
                }
                creativeMobEvent.appendParam("creation_id", str7);
                ShortVideoContext shortVideoContext3 = shortVideoContext;
                if (shortVideoContext3 != null && (editReportModel2 = shortVideoContext3.getEditReportModel()) != null) {
                    shootWay = editReportModel2.getShootWay();
                } else {
                    shootWay = null;
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                ShortVideoContext shortVideoContext4 = shortVideoContext;
                if (shortVideoContext4 != null) {
                    str8 = shortVideoContext4.d5;
                } else {
                    str8 = null;
                }
                creativeMobEvent.appendParam("plus_icon_type", str8);
                creativeMobEvent.appendParam("is_default_prop", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
                ShortVideoContext shortVideoContext5 = shortVideoContext;
                if (shortVideoContext5 != null && (editReportModel = shortVideoContext5.getEditReportModel()) != null) {
                    enterFrom = editReportModel.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("prop_selected_from", str3);
                creativeMobEvent.appendParam("tab_type", str4);
                ShortVideoContext shortVideoContext6 = shortVideoContext;
                if (shortVideoContext6 != null) {
                    numValueOf = Integer.valueOf(shortVideoContext6.P2);
                } else {
                    numValueOf = null;
                }
                creativeMobEvent.appendParam("camera_direction", C424650GeC.LIZ(numValueOf));
                ShortVideoContext shortVideoContext7 = shortVideoContext;
                if (shortVideoContext7 != null) {
                    str9 = shortVideoContext7.m5;
                }
                creativeMobEvent.appendParam("from_prop_id", str9);
                ShortVideoContext shortVideoContext8 = shortVideoContext;
                if (shortVideoContext8 != null) {
                    creativeMobEvent.appendParam("record_mode", C687760Qrb.LIZIZ(shortVideoContext8.x2));
                }
                creativeMobEvent.appendParam("effect_provider", num2);
                creativeMobEvent.appendParam("aigc_type", str5);
                creativeMobEvent.appendParam("original_prop_id", str6);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJ(final String str, final String str2, final Integer num, final String str3, final String clickContent, final String str4, final String str5, final int i, final String str6, final String str7) {
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("aigc_role_create_upload_page_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCRoleCreateUploadPageClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("prop_id", str2);
                creativeMobEvent.appendParam("tab_name", str3);
                creativeMobEvent.appendParam("pic_cnt", i);
                creativeMobEvent.appendParam("click_content", clickContent);
                creativeMobEvent.appendParam("source_from", str4);
                creativeMobEvent.appendParam("enter_method", str5);
                creativeMobEvent.appendParam("ai_entrance", str6);
                creativeMobEvent.appendParam("lora_ai_material_type", num);
                creativeMobEvent.appendParam("enter_from", str7);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LJIIIIZZ(final boolean z, final long j, final Integer num, final int i, final int i2, final int i3, final String str, final boolean z2, final String str2, final String str3) {
        CreativeMonitorExperiment.LJII("aweme_aigc_lora_album_check_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAwemeAIGCLoraAlbumCheckResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParam("img_count", i);
                creativeMobEvent.appendParam("valid_count", i2);
                creativeMobEvent.appendParam("invalid_count", i3);
                creativeMobEvent.appendParam("content_source", str);
                creativeMobEvent.appendParam("is_use_tarot_path", z2 ? 1 : 0);
                creativeMobEvent.appendParam("content_type", str2);
                creativeMobEvent.appendParam("error_msg", str3);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LJI(String str, String str2, String str3, Boolean bool, String str4, List list, Integer num, String str5, int i, Map map) {
        CreativeMonitorExperiment.LJII("create_aigc_effect", new ALambdaS0S6401000_9(str4, str, str2, bool, str5, list, "async", num, str3, i, map, 0));
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LJIIIZ(String str, String str2, String str3, Boolean bool, String str4, List list, Integer num, String str5, int i, Map map) {
        CreativeMonitorExperiment.LJII("create_aigc_effect_model_info", new ALambdaS0S6401000_9(str4, str, str2, bool, str5, list, "async", num, str3, i, map, 1));
    }

    public static void LJIL(final String str, final String str2, final String str3, final int i, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final Integer num) {
        CreativeMonitorExperiment.LJII("aigc_role_create_upload_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobAIGCRoleCreateUploadPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("prop_id", str2);
                creativeMobEvent.appendParam("tab_name", str3);
                creativeMobEvent.appendParam("pic_cnt", i);
                creativeMobEvent.appendParam("source_from", str4);
                creativeMobEvent.appendParam("enter_method", str5);
                creativeMobEvent.appendParam("aigc_type", str6);
                creativeMobEvent.appendParam("original_prop_id", str7);
                creativeMobEvent.appendParam("ai_entrance", str8);
                creativeMobEvent.appendParam("enter_from", str9);
                creativeMobEvent.appendParam("lora_ai_material_type", num);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIJLIJ(final String str, final String str2, final String str3, final String str4, final long j, final int i, final String str5, final String str6, final String str7, final List list, final Boolean bool, final Integer num) {
        CreativeMonitorExperiment.LJII("click_aigc_effect_card", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobClickAIGCEffectCard$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("shoot_enter_from", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("creation_id", str3);
                creativeMobEvent.appendParam("tab_name", str4);
                creativeMobEvent.appendParam("used_cnt", j);
                creativeMobEvent.appendParam("impr_position", i);
                creativeMobEvent.appendParam("prop_id", str5);
                creativeMobEvent.appendParam("original_prop_id", str6);
                creativeMobEvent.appendParam("aigc_type", str7);
                creativeMobEvent.appendParam("key_words", list);
                Boolean bool2 = bool;
                if (bool2 != null) {
                    creativeMobEvent.appendParam("is_create_role", !bool2.booleanValue() ? 1 : 0);
                }
                creativeMobEvent.appendParam("lora_ai_material_type", num);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJIL(final String shootWay, final String aigcCreateWay, final List keywordsList, final String str, final String str2, final String str3, final String str4, final List list, final Integer num, final Integer num2, final Integer num3, final String str5) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(keywordsList, "keywordsList");
        CreativeMonitorExperiment.LJII("create_aigc_child_effect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobCreateAIGCChildEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", shootWay);
                creativeMobEvent.appendParam("aigc_create_way", aigcCreateWay);
                creativeMobEvent.appendParam("key_words_list", CollectionsKt___CollectionsKt.joinToString$default(keywordsList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                creativeMobEvent.appendParam("original_prop_id", str);
                creativeMobEvent.appendParamIfNotNull("prop_id", str2);
                creativeMobEvent.appendParamIfNotNull("aigc_type", str3);
                creativeMobEvent.appendParamIfNotNull("tab_name", str4);
                creativeMobEvent.appendParam("input_words_list", list);
                creativeMobEvent.appendParam("input_word_cnt", num);
                creativeMobEvent.appendParam("key_word_cnt", num2);
                creativeMobEvent.appendParam("image_cnt", num3);
                creativeMobEvent.appendParam("lora_ai_ugc_type", str5);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJJLZIJ(final String str, final String str2, final Integer num, final ShortVideoContext shortVideoContext, final Boolean bool, final String str3, final String str4, final Integer num2, final String str5, final String str6, final boolean z, final String str7) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("prop_effect_render_finish", trackExtKt$asTrackingContext$1LIZIZ, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobPropEffectRenderFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str8;
                String shootWay;
                String str9;
                String enterFrom;
                Integer numValueOf;
                EditReportModel editReportModel;
                Map<String, Map<String, String>> presetTrackParamsForEvents;
                Map<String, String> map;
                EditReportModel editReportModel2;
                EditReportModel editReportModel3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("prop_id", str);
                creativeMobEvent.appendParam("prop_req_id", str2);
                creativeMobEvent.appendParam("impr_position", num);
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                String str10 = null;
                if (shortVideoContext2 != null) {
                    str8 = shortVideoContext2.F;
                } else {
                    str8 = null;
                }
                creativeMobEvent.appendParam("creation_id", str8);
                ShortVideoContext shortVideoContext3 = shortVideoContext;
                if (shortVideoContext3 != null && (editReportModel3 = shortVideoContext3.getEditReportModel()) != null) {
                    shootWay = editReportModel3.getShootWay();
                } else {
                    shootWay = null;
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                ShortVideoContext shortVideoContext4 = shortVideoContext;
                if (shortVideoContext4 != null) {
                    str9 = shortVideoContext4.d5;
                } else {
                    str9 = null;
                }
                creativeMobEvent.appendParam("plus_icon_type", str9);
                creativeMobEvent.appendParam("is_default_prop", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
                ShortVideoContext shortVideoContext5 = shortVideoContext;
                if (shortVideoContext5 != null && (editReportModel2 = shortVideoContext5.getEditReportModel()) != null) {
                    enterFrom = editReportModel2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("prop_selected_from", str3);
                creativeMobEvent.appendParam("tab_type", str4);
                ShortVideoContext shortVideoContext6 = shortVideoContext;
                if (shortVideoContext6 != null) {
                    numValueOf = Integer.valueOf(shortVideoContext6.P2);
                } else {
                    numValueOf = null;
                }
                creativeMobEvent.appendParam("camera_direction", C424650GeC.LIZ(numValueOf));
                ShortVideoContext shortVideoContext7 = shortVideoContext;
                if (shortVideoContext7 != null) {
                    str10 = shortVideoContext7.m5;
                }
                creativeMobEvent.appendParam("from_prop_id", str10);
                ShortVideoContext shortVideoContext8 = shortVideoContext;
                if (shortVideoContext8 != null) {
                    creativeMobEvent.appendParam("record_mode", C687760Qrb.LIZIZ(shortVideoContext8.x2));
                }
                creativeMobEvent.appendParam("effect_provider", num2);
                creativeMobEvent.appendParam("upload_method", str5);
                creativeMobEvent.appendParam("aigc_type", str6);
                creativeMobEvent.appendParam("is_multi_content", z ? 1 : 0);
                creativeMobEvent.appendParamIfNotNull("aigc_mix_type", str7);
                ShortVideoContext shortVideoContext9 = shortVideoContext;
                if (shortVideoContext9 != null && (editReportModel = shortVideoContext9.getEditReportModel()) != null && (presetTrackParamsForEvents = editReportModel.getPresetTrackParamsForEvents()) != null && (map = presetTrackParamsForEvents.get("prop_effect_render_finish")) != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIJL(String shootWay, String aigcCreateWay, String clickType, String keywords, String str, String str2, Integer num, String str3, String str4, String str5, String str6, int i) {
        String str7 = str5;
        String str8 = str4;
        String str9 = str3;
        Integer num2 = num;
        String str10 = str2;
        String str11 = null;
        if ((i & 32) != 0) {
            str10 = null;
        }
        if ((i & 64) != 0) {
            num2 = null;
        }
        if ((i & 128) != 0) {
            str9 = null;
        }
        if ((i & 256) != 0) {
            str8 = null;
        }
        if ((i & 512) != 0) {
            str7 = null;
        }
        if ((i & 1024) == 0) {
            str11 = str6;
        }
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        CreativeMonitorExperiment.LJII("choose_aigc_create_prompt", new ALambdaS0S10100000_9(shootWay, aigcCreateWay, clickType, keywords, str, str10, num2, str9, str8, str7, str11, 1));
    }

    public static void LJJLJ(final String str, final String str2, final String str3, final String str4, final String str5, final long j, final int i, final String str6, final String str7, final String str8, final List list, final Integer num, final Boolean bool, final String str9) {
        CreativeMonitorExperiment.LJII("show_aigc_effect_card", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobShowAIGCEffectCard$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str10;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str8);
                creativeMobEvent.appendParam("shoot_enter_from", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("creation_id", str3);
                creativeMobEvent.appendParam("tab_name", str4);
                creativeMobEvent.appendParam("used_cnt", j);
                creativeMobEvent.appendParam("impr_position", i);
                creativeMobEvent.appendParam("prop_id", str5);
                creativeMobEvent.appendParam("original_prop_id", str6);
                creativeMobEvent.appendParam("aigc_type", str7);
                creativeMobEvent.appendParam("key_words", list);
                creativeMobEvent.appendParam("lora_ai_material_type", num);
                Boolean bool2 = bool;
                if (bool2 != null) {
                    creativeMobEvent.appendParam("is_create_role", bool2.booleanValue() ? 1 : 0);
                }
                if (!Intrinsics.areEqual(str7, AIType.AILora.getValue()) && !Intrinsics.areEqual(str7, AIType.AIUGCLora.getValue())) {
                    str10 = "album_pic";
                } else {
                    str10 = "aigc_role";
                }
                creativeMobEvent.appendParam("aigc_create_role_type", str10);
                creativeMobEvent.appendParam("create_format", str9);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJZZI(String str, String str2, Integer num, ShortVideoContext shortVideoContext, Boolean bool, String str3, String str4, Integer num2, String str5, String str6, String str7, Integer num3, boolean z, String str8) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("upload_prop_content_finish", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS0S8510000_9(str, str2, num, shortVideoContext, bool, str3, str4, num2, str5, str6, str7, num3, z, str8, 1));
    }

    @Override // com.ss.android.ugc.aweme.aigc.IAIGCMobService
    public final void LIZLLL(final String str, final String str2, final String str3, final String str4, final Boolean bool, final Integer num, final String str5, final String str6, final String str7, final Integer num2, final String str8, final String str9, final List<String> list, final Map<String, String> map) {
        CreativeMonitorExperiment.LJII("create_aigc_portrait_effect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobCreateAIGCPortraitEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                String strLIZLLL;
                Object objValueOf;
                Integer num3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("prop_id", str3);
                creativeMobEvent.appendParam("tab_name", str4);
                Boolean bool2 = bool;
                if (bool2 != null) {
                    bool2.booleanValue();
                    creativeMobEvent.appendParam("is_create_role", bool2.booleanValue() ? 1 : 0);
                    if (bool2.booleanValue()) {
                        creativeMobEvent.appendParam("create_role_rank", C0GJP.LIZJ());
                    }
                }
                Integer num4 = num;
                if (num4 != null) {
                    creativeMobEvent.appendParam("pic_cnt", num4.intValue());
                }
                creativeMobEvent.appendParam("aigc_type", str5);
                creativeMobEvent.appendParam("original_prop_id", str6);
                creativeMobEvent.appendParam("ai_entrance", str7);
                Integer num5 = num2;
                if (num5 != null) {
                    iIntValue = num5.intValue();
                } else {
                    iIntValue = 999999;
                }
                creativeMobEvent.appendParam("aigc_estimated_duration", iIntValue);
                creativeMobEvent.appendParam("aigc_loading_type", AIGCMobUtils.LJIIJ(num2));
                creativeMobEvent.appendParam("aigc_generated_mode", str8);
                creativeMobEvent.appendParam("role_id", str9);
                List<String> list2 = list;
                if (list2 == null || (strLIZLLL = list2.toString()) == null) {
                    strLIZLLL = C0GJP.LIZLLL();
                }
                creativeMobEvent.appendParam("role_id_list", strLIZLLL);
                List<String> list3 = list;
                if (list3 != null) {
                    objValueOf = Integer.valueOf(list3.size());
                } else {
                    objValueOf = null;
                }
                creativeMobEvent.appendParam("used_role_cnt", objValueOf);
                List<String> list4 = list;
                if (list4 != null && !list4.isEmpty()) {
                    num3 = C0GJ5.LIZIZ;
                } else {
                    num3 = C0GJ5.LIZ;
                }
                Intrinsics.checkNotNull(num3);
                creativeMobEvent.appendParam("lora_ai_material_type", num3.intValue());
                Map<String, String> map2 = map;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
