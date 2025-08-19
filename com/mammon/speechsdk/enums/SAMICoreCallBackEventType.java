package com.mammon.speechsdk.enums;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;

/* loaded from: classes50.dex */
public enum SAMICoreCallBackEventType {
    ASR_Started(5),
    ASR_GetResulted(6),
    ASR_Finished(7),
    ASR_Failed(8),
    ASR_WebSocketStateChanged(9),
    TaskStarted(CameraPositionSearchWaitTime.DEFAULT),
    TaskFinished(201),
    TaskFailed(202),
    GetResulted(203),
    SessionStarted(204),
    SessionFinished(205),
    SessionCanceled(206),
    SessionFailed(207),
    TaskResponse(208),
    ASRResponse(209),
    ASREnded(210),
    ChatResponse(211),
    ChatEnded(212),
    TTSSentenceStart(213),
    TTSResponse(214),
    TTSSentenceEnd(215),
    TTSEnded(216),
    WebSocketStateChanged(217),
    CallDisConnectedWithRetry(218),
    RequestRetried(219),
    ASRInfo(220),
    BSResponse(221),
    BotTriggered(222),
    AudioUploadEnded(223),
    SpeechStarted(224),
    SpeechEnded(225),
    PlayerStarted(226),
    PlayerStopped(227),
    VuiReset(300);

    public static final HashMap<Integer, SAMICoreCallBackEventType> intToEnumMap = new HashMap<>();
    public int value;

    public int getValue() {
        return this.value;
    }

    static {
        for (SAMICoreCallBackEventType sAMICoreCallBackEventType : values()) {
            intToEnumMap.put(Integer.valueOf(sAMICoreCallBackEventType.getValue()), sAMICoreCallBackEventType);
        }
    }

    public static SAMICoreCallBackEventType fromInt(int i) {
        return intToEnumMap.get(Integer.valueOf(i));
    }

    SAMICoreCallBackEventType(int i) {
        this.value = i;
    }
}
