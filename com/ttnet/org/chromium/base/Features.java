package com.ttnet.org.chromium.base;

/* loaded from: classes30.dex */
public abstract class Features {
    public final String mName;

    public interface Natives {
        boolean getFieldTrialParamByFeatureAsBoolean(long j, String str, boolean z);

        boolean isEnabled(long j);
    }

    public abstract long getFeaturePointer();

    public String getName() {
        return this.mName;
    }

    public boolean isEnabled() {
        Boolean testValueForFeature = FeatureList.getTestValueForFeature(getName());
        if (testValueForFeature != null) {
            return testValueForFeature.booleanValue();
        }
        return FeaturesJni.get().isEnabled(getFeaturePointer());
    }

    public Features(String str) {
        this.mName = str;
    }

    public boolean getFieldTrialParamByFeatureAsBoolean(String str, boolean z) {
        return FeaturesJni.get().getFieldTrialParamByFeatureAsBoolean(getFeaturePointer(), str, z);
    }
}
