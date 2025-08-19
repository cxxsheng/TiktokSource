package com.bytedance.ott.cast.entity.utils.context;

/* loaded from: classes50.dex */
public final class SettingContext {
    public static final SettingContext INSTANCE = new SettingContext();
    public static SettingContextListener LIZ;

    public final int bdleEncryptMode() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.bdleEncryptMode();
        }
        return 0;
    }

    public final boolean enableBdle() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableBdle();
        }
        return false;
    }

    public final boolean enableBdlePlayOpt() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.bdlePlayOpt();
        }
        return false;
    }

    public final boolean enableCallbackCompleteOnStop() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableCallbackCompleteOnStop();
        }
        return true;
    }

    public final boolean enableCastInner() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableCastInner();
        }
        return false;
    }

    public final boolean enableCastJudgeHotspot() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableCastJudgeHotspot();
        }
        return false;
    }

    public final boolean enableCastNewUi() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableCastNewUi();
        }
        return false;
    }

    public final boolean enableCastStopPosition() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableCastStopPosition();
        }
        return false;
    }

    public final boolean enableChanghongVendor() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableChanghongVendor();
        }
        return false;
    }

    public final boolean enableDangbeiVendor() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableDangbeiVendor();
        }
        return false;
    }

    public final boolean enableHisenseVendor() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableHisenseVendor();
        }
        return false;
    }

    public final boolean enableIgnoreWifiDisconnect() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableIgnoreWifiDisconnect();
        }
        return false;
    }

    public final boolean enableMergeDeviceOptimize() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableMergeDeviceOptimize();
        }
        return true;
    }

    public final boolean enableVendorDLNA() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.enableVendorDLNA();
        }
        return false;
    }

    public final int firstQueryDelayTime() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.firstQueryDelayTime();
        }
        return 0;
    }

    public final boolean isSupportDlnaCustomized() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.isSupportDlnaCustomized();
        }
        return false;
    }

    public final boolean isWeaken() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.isWeaken();
        }
        return false;
    }

    public final double queryIntervalOptimize() {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.queryIntervalOptimize();
        }
        return 0.0d;
    }

    public final void setListener(SettingContextListener settingContextListener) {
        LIZ = settingContextListener;
    }

    public final boolean isOfficialDevice(String str) {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.isOfficialDevice(str);
        }
        return false;
    }

    public final boolean isCastingDevice(String str, String str2, Integer num) {
        SettingContextListener settingContextListener = LIZ;
        if (settingContextListener != null) {
            return settingContextListener.isCastingDevice(str, str2, num);
        }
        return false;
    }
}
