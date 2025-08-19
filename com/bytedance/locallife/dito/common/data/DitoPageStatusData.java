package com.bytedance.locallife.dito.common.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DitoPageStatusData implements Serializable {

    @SerializedName("emptySubTitle")
    public final String emptySubTitle;

    @SerializedName("emptyTitle")
    public final String emptyTitle;

    @SerializedName("errorSubTitle")
    public final String errorSubTitle;

    @SerializedName("errorTitle")
    public final String errorTitle;

    @SerializedName("forceNight")
    public final Boolean forceNight;

    @SerializedName("hasBackground")
    public final boolean hasBackground;

    @SerializedName("needMob")
    public final boolean needMob;

    @SerializedName("poiLoadingMode")
    public final int poiLoadingMode;

    @SerializedName("poiSkinMode")
    public final int poiSkinMode;

    public final DitoPageStatusData copy(boolean z, String str, String str2, String str3, String str4, Boolean bool, int i, int i2, boolean z2) {
        return new DitoPageStatusData(z, str, str2, str3, str4, bool, i, i2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoPageStatusData)) {
            return false;
        }
        DitoPageStatusData ditoPageStatusData = (DitoPageStatusData) obj;
        return this.hasBackground == ditoPageStatusData.hasBackground && Intrinsics.areEqual(this.errorTitle, ditoPageStatusData.errorTitle) && Intrinsics.areEqual(this.errorSubTitle, ditoPageStatusData.errorSubTitle) && Intrinsics.areEqual(this.emptyTitle, ditoPageStatusData.emptyTitle) && Intrinsics.areEqual(this.emptySubTitle, ditoPageStatusData.emptySubTitle) && Intrinsics.areEqual(this.forceNight, ditoPageStatusData.forceNight) && this.poiLoadingMode == ditoPageStatusData.poiLoadingMode && this.poiSkinMode == ditoPageStatusData.poiSkinMode && this.needMob == ditoPageStatusData.needMob;
    }

    public int hashCode() {
        int i = (this.hasBackground ? 1231 : 1237) * 31;
        String str = this.errorTitle;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorSubTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.emptyTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.emptySubTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.forceNight;
        return ((((((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + this.poiLoadingMode) * 31) + this.poiSkinMode) * 31) + (this.needMob ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPageStatusData(hasBackground=");
        sb.append(this.hasBackground);
        sb.append(", errorTitle=");
        sb.append(this.errorTitle);
        sb.append(", errorSubTitle=");
        sb.append(this.errorSubTitle);
        sb.append(", emptyTitle=");
        sb.append(this.emptyTitle);
        sb.append(", emptySubTitle=");
        sb.append(this.emptySubTitle);
        sb.append(", forceNight=");
        sb.append(this.forceNight);
        sb.append(", poiLoadingMode=");
        sb.append(this.poiLoadingMode);
        sb.append(", poiSkinMode=");
        sb.append(this.poiSkinMode);
        sb.append(", needMob=");
        sb.append(this.needMob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEmptySubTitle() {
        return this.emptySubTitle;
    }

    public final String getEmptyTitle() {
        return this.emptyTitle;
    }

    public final String getErrorSubTitle() {
        return this.errorSubTitle;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final Boolean getForceNight() {
        return this.forceNight;
    }

    public final boolean getHasBackground() {
        return this.hasBackground;
    }

    public final boolean getNeedMob() {
        return this.needMob;
    }

    public final int getPoiLoadingMode() {
        return this.poiLoadingMode;
    }

    public final int getPoiSkinMode() {
        return this.poiSkinMode;
    }

    public DitoPageStatusData() {
        this(true, "", "", "", "", null, 0, 0, true);
    }

    public DitoPageStatusData(boolean z, String str, String str2, String str3, String str4, Boolean bool, int i, int i2, boolean z2) {
        this.hasBackground = z;
        this.errorTitle = str;
        this.errorSubTitle = str2;
        this.emptyTitle = str3;
        this.emptySubTitle = str4;
        this.forceNight = bool;
        this.poiLoadingMode = i;
        this.poiSkinMode = i2;
        this.needMob = z2;
    }
}
