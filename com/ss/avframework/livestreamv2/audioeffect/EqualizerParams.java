package com.ss.avframework.livestreamv2.audioeffect;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public class EqualizerParams implements Parcelable {
    public static final Parcelable.Creator<EqualizerParams> CREATOR = new Parcelable.Creator<EqualizerParams>() { // from class: com.ss.avframework.livestreamv2.audioeffect.EqualizerParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EqualizerParams[] newArray(int i) {
            return new EqualizerParams[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EqualizerParams createFromParcel(Parcel parcel) {
            return new EqualizerParams(parcel);
        }
    };
    public float amp1000;
    public float amp125;
    public float amp16000;
    public float amp2000;
    public float amp250;
    public float amp31;
    public float amp4000;
    public float amp500;
    public float amp63;
    public float amp8000;
    public float freqWidth1000;
    public float freqWidth125;
    public float freqWidth16000;
    public float freqWidth2000;
    public float freqWidth250;
    public float freqWidth31;
    public float freqWidth4000;
    public float freqWidth500;
    public float freqWidth63;
    public float freqWidth8000;
    public String name;
    public float preamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EqualizerParams copy() {
        return fromString(getParamsAsString());
    }

    public EqualizerParams() {
        this.name = "";
        this.preamp = 12.0f;
        this.freqWidth31 = 1.0f;
        this.freqWidth63 = 1.0f;
        this.freqWidth125 = 1.0f;
        this.freqWidth250 = 1.0f;
        this.freqWidth500 = 1.0f;
        this.freqWidth1000 = 1.0f;
        this.freqWidth2000 = 1.0f;
        this.freqWidth4000 = 1.0f;
        this.freqWidth8000 = 1.0f;
        this.freqWidth16000 = 1.0f;
    }

    public String getParamsAsString() {
        return this.name + Constants.ACCEPT_TIME_SEPARATOR_SP + this.preamp + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth31 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth63 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth125 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth250 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth500 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth1000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth2000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth4000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth8000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.freqWidth16000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp31 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp63 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp125 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp250 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp500 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp1000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp2000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp4000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp8000 + Constants.ACCEPT_TIME_SEPARATOR_SP + this.amp16000;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EqualizerParams{name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", preamp=");
        sb.append(this.preamp);
        sb.append(", amp31=");
        sb.append(this.amp31);
        sb.append(", amp63=");
        sb.append(this.amp63);
        sb.append(", amp125=");
        sb.append(this.amp125);
        sb.append(", amp250=");
        sb.append(this.amp250);
        sb.append(", amp500=");
        sb.append(this.amp500);
        sb.append(", amp1000=");
        sb.append(this.amp1000);
        sb.append(", amp2000=");
        sb.append(this.amp2000);
        sb.append(", amp4000=");
        sb.append(this.amp4000);
        sb.append(", amp8000=");
        sb.append(this.amp8000);
        sb.append(", amp16000=");
        sb.append(this.amp16000);
        sb.append(", freqWidth31=");
        sb.append(this.freqWidth31);
        sb.append(", freqWidth63=");
        sb.append(this.freqWidth63);
        sb.append(", freqWidth125=");
        sb.append(this.freqWidth125);
        sb.append(", freqWidth250=");
        sb.append(this.freqWidth250);
        sb.append(", freqWidth500=");
        sb.append(this.freqWidth500);
        sb.append(", freqWidth1000=");
        sb.append(this.freqWidth1000);
        sb.append(", freqWidth2000=");
        sb.append(this.freqWidth2000);
        sb.append(", freqWidth4000=");
        sb.append(this.freqWidth4000);
        sb.append(", freqWidth8000=");
        sb.append(this.freqWidth8000);
        sb.append(", freqWidth16000=");
        sb.append(this.freqWidth16000);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static class Presets {
        public static final EqualizerParams CLASSICAL;
        public static final EqualizerParams CLUB;
        public static final EqualizerParams DANCE;
        public static final EqualizerParams FLAT;
        public static final EqualizerParams FULLBASS;
        public static final EqualizerParams FULLBASSTREBLE;
        public static final EqualizerParams FULLTREBLE;
        public static final EqualizerParams HEADPHONES;
        public static final EqualizerParams LARGEHALL;
        public static final EqualizerParams LIVE;
        public static final EqualizerParams NONE = new EqualizerParams();
        public static final EqualizerParams PARTY;
        public static final EqualizerParams POP;
        public static final EqualizerParams ROCK;
        public static final EqualizerParams SOFT;

        static {
            float f = 12.0f;
            float f2 = 0.0f;
            FLAT = new EqualizerParams(f, f2, f2, f2, f2, f2, f2, f2, f2, f2, f2);
            float f3 = -7.2f;
            CLASSICAL = new EqualizerParams(f, f2, f2, f2, f2, f2, f2, f3, f3, f3, -9.6f);
            float f4 = 5.6f;
            CLUB = new EqualizerParams(6.0f, f2, f2, 8.0f, f4, f4, f4, 3.2f, f2, f2, f2);
            float f5 = 5.0f;
            float f6 = 9.6f;
            DANCE = new EqualizerParams(f5, f6, 7.2f, 2.4f, f2, f2, -5.6f, f3, f3, f2, f2);
            float f7 = -8.0f;
            float f8 = 1.6f;
            float f9 = -11.2f;
            FULLBASS = new EqualizerParams(f5, f7, f6, f6, f4, f8, -4.0f, f7, -10.4f, f9, f9);
            float f10 = 4.0f;
            float f11 = 11.2f;
            float f12 = 12.0f;
            FULLBASSTREBLE = new EqualizerParams(f10, 7.2f, f4, 0.0f, -7.2f, -4.8f, f8, 8.0f, f11, f12, f12);
            float f13 = -9.6f;
            float f14 = 16.0f;
            FULLTREBLE = new EqualizerParams(3.0f, f13, f13, f13, -4.0f, 2.4f, f11, f14, f14, f14, 16.8f);
            float f15 = 4.8f;
            float f16 = 5.6f;
            HEADPHONES = new EqualizerParams(f10, f15, 11.2f, f16, -3.2f, -2.4f, 1.6f, f15, 9.6f, 12.8f, 14.4f);
            float f17 = 10.4f;
            float f18 = 5.6f;
            float f19 = 0.0f;
            float f20 = -4.8f;
            LARGEHALL = new EqualizerParams(5.0f, f17, f17, f16, f16, f19, f20, f20, f20, f19, f19);
            float f21 = 4.0f;
            float f22 = 2.4f;
            LIVE = new EqualizerParams(7.0f, f20, f19, f21, f18, f18, f18, f21, f22, f22, f22);
            float f23 = 6.0f;
            float f24 = 7.2f;
            PARTY = new EqualizerParams(f23, f24, f24, f19, f19, f19, f19, f19, f19, f24, f24);
            float f25 = -1.6f;
            float f26 = 4.8f;
            float f27 = 8.0f;
            float f28 = -2.4f;
            POP = new EqualizerParams(f23, f25, f26, f24, f27, 5.6f, f19, f28, f28, f25, f25);
            float f29 = 5.0f;
            float f30 = 4.0f;
            float f31 = 11.2f;
            ROCK = new EqualizerParams(f29, f27, f26, -5.6f, -8.0f, -3.2f, f30, 8.8f, f31, f31, f31);
            float f32 = 0.0f;
            SOFT = new EqualizerParams(f29, 4.8f, 1.6f, f32, -2.4f, f32, f30, 8.0f, 9.6f, f31, 12.0f);
        }

        public static EqualizerParams fromValue(int i) {
            switch (i) {
                case 0:
                    return FLAT;
                case 1:
                    return CLASSICAL;
                case 2:
                    return CLUB;
                case 3:
                    return DANCE;
                case 4:
                    return FULLBASS;
                case 5:
                    return FULLBASSTREBLE;
                case 6:
                    return FULLTREBLE;
                case 7:
                    return HEADPHONES;
                case 8:
                    return LARGEHALL;
                case 9:
                    return LIVE;
                case 10:
                    return PARTY;
                case 11:
                    return POP;
                case 12:
                    return ROCK;
                case 13:
                    return SOFT;
                default:
                    return NONE;
            }
        }
    }

    public EqualizerParams(Parcel parcel) {
        this.name = "";
        this.preamp = 12.0f;
        this.freqWidth31 = 1.0f;
        this.freqWidth63 = 1.0f;
        this.freqWidth125 = 1.0f;
        this.freqWidth250 = 1.0f;
        this.freqWidth500 = 1.0f;
        this.freqWidth1000 = 1.0f;
        this.freqWidth2000 = 1.0f;
        this.freqWidth4000 = 1.0f;
        this.freqWidth8000 = 1.0f;
        this.freqWidth16000 = 1.0f;
        this.name = parcel.readString();
        this.preamp = parcel.readFloat();
        this.freqWidth31 = parcel.readFloat();
        this.freqWidth63 = parcel.readFloat();
        this.freqWidth125 = parcel.readFloat();
        this.freqWidth250 = parcel.readFloat();
        this.freqWidth500 = parcel.readFloat();
        this.freqWidth1000 = parcel.readFloat();
        this.freqWidth2000 = parcel.readFloat();
        this.freqWidth4000 = parcel.readFloat();
        this.freqWidth8000 = parcel.readFloat();
        this.freqWidth16000 = parcel.readFloat();
        this.amp31 = parcel.readFloat();
        this.amp63 = parcel.readFloat();
        this.amp125 = parcel.readFloat();
        this.amp250 = parcel.readFloat();
        this.amp500 = parcel.readFloat();
        this.amp1000 = parcel.readFloat();
        this.amp2000 = parcel.readFloat();
        this.amp4000 = parcel.readFloat();
        this.amp8000 = parcel.readFloat();
        this.amp16000 = parcel.readFloat();
    }

    public static EqualizerParams fromString(String str) {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        try {
            EqualizerParams equalizerParams = new EqualizerParams();
            equalizerParams.name = strArrSplit[0];
            equalizerParams.preamp = Float.parseFloat(strArrSplit[1]);
            equalizerParams.freqWidth31 = Float.parseFloat(strArrSplit[2]);
            equalizerParams.freqWidth63 = Float.parseFloat(strArrSplit[3]);
            equalizerParams.freqWidth125 = Float.parseFloat(strArrSplit[4]);
            equalizerParams.freqWidth250 = Float.parseFloat(strArrSplit[5]);
            equalizerParams.freqWidth500 = Float.parseFloat(strArrSplit[6]);
            equalizerParams.freqWidth1000 = Float.parseFloat(strArrSplit[7]);
            equalizerParams.freqWidth2000 = Float.parseFloat(strArrSplit[8]);
            equalizerParams.freqWidth4000 = Float.parseFloat(strArrSplit[9]);
            equalizerParams.freqWidth8000 = Float.parseFloat(strArrSplit[10]);
            equalizerParams.freqWidth16000 = Float.parseFloat(strArrSplit[11]);
            equalizerParams.amp31 = Float.parseFloat(strArrSplit[12]);
            equalizerParams.amp63 = Float.parseFloat(strArrSplit[13]);
            equalizerParams.amp125 = Float.parseFloat(strArrSplit[14]);
            equalizerParams.amp250 = Float.parseFloat(strArrSplit[15]);
            equalizerParams.amp500 = Float.parseFloat(strArrSplit[16]);
            equalizerParams.amp1000 = Float.parseFloat(strArrSplit[17]);
            equalizerParams.amp2000 = Float.parseFloat(strArrSplit[18]);
            equalizerParams.amp4000 = Float.parseFloat(strArrSplit[19]);
            equalizerParams.amp8000 = Float.parseFloat(strArrSplit[20]);
            equalizerParams.amp16000 = Float.parseFloat(strArrSplit[21]);
            return equalizerParams;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.aud1.EqualizerParams", "fstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeFloat(this.preamp);
        parcel.writeFloat(this.freqWidth31);
        parcel.writeFloat(this.freqWidth63);
        parcel.writeFloat(this.freqWidth125);
        parcel.writeFloat(this.freqWidth250);
        parcel.writeFloat(this.freqWidth500);
        parcel.writeFloat(this.freqWidth1000);
        parcel.writeFloat(this.freqWidth2000);
        parcel.writeFloat(this.freqWidth4000);
        parcel.writeFloat(this.freqWidth8000);
        parcel.writeFloat(this.freqWidth16000);
        parcel.writeFloat(this.amp31);
        parcel.writeFloat(this.amp63);
        parcel.writeFloat(this.amp125);
        parcel.writeFloat(this.amp250);
        parcel.writeFloat(this.amp500);
        parcel.writeFloat(this.amp1000);
        parcel.writeFloat(this.amp2000);
        parcel.writeFloat(this.amp4000);
        parcel.writeFloat(this.amp8000);
        parcel.writeFloat(this.amp16000);
    }

    public EqualizerParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        this.freqWidth31 = 1.0f;
        this.freqWidth63 = 1.0f;
        this.freqWidth125 = 1.0f;
        this.freqWidth250 = 1.0f;
        this.freqWidth500 = 1.0f;
        this.freqWidth1000 = 1.0f;
        this.freqWidth2000 = 1.0f;
        this.freqWidth4000 = 1.0f;
        this.freqWidth8000 = 1.0f;
        this.freqWidth16000 = 1.0f;
        this.name = "custom";
        this.preamp = f;
        this.amp31 = f2;
        this.amp63 = f3;
        this.amp125 = f4;
        this.amp250 = f5;
        this.amp500 = f6;
        this.amp1000 = f7;
        this.amp2000 = f8;
        this.amp4000 = f9;
        this.amp8000 = f10;
        this.amp16000 = f11;
    }

    public EqualizerParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21) {
        this.name = "custom";
        this.preamp = f11;
        this.freqWidth31 = f;
        this.freqWidth63 = f2;
        this.freqWidth125 = f3;
        this.freqWidth250 = f4;
        this.freqWidth500 = f5;
        this.freqWidth1000 = f6;
        this.freqWidth2000 = f7;
        this.freqWidth4000 = f8;
        this.freqWidth8000 = f9;
        this.freqWidth16000 = f10;
        this.amp31 = f12;
        this.amp63 = f13;
        this.amp125 = f14;
        this.amp250 = f15;
        this.amp500 = f16;
        this.amp1000 = f17;
        this.amp2000 = f18;
        this.amp4000 = f19;
        this.amp8000 = f20;
        this.amp16000 = f21;
    }
}
