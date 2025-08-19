package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import X.C0MI9;
import X.C2405581IzZ;
import X.C2405591Iza;
import X.C569740MGb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_activity_mix_photo")
/* loaded from: classes6.dex */
public final class ImShootTogetherSetting {
    public static final MsgCardContentConfigModel LIZ;

    @Group(isDefault = true, value = "默认")
    public static final C569740MGb LIZIZ;
    public static final Lazy LIZJ;

    public static MsgCardContentConfigModel LIZ() {
        MsgCardContentConfigModel msgCardContentConfigModelLIZIZ = LIZIZ().LIZIZ();
        if (msgCardContentConfigModelLIZIZ == null) {
            return LIZ;
        }
        return msgCardContentConfigModelLIZIZ;
    }

    public static C569740MGb LIZIZ() {
        return (C569740MGb) LIZJ.getValue();
    }

    static {
        MsgCardContentConfigModel msgCardContentConfigModel = new MsgCardContentConfigModel();
        msgCardContentConfigModel.setTitleConfigMap(MapsKt__MapsKt.mapOf(TuplesKt.to("0", "邀请朋友拍 AI 合照"), TuplesKt.to(ProfileManager.VERSION, "AI 合照生成中"), TuplesKt.to("2", "AI 合照生成失败"), TuplesKt.to("3", "AI 合照已生成"), TuplesKt.to("4", "AI 合照已过期"), TuplesKt.to("100", "邀请你拍 AI 合照")));
        msgCardContentConfigModel.setBtnTextNotJoinConfigMap(MapsKt__MapsKt.mapOf(TuplesKt.to("0", "去合照"), TuplesKt.to(ProfileManager.VERSION, "人数已满"), TuplesKt.to("2", "去查看"), TuplesKt.to("3", "去查看"), TuplesKt.to("4", "去查看")));
        msgCardContentConfigModel.setBtnTextHasJoinConfigMap(MapsKt__MapsKt.mapOf(TuplesKt.to("0", "已参与"), TuplesKt.to(ProfileManager.VERSION, "已参与"), TuplesKt.to("2", "去查看"), TuplesKt.to("3", "去查看"), TuplesKt.to("4", "去查看")));
        LIZ = msgCardContentConfigModel;
        C569740MGb c569740MGb = new C569740MGb();
        c569740MGb.LJII(new C0MI9(new C2405581IzZ("传照片生成多人合照，领红包", "选择参与人数与风格", "照片原图将上传服务端用以生成合照并展示给其他合拍方", "上传照片开启合拍", "暂不可上传", "面部有遮挡，无法用于生成合照，请调整滤镜效果或重新拍照", "网络错误，请稍后重试", "活动太火爆了，请稍后重试", "重新拍照", "调整一下", "知道了", "拍合照", "等待合拍中 {0}/{1}", "合照生成中", "生成失败，再试一次", "合拍已过期", "你们的合照", "拍合照领红包", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "同一任务每人仅能抽到一次现金奖励", "发起新合拍", "参与合拍", "已参与", "生成中", "查看参与者图片", "上传图片拍合照", "拍合照领红包", "上传你的照片，与朋友生成合照（{0}/{1}）", "立即生成", "邀请更多朋友参与", "活动已结束", "本轮合照已完成", "知道了", "保存并发起", "上传并发起合照", "上传并参与合照"), new C2405591Iza("传照片生成两人合照，领红包", "请选择风格", "照片原图将上传服务端用以生成合照并展示给其他合拍方", "上传照片开启合拍", "暂不可上传", "面部有遮挡，无法用于生成合照，请调整滤镜效果或重新拍照", "网络错误，请稍后重试", "活动太火爆了，请稍后重试", "重新拍照", "调整一下", "知道了", "拍合照", "等待合拍中 {0}/{1}", "合照生成中", "生成失败，再试一次", "合拍已过期", "你们的合照", "拍合照领红包", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "同一任务每人仅能抽到一次现金奖励", "发起新合拍", "参与合拍", "已参与", "生成中", "查看参与者图片", "上传图片拍合照", "拍合照领红包", "上传你的照片，与朋友生成合照（{0}/{1}）", "立即生成", "邀请更多朋友参与", "活动已结束", "本轮合照已完成", "知道了", "保存并发起", "上传并发起合照", "上传并参与合照"), "和朋友一起玩转百变风格"));
        c569740MGb.LJI(msgCardContentConfigModel);
        LIZIZ = c569740MGb;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(321));
    }
}
