package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("privacy_settings_explain_text")
/* loaded from: classes13.dex */
public final class PrivacySettingExplainTextSettings {
    public static final PrivacySettingExplainTextSettings LIZ = new PrivacySettingExplainTextSettings();

    @Group
    public static final PrivacySettingExplainTextStruct LIZIZ = new PrivacySettingExplainTextStruct("设置后，他人仍可以评论你的作品，但只能看到他互关朋友的评论，因此你收到的点赞和评论可能会减少。", "开启后，可以知道粉丝中谁看过你的作品。同时，你关注的人也会知道你看了 Ta 的作品。浏览记录仅在作品发布 7 天内可查看。", "关闭后，你将无法查看互关朋友的在线状态。同时，互关朋友也无法查看你的在线状态。", "关闭后，你的作品和直播将不会在同城页展示，你的评论、关注、点赞、投稿等也不会展示当前位置。", "关闭后，不会因为你们可能认识、或对方通讯录中存储了你的手机号码，而将你和你的内容推荐给对方。", "关闭后，不会因为你们可能认识、或对方通讯录中存储了你的手机号码，而把你和你的内容推荐给对方。此外，也不会把你的朋友推荐给你的其他朋友。", "任何人都能查看你的作品，也不需要你的批准即可关注你，请注意：待处理的关注请求会直接通过。", BrandService.INSTANCE.getString("任何人都能查看你的作品，也不需要你的批准即可关注你，且你最近发布的3条{social_brand}可能会被非朋友看到，待处理的关注请求会直接通过。"), "仅你的粉丝可以看到你的作品。关注请求需要经过你的批准。", BrandService.INSTANCE.getString("仅你的粉丝可以看到你的作品，你的朋友可以看到你的{social_brand}，关注请求需要经过你的批准。"), "请注意：你收到的点赞和评论可能会减少，因为陌生人将无法看到你的内容，但来自粉丝的互动不受影响。", "设置后，你作品的获赞和你的点赞将被隐藏，同时你也无法查看他人作品下的点赞。", "开启后，你正在看和看过的直播会推荐给互关朋友。", "把我推荐给可能认识的人", "主动发送的私信均可收到回复", "开启后，你买过和加购的商品可能在视频或直播中被推荐给互相关注的朋友。被推荐的商品会展示「朋友买过」标签，但不会展示你的信息。隐私敏感商品不会被推荐。", "若参与玩家榜排行，前10可获直播间内公告奖励。参与上榜后你的游戏道具消费数据将纳入活跃值统计范围，具体可查看《玩家榜说明》。", "若参与玩家榜排行，前10可获直播间内公告奖励。参与上榜后你的游戏下载、安装、激活、使用、消费等活跃行为将用于统计您的活跃值，具体可查看《玩家榜说明》。");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(885));

    public static PrivacySettingExplainTextStruct LIZ() {
        return (PrivacySettingExplainTextStruct) LIZJ.getValue();
    }
}
