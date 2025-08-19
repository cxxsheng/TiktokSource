package com.bytedance.ies.im.core.api.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfigV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_db_reconstruct_setting_v2")
/* loaded from: classes6.dex */
public final class IMDBReconstructSettingV2 {
    public static final IMDBReconstructSettingV2 INSTANCE = new IMDBReconstructSettingV2();

    @Group(isDefault = true, value = "对照组")
    public static final IMDBReconstructSettingConfigV2 DEFAULT = new IMDBReconstructSettingConfigV2(true, false, false, false, 21600000, 1, 3, 800, "检测到聊天数据受损", "清理 %s 手机空间后，重启%s尝试修复聊天数据", "继续清理 %s 手机空间后，尝试修复聊天数据。", "去系统设置页清理", "清理缓存%s", "重启%s", "%s聊天数据有损坏", "%s聊天数据有损坏，部分会话和消息可能会丢失，现在尝试修复数据。", "重启%s尝试恢复聊天数据。", "请将%s保持在前台，通常在30s内完成，提前离开将导致聊天数据丢失!", "即将修复完成", "请将%s保持在前台，拉取消息中，提前离开将导致恢复的消息不完整！");
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(30));

    public final IMDBReconstructSettingConfigV2 getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final long getShowInterval() {
        return INSTANCE.getConfig().getShowInterval();
    }

    public final boolean cleanDiskAndRestartApp() {
        return getConfig().getCleanDiskAndRestartApp();
    }

    public final long delayMilliSecondsToRestartApp() {
        return getConfig().getDelayMilliSecondsToRestartApp();
    }

    public final IMDBReconstructSettingConfigV2 getConfig() {
        return (IMDBReconstructSettingConfigV2) config$delegate.getValue();
    }

    public final boolean ignoreIntervalToRepairDB() {
        return getConfig().getIgnoreIntervalToRepairDB();
    }

    @JvmStatic
    public static final IMDBReconstructSettingConfigV2 getDBReconstructConfig() {
        try {
            return (IMDBReconstructSettingConfigV2) ABManager.getInstance().getValueSafely(true, "im_db_reconstruct_setting_v2", 31744, IMDBReconstructSettingConfigV2.class, DEFAULT);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.exp1.imd27", "gdbrec19con", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
