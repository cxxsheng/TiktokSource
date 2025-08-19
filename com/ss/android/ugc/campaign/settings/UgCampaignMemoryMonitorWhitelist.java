package com.ss.android.ugc.campaign.settings;

import X.C155M;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UgCampaignMemoryMonitorWhitelist implements Serializable {

    @SerializedName("list")
    public final C155M[] list;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public final Integer f74switch;

    public final UgCampaignMemoryMonitorWhitelist copy(Integer num, C155M[] c155mArr) {
        return new UgCampaignMemoryMonitorWhitelist(num, c155mArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgCampaignMemoryMonitorWhitelist)) {
            return false;
        }
        UgCampaignMemoryMonitorWhitelist ugCampaignMemoryMonitorWhitelist = (UgCampaignMemoryMonitorWhitelist) obj;
        return Intrinsics.areEqual(this.f74switch, ugCampaignMemoryMonitorWhitelist.f74switch) && Intrinsics.areEqual(this.list, ugCampaignMemoryMonitorWhitelist.list);
    }

    public int hashCode() {
        Integer num = this.f74switch;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C155M[] c155mArr = this.list;
        return iHashCode + (c155mArr != null ? Arrays.hashCode(c155mArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgCampaignMemoryMonitorWhitelist(switch=");
        sb.append(this.f74switch);
        sb.append(", list=");
        sb.append(Arrays.toString(this.list));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C155M[] getList() {
        return this.list;
    }

    public final Integer getSwitch() {
        return this.f74switch;
    }

    public UgCampaignMemoryMonitorWhitelist() {
        this(null, null);
    }

    public UgCampaignMemoryMonitorWhitelist(Integer num, C155M[] c155mArr) {
        this.f74switch = num;
        this.list = c155mArr;
    }
}
