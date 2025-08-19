package com.mammon.speechsdk.structures;

import com.mammon.speechsdk.enums.SAMICoreTokenType;

/* loaded from: classes20.dex */
public class SAMICoreVoiceAssistantContextCreateParameter {
    public String appKey;
    public String businessInfo;
    public String connectPoolBusiness;
    public int connectTimeout;
    public String dumpDir;
    public boolean enableConnectPool;
    public boolean enableFrontier;
    public boolean enableHostTransport;
    public boolean enableTransferRetry;
    public String header;
    public int pingPongInterval;
    public String protoVersion;
    public int retryPingPongTimeout;
    public int[] retryTimeArray;
    public int sendBufferSize;
    public String taskId;
    public String token;
    public SAMICoreTokenType tokenType;
    public String url;

    public int getTokenType() {
        SAMICoreTokenType sAMICoreTokenType = this.tokenType;
        if (sAMICoreTokenType != null) {
            return sAMICoreTokenType.getValue();
        }
        return SAMICoreTokenType.TOKEN_TO_B.getValue();
    }

    public void setTokenType(int i) {
        this.tokenType = SAMICoreTokenType.fromInt(i);
    }
}
