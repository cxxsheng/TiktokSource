package com.bytedance.ott.cast.entity.utils.context;

/* loaded from: classes50.dex */
public interface SettingContextListener {
    int bdleEncryptMode();

    boolean bdlePlayOpt();

    boolean enableBdle();

    boolean enableCallbackCompleteOnStop();

    boolean enableCastInner();

    boolean enableCastJudgeHotspot();

    boolean enableCastNewUi();

    boolean enableCastStopPosition();

    boolean enableChanghongVendor();

    boolean enableDangbeiVendor();

    boolean enableHisenseVendor();

    boolean enableIgnoreWifiDisconnect();

    boolean enableMergeDeviceOptimize();

    boolean enableVendorDLNA();

    int firstQueryDelayTime();

    String getOfficialDeviceName();

    boolean isCastingDevice(String str, String str2, Integer num);

    boolean isOfficialDevice(String str);

    boolean isSupportDlnaCustomized();

    boolean isWeaken();

    double queryIntervalOptimize();
}
