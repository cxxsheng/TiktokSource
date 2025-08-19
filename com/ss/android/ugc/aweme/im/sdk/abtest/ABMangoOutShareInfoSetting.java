package com.ss.android.ugc.aweme.im.sdk.abtest;

import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_mango_out_share_activity_behavior_info")
/* loaded from: classes31.dex */
public final class ABMangoOutShareInfoSetting {

    @Group(isDefault = true, value = "线上")
    public static final OutShareBehaviorInfoData LIZ;
    public static final Lazy LIZIZ;

    public static OutShareBehaviorInfoData LIZJ() {
        return (OutShareBehaviorInfoData) LIZIZ.getValue();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("AIGroupPhotoActive", new OutShareBehaviorInfo(new BehaviorInfo("incentive_chat", "mix_photo_wechat", "mix_photo_qq", "mix_photo_copy", "mix_photo_qr", null), new BackFlowPageInfo("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/ugflow-resource/platform/6401b6beb49992add83682cf9fff7ce6/c6f9ef1e-62f8-42b4-aed0-0f8eab7a4907.png", "邀请你合照", "上传照片生成你们专属的 AI 合照", "打开看看", null), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", "group_photo"), TuplesKt.to("enter_method", "ai_photo_return_popup"), TuplesKt.to("params_for_activity", "2025mango")), null, null));
        linkedHashMap.put("RecognizeSenseExercise", new OutShareBehaviorInfo(new BehaviorInfo("incentive_chat", "face_question_preview_im_share_wechat", "face_question_preview_im_share_qq", "face_question_preview_im_share_text", "face_question_preview_im_share_f2f", null), new BackFlowPageInfo("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_reflow_facial_guess_exercise_pop_cover.jpeg", "邀请你参加", "限时找五官，一眼认出我", "开始挑战", null), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", "facial_features_challenge"), TuplesKt.to("enter_method", "facial_features_challenge_return_popup_check_results"), TuplesKt.to("params_for_activity", "2025mango")), null, null));
        linkedHashMap.put("RecognizeSenseAnswer", new OutShareBehaviorInfo(new BehaviorInfo("incentive_chat", "face_question_result_im_share", "face_question_result_im_share_qq", "face_question_result_im_share_text", "face_question_result_im_share_f2f", null), new BackFlowPageInfo("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_reflow_facial_guess_result_pop_cover.jpeg", "邀请你查看", "限时找五官，一眼认出我", "查看结果", null), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", "facial_features_challenge"), TuplesKt.to("enter_method", "facial_features_challenge_return_popup_check_results"), TuplesKt.to("params_for_activity", "2025mango")), null, null));
        linkedHashMap.put("RecognizeSenseTopicList", new OutShareBehaviorInfo(new BehaviorInfo("incentive_chat", "face_question_list_im_share_weixin", "face_question_list_im_share_qq", "face_question_list_im_share_text", "face_question_list_im_share_f2f", null), new BackFlowPageInfo("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_reflow_facial_guess_exercise_pop_cover.jpeg", "邀请你查看", "限时找五官，一眼认出我", "查看结果", null), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", "facial_features_challenge"), TuplesKt.to("enter_method", "facial_features_challenge_return_popup_check_results"), TuplesKt.to("params_for_activity", "2025mango")), null, null));
        linkedHashMap.put("MangoIncentiveChat", new OutShareBehaviorInfo(new BehaviorInfo("incentive_chat", "incentive_chat_private_wechat", "incentive_chat_private_qq", "incentive_chat_private_copy", "incentive_chat_test_saoyisao", "private"), new BackFlowPageInfo("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/ugflow-resource/platform/6401b6beb49992add83682cf9fff7ce6/c6f9ef1e-62f8-42b4-aed0-0f8eab7a4907.png", "邀请你聊天开红包", "聊天得奖励", "打开看看", null), null, null, null));
        linkedHashMap.put("GuideToMaya", new OutShareBehaviorInfo(new BehaviorInfo("incentive_chat", "ds_driving_wechat", "ds_driving_qq", "ds_driving_copy", "ds_driving_scan", null), new BackFlowPageInfo("https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/luckycat/lynx/duoshan_return_popview_resource/ds_card_minified.png", "邀请你来多闪", "和朋友轻松聊天畅快玩", "去下载", Boolean.TRUE), null, null, null));
        linkedHashMap.put("PetInvite", new OutShareBehaviorInfo(new BehaviorInfo("pet_invite", null, null, null, null, null), new BackFlowPageInfo("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp_upfbvk/ljhwZthlaukjlkulzlp/pet/im_pet_invite_back_flow_bg.png", "邀请你合养精灵", "在抖音每日互聊，合养可爱的小火人吧", "打开看看", null), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", "pet_invite"), TuplesKt.to("enter_method", "pet_invite_return_popup")), "invite_streak_monster_reflow_popup", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("streak_status", ""), TuplesKt.to("params_for_special", "douyin_social_game,hamlet"))));
        LIZ = new OutShareBehaviorInfoData(linkedHashMap, CollectionsKt__CollectionsKt.mutableListOf("sslocal://im/mix_photo", "sslocal://face/puzzle/answer/back/flow", "sslocal://im/recognize/sense", "sslocal://polaris/proxy?scene_key=ds_driving_popup", "sslocal://mango/mango_reflow_action"));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(287));
    }

    public static BehaviorInfo LIZ(String str) {
        Map<String, OutShareBehaviorInfo> behaviorData;
        OutShareBehaviorInfo outShareBehaviorInfo;
        if (TextUtils.isEmpty(str) || (behaviorData = LIZJ().getBehaviorData()) == null || (outShareBehaviorInfo = behaviorData.get(str)) == null) {
            return null;
        }
        return outShareBehaviorInfo.getBehaviorInfo();
    }

    public static Map LIZIZ(String str) {
        Map<String, OutShareBehaviorInfo> behaviorData;
        OutShareBehaviorInfo outShareBehaviorInfo;
        if (TextUtils.isEmpty(str) || (behaviorData = LIZJ().getBehaviorData()) == null || (outShareBehaviorInfo = behaviorData.get(str)) == null) {
            return null;
        }
        return outShareBehaviorInfo.getTrackExt();
    }
}
