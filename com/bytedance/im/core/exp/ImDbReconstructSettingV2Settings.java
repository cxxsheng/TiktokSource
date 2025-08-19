package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfigV2;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImDbReconstructSettingV2Settings {
    static {
        new ImDbReconstructSettingV2Settings();
    }

    @JvmStatic
    public static final IMDBReconstructSettingConfigV2 LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMDBReconstructSettingConfigV2 iMDBReconstructSettingConfigV2 = new IMDBReconstructSettingConfigV2(true, false, false, false, 21600000L, 1L, 3, 800L, "检测到聊天数据受损", "清理 %s 手机空间后，重启%s尝试修复聊天数据", "继续清理 %s 手机空间后，尝试修复聊天数据。", "去系统设置页清理", "清理缓存%s", "重启%s", "%s聊天数据有损坏", "%s聊天数据有损坏，部分会话和消息可能会丢失，现在尝试修复数据。", "重启%s尝试恢复聊天数据。", "请将%s保持在前台，通常在30s内完成，提前离开将导致聊天数据丢失!", "即将修复完成", "请将%s保持在前台，拉取消息中，提前离开将导致恢复的消息不完整！");
        aBSettingsManager.getClass();
        return (IMDBReconstructSettingConfigV2) ABSettingsManager.LIZLLL(context, "im_db_reconstruct_setting_v2", iMDBReconstructSettingConfigV2, true);
    }
}
