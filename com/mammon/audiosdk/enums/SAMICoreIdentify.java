package com.mammon.audiosdk.enums;

/* loaded from: classes27.dex */
public enum SAMICoreIdentify {
    SAMICoreIdentify_EngineExecutor_KWS(507),
    SAMICoreIdentify_EngineExecutor_AudioMetrics(508),
    SAMICoreIdentify_EngineExecutor_Common(512),
    SAMICoreIdentify_EngineExecutor_MultiLevel_Wakeup(515),
    SAMICoreIdentify_Non_Streaming_Wakeup(517),
    SAMICoreIdentify_Non_Streaming_Wakeup_With_Uploader(518),
    SAMICoreIdentify_EngineExecutor_CE_ASR_SYNC(555),
    SAMICoreIdentify_EngineExecutor_CE_ASR_ASYNC(556),
    SAMICoreIdentify_EngineExecutor_CE_VAD(557),
    SAMICoreIdentify_TTS_Online(601),
    SAMICoreIdentify_MultiSpeakerEmbedding_Online(615),
    SAMICoreIdentify_Streaming_ASR_Online(650),
    SAMICoreIdentify_Streaming_TTS_Online(651),
    SAMICoreIdentify_Streaming_Playing_TTS_Online(652),
    SAMICoreIdentify_Streaming_ASR_Async_Online(653),
    SAMICoreIdentify_Streaming_VC_Online(654),
    SAMICoreIdentify_Bidirectional_TTS_Online(655),
    SAMICoreIdentify_Voice_Assistant_Online(656),
    SAMICoreIdentify_Voice_Assistant_TimeStretcher(657),
    SAMICoreIdentify_Voice_Assistant_TimeStretcher_Finer(658),
    SAMICoreIdentify_Voice_Assistant_Online_V2(659),
    SAMICoreIdentify_RealtimeCall_Aec(660),
    SAMICoreIdentify_Offline_Full_Duplex(661),
    SAMICoreIdentify_Streaming_ASR_Online_V2(670),
    SAMICoreIdentify_Audio_Encode(800),
    SAMICoreIdentify_AISTunnel(9100),
    SAMICoreIdentify_AISAbility(9101);

    public int value;

    public int getValue() {
        return this.value;
    }

    SAMICoreIdentify(int i) {
        this.value = i;
    }
}
