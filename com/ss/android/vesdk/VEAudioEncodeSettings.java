package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VEAudioEncodeSettings implements Parcelable {
    public int mBps;
    public int mChannelCount;
    public ENCODE_STANDARD mCodec;
    public boolean mHwEnc;
    public int mSampleRate;
    public static final VEAudioEncodeSettings DEFAULT = new VEAudioEncodeSettings();
    public static final Parcelable.Creator<VEAudioEncodeSettings> CREATOR = new Parcelable.Creator<VEAudioEncodeSettings>() { // from class: X.0vhz
        @Override // android.os.Parcelable.Creator
        public final VEAudioEncodeSettings[] newArray(int i) {
            return new VEAudioEncodeSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioEncodeSettings createFromParcel(Parcel parcel) {
            return new VEAudioEncodeSettings(parcel);
        }
    };

    public enum ENCODE_SCENE {
        RECORD,
        COMPILE,
        COMPILE_WATERMARK
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBps() {
        return this.mBps;
    }

    public int getChannelCount() {
        return this.mChannelCount;
    }

    public ENCODE_STANDARD getCodec() {
        return this.mCodec;
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public boolean isHwEnc() {
        return this.mHwEnc;
    }

    public static final class Builder {
        public String externalSettingsJsonStr;
        public int mBps;
        public int mChannelCount;
        public ENCODE_STANDARD mCodec;
        public boolean mHwEnc;
        public int mSampleRate;
        public ENCODE_SCENE mScene;

        public VEAudioEncodeSettings Build() {
            if (this.externalSettingsJsonStr != null) {
                parseExternalSetting();
            }
            return new VEAudioEncodeSettings(this);
        }

        public Builder() {
            this.mCodec = ENCODE_STANDARD.ENCODE_STANDARD_WAV;
            this.mScene = ENCODE_SCENE.COMPILE;
            this.mSampleRate = 44100;
            this.mBps = 131072;
            this.mChannelCount = 2;
        }

        private void parseExternalSetting() {
            JSONObject jSONObject;
            try {
                JSONObject jSONObject2 = new JSONObject(this.externalSettingsJsonStr);
                if (this.mScene.equals(ENCODE_SCENE.COMPILE)) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "compile");
                } else if (this.mScene.equals(ENCODE_SCENE.RECORD)) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "record");
                } else if (this.mScene.equals(ENCODE_SCENE.COMPILE_WATERMARK)) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "watermark_compile");
                } else {
                    jSONObject = null;
                }
                parseJsonSettings(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEAudioEncodeSettings$Builder", "parseExternalSetting", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public Builder setBps(int i) {
            this.mBps = i;
            return this;
        }

        public Builder setChannelCount(int i) {
            this.mChannelCount = i;
            return this;
        }

        public Builder setCodec(ENCODE_STANDARD encode_standard) {
            this.mCodec = encode_standard;
            return this;
        }

        public Builder setHwEnc(boolean z) {
            this.mHwEnc = z;
            return this;
        }

        public Builder setSampleRate(int i) {
            this.mSampleRate = i;
            return this;
        }

        public Builder(VEAudioEncodeSettings vEAudioEncodeSettings) {
            this.mCodec = ENCODE_STANDARD.ENCODE_STANDARD_WAV;
            this.mScene = ENCODE_SCENE.COMPILE;
            this.mSampleRate = 44100;
            this.mBps = 131072;
            this.mChannelCount = 2;
            this.mCodec = vEAudioEncodeSettings.mCodec;
            this.mSampleRate = vEAudioEncodeSettings.mSampleRate;
            this.mBps = vEAudioEncodeSettings.mBps;
            this.mChannelCount = vEAudioEncodeSettings.mChannelCount;
            this.mHwEnc = vEAudioEncodeSettings.mHwEnc;
        }

        private ENCODE_STANDARD getCodecFromName(String str) {
            ENCODE_STANDARD encode_standard = ENCODE_STANDARD.ENCODE_STANDARD_AAC;
            if (str != null && !"AAC".equals(str.toUpperCase())) {
                if ("PCM".equals(str.toUpperCase())) {
                    return ENCODE_STANDARD.ENCODE_STANDARD_PCM;
                }
                if (!"WAV".equals(str.toUpperCase())) {
                    return encode_standard;
                }
                return ENCODE_STANDARD.ENCODE_STANDARD_WAV;
            }
            return encode_standard;
        }

        private void parseJsonSettings(JSONObject jSONObject) {
            try {
                this.mCodec = getCodecFromName(JSONObjectProtectorUtils.getString(jSONObject, "mCodec"));
                this.mSampleRate = JSONObjectProtectorUtils.getInt(jSONObject, "mSampleRate");
                this.mBps = JSONObjectProtectorUtils.getInt(jSONObject, "mBps");
                this.mChannelCount = JSONObjectProtectorUtils.getInt(jSONObject, "mChannelCount");
                this.mHwEnc = JSONObjectProtectorUtils.getBoolean(jSONObject, "mHwEnc");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEAudioEncodeSettings$Builder", "parseJsonSettings", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public Builder setExternalSettings(String str, ENCODE_SCENE encode_scene) {
            this.externalSettingsJsonStr = str;
            this.mScene = encode_scene;
            return this;
        }
    }

    public VEAudioEncodeSettings() {
        this.mSampleRate = 44100;
        this.mBps = 128000;
        this.mChannelCount = 2;
    }

    public String toString() {
        return "{\"mCodec\":" + this.mCodec + ",\"mSampleRate\":" + this.mSampleRate + ",\"mBps\":" + this.mBps + ",\"mChannelCount\":" + this.mChannelCount + ",\"mHwEnc\":" + this.mHwEnc + '}';
    }

    public void setBps(int i) {
        this.mBps = i;
    }

    public void setChannelCount(int i) {
        this.mChannelCount = i;
    }

    public void setCodec(ENCODE_STANDARD encode_standard) {
        this.mCodec = encode_standard;
    }

    public void setHwEnc(boolean z) {
        this.mHwEnc = z;
    }

    public void setSampleRate(int i) {
        this.mSampleRate = i;
    }

    public VEAudioEncodeSettings(Builder builder) {
        this.mSampleRate = 44100;
        this.mBps = 131072;
        this.mChannelCount = 2;
        this.mCodec = builder.mCodec;
        this.mSampleRate = builder.mSampleRate;
        this.mBps = builder.mBps;
        this.mChannelCount = builder.mChannelCount;
        this.mHwEnc = builder.mHwEnc;
    }

    public VEAudioEncodeSettings(Parcel parcel) {
        boolean z;
        this.mSampleRate = 44100;
        this.mBps = 131072;
        this.mChannelCount = 2;
        this.mCodec = (ENCODE_STANDARD) parcel.readParcelable(ENCODE_STANDARD.class.getClassLoader());
        this.mSampleRate = parcel.readInt();
        this.mBps = parcel.readInt();
        this.mChannelCount = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mHwEnc = z;
    }

    public enum ENCODE_STANDARD implements Parcelable {
        ENCODE_STANDARD_WAV,
        ENCODE_STANDARD_PCM,
        ENCODE_STANDARD_AAC;

        public static final Parcelable.Creator<ENCODE_STANDARD> CREATOR = new Parcelable.Creator<ENCODE_STANDARD>() { // from class: X.0vi0
            @Override // android.os.Parcelable.Creator
            public final VEAudioEncodeSettings.ENCODE_STANDARD[] newArray(int i) {
                return new VEAudioEncodeSettings.ENCODE_STANDARD[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEAudioEncodeSettings.ENCODE_STANDARD createFromParcel(Parcel parcel) {
                return VEAudioEncodeSettings.ENCODE_STANDARD.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mCodec, i);
        parcel.writeInt(this.mSampleRate);
        parcel.writeInt(this.mBps);
        parcel.writeInt(this.mChannelCount);
        parcel.writeByte(this.mHwEnc ? (byte) 1 : (byte) 0);
    }
}
