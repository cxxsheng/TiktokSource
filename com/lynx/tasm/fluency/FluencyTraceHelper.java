package com.lynx.tasm.fluency;

import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.fluency.FluencyTracerImpl;
import java.security.SecureRandom;

/* loaded from: classes46.dex */
public class FluencyTraceHelper {
    public LynxBooleanOption mEnabled;
    public double mPageConfigProbability;
    public boolean mProbabilityDetermined;
    public String mScene;
    public final SecureRandom mSecureRandom;
    public ForceStatus mStatus;
    public String mTag;
    public FluencyTracerImpl mTracer;

    /* loaded from: classes42.dex */
    public enum ForceStatus {
        FORCED_ON,
        FORCED_OFF,
        NON_FORCED
    }

    public void stop() {
        FluencyTracerImpl fluencyTracerImpl = this.mTracer;
        if (fluencyTracerImpl == null) {
            return;
        }
        fluencyTracerImpl.stop(0);
    }

    public boolean shouldSendAllScrollEvent() {
        ForceStatus forceStatus = this.mStatus;
        if (forceStatus == ForceStatus.NON_FORCED) {
            return FluencySample.isEnable();
        }
        if (forceStatus == ForceStatus.FORCED_ON) {
            return true;
        }
        return false;
    }

    public void start() {
        if (this.mTracer == null) {
            return;
        }
        FluencyTracerImpl.FluencyTracerConfig fluencyTracerConfig = new FluencyTracerImpl.FluencyTracerConfig();
        fluencyTracerConfig.setScene(this.mScene);
        fluencyTracerConfig.setTag(this.mTag);
        fluencyTracerConfig.setPageConfigProbability(this.mPageConfigProbability);
        this.mTracer.start(0, fluencyTracerConfig);
    }

    private void updateStatus() {
        ForceStatus forceStatus;
        if (this.mPageConfigProbability >= 0.0d) {
            if (this.mProbabilityDetermined && this.mStatus != ForceStatus.NON_FORCED) {
                return;
            }
            this.mProbabilityDetermined = true;
            if (this.mSecureRandom.nextDouble() <= this.mPageConfigProbability) {
                this.mStatus = ForceStatus.FORCED_ON;
                return;
            } else {
                this.mStatus = ForceStatus.FORCED_OFF;
                return;
            }
        }
        LynxBooleanOption lynxBooleanOption = this.mEnabled;
        if (lynxBooleanOption != LynxBooleanOption.UNSET) {
            if (lynxBooleanOption == LynxBooleanOption.TRUE) {
                forceStatus = ForceStatus.FORCED_ON;
            } else {
                forceStatus = ForceStatus.FORCED_OFF;
            }
            this.mStatus = forceStatus;
        }
    }

    public void setEnabledBySampling(LynxBooleanOption lynxBooleanOption) {
        if (this.mEnabled == lynxBooleanOption) {
            return;
        }
        this.mEnabled = lynxBooleanOption;
        updateStatus();
    }

    public void setPageConfigProbability(double d) {
        this.mPageConfigProbability = d;
        this.mProbabilityDetermined = false;
        updateStatus();
    }

    public void stop(int i) {
        if (this.mTracer != null && shouldSendAllScrollEvent()) {
            this.mTracer.stop(i);
        }
    }

    public FluencyTraceHelper(LynxContext lynxContext) {
        this.mSecureRandom = new SecureRandom();
        this.mPageConfigProbability = -1.0d;
        this.mStatus = ForceStatus.NON_FORCED;
        this.mProbabilityDetermined = false;
        this.mEnabled = LynxBooleanOption.UNSET;
        this.mScene = "";
        this.mTag = "";
        setPageConfigProbability(lynxContext.getEnableLynxScrollFluency());
        this.mTracer = new FluencyTracerImpl(lynxContext);
    }

    public FluencyTraceHelper(LynxContext lynxContext, String str, String str2) {
        this.mSecureRandom = new SecureRandom();
        this.mPageConfigProbability = -1.0d;
        this.mStatus = ForceStatus.NON_FORCED;
        this.mProbabilityDetermined = false;
        this.mEnabled = LynxBooleanOption.UNSET;
        this.mScene = "";
        this.mTag = "";
        if (!FluencySample.isEnable() || lynxContext == null) {
            return;
        }
        this.mScene = str;
        this.mTag = str2;
        this.mTracer = new FluencyTracerImpl(lynxContext);
    }

    public void start(int i, String str, String str2) {
        if (this.mTracer != null && shouldSendAllScrollEvent()) {
            FluencyTracerImpl.FluencyTracerConfig fluencyTracerConfig = new FluencyTracerImpl.FluencyTracerConfig();
            fluencyTracerConfig.setScene(str);
            fluencyTracerConfig.setTag(str2);
            fluencyTracerConfig.setPageConfigProbability(this.mPageConfigProbability);
            fluencyTracerConfig.setEnabledBySampling(this.mEnabled);
            this.mTracer.start(i, fluencyTracerConfig);
        }
    }
}
