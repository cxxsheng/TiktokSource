package com.ss.avframework.livestreamv2;

import X.C0OZP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveStreamParamBuilder {
    public Boolean enableQpRange;
    public Boolean enableSiti;
    public Boolean enableVideoDenoise;
    public int width = UserPublishActiveness.INVALID_VALUE;
    public int height = UserPublishActiveness.INVALID_VALUE;
    public int fps = UserPublishActiveness.INVALID_VALUE;
    public int defaultBitrate = UserPublishActiveness.INVALID_VALUE;
    public int minBitrate = UserPublishActiveness.INVALID_VALUE;
    public int maxBitrate = UserPublishActiveness.INVALID_VALUE;
    public int audioBitrate = UserPublishActiveness.INVALID_VALUE;
    public float roiBitrateRatio = Float.MAX_VALUE;
    public int sitiStrategyMode = UserPublishActiveness.INVALID_VALUE;
    public float ge1080pRatio = Float.MAX_VALUE;
    public float lt1080pRatio = Float.MAX_VALUE;
    public float bitrateRatio = Float.MAX_VALUE;
    public final JSONObject videoEncoderStrategy = new JSONObject();

    private boolean checkUpdateBoolValue(Boolean bool) {
        return bool != null;
    }

    private boolean checkUpdateIntValue(int i) {
        return i != Integer.MAX_VALUE;
    }

    public String build() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (checkUpdateIntValue(this.width)) {
                jSONObject2.put("width", this.width);
            }
            if (checkUpdateIntValue(this.height)) {
                jSONObject2.put("height", this.height);
            }
            if (checkUpdateIntValue(this.fps)) {
                jSONObject2.put("fps", this.fps);
            }
            if (checkUpdateIntValue(this.defaultBitrate)) {
                jSONObject2.put("defaultBitrate", this.defaultBitrate);
            }
            if (checkUpdateIntValue(this.minBitrate)) {
                jSONObject2.put("minBitrate", this.minBitrate);
            }
            if (checkUpdateIntValue(this.maxBitrate)) {
                jSONObject2.put("maxBitrate", this.maxBitrate);
            }
            if (checkUpdateIntValue(this.audioBitrate)) {
                jSONObject2.put("audioBitrate", this.audioBitrate);
            }
            if (checkUpdateBoolValue(this.enableSiti)) {
                jSONObject2.put("enable_siti", this.enableSiti.booleanValue());
            }
            if (checkUpdateIntValue(this.sitiStrategyMode)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("strategy_adjust_mode", this.sitiStrategyMode);
                jSONObject2.put("enc_strategy_config", jSONObject3);
            }
            JSONObject jSONObject4 = new JSONObject();
            if (checkUpdateBoolValue(this.enableVideoDenoise)) {
                jSONObject4.put("enable", this.enableVideoDenoise.booleanValue());
            }
            if (checkUpdateFloatValue(this.ge1080pRatio) && checkUpdateFloatValue(this.lt1080pRatio)) {
                jSONObject4.put("bitrateRatios", new JSONObject().put("ge1080p", this.ge1080pRatio).put("lt1080p", this.lt1080pRatio));
            }
            if (jSONObject4.length() > 0) {
                jSONObject2.put("videoDenoise", jSONObject4);
            }
            if (checkUpdateFloatValue(this.bitrateRatio)) {
                jSONObject2.put("bitrateRatio", this.bitrateRatio);
            }
            if (this.videoEncoderStrategy.length() > 0) {
                jSONObject2.put("videoEncoderStrategy", this.videoEncoderStrategy);
            }
            if (checkUpdateBoolValue(this.enableQpRange)) {
                jSONObject2.put("enableHardwareQPSetting", this.enableQpRange);
            }
            if (checkUpdateFloatValue(this.roiBitrateRatio)) {
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = new JSONObject();
                if (checkUpdateFloatValue(this.roiBitrateRatio)) {
                    jSONObject5.put("roi_bitrate_ratio", this.roiBitrateRatio);
                }
                jSONObject6.put("hardH264", jSONObject5);
                jSONObject6.put("bytevc0", jSONObject5);
                jSONObject6.put("hardBytevc1", jSONObject5);
                jSONObject6.put("bytevc1", jSONObject5);
                jSONObject2.put("roi", jSONObject6);
            }
            jSONObject.put("PushBase", jSONObject2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamParamBuilder", "bu", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }

    public LiveStreamParamBuilder setAudioBitrate(int i) {
        this.audioBitrate = i;
        return this;
    }

    public LiveStreamParamBuilder setBitrateRatio(float f) {
        this.bitrateRatio = f;
        return this;
    }

    public LiveStreamParamBuilder setFps(int i) {
        this.fps = i;
        return this;
    }

    public LiveStreamParamBuilder setRoiBitrateRatio(int i) {
        this.roiBitrateRatio = i;
        return this;
    }

    public LiveStreamParamBuilder enableQpRange(boolean z) {
        this.enableQpRange = Boolean.valueOf(z);
        return this;
    }

    public LiveStreamParamBuilder enableSiti(boolean z) {
        this.enableSiti = Boolean.valueOf(z);
        return this;
    }

    public LiveStreamParamBuilder enableVideoDenoise(boolean z) {
        this.enableVideoDenoise = Boolean.valueOf(z);
        return this;
    }

    private boolean checkUpdateFloatValue(double d) {
        if (Math.abs(d - 3.4028234663852886E38d) > 1.0d) {
            return true;
        }
        return false;
    }

    public LiveStreamParamBuilder setSize(int i, int i2) {
        this.width = i;
        this.height = i2;
        return this;
    }

    public LiveStreamParamBuilder setVideoDenoiseBitrateRatios(float f, float f2) {
        this.ge1080pRatio = f;
        this.lt1080pRatio = f2;
        return this;
    }

    public LiveStreamParamBuilder updateSiti(boolean z, boolean z2) {
        int i;
        if (z2) {
            i = 2;
        } else {
            i = 0;
        }
        this.sitiStrategyMode = (z ? 1 : 0) + i;
        return this;
    }

    public LiveStreamParamBuilder setBitrate(int i, int i2, int i3) {
        this.defaultBitrate = i;
        this.minBitrate = i2;
        this.maxBitrate = i3;
        return this;
    }

    public LiveStreamParamBuilder setEncoderBFrameBitrateRatio(float f, int i, boolean z) {
        String strLIZIZ = C0OZP.LIZIZ(i, z);
        try {
            JSONObject jSONObjectOptJSONObject = this.videoEncoderStrategy.optJSONObject(strLIZIZ);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("bFrameBitrateRatio", f);
            this.videoEncoderStrategy.put(strLIZIZ, jSONObjectOptJSONObject);
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamParamBuilder", "setEncoderBFrameBitrateRatio", "java/lang/Exception", ProfileManager.VERSION);
            return this;
        }
    }

    public LiveStreamParamBuilder setEncoderBitrateRatio(float f, int i, boolean z) throws JSONException {
        String strLIZIZ = C0OZP.LIZIZ(i, z);
        try {
            JSONObject jSONObjectOptJSONObject = this.videoEncoderStrategy.optJSONObject(strLIZIZ);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("bitrateRatio", f);
            this.videoEncoderStrategy.put(strLIZIZ, jSONObjectOptJSONObject);
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamParamBuilder", "setEncoderBitrateRatio", "java/lang/Exception", ProfileManager.VERSION);
            return this;
        }
    }
}
