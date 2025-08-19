package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_notice_replace_icon_config")
/* loaded from: classes45.dex */
public final class NoticeReplaceIconSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, String> LIZ;
    public static final Lazy LIZIZ;

    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.util.Map] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = MapsKt__MapsKt.mapOf(TuplesKt.to("incentive_chat_notice_icon", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/c376a2937eefda3d13a0a537e1805bcd.png~tplv-7lppr0tkux-image.image"), TuplesKt.to("incentive_chat_special_bonus_icon", "https://lf3-static.bytednsdoc.com/obj/eden-cn/nb_ltldh/ljhwZthlaukjlkulzlp/pitaya/con_top_special_bonus_icon_url_1123_an.png"), TuplesKt.to("plant_tree_water_icon", "https://p9.douyinpic.com/obj/im-resource/plant_tree_water_icon_for_24_spring_fes.png"), TuplesKt.to("plant_tree_red_packet_for_24_spring_fes", "https://p3.douyinpic.com/obj/im-resource/plant_tree_red_packet_for_24_spring_fes.png"), TuplesKt.to("im_chat_redpacket_icon", "https://p9.douyinpic.com/aweme-client-static-resource/incentive_red_packet.png~tplv-obj.image"), TuplesKt.to("lucky_card_red_packet", "https://tosv.byted.org/obj/gecko-internal/growth/luckycat/lynx/pitaya-luckycards-ugflow/group-task-notice-icon.png"), TuplesKt.to("im_chat_redpacket_icon", "https://p9.douyinpic.com/aweme-client-static-resource/im_spring_chat_redpacket_icon.png~tplv-obj.image"), TuplesKt.to("im_chat_digg_icon", "https://p9.douyinpic.com/aweme-client-static-resource/im_spring_chat_digg_icon.png~tplv-obj.image"), TuplesKt.to("incentive_chat_notice_box_icon", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/2b9159d32f8494cc1c5d320e1a369088.png~tplv-7lppr0tkux-image.image"), TuplesKt.to("mango_incentive_chat_notice_box_icon", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/58de07d36e6b006448856a7be2a76b6a.png~tplv-7lppr0tkux-image.image"), TuplesKt.to("incentive_chat_notice_mango", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/im_incentive_icon_1128/incentive_icon_mango_notice.png~tplv-7lppr0tkux-image.image"), TuplesKt.to("text_push_guide_notice_icon", "https://p3.douyinpic.com/aweme-client-static-resource/after_reply_notice_icon_new@3x.png~tplv-obj.image"), TuplesKt.to("incentive_greet_notice_icon", "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/social_square/common/coin.png"), TuplesKt.to("private_incentive_chat_notice_icon_box", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/9c154766d9a63ed45bb17193eaf5ccf1.png~tplv-7lppr0tkux-image.image"), TuplesKt.to("private_incentive_chat_notice_icon_boat", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/b5d9d2222f6e89a57068d790a9c7f759.png~tplv-7lppr0tkux-image.image"), TuplesKt.to("webcast_subscribe_renew_notice_icon", "https://p-aweme-im-img-sign.bytedance.net/tos-cn-i-1xjakjwot8/webcast_subscribe_diamondv_notice.png~tplv-1xjakjwot8-image.webp?lk3s=fff2e91a&x-orig-authkey=ak1xjakjwot8&x-orig-expires=1776412172&x-orig-sign=kkAsi5RWs0ZECC%2Fj7NQ3G608gy0%3D"), TuplesKt.to("red_box_reward_icon", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp_upfbvk/ljhwZthlaukjlkulzlp/group/red_packet_reward_icon.png"));
        }
        LIZ = (Map) callScope.getCallResult().value;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(587));
    }

    public static String LIZ(String str) {
        String str2 = (String) ((Map) LIZIZ.getValue()).get(str);
        if (str2 == null) {
            return LIZ.get(str);
        }
        return str2;
    }
}
