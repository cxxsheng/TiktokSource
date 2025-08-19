package com.ss.byteaudiokit.type;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes13.dex */
public enum BAudioKitAudioDeviceStage {
    UNKNOWN(-1),
    INIT(1),
    SET(2),
    INITIALIZE(3),
    START(4),
    STOP(5),
    TERMINATE(6),
    GET_DEVICE_NUMBER(7),
    GET_DEVICE_NAME(8),
    GET_MUTE_CAPABILITY(9),
    SET_MUTE(10),
    GET_MUTE(11),
    GET_VOLUME_CAPABILITY(12),
    SET_VOLUME(13),
    GET_VOLUME(14),
    GET_DEFAULT_DEVICE(15),
    START_BEGIN(16),
    STOP_BEGIN(17),
    ROUTE_CHANGED(19),
    INTERRUPTION_BEGIN(20),
    INTERRUPTION_END(21),
    MEDIASERVER_TERMINATED(22),
    MEDIASERVER_RESET(23),
    RESTART(24),
    SCREEN_CAPTURE_DID_CHANGE(25),
    INPUT_STREAM_FIRST_FRAME_RECORDED(26),
    INPUT_STREAM_FIRST_FRAME_ENCODED(27),
    INPUT_STREAM_ENCODE_FAILED(28),
    OUTPUT_STREAM_FIRST_FRAME_DECODED(29),
    SYSTEM_DEFAULT_CHANGED(30),
    DEVICE_ADD(31),
    DEVICE_REMOVE(32),
    DEVICE_VOLUME_CHANGED(33),
    SYSTEM_API_EVENT_REPORT_TIMEOUT(34),
    IOS_SET_CONFIGURATION(35),
    IOS_OVERRIDE_OUTPUT(36),
    IOS_DEACTIVE(37),
    LINUX_PORT_EVENT(38),
    SET_MICROPHONE_BOOST(39),
    GET_MICROPHONE_BOOST(40),
    UPDATE_EAR_MONITOR(41),
    DEVICE_RUNNING(100),
    SIGNAL_RUNNING(CameraPositionSearchWaitTime.DEFAULT);

    public int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDeviceStage fromId(int i) {
        for (BAudioKitAudioDeviceStage bAudioKitAudioDeviceStage : values()) {
            if (bAudioKitAudioDeviceStage.value() == i) {
                return bAudioKitAudioDeviceStage;
            }
        }
        return UNKNOWN;
    }

    BAudioKitAudioDeviceStage(int i) {
        this.value = i;
    }
}
