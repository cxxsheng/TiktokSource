package com.ttnet.org.chromium.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.library_loader.LibraryLoader;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public class FeatureList {
    public static boolean sTestCanUseDefaults;
    public static TestValues sTestFeatures;

    public interface Natives {
        boolean isInitialized();
    }

    public static void resetTestCanUseDefaultsForTesting() {
        sTestCanUseDefaults = false;
    }

    public static void setTestCanUseDefaultsForTesting() {
        sTestCanUseDefaults = true;
    }

    public static boolean hasTestFeatures() {
        if (sTestFeatures != null) {
            return true;
        }
        return false;
    }

    public static boolean isInitialized() {
        if (!hasTestFeatures() && !isNativeInitialized()) {
            return false;
        }
        return true;
    }

    public static boolean isNativeInitialized() {
        if (!LibraryLoader.getInstance().isInitialized()) {
            return false;
        }
        return FeatureListJni.get().isInitialized();
    }

    public static class TestValues {
        public Map<String, Boolean> mFeatureFlags = new HashMap();
        public Map<String, String> mFieldTrialParams = new HashMap();

        public void setFeatureFlagsOverride(Map<String, Boolean> map) {
            this.mFeatureFlags = map;
        }

        public Boolean getFeatureFlagOverride(String str) {
            return this.mFeatureFlags.get(str);
        }

        public void addFeatureFlagOverride(String str, boolean z) {
            this.mFeatureFlags.put(str, Boolean.valueOf(z));
        }

        public String getFieldTrialParamOverride(String str, String str2) {
            return this.mFieldTrialParams.get(makeKey(str, str2));
        }

        public static String makeKey(String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }

        public void addFieldTrialParamOverride(String str, String str2, String str3) {
            this.mFieldTrialParams.put(makeKey(str, str2), str3);
        }
    }

    public static void setTestValues(TestValues testValues) {
        sTestFeatures = testValues;
    }

    public static boolean hasTestFeature(String str) {
        if (hasTestFeatures() && sTestFeatures.mFeatureFlags.containsKey(str)) {
            return true;
        }
        return false;
    }

    public static void setTestFeatures(Map<String, Boolean> map) {
        if (map == null) {
            setTestValues(null);
            return;
        }
        TestValues testValues = new TestValues();
        testValues.setFeatureFlagsOverride(map);
        setTestValues(testValues);
    }

    public static Boolean getTestValueForFeature(String str) {
        if (hasTestFeatures()) {
            Boolean featureFlagOverride = sTestFeatures.getFeatureFlagOverride(str);
            if (featureFlagOverride != null) {
                return featureFlagOverride;
            }
            if (!sTestCanUseDefaults) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No test value configured for ");
                sb.append(str);
                sb.append(" and native is not available to provide a default value. Use @EnableFeatures or @DisableFeatures to provide test values for the flag.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return null;
        }
        return null;
    }

    public static String getTestValueForFieldTrialParam(String str, String str2) {
        String fieldTrialParamOverride;
        if (hasTestFeatures() && (fieldTrialParamOverride = sTestFeatures.getFieldTrialParamOverride(str, str2)) != null) {
            return fieldTrialParamOverride;
        }
        return null;
    }
}
