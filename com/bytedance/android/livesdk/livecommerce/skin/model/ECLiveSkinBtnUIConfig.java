package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinBtnUIConfig extends AbsECLiveSkinBaseUIConfig {

    @SerializedName("disabled")
    public final ECLiveSkinBaseViewUIConfig disabled;

    @SerializedName("enabled")
    public final ECLiveSkinBaseViewUIConfig enabled;

    @SerializedName("radius")
    public final List<Integer> radius;

    public final ECLiveSkinBtnUIConfig copy(ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig, ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig2, List<Integer> list) {
        return new ECLiveSkinBtnUIConfig(eCLiveSkinBaseViewUIConfig, eCLiveSkinBaseViewUIConfig2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinBtnUIConfig)) {
            return false;
        }
        ECLiveSkinBtnUIConfig eCLiveSkinBtnUIConfig = (ECLiveSkinBtnUIConfig) obj;
        return Intrinsics.areEqual(this.enabled, eCLiveSkinBtnUIConfig.enabled) && Intrinsics.areEqual(this.disabled, eCLiveSkinBtnUIConfig.disabled) && Intrinsics.areEqual(this.radius, eCLiveSkinBtnUIConfig.radius);
    }

    public int hashCode() {
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig = this.enabled;
        int iHashCode = (eCLiveSkinBaseViewUIConfig == null ? 0 : eCLiveSkinBaseViewUIConfig.hashCode()) * 31;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig2 = this.disabled;
        int iHashCode2 = (iHashCode + (eCLiveSkinBaseViewUIConfig2 == null ? 0 : eCLiveSkinBaseViewUIConfig2.hashCode())) * 31;
        List<Integer> list = this.radius;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinBtnUIConfig(enabled=");
        sb.append(this.enabled);
        sb.append(", disabled=");
        sb.append(this.disabled);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECLiveSkinBaseViewUIConfig getDisabled() {
        return this.disabled;
    }

    public final ECLiveSkinBaseViewUIConfig getEnabled() {
        return this.enabled;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig
    public List<Integer> getRadius() {
        return this.radius;
    }

    public ECLiveSkinBtnUIConfig() {
        this(null, null, null);
    }

    public ECLiveSkinBtnUIConfig(ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig, ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig2, List<Integer> list) {
        this.enabled = eCLiveSkinBaseViewUIConfig;
        this.disabled = eCLiveSkinBaseViewUIConfig2;
        this.radius = list;
    }
}
