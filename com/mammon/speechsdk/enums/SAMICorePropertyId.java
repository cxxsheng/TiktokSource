package com.mammon.speechsdk.enums;

import java.util.HashMap;

/* loaded from: classes47.dex */
public enum SAMICorePropertyId {
    SAMICorePropertyID_Base_UNKNOWN(1),
    SAMICorePropertyId_ASR_Online_Reset_Recognition(1700),
    SAMICorePropertyId_ASR_Online_Force_Finish(1704),
    SAMICorePropertyId_ASR_Online_Start_Connect(1705),
    SAMICorePropertyId_ASR_Online_Wait_Stop(1709),
    SAMICorePropertyId_Voice_Assistant(2200),
    SAMICorePropertyId_Voice_Assistant_Set_Asr_Param(2201),
    SAMICorePropertyId_Voice_Assistant_Set_Tts_Param(2202),
    SAMICorePropertyId_Voice_Assistant_Start_Ws_Connect(2203),
    SAMICorePropertyId_Voice_Assistant_Stop_Ws_Connect(2204),
    SAMICorePropertyId_Voice_Assistant_Start_Task(2205),
    SAMICorePropertyId_Voice_Assistant_Finish_Task(2206),
    SAMICorePropertyId_Voice_Assistant_Start_Session(2207),
    SAMICorePropertyId_Voice_Assistant_Finish_Session(2208),
    SAMICorePropertyId_Voice_Assistant_Cancel_Session(2209),
    SAMICorePropertyId_Voice_Assistant_Cancel_Speech(2210),
    SAMICorePropertyId_Voice_Assistant_End_Asr(2211),
    SAMICorePropertyId_Voice_Assistant_Start_Tts(2212),
    SAMICorePropertyId_Voice_Assistant_Set_Aec_Param(2213),
    SAMICorePropertyId_Voice_Assistant_Interrupt_Call(2214),
    SAMICorePropertyId_Voice_Assistant_Pause_Call(2215),
    SAMICorePropertyId_Voice_Assistant_Continue_Call(2216),
    SAMICore_PropertyId_Voice_Assistant_Reconnect_Call(2217),
    SAMICore_PropertyId_Voice_Assistant_Mock_Stop_Ws_Connect(2218),
    SAMICorePropertyId_Voice_Assistant_Trigger_Bot(2219),
    SAMICorePropertyId_Voice_Assistant_Abort_Asr(2220),
    SAMICorePropertyId_Voice_Assistant_BidirectionalTTS_EndTTS(2224),
    SAMICorePropertyId_Voice_Assistant_Create_Session(2226),
    SAMICorePropertyId_Voice_Assistant_Remove_Session(2227),
    SAMICorePropertyId_Voice_Assistant_Update_UI_Context(2229),
    SAMICorePropertyId_Voice_Assistant_Upload_Info(2230),
    SAMICorePropertyId_Voice_Assistant_Trace_Span_Param(2231),
    SAMICorePropertyId_Voice_Assistant_Set_VAD_Info(2232),
    SAMICorePropertyId_Voice_Assistant_Set_Player_Status(2233),
    SAMICorePropertyId_Voice_Assistant_Request_Chat(2234),
    SAMICorePropertyId_Voice_Assistant_Mute_Call(2235),
    SAMICorePropertyId_Voice_Assistant_Unmute_Call(2236),
    SAMICorePropertyId_Voice_Assistant_Set_Loudness_Strategy_Param(2237),
    SAMICorePropertyId_PostProcess_Loudness_Strategy_Param(2237),
    SAMICorePropertyId_ASR_Online_Reset_Recognition_V2(2600),
    SAMICorePropertyId_ASR_Online_Force_Finish_V2(2601),
    SAMICorePropertyId_ASR_Online_Wait_Stop_V2(2602);

    public static final HashMap<Integer, SAMICorePropertyId> intToEnumMap = new HashMap<>();
    public int value;

    public int getValue() {
        return this.value;
    }

    static {
        for (SAMICorePropertyId sAMICorePropertyId : values()) {
            intToEnumMap.put(Integer.valueOf(sAMICorePropertyId.getValue()), sAMICorePropertyId);
        }
    }

    public static SAMICorePropertyId fromInt(int i) {
        return intToEnumMap.get(Integer.valueOf(i));
    }

    SAMICorePropertyId(int i) {
        this.value = i;
    }
}
