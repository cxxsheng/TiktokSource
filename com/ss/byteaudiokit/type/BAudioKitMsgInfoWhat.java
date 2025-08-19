package com.ss.byteaudiokit.type;

/* loaded from: classes42.dex */
public enum BAudioKitMsgInfoWhat {
    NONE(0),
    DUMP_EVENT_REPORT(1),
    ADM_BASE(5000),
    ADM_ROUTE_CHANGED(5001),
    ADM_RECORDING_START(5002),
    ADM_RECORDING_FIRST_CALLBACK(5003),
    ADM_RECORDING_NO_CALLBACK_ERROR(5004),
    ADM_RECORDING_STOP(5005),
    ADM_PLAYOUT_START(5006),
    ADM_PLAYOUT_STOP(5007),
    ADM_RECORDING_STREAM_ERROR(5008),
    ADM_RECORDING_SILENCE(5009),
    ADM_RECORD_DEVICE_RESTART_FAIL(5010),
    ADM_PLAYOUT_DEVICE_RESTART_FAIL(5011),
    ADM_USB_DEVICE_ADD(5013),
    ADM_USB_DEVICE_REMOVED(5014),
    ADM_AIR_PLAY_CONNECT(5015),
    ADM_AIR_PLAY_DISCONNECT(5016),
    ADM_PLAYOUT_NO_CALLBACK_ERROR(5017),
    ADM_INTERRUPTION_BEGIN(5018),
    ADM_INTERRUPTION_END(5019),
    ADM_EAR_MONITOR_UPDATE_REPORT(5020),
    ADM_SUPPORT_HARDWARE_EARBACK(5021),
    ADM_HARDWARE_EARBACK_RELEASED(5022),
    ADM_API_CALL_ENGINE(5029),
    ADM_API_CALL(5030),
    ADM_ANDROID_RECORD_CALLBACK(5031),
    ASM_BASE(6000),
    AUX_BASE(7000),
    PROCESSOR_BASE(8000),
    MISC_BASE(9000);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitMsgInfoWhat fromId(int i) {
        for (BAudioKitMsgInfoWhat bAudioKitMsgInfoWhat : values()) {
            if (bAudioKitMsgInfoWhat.value() == i) {
                return bAudioKitMsgInfoWhat;
            }
        }
        return NONE;
    }

    BAudioKitMsgInfoWhat(int i) {
        this.value = i;
    }
}
