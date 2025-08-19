package com.mammon.audiosdk.structures;

import com.mammon.audiosdk.enums.SAMICoreTokenType;

/* loaded from: classes20.dex */
public class SAMICoreMultiSpeakerEmbeddingContextCreateParameter {
    public String appKey;
    public String audioUrl;
    public int channel;
    public int connect_timeout;
    public int enable_net_transport_compress;
    public String extra;
    public String format;
    public String header;
    public String protoVersion;
    public int sampleRate;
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
