package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinTabUIConfig extends AbsECLiveSkinBaseUIConfig {

    @SerializedName("disabled")
    public final ECLiveSkinBaseViewUIConfig disabled;

    @SerializedName("radius")
    public final List<Integer> radius;

    @SerializedName("selected")
    public final ECLiveSkinBaseViewUIConfig selected;

    @SerializedName("unselected")
    public final ECLiveSkinBaseViewUIConfig unselected;

    public final ECLiveSkinTabUIConfig copy(ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig, ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig2, ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig3, List<Integer> list) {
        return new ECLiveSkinTabUIConfig(eCLiveSkinBaseViewUIConfig, eCLiveSkinBaseViewUIConfig2, eCLiveSkinBaseViewUIConfig3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinTabUIConfig)) {
            return false;
        }
        ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig = (ECLiveSkinTabUIConfig) obj;
        return Intrinsics.areEqual(this.selected, eCLiveSkinTabUIConfig.selected) && Intrinsics.areEqual(this.unselected, eCLiveSkinTabUIConfig.unselected) && Intrinsics.areEqual(this.disabled, eCLiveSkinTabUIConfig.disabled) && Intrinsics.areEqual(this.radius, eCLiveSkinTabUIConfig.radius);
    }

    public int hashCode() {
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig = this.selected;
        int iHashCode = (eCLiveSkinBaseViewUIConfig == null ? 0 : eCLiveSkinBaseViewUIConfig.hashCode()) * 31;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig2 = this.unselected;
        int iHashCode2 = (iHashCode + (eCLiveSkinBaseViewUIConfig2 == null ? 0 : eCLiveSkinBaseViewUIConfig2.hashCode())) * 31;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig3 = this.disabled;
        int iHashCode3 = (iHashCode2 + (eCLiveSkinBaseViewUIConfig3 == null ? 0 : eCLiveSkinBaseViewUIConfig3.hashCode())) * 31;
        List<Integer> list = this.radius;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinTabUIConfig(selected=");
        sb.append(this.selected);
        sb.append(", unselected=");
        sb.append(this.unselected);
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

    @Override // com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig
    public List<Integer> getRadius() {
        return this.radius;
    }

    public final ECLiveSkinBaseViewUIConfig getSelected() {
        return this.selected;
    }

    public final ECLiveSkinBaseViewUIConfig getUnselected() {
        return this.unselected;
    }

    public ECLiveSkinTabUIConfig() {
        this(null, null, null, null);
    }

    public ECLiveSkinTabUIConfig(ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig, ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig2, ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig3, List<Integer> list) {
        this.selected = eCLiveSkinBaseViewUIConfig;
        this.unselected = eCLiveSkinBaseViewUIConfig2;
        this.disabled = eCLiveSkinBaseViewUIConfig3;
        this.radius = list;
    }
}
