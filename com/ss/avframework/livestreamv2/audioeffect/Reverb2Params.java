package com.ss.avframework.livestreamv2.audioeffect;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes48.dex */
public class Reverb2Params {
    public float bassb;
    public float delay;
    public float dry;
    public float erefwet;
    public float erefwidth;
    public float ertolate;
    public float spin;
    public float wet;
    public float width;
    public boolean enableExciter = true;
    public boolean enable = true;
    public int rate = 44100;
    public int oversamplefactor = 1;
    public float ereffactor = 1.0f;
    public float wander = 0.1f;
    public float inputlpf = 18000.0f;
    public float basslpf = 1050.0f;
    public float damplpf = 18000.0f;
    public float outputlpf = 18000.0f;
    public float rt60 = 0.1f;

    public Reverb2Params copy() {
        return fromString(getParamsAsString());
    }

    public String getParamsAsString() {
        return (this.enableExciter ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + (this.enable ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + this.rate + Constants.ACCEPT_TIME_SEPARATOR_SP + this.oversamplefactor + Constants.ACCEPT_TIME_SEPARATOR_SP + this.ertolate + Constants.ACCEPT_TIME_SEPARATOR_SP + this.erefwet + Constants.ACCEPT_TIME_SEPARATOR_SP + this.dry + Constants.ACCEPT_TIME_SEPARATOR_SP + this.ereffactor + Constants.ACCEPT_TIME_SEPARATOR_SP + this.erefwidth + Constants.ACCEPT_TIME_SEPARATOR_SP + this.width + Constants.ACCEPT_TIME_SEPARATOR_SP + this.wet + Constants.ACCEPT_TIME_SEPARATOR_SP + this.wander + Constants.ACCEPT_TIME_SEPARATOR_SP + this.bassb + Constants.ACCEPT_TIME_SEPARATOR_SP + this.spin + Constants.ACCEPT_TIME_SEPARATOR_SP + this.inputlpf + Constants.ACCEPT_TIME_SEPARATOR_SP + this.basslpf + Constants.ACCEPT_TIME_SEPARATOR_SP + this.damplpf + Constants.ACCEPT_TIME_SEPARATOR_SP + this.outputlpf + Constants.ACCEPT_TIME_SEPARATOR_SP + this.rt60 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.delay;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reverb2Params{enableExciter=");
        sb.append(this.enableExciter);
        sb.append("enable=");
        sb.append(this.enable);
        sb.append("rate=");
        sb.append(this.rate);
        sb.append(", oversamplefactor=");
        sb.append(this.oversamplefactor);
        sb.append(", ertolate=");
        sb.append(this.ertolate);
        sb.append(", erefwet=");
        sb.append(this.erefwet);
        sb.append(", dry=");
        sb.append(this.dry);
        sb.append(", ereffactor=");
        sb.append(this.ereffactor);
        sb.append(", erefwidth=");
        sb.append(this.erefwidth);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", wet=");
        sb.append(this.wet);
        sb.append(", wander=");
        sb.append(this.wander);
        sb.append(", bassb=");
        sb.append(this.bassb);
        sb.append(", spin=");
        sb.append(this.spin);
        sb.append(", inputlpf=");
        sb.append(this.inputlpf);
        sb.append(", basslpf=");
        sb.append(this.basslpf);
        sb.append(", damplpf=");
        sb.append(this.damplpf);
        sb.append(", outputlpf=");
        sb.append(this.outputlpf);
        sb.append(", rt60=");
        sb.append(this.rt60);
        sb.append(", delay=");
        sb.append(this.delay);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static class Presets {
        public static final Reverb2Params CRISTAL;
        public static final Reverb2Params KTV;
        public static final Reverb2Params NONE;
        public static final Reverb2Params POP;
        public static final Reverb2Params ROCK;

        static {
            Reverb2Params reverb2Params = new Reverb2Params();
            NONE = reverb2Params;
            Reverb2Params reverb2Params2 = new Reverb2Params();
            KTV = reverb2Params2;
            Reverb2Params reverb2Params3 = new Reverb2Params();
            CRISTAL = reverb2Params3;
            Reverb2Params reverb2Params4 = new Reverb2Params();
            POP = reverb2Params4;
            Reverb2Params reverb2Params5 = new Reverb2Params();
            ROCK = reverb2Params5;
            reverb2Params.enable = false;
            reverb2Params4.rate = 44100;
            reverb2Params4.oversamplefactor = 2;
            reverb2Params4.ertolate = 0.25f;
            reverb2Params4.erefwet = -26.0f;
            reverb2Params4.dry = -10.0f;
            reverb2Params4.ereffactor = 0.9f;
            reverb2Params4.erefwidth = -0.68f;
            reverb2Params4.width = 0.22f;
            reverb2Params4.wet = -11.66f;
            reverb2Params4.wander = 0.18f;
            reverb2Params4.bassb = 0.07f;
            reverb2Params4.spin = 4.57f;
            reverb2Params4.inputlpf = 18000.0f;
            reverb2Params4.basslpf = 93.0f;
            reverb2Params4.damplpf = 14570.0f;
            reverb2Params4.outputlpf = 17140.0f;
            reverb2Params4.rt60 = 3.9999998f;
            reverb2Params4.delay = 0.19f;
            reverb2Params2.rate = 44100;
            reverb2Params2.oversamplefactor = 2;
            reverb2Params2.ertolate = 0.1f;
            reverb2Params2.erefwet = -28.0f;
            reverb2Params2.dry = -7.0f;
            reverb2Params2.ereffactor = 1.3199999f;
            reverb2Params2.erefwidth = 0.110000014f;
            reverb2Params2.width = 0.42f;
            reverb2Params2.wet = -15.0f;
            reverb2Params2.wander = 0.38f;
            reverb2Params2.bassb = 0.075f;
            reverb2Params2.spin = 7.3f;
            reverb2Params2.inputlpf = 9560.001f;
            reverb2Params2.basslpf = 136.0f;
            reverb2Params2.damplpf = 11690.0f;
            reverb2Params2.outputlpf = 7100.0f;
            reverb2Params2.rt60 = 3.9f;
            reverb2Params2.delay = -0.42000002f;
            reverb2Params5.rate = 44100;
            reverb2Params5.oversamplefactor = 2;
            reverb2Params5.ertolate = 0.0f;
            reverb2Params5.erefwet = -26.0f;
            reverb2Params5.dry = -8.0f;
            reverb2Params5.ereffactor = 1.36f;
            reverb2Params5.erefwidth = 1.0f;
            reverb2Params5.width = 0.81f;
            reverb2Params5.wet = -22.0f;
            reverb2Params5.wander = 0.495f;
            reverb2Params5.bassb = 0.02f;
            reverb2Params5.spin = 7.0f;
            reverb2Params5.inputlpf = 18000.0f;
            reverb2Params5.basslpf = 84.0f;
            reverb2Params5.damplpf = 18000.0f;
            reverb2Params5.outputlpf = 18000.0f;
            reverb2Params5.rt60 = 3.9f;
            reverb2Params5.delay = -0.00999999f;
            reverb2Params3.rate = 44100;
            reverb2Params3.oversamplefactor = 2;
            reverb2Params3.ertolate = 0.0f;
            reverb2Params3.erefwet = -42.0f;
            reverb2Params3.dry = -19.0f;
            reverb2Params3.ereffactor = 0.5f;
            reverb2Params3.erefwidth = 1.0f;
            reverb2Params3.width = 0.81f;
            reverb2Params3.wet = -12.0f;
            reverb2Params3.wander = 0.17f;
            reverb2Params3.bassb = 0.0f;
            reverb2Params3.spin = 0.0f;
            reverb2Params3.inputlpf = 5890.0f;
            reverb2Params3.basslpf = 143.0f;
            reverb2Params3.damplpf = 5690.0f;
            reverb2Params3.outputlpf = 7650.0f;
            reverb2Params3.rt60 = 3.6f;
            reverb2Params3.delay = 0.5f;
        }

        public static Reverb2Params fromValue(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return NONE;
                        }
                        return ROCK;
                    }
                    return POP;
                }
                return CRISTAL;
            }
            return KTV;
        }
    }

    public static Reverb2Params fromString(String str) {
        boolean z;
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        try {
            Reverb2Params reverb2Params = new Reverb2Params();
            boolean z2 = false;
            if (Integer.parseInt(strArrSplit[0]) == 1) {
                z = true;
            } else {
                z = false;
            }
            reverb2Params.enableExciter = z;
            if (Integer.parseInt(strArrSplit[1]) == 1) {
                z2 = true;
            }
            reverb2Params.enable = z2;
            reverb2Params.rate = Integer.parseInt(strArrSplit[2]);
            reverb2Params.oversamplefactor = Integer.parseInt(strArrSplit[3]);
            reverb2Params.ertolate = Float.parseFloat(strArrSplit[4]);
            reverb2Params.erefwet = Float.parseFloat(strArrSplit[5]);
            reverb2Params.dry = Float.parseFloat(strArrSplit[6]);
            reverb2Params.ereffactor = Float.parseFloat(strArrSplit[7]);
            reverb2Params.erefwidth = Float.parseFloat(strArrSplit[8]);
            reverb2Params.width = Float.parseFloat(strArrSplit[9]);
            reverb2Params.wet = Float.parseFloat(strArrSplit[10]);
            reverb2Params.wander = Float.parseFloat(strArrSplit[11]);
            reverb2Params.bassb = Float.parseFloat(strArrSplit[12]);
            reverb2Params.spin = Float.parseFloat(strArrSplit[13]);
            reverb2Params.inputlpf = Float.parseFloat(strArrSplit[14]);
            reverb2Params.basslpf = Float.parseFloat(strArrSplit[15]);
            reverb2Params.damplpf = Float.parseFloat(strArrSplit[16]);
            reverb2Params.outputlpf = Float.parseFloat(strArrSplit[17]);
            reverb2Params.rt60 = Float.parseFloat(strArrSplit[18]);
            reverb2Params.delay = Float.parseFloat(strArrSplit[19]);
            return reverb2Params;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.aud1.Reverb2Params", "fstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Reverb2Params reverb2Params = (Reverb2Params) obj;
        if (this.enableExciter == reverb2Params.enableExciter && this.enable == reverb2Params.enable && this.rate == reverb2Params.rate && this.oversamplefactor == reverb2Params.oversamplefactor && Float.compare(reverb2Params.ertolate, this.ertolate) == 0 && Float.compare(reverb2Params.erefwet, this.erefwet) == 0 && Float.compare(reverb2Params.dry, this.dry) == 0 && Float.compare(reverb2Params.ereffactor, this.ereffactor) == 0 && Float.compare(reverb2Params.erefwidth, this.erefwidth) == 0 && Float.compare(reverb2Params.width, this.width) == 0 && Float.compare(reverb2Params.wet, this.wet) == 0 && Float.compare(reverb2Params.wander, this.wander) == 0 && Float.compare(reverb2Params.bassb, this.bassb) == 0 && Float.compare(reverb2Params.spin, this.spin) == 0 && Float.compare(reverb2Params.inputlpf, this.inputlpf) == 0 && Float.compare(reverb2Params.basslpf, this.basslpf) == 0 && Float.compare(reverb2Params.damplpf, this.damplpf) == 0 && Float.compare(reverb2Params.outputlpf, this.outputlpf) == 0 && Float.compare(reverb2Params.rt60, this.rt60) == 0 && Float.compare(reverb2Params.delay, this.delay) == 0) {
            return true;
        }
        return false;
    }
}
