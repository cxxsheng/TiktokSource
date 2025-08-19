package com.mammon.audiosdk.session.task;

import com.GlobalProxyLancet;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.SAMICoreCallBackListener;
import com.mammon.audiosdk.SAMICoreHostCallBackListener;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.enums.SAMICoreTokenType;
import com.mammon.audiosdk.session.SpeechSessionManager;
import com.mammon.audiosdk.session.callback.ISpeechCallback;
import com.mammon.audiosdk.session.data.ASRParam;
import com.mammon.audiosdk.session.data.AudioConfig;
import com.mammon.audiosdk.session.data.AudioDataParam;
import com.mammon.audiosdk.session.data.EventDataParam;
import com.mammon.audiosdk.session.data.LoudnessStrategyParam;
import com.mammon.audiosdk.session.data.RealtimeCallTaskParam;
import com.mammon.audiosdk.session.data.SpeechReceiverCallbackParam;
import com.mammon.audiosdk.session.data.SpeechSenderCallbackParam;
import com.mammon.audiosdk.session.data.TTSParam;
import com.mammon.audiosdk.session.data.TriggerBotEventParam;
import com.mammon.audiosdk.structures.SAMICoreAsrContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.mammon.audiosdk.structures.SAMICoreServerEvent;
import com.mammon.audiosdk.structures.SAMICoreTtsContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreVoiceAssistantAudioData;
import com.mammon.audiosdk.structures.SAMICoreVoiceAssistantContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreVoiceAssistantLoudnessStrategyParameter;
import com.mammon.audiosdk.structures.SAMICoreVoiceAssistantPropertyParameter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class RealtimeCallTask implements ISpeechCallback {
    public RealtimeCallTaskParam mParam;
    public SAMICore mSamiCore;
    public SpeechSessionManager mSessionManager;
    public ISpeechCallback mUserCallback;

    private int destroySAMICoreHandle() {
        this.mSamiCore.SAMICoreDestroyHandle();
        return 0;
    }

    public void release() {
        stopNetConnect();
        destroySAMICoreHandle();
        this.mUserCallback = null;
        this.mSamiCore = null;
        this.mParam = null;
        this.mSessionManager = null;
    }

    private int stopNetConnect() {
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Stop_Ws_Connect;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Null;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int init() {
        SAMICoreCallback sAMICoreCallback = new SAMICoreCallback(this.mUserCallback);
        HostCallback hostCallback = new HostCallback(this.mUserCallback);
        SAMICore sAMICore = new SAMICore();
        this.mSamiCore = sAMICore;
        sAMICore.setListener(sAMICoreCallback);
        this.mSamiCore.setHostCallBackListener(hostCallback);
        this.mSamiCore.setEnableSyncInterface(true);
        int iCreateSAMICoreHandle = createSAMICoreHandle();
        if (iCreateSAMICoreHandle != 0) {
            return iCreateSAMICoreHandle;
        }
        return startNetConnect();
    }

    private int setAsrParam() {
        SAMICoreAsrContextCreateParameter sAMICoreAsrContextCreateParameter = new SAMICoreAsrContextCreateParameter();
        ASRParam aSRParam = this.mParam.asrParam;
        AudioConfig audioConfig = aSRParam.audioConfig;
        sAMICoreAsrContextCreateParameter.sampleRate = audioConfig.sampleRate;
        sAMICoreAsrContextCreateParameter.format = audioConfig.format;
        sAMICoreAsrContextCreateParameter.channel = audioConfig.channel;
        sAMICoreAsrContextCreateParameter.language = aSRParam.language;
        sAMICoreAsrContextCreateParameter.model = aSRParam.model;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Set_Asr_Param;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_WebSocket_Asr_Context_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreAsrContextCreateParameter[]{sAMICoreAsrContextCreateParameter};
        sAMICoreProperty.dataArrayLen = 1;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int setTtsParam() {
        SAMICoreTtsContextCreateParameter sAMICoreTtsContextCreateParameter = new SAMICoreTtsContextCreateParameter();
        TTSParam tTSParam = this.mParam.ttsParam;
        sAMICoreTtsContextCreateParameter.speaker = tTSParam.speaker;
        AudioConfig audioConfig = tTSParam.audioConfig;
        sAMICoreTtsContextCreateParameter.sampleRate = audioConfig.sampleRate;
        sAMICoreTtsContextCreateParameter.format = audioConfig.format;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Set_Tts_Param;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_WebSocket_Tts_Context_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreTtsContextCreateParameter[]{sAMICoreTtsContextCreateParameter};
        sAMICoreProperty.dataArrayLen = 1;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int startNetConnect() {
        SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter = new SAMICoreVoiceAssistantPropertyParameter();
        sAMICoreVoiceAssistantPropertyParameter.enableRealtimeVoiceCall = true;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Ws_Connect;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Property_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter};
        sAMICoreProperty.dataArrayLen = 1;
        this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
        return 0;
    }

    private int createSAMICoreHandle() {
        SAMICoreVoiceAssistantContextCreateParameter sAMICoreVoiceAssistantContextCreateParameter = new SAMICoreVoiceAssistantContextCreateParameter();
        sAMICoreVoiceAssistantContextCreateParameter.url = this.mSessionManager.getSessionManagerParam().url;
        sAMICoreVoiceAssistantContextCreateParameter.connectTimeout = this.mSessionManager.getSessionManagerParam().connectTimeout;
        sAMICoreVoiceAssistantContextCreateParameter.header = this.mSessionManager.getSessionManagerParam().header;
        int i = this.mSessionManager.getSessionManagerParam().transportType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        sAMICoreVoiceAssistantContextCreateParameter.enableConnectPool = true;
                        sAMICoreVoiceAssistantContextCreateParameter.enableFrontier = true;
                    }
                } else {
                    sAMICoreVoiceAssistantContextCreateParameter.enableConnectPool = true;
                }
            } else {
                sAMICoreVoiceAssistantContextCreateParameter.enableHostTransport = true;
            }
        } else {
            sAMICoreVoiceAssistantContextCreateParameter.enableFrontier = true;
        }
        RealtimeCallTaskParam realtimeCallTaskParam = this.mParam;
        sAMICoreVoiceAssistantContextCreateParameter.appKey = realtimeCallTaskParam.appKey;
        String str = realtimeCallTaskParam.token;
        sAMICoreVoiceAssistantContextCreateParameter.token = str;
        if (str != null) {
            sAMICoreVoiceAssistantContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_B;
        }
        sAMICoreVoiceAssistantContextCreateParameter.taskId = realtimeCallTaskParam.sessionId;
        sAMICoreVoiceAssistantContextCreateParameter.businessInfo = realtimeCallTaskParam.businessInfo;
        return this.mSamiCore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Voice_Assistant_Online, sAMICoreVoiceAssistantContextCreateParameter);
    }

    public static class HostCallback implements SAMICoreHostCallBackListener {
        public final ISpeechCallback userCallback;

        public HostCallback(ISpeechCallback iSpeechCallback) {
            this.userCallback = iSpeechCallback;
        }

        @Override // com.mammon.audiosdk.SAMICoreHostCallBackListener
        public void onSendToHost(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) {
            if (sAMICoreBlock.dataType == SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event) {
                SAMICoreServerEvent sAMICoreServerEvent = (SAMICoreServerEvent) sAMICoreBlock.audioData[0];
                SpeechSenderCallbackParam speechSenderCallbackParam = new SpeechSenderCallbackParam();
                speechSenderCallbackParam.event = sAMICoreServerEvent.event;
                speechSenderCallbackParam.meta = sAMICoreServerEvent.textMsg;
                speechSenderCallbackParam.data = sAMICoreServerEvent.binaryData;
                this.userCallback.onSenderCallback(speechSenderCallbackParam, sAMICoreBlock.userContext);
            }
        }
    }

    public static class SAMICoreCallback implements SAMICoreCallBackListener {
        public final ISpeechCallback userCallback;

        public SAMICoreCallback(ISpeechCallback iSpeechCallback) {
            this.userCallback = iSpeechCallback;
        }

        @Override // com.mammon.audiosdk.SAMICoreCallBackListener
        public void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) {
            SAMICoreDataType sAMICoreDataType = sAMICoreBlock.dataType;
            if (sAMICoreDataType == SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event) {
                SAMICoreServerEvent sAMICoreServerEvent = (SAMICoreServerEvent) sAMICoreBlock.audioData[0];
                if (this.userCallback != null) {
                    SpeechReceiverCallbackParam speechReceiverCallbackParam = new SpeechReceiverCallbackParam();
                    speechReceiverCallbackParam.event = sAMICoreServerEvent.event;
                    speechReceiverCallbackParam.statusCode = sAMICoreServerEvent.statusCode;
                    speechReceiverCallbackParam.statusText = sAMICoreServerEvent.statusText;
                    speechReceiverCallbackParam.taskId = sAMICoreServerEvent.taskId;
                    speechReceiverCallbackParam.messageId = sAMICoreServerEvent.messageId;
                    speechReceiverCallbackParam.sessionId = sAMICoreServerEvent.sessionId;
                    speechReceiverCallbackParam.meta = sAMICoreServerEvent.textMsg;
                    speechReceiverCallbackParam.data = sAMICoreServerEvent.binaryData;
                    this.userCallback.onReceiverCallback(speechReceiverCallbackParam, sAMICoreBlock.userContext);
                    return;
                }
                return;
            }
            if (sAMICoreDataType != SAMICoreDataType.SAMICoreDataType_WebSocket_Connection_Event) {
                return;
            }
        }
    }

    public int stop(Object obj) {
        sendFinishSession(obj);
        sendFinishTask(obj);
        return 0;
    }

    private int sendFinishTask(Object obj) {
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Finish_Task;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Null;
        sAMICoreProperty.userContext = obj;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int sendStartTask(Object obj) {
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Task;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Null;
        sAMICoreProperty.userContext = obj;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    public int start(Object obj) {
        int iSendStartTask = sendStartTask(obj);
        if (iSendStartTask != 0) {
            return iSendStartTask;
        }
        int asrParam = setAsrParam();
        if (asrParam != 0) {
            return asrParam;
        }
        int ttsParam = setTtsParam();
        if (ttsParam != 0) {
            return ttsParam;
        }
        return sendStartSession(obj);
    }

    private int sendFinishSession(Object obj) {
        SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter = new SAMICoreVoiceAssistantPropertyParameter();
        sAMICoreVoiceAssistantPropertyParameter.taskId = this.mParam.sessionId;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Finish_Session;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Property_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter};
        sAMICoreProperty.dataArrayLen = 1;
        sAMICoreProperty.userContext = obj;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int sendStartSession(Object obj) {
        SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter = new SAMICoreVoiceAssistantPropertyParameter();
        RealtimeCallTaskParam realtimeCallTaskParam = this.mParam;
        sAMICoreVoiceAssistantPropertyParameter.taskId = realtimeCallTaskParam.sessionId;
        sAMICoreVoiceAssistantPropertyParameter.enableAudioInput = true;
        sAMICoreVoiceAssistantPropertyParameter.enableTextReading = true;
        sAMICoreVoiceAssistantPropertyParameter.enableRealtimeVoiceCall = true;
        sAMICoreVoiceAssistantPropertyParameter.requestType = 1;
        sAMICoreVoiceAssistantPropertyParameter.interruptType = realtimeCallTaskParam.interruptType;
        sAMICoreVoiceAssistantPropertyParameter.business = realtimeCallTaskParam.businessType;
        sAMICoreVoiceAssistantPropertyParameter.chat = realtimeCallTaskParam.chat;
        sAMICoreVoiceAssistantPropertyParameter.trace = realtimeCallTaskParam.trace;
        sAMICoreVoiceAssistantPropertyParameter.sceneType = realtimeCallTaskParam.sceneType;
        sAMICoreVoiceAssistantPropertyParameter.extra = realtimeCallTaskParam.extra;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Session;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Property_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter};
        sAMICoreProperty.dataArrayLen = 1;
        sAMICoreProperty.userContext = obj;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    @Override // com.mammon.audiosdk.session.callback.ISpeechCallback
    public void onReceiverCallback(SpeechReceiverCallbackParam speechReceiverCallbackParam, Object obj) {
        ISpeechCallback iSpeechCallback = this.mUserCallback;
        if (iSpeechCallback != null) {
            iSpeechCallback.onReceiverCallback(speechReceiverCallbackParam, obj);
        }
    }

    @Override // com.mammon.audiosdk.session.callback.ISpeechCallback
    public void onSenderCallback(SpeechSenderCallbackParam speechSenderCallbackParam, Object obj) {
        ISpeechCallback iSpeechCallback = this.mUserCallback;
        if (iSpeechCallback != null) {
            iSpeechCallback.onSenderCallback(speechSenderCallbackParam, obj);
        }
    }

    public int processAudioReceived(AudioDataParam audioDataParam, Object obj) {
        return processSAMICoreAudioReceived(audioDataParam, obj);
    }

    public int processEventReceived(EventDataParam eventDataParam, Object obj) {
        return processSAMICoreEventReceived(eventDataParam, obj);
    }

    public int sendAudio(AudioDataParam audioDataParam, Object obj) {
        return sendAudioData(audioDataParam, obj);
    }

    public int sendEvent(EventDataParam eventDataParam, Object obj) {
        return sendSAMICoreEvent(eventDataParam, obj);
    }

    public int reset(RealtimeCallTaskParam realtimeCallTaskParam, Object obj) {
        this.mParam = realtimeCallTaskParam;
        sendFinishSession(obj);
        return sendStartSession(obj);
    }

    private int processSAMICoreEventReceived(EventDataParam eventDataParam, Object obj) {
        SAMICoreServerEvent sAMICoreServerEvent = new SAMICoreServerEvent();
        sAMICoreServerEvent.binaryData = eventDataParam.data;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Process_Server_Event;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event;
        sAMICoreProperty.dataObjectArray = new SAMICoreServerEvent[]{sAMICoreServerEvent};
        sAMICoreProperty.dataArrayLen = 1;
        sAMICoreProperty.userContext = obj;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int sendAudioData(AudioDataParam audioDataParam, Object obj) {
        if (audioDataParam == null) {
            return 100001;
        }
        SAMICoreVoiceAssistantAudioData sAMICoreVoiceAssistantAudioData = new SAMICoreVoiceAssistantAudioData();
        sAMICoreVoiceAssistantAudioData.taskId = this.mParam.sessionId;
        sAMICoreVoiceAssistantAudioData.data = audioDataParam.data;
        sAMICoreVoiceAssistantAudioData.refData = audioDataParam.refData;
        sAMICoreVoiceAssistantAudioData.extra = audioDataParam.payloadParam.extra;
        SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
        sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Audio_data;
        sAMICoreBlock.audioData = new SAMICoreVoiceAssistantAudioData[]{sAMICoreVoiceAssistantAudioData};
        sAMICoreBlock.numberAudioData = 1;
        sAMICoreBlock.userContext = obj;
        return this.mSamiCore.SAMICoreProcess(sAMICoreBlock, null);
    }

    private int processSAMICoreAudioReceived(AudioDataParam audioDataParam, Object obj) throws JSONException {
        System.currentTimeMillis();
        SAMICoreServerEvent sAMICoreServerEvent = new SAMICoreServerEvent();
        sAMICoreServerEvent.event = "TTSResponse";
        sAMICoreServerEvent.binaryData = audioDataParam.data;
        if (audioDataParam.payloadParam != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                String str = audioDataParam.payloadParam.extra;
                if (str != null) {
                    jSONObject.put(MiPushMessage.KEY_EXTRA, str);
                }
                sAMICoreServerEvent.textMsg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Process_Server_Event;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event;
        sAMICoreProperty.dataObjectArray = new SAMICoreServerEvent[]{sAMICoreServerEvent};
        sAMICoreProperty.dataArrayLen = 1;
        sAMICoreProperty.userContext = obj;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
    }

    private int sendSAMICoreEvent(EventDataParam eventDataParam, Object obj) {
        if (eventDataParam == null) {
            return 100001;
        }
        if (eventDataParam.dataType == 201) {
            Object obj2 = eventDataParam.eventParam;
            if (obj2 == null) {
                return 100001;
            }
            LoudnessStrategyParam loudnessStrategyParam = (LoudnessStrategyParam) obj2;
            SAMICoreVoiceAssistantLoudnessStrategyParameter sAMICoreVoiceAssistantLoudnessStrategyParameter = new SAMICoreVoiceAssistantLoudnessStrategyParameter();
            sAMICoreVoiceAssistantLoudnessStrategyParameter.metaData = loudnessStrategyParam.metaData;
            sAMICoreVoiceAssistantLoudnessStrategyParameter.loudNormAlgoType = loudnessStrategyParam.loudNormAlgoType;
            sAMICoreVoiceAssistantLoudnessStrategyParameter.deviceAiData = loudnessStrategyParam.deviceAiData;
            sAMICoreVoiceAssistantLoudnessStrategyParameter.audioDumpPath = loudnessStrategyParam.audioDumpPath;
            SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
            sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_LoudnessStrategy_Param;
            sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Set_Loudness_Strategy_Param;
            sAMICoreProperty.dataObjectArray = new SAMICoreVoiceAssistantLoudnessStrategyParameter[]{sAMICoreVoiceAssistantLoudnessStrategyParameter};
            sAMICoreProperty.dataArrayLen = 1;
            return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
        }
        SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter = new SAMICoreVoiceAssistantPropertyParameter();
        sAMICoreVoiceAssistantPropertyParameter.taskId = this.mParam.sessionId;
        SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
        sAMICoreProperty2.type = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Property_Param;
        sAMICoreProperty2.userContext = obj;
        switch (eventDataParam.dataType) {
            case 105:
                sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Interrupt_Call;
                break;
            case 106:
                sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Pause_Call;
                break;
            case 107:
                sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Continue_Call;
                break;
            case 108:
                sAMICoreProperty2.id = SAMICorePropertyId.SAMICore_PropertyId_Voice_Assistant_Reconnect_Call;
                break;
            case 109:
                sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Trigger_Bot;
                sAMICoreVoiceAssistantPropertyParameter.triggerType = ((TriggerBotEventParam) eventDataParam.eventParam).triggerBotType;
                break;
        }
        sAMICoreProperty2.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter};
        sAMICoreProperty2.dataArrayLen = 1;
        return this.mSamiCore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty2);
    }

    public RealtimeCallTask(RealtimeCallTaskParam realtimeCallTaskParam, ISpeechCallback iSpeechCallback, SpeechSessionManager speechSessionManager) {
        this.mUserCallback = iSpeechCallback;
        this.mParam = realtimeCallTaskParam;
        this.mSessionManager = speechSessionManager;
        init();
    }
}
