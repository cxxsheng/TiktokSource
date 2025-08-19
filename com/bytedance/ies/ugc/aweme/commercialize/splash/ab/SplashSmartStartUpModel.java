package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C21334118Ue;
import X.C21334218Uf;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class SplashSmartStartUpModel {
    public static final C21334218Uf Companion = new Object() { // from class: X.18Uf
    };
    public static final SplashSmartStartUpModel DEFAULT;

    @SerializedName("disable_regular_splash_request")
    public final int disableRegularSplashRequest;

    @SerializedName("enable_hot_splash_request_pitaya_abort")
    public final int replaceOneHotRequest;

    @SerializedName("pitaya_splash_predict")
    public final SplashIntelligentRequestConfig splashIntelligentRequestConfig;

    public static final class SplashIntelligentRequestConfig {
        public static final C21334118Ue Companion = new Object() { // from class: X.18Ue
        };
        public static final SplashIntelligentRequestConfig DEFAULT = new SplashIntelligentRequestConfig(false, 0, 0.0f);

        @SerializedName("accuracy_rate")
        public final float accuracyRate;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("frequency_control")
        public final long frequencyControl;

        public final float getAccuracyRate() {
            return this.accuracyRate;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getFrequencyControl() {
            return this.frequencyControl;
        }

        public SplashIntelligentRequestConfig() {
            this(false, 0L, 0.0f);
        }

        public SplashIntelligentRequestConfig(boolean z, long j, float f) {
            this.enable = z;
            this.frequencyControl = j;
            this.accuracyRate = f;
        }
    }

    public final int getDisableRegularSplashRequest() {
        return this.disableRegularSplashRequest;
    }

    public final int getReplaceOneHotRequest() {
        return this.replaceOneHotRequest;
    }

    public final SplashIntelligentRequestConfig getSplashIntelligentRequestConfig() {
        return this.splashIntelligentRequestConfig;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.18Uf] */
    static {
        SplashIntelligentRequestConfig.Companion.getClass();
        DEFAULT = new SplashSmartStartUpModel(SplashIntelligentRequestConfig.DEFAULT, 0, 0);
    }

    public SplashSmartStartUpModel(SplashIntelligentRequestConfig splashIntelligentRequestConfig, int i, int i2) {
        this.splashIntelligentRequestConfig = splashIntelligentRequestConfig;
        this.disableRegularSplashRequest = i;
        this.replaceOneHotRequest = i2;
    }
}
