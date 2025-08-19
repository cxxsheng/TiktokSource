package com.ss.byteaudiokit.type;

import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceType;

/* loaded from: classes13.dex */
public class BAudioKitEventInfo {
    public String callParameters;
    public String deviceId;
    public String deviceName;
    public String devicePid;
    public BAudioKitAudioDeviceType deviceType;
    public String deviceVid;
    public int elapse;
    public BAudioKitErrorCode errorCode;
    public String eventSessionId;
    public String location;
    public String mediaMode;
    public String scenario;
    public BAudioKitAudioDeviceStage stage;
    public int systemErrorCode;
    public String verbose;

    public static BAudioKitEventInfo createAudioKitEventInfo(int i, int i2, int i3, String str) {
        BAudioKitEventInfo bAudioKitEventInfo = new BAudioKitEventInfo();
        bAudioKitEventInfo.stage = BAudioKitAudioDeviceStage.fromId(i);
        bAudioKitEventInfo.deviceType = BAudioKitAudioDeviceType.fromId(i2);
        bAudioKitEventInfo.errorCode = BAudioKitErrorCode.fromId(i3);
        bAudioKitEventInfo.callParameters = str;
        return bAudioKitEventInfo;
    }
}
