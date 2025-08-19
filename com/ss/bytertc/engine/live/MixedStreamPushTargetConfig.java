package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public class MixedStreamPushTargetConfig {
    public String pushCDNURL;
    public MixedStreamPushTargetType pushTargetType;
    public String pushWTNStreamID;

    public String getMixedStreamPushTargetTypePushCDNURL() {
        String str = this.pushCDNURL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public int getMixedStreamPushTargetTypePushTargetType() {
        return this.pushTargetType.value();
    }

    public String getMixedStreamPushTargetTypePushWTNStreamID() {
        String str = this.pushWTNStreamID;
        if (str == null) {
            return "";
        }
        return str;
    }

    public MixedStreamPushTargetConfig() {
        this.pushTargetType = MixedStreamPushTargetType.PUSH_TO_CDN;
        this.pushCDNURL = "";
        this.pushWTNStreamID = "";
    }

    public MixedStreamPushTargetConfig(MixedStreamPushTargetType mixedStreamPushTargetType, String str, String str2) {
        this.pushTargetType = mixedStreamPushTargetType;
        this.pushCDNURL = str;
        this.pushWTNStreamID = str2;
    }
}
