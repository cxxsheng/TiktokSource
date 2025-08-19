package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSmartBeautyData implements Serializable {

    @CCG(draftName = "color_id", owner = "oujunli")
    public String colorID;

    @CCG(draftName = "is_color", owner = "oujunli")
    public boolean isColor;

    @CCG(draftName = "is_smart_beauty", owner = "oujunli")
    public boolean isSmartBeauty;

    public final InfiniSmartBeautyData copy(boolean z, boolean z2, String str) {
        return new InfiniSmartBeautyData(z, z2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniSmartBeautyData)) {
            return false;
        }
        InfiniSmartBeautyData infiniSmartBeautyData = (InfiniSmartBeautyData) obj;
        return this.isSmartBeauty == infiniSmartBeautyData.isSmartBeauty && this.isColor == infiniSmartBeautyData.isColor && Intrinsics.areEqual(this.colorID, infiniSmartBeautyData.colorID);
    }

    public int hashCode() {
        int i = (((this.isSmartBeauty ? 1231 : 1237) * 31) + (this.isColor ? 1231 : 1237)) * 31;
        String str = this.colorID;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSmartBeautyData(isSmartBeauty=");
        sb.append(this.isSmartBeauty);
        sb.append(", isColor=");
        sb.append(this.isColor);
        sb.append(", colorID=");
        sb.append(this.colorID);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColorID() {
        return this.colorID;
    }

    public final boolean isColor() {
        return this.isColor;
    }

    public final boolean isSmartBeauty() {
        return this.isSmartBeauty;
    }

    public InfiniSmartBeautyData() {
        this(false, false, null);
    }

    public final void setColor(boolean z) {
        this.isColor = z;
    }

    public final void setColorID(String str) {
        this.colorID = str;
    }

    public final void setSmartBeauty(boolean z) {
        this.isSmartBeauty = z;
    }

    public InfiniSmartBeautyData(boolean z, boolean z2, String str) {
        this.isSmartBeauty = z;
        this.isColor = z2;
        this.colorID = str;
    }
}
