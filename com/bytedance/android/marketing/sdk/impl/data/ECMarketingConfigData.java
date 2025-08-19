package com.bytedance.android.marketing.sdk.impl.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECMarketingConfigData {

    @SerializedName("ec_marketing_lifecycle_fallback")
    public final boolean ecMarketingLifecycleFallback;

    @SerializedName("ec_marketing_rits_config")
    public final Map<String, List<String>> ecMarketingRitsConfig;

    @SerializedName("ec_marketing_storage_key_config")
    public final List<String> ecMarketingStorageKeyConfig;

    private Object[] getObjects() {
        return new Object[]{this.ecMarketingRitsConfig, this.ecMarketingStorageKeyConfig, Boolean.valueOf(this.ecMarketingLifecycleFallback)};
    }

    public final ECMarketingConfigData copy(Map<String, ? extends List<String>> ecMarketingRitsConfig, List<String> ecMarketingStorageKeyConfig, boolean z) {
        Intrinsics.checkNotNullParameter(ecMarketingRitsConfig, "ecMarketingRitsConfig");
        Intrinsics.checkNotNullParameter(ecMarketingStorageKeyConfig, "ecMarketingStorageKeyConfig");
        return new ECMarketingConfigData(ecMarketingRitsConfig, ecMarketingStorageKeyConfig, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECMarketingConfigData) {
            return CheckNpe.checkEqual(((ECMarketingConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECMarketingConfigData:%s,%s,%s", getObjects());
    }

    public final boolean getEcMarketingLifecycleFallback() {
        return this.ecMarketingLifecycleFallback;
    }

    public final Map<String, List<String>> getEcMarketingRitsConfig() {
        return this.ecMarketingRitsConfig;
    }

    public final List<String> getEcMarketingStorageKeyConfig() {
        return this.ecMarketingStorageKeyConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECMarketingConfigData(Map<String, ? extends List<String>> ecMarketingRitsConfig, List<String> ecMarketingStorageKeyConfig, boolean z) {
        Intrinsics.checkNotNullParameter(ecMarketingRitsConfig, "ecMarketingRitsConfig");
        Intrinsics.checkNotNullParameter(ecMarketingStorageKeyConfig, "ecMarketingStorageKeyConfig");
        this.ecMarketingRitsConfig = ecMarketingRitsConfig;
        this.ecMarketingStorageKeyConfig = ecMarketingStorageKeyConfig;
        this.ecMarketingLifecycleFallback = z;
    }
}
