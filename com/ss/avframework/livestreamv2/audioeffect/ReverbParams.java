package com.ss.avframework.livestreamv2.audioeffect;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public class ReverbParams {
    public float dryGainDB;
    public boolean dryOnly;
    public int weightId;
    public float wetGainDB;
    public boolean wetOnly;
    public boolean enable = true;
    public float roomSize = 0.6f;
    public float hfDamping = 0.5f;
    public float stereoDepth = 1.0f;
    public float dry = 0.5f;
    public float wet = 0.5f;

    public ReverbParams copy() {
        ReverbParams reverbParams = new ReverbParams();
        reverbParams.enable = this.enable;
        reverbParams.roomSize = this.roomSize;
        reverbParams.hfDamping = this.hfDamping;
        reverbParams.stereoDepth = this.stereoDepth;
        reverbParams.dry = this.dry;
        reverbParams.wet = this.wet;
        reverbParams.dryGainDB = this.dryGainDB;
        reverbParams.wetGainDB = this.wetGainDB;
        reverbParams.dryOnly = this.dryOnly;
        reverbParams.wetOnly = this.wetOnly;
        reverbParams.weightId = this.weightId;
        return reverbParams;
    }

    public String getParamsAsString() {
        return (this.enable ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + this.roomSize + Constants.ACCEPT_TIME_SEPARATOR_SP + this.hfDamping + Constants.ACCEPT_TIME_SEPARATOR_SP + this.stereoDepth + Constants.ACCEPT_TIME_SEPARATOR_SP + this.dry + Constants.ACCEPT_TIME_SEPARATOR_SP + this.wet + Constants.ACCEPT_TIME_SEPARATOR_SP + this.dryGainDB + Constants.ACCEPT_TIME_SEPARATOR_SP + this.wetGainDB + Constants.ACCEPT_TIME_SEPARATOR_SP + (this.dryOnly ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + (this.wetOnly ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + this.weightId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReverbParams{enable=");
        sb.append(this.enable);
        sb.append(", roomSize=");
        sb.append(this.roomSize);
        sb.append(", hfDamping=");
        sb.append(this.hfDamping);
        sb.append(", stereoDepth=");
        sb.append(this.stereoDepth);
        sb.append(", dry=");
        sb.append(this.dry);
        sb.append(", wet=");
        sb.append(this.wet);
        sb.append(", dryGainDB=");
        sb.append(this.dryGainDB);
        sb.append(", wetGainDB=");
        sb.append(this.wetGainDB);
        sb.append(", dryOnly=");
        sb.append(this.dryOnly);
        sb.append(", wetOnly=");
        sb.append(this.wetOnly);
        sb.append(", weightId=");
        sb.append(this.weightId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static class Presets {
        public static final ReverbParams CRISTAL;
        public static final ReverbParams KTV;
        public static final ReverbParams NONE;
        public static final ReverbParams POP;
        public static final ReverbParams ROCK;

        static {
            ReverbParams reverbParams = new ReverbParams();
            NONE = reverbParams;
            ReverbParams reverbParams2 = new ReverbParams();
            KTV = reverbParams2;
            ReverbParams reverbParams3 = new ReverbParams();
            CRISTAL = reverbParams3;
            ReverbParams reverbParams4 = new ReverbParams();
            POP = reverbParams4;
            ReverbParams reverbParams5 = new ReverbParams();
            ROCK = reverbParams5;
            reverbParams.enable = false;
            reverbParams2.roomSize = 0.71f;
            reverbParams2.hfDamping = 0.23f;
            reverbParams2.stereoDepth = 0.7f;
            reverbParams2.dry = 2.0f;
            reverbParams2.wet = 0.66f;
            reverbParams2.dryGainDB = 0.0f;
            reverbParams2.wetGainDB = 0.0f;
            reverbParams2.dryOnly = false;
            reverbParams2.wetOnly = false;
            reverbParams2.weightId = 2;
            reverbParams4.roomSize = 0.47f;
            reverbParams4.hfDamping = 0.3f;
            reverbParams4.stereoDepth = 0.6f;
            reverbParams4.dry = 2.0f;
            reverbParams4.wet = 0.51f;
            reverbParams4.dryGainDB = 0.0f;
            reverbParams4.wetGainDB = 0.0f;
            reverbParams4.dryOnly = false;
            reverbParams4.wetOnly = false;
            reverbParams4.weightId = 0;
            reverbParams5.roomSize = 0.9f;
            reverbParams5.hfDamping = 0.14f;
            reverbParams5.stereoDepth = 0.79f;
            reverbParams5.dry = 2.0f;
            reverbParams5.wet = 0.65f;
            reverbParams5.dryGainDB = 0.0f;
            reverbParams5.wetGainDB = 0.0f;
            reverbParams5.dryOnly = false;
            reverbParams5.wetOnly = false;
            reverbParams5.weightId = 4;
            reverbParams3.roomSize = 1.35f;
            reverbParams3.hfDamping = 0.18f;
            reverbParams3.stereoDepth = 0.74f;
            reverbParams3.dry = 1.51f;
            reverbParams3.wet = 0.48f;
            reverbParams3.dryGainDB = -1.0f;
            reverbParams3.wetGainDB = 2.0f;
            reverbParams3.dryOnly = false;
            reverbParams3.wetOnly = false;
            reverbParams3.weightId = 4;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ReverbParams)) {
            return false;
        }
        ReverbParams reverbParams = (ReverbParams) obj;
        if (this.roomSize != reverbParams.roomSize || this.hfDamping != reverbParams.hfDamping || this.stereoDepth != reverbParams.stereoDepth || this.dry != reverbParams.dry || this.wet != reverbParams.wet || this.dryGainDB != reverbParams.dryGainDB || this.wetGainDB != reverbParams.wetGainDB || this.dryOnly != reverbParams.dryOnly || this.wetOnly != reverbParams.wetOnly || this.weightId != reverbParams.weightId || this.enable != reverbParams.enable) {
            return false;
        }
        return true;
    }

    public static ReverbParams fromString(String str) {
        boolean z;
        boolean z2;
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        try {
            ReverbParams reverbParams = new ReverbParams();
            boolean z3 = false;
            if (Integer.parseInt(strArrSplit[0]) == 1) {
                z = true;
            } else {
                z = false;
            }
            reverbParams.enable = z;
            reverbParams.roomSize = Float.parseFloat(strArrSplit[1]);
            reverbParams.hfDamping = Float.parseFloat(strArrSplit[2]);
            reverbParams.stereoDepth = Float.parseFloat(strArrSplit[3]);
            reverbParams.dry = Float.parseFloat(strArrSplit[4]);
            reverbParams.wet = Float.parseFloat(strArrSplit[5]);
            reverbParams.dryGainDB = Float.parseFloat(strArrSplit[6]);
            reverbParams.wetGainDB = Float.parseFloat(strArrSplit[7]);
            if (Integer.parseInt(strArrSplit[8]) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            reverbParams.dryOnly = z2;
            if (Integer.parseInt(strArrSplit[9]) == 1) {
                z3 = true;
            }
            reverbParams.wetOnly = z3;
            reverbParams.weightId = Integer.parseInt(strArrSplit[10]);
            return reverbParams;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.aud1.ReverbParams", "fstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
