package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.C13B7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectPreloadConfigModel {

    @SerializedName("effect_preload_factor_weak")
    public EffectPreloadFactorModel effectPreloadFactorWeak;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("preload_limit_factor")
    public float preloadLimitFactor = 0.5f;

    @SerializedName("preload_delay")
    public int preloadDelay = 1000;

    @SerializedName("enter_record_preload_model")
    public EnterRecordPreloadModel enterRecordPreloadModel = new EnterRecordPreloadModel();

    @SerializedName("weak_speed_config")
    public int weakSpeedConfig = -1;

    @SerializedName("effect_preload_factor")
    public EffectPreloadFactorModel effectPreloadFactor = new EffectPreloadFactorModel();

    public final EffectPreloadFactorModel getEffectPreloadFactor() {
        return this.effectPreloadFactor;
    }

    public final EffectPreloadFactorModel getEffectPreloadFactorWeak() {
        return this.effectPreloadFactorWeak;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final EnterRecordPreloadModel getEnterRecordPreloadModel() {
        return this.enterRecordPreloadModel;
    }

    public final int getPreloadDelay() {
        return this.preloadDelay;
    }

    public final float getPreloadLimitFactor() {
        return this.preloadLimitFactor;
    }

    public final int getWeakSpeedConfig() {
        return this.weakSpeedConfig;
    }

    private final C13B7 getNetworkQualitySafe() {
        try {
            return TTNetInit.getNetworkQuality();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.re.EffectPreloadConfigModel", "getNetworkQualitySafe", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public EffectPreloadConfigModel() {
        EffectPreloadFactorModel effectPreloadFactorModel = new EffectPreloadFactorModel();
        effectPreloadFactorModel.setMaxDownloadTaskSize(3);
        effectPreloadFactorModel.setMaxPreloadTaskSize(1);
        effectPreloadFactorModel.setLeftPreloadSize(4);
        effectPreloadFactorModel.setRightPreloadSize(8);
        effectPreloadFactorModel.setPreloadCancelRangeScale(2.0f);
        this.effectPreloadFactorWeak = effectPreloadFactorModel;
    }

    public final EffectPreloadFactorModel getFactor() {
        Integer numValueOf;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectPreloadOpti currentConnectionType:");
        sb.append(TTNetInit.getEffectiveConnectionType());
        sb.append(" currentSpeed:");
        C13B7 networkQualitySafe = getNetworkQualitySafe();
        if (networkQualitySafe != null) {
            numValueOf = Integer.valueOf(networkQualitySafe.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" weakSpeedConfig:");
        sb.append(this.weakSpeedConfig);
        StringBuilderCache.release(sb);
        if (this.weakSpeedConfig > 0) {
            C13B7 networkQualitySafe2 = getNetworkQualitySafe();
            if (networkQualitySafe2 != null) {
                i = networkQualitySafe2.LIZJ;
            } else {
                i = UserPublishActiveness.INVALID_VALUE;
            }
            if (i < this.weakSpeedConfig) {
                return this.effectPreloadFactorWeak;
            }
        }
        return this.effectPreloadFactor;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setPreloadDelay(int i) {
        this.preloadDelay = i;
    }

    public final void setPreloadLimitFactor(float f) {
        this.preloadLimitFactor = f;
    }

    public final void setWeakSpeedConfig(int i) {
        this.weakSpeedConfig = i;
    }

    public final void setEffectPreloadFactor(EffectPreloadFactorModel effectPreloadFactorModel) {
        Intrinsics.checkNotNullParameter(effectPreloadFactorModel, "<set-?>");
        this.effectPreloadFactor = effectPreloadFactorModel;
    }

    public final void setEffectPreloadFactorWeak(EffectPreloadFactorModel effectPreloadFactorModel) {
        Intrinsics.checkNotNullParameter(effectPreloadFactorModel, "<set-?>");
        this.effectPreloadFactorWeak = effectPreloadFactorModel;
    }

    public final void setEnterRecordPreloadModel(EnterRecordPreloadModel enterRecordPreloadModel) {
        Intrinsics.checkNotNullParameter(enterRecordPreloadModel, "<set-?>");
        this.enterRecordPreloadModel = enterRecordPreloadModel;
    }
}
