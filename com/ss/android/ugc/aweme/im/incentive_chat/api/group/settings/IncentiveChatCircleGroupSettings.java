package com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@SettingsKey("incentive_chat_circle_group_settings")
/* loaded from: classes31.dex */
public final class IncentiveChatCircleGroupSettings {

    @Group(isDefault = true)
    public static final IncentiveChatCircleGroupConfig DEFAULT;
    public static final IncentiveChatCircleGroupSettings INSTANCE = new IncentiveChatCircleGroupSettings();
    public static final boolean enable;
    public static final boolean enableCheckGroup;
    public static final boolean enableCheckGroupOnSetting;
    public static final boolean enableQueryDb;
    public static final boolean enableUploadAfterExt;
    public static final boolean enableUploadAfterQueryDb;
    public static final boolean enableUploadToServer;
    public static final List<String> groupOff;
    public static final List<String> groupOn;
    public static final int queryDbIntervalHour;
    public static final int queryPageSize;
    public static final int queryRetryCount;
    public static final int uploadGroupIntervalHour;
    public static final IncentiveChatCircleGroupConfig value;

    public final IncentiveChatCircleGroupConfig getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEnable() {
        return enable;
    }

    public final boolean getEnableCheckGroup() {
        return enableCheckGroup;
    }

    public final boolean getEnableCheckGroupOnSetting() {
        return enableCheckGroupOnSetting;
    }

    public final boolean getEnableQueryDb() {
        return enableQueryDb;
    }

    public final boolean getEnableUploadAfterExt() {
        return enableUploadAfterExt;
    }

    public final boolean getEnableUploadAfterQueryDb() {
        return enableUploadAfterQueryDb;
    }

    public final boolean getEnableUploadToServer() {
        return enableUploadToServer;
    }

    public final List<String> getGroupOff() {
        return groupOff;
    }

    public final List<String> getGroupOn() {
        return groupOn;
    }

    public final int getQueryDbIntervalHour() {
        return queryDbIntervalHour;
    }

    public final int getQueryPageSize() {
        return queryPageSize;
    }

    public final int getQueryRetryCount() {
        return queryRetryCount;
    }

    public final int getUploadGroupIntervalHour() {
        return uploadGroupIntervalHour;
    }

    public final IncentiveChatCircleGroupConfig getValue() {
        return value;
    }

    static {
        IncentiveChatCircleGroupConfig incentiveChatCircleGroupConfig = new IncentiveChatCircleGroupConfig(true, true, CollectionsKt__CollectionsJVMKt.listOf("boat_on"), CollectionsKt__CollectionsJVMKt.listOf("boat_off"), 24, 24, true, true, false, 50, 3, true, true);
        DEFAULT = incentiveChatCircleGroupConfig;
        try {
            IncentiveChatCircleGroupConfig incentiveChatCircleGroupConfig2 = (IncentiveChatCircleGroupConfig) SettingsManager.getInstance().getValueSafely("incentive_chat_circle_group_settings", IncentiveChatCircleGroupConfig.class, incentiveChatCircleGroupConfig);
            if (incentiveChatCircleGroupConfig2 != null) {
                incentiveChatCircleGroupConfig = incentiveChatCircleGroupConfig2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.gr.set1.IncentiveChatCircleGroupSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            incentiveChatCircleGroupConfig = DEFAULT;
        }
        value = incentiveChatCircleGroupConfig;
        enable = incentiveChatCircleGroupConfig.getEnable();
        enableQueryDb = incentiveChatCircleGroupConfig.getEnableQueryDb();
        groupOn = incentiveChatCircleGroupConfig.getGroupOn();
        groupOff = incentiveChatCircleGroupConfig.getGroupOff();
        queryDbIntervalHour = incentiveChatCircleGroupConfig.getQueryDbIntervalHour();
        uploadGroupIntervalHour = incentiveChatCircleGroupConfig.getUploadGroupIntervalHour();
        enableUploadToServer = incentiveChatCircleGroupConfig.getEnableUploadToServer();
        enableUploadAfterQueryDb = incentiveChatCircleGroupConfig.getEnableUploadAfterQueryDb();
        enableUploadAfterExt = incentiveChatCircleGroupConfig.getEnableUploadAfterExt();
        queryPageSize = incentiveChatCircleGroupConfig.getQueryPageSize();
        queryRetryCount = incentiveChatCircleGroupConfig.getQueryRetryCount();
        enableCheckGroup = incentiveChatCircleGroupConfig.getEnableCheckGroup();
        enableCheckGroupOnSetting = incentiveChatCircleGroupConfig.getEnableCheckGroupOnSetting();
    }
}
