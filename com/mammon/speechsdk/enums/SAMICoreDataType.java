package com.mammon.speechsdk.enums;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.vivo.push.BuildConfig;
import java.util.HashMap;

/* loaded from: classes20.dex */
public enum SAMICoreDataType {
    SAMICoreDataType_Float(0),
    SAMICoreDataType_String(2),
    SAMICoreDataType_Null(5),
    SAMICoreDataType_AudioBuffer(50),
    SAMICoreDataType_TTS_Result(LivePhotoEditExperiments.DEFAULT),
    SAMICoreDataType_ASR_Result(503),
    SAMICoreDataType_AudioBin(BuildConfig.VERSION_CODE),
    SAMICoreDataType_WebSocket_Server_Event(600),
    SAMICoreDataType_WebSocket_Connection_Event(601),
    SAMICoreDataType_WebSocket_Asr(602),
    SAMICoreDataType_WebSocket_Tts(603),
    SAMICoreDataType_WebSocket_Asr_Context_Param(650),
    SAMICoreDataType_WebSocket_Tts_Context_Param(651),
    SAMICoreDataType_Voice_Assistant_Property_Param(652),
    SAMICoreDataType_Voice_Assistant_Audio_data(653),
    SAMICoreDataType_Voice_Assistant_Aec_Context_Param(654),
    SAMICoreDataType_Voice_Assistant_Text_data(655),
    SAMICoreDataType_Voice_Assistant_Trace_Span_Param(656),
    SAMICoreDataType_Voice_Assistant_LoudnessStrategy_Param(657),
    SAMICoreDataType_PostProcess_LoudnessStrategy_Param(657),
    SAMICore_DataType_TimeStretcher_ScaleInfo(800);

    public static final HashMap<Integer, SAMICoreDataType> intToEnumMap = new HashMap<>();
    public int value;

    public int getValue() {
        return this.value;
    }

    static {
        for (SAMICoreDataType sAMICoreDataType : values()) {
            intToEnumMap.put(Integer.valueOf(sAMICoreDataType.getValue()), sAMICoreDataType);
        }
    }

    public static SAMICoreDataType fromInt(int i) {
        return intToEnumMap.get(Integer.valueOf(i));
    }

    SAMICoreDataType(int i) {
        this.value = i;
    }
}
