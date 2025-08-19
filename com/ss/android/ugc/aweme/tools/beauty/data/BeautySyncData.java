package com.ss.android.ugc.aweme.tools.beauty.data;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautySyncData {
    public String categoryId;
    public String effectId;
    public String parentId;
    public String resourceId;

    public final BeautySyncData copy(String effectId, String resourceId, String str, String str2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        return new BeautySyncData(effectId, resourceId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BeautySyncData)) {
            return false;
        }
        BeautySyncData beautySyncData = (BeautySyncData) obj;
        return Intrinsics.areEqual(this.effectId, beautySyncData.effectId) && Intrinsics.areEqual(this.resourceId, beautySyncData.resourceId) && Intrinsics.areEqual(this.categoryId, beautySyncData.categoryId) && Intrinsics.areEqual(this.parentId, beautySyncData.parentId);
    }

    public int hashCode() {
        int iHashCode = ((this.effectId.hashCode() * 31) + this.resourceId.hashCode()) * 31;
        String str = this.categoryId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parentId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeautySyncData(effectId=");
        sb.append(this.effectId);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", parentId=");
        sb.append(this.parentId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setParentId(String str) {
        this.parentId = str;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setResourceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceId = str;
    }

    public BeautySyncData(String effectId, String resourceId, String str, String str2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.effectId = effectId;
        this.resourceId = resourceId;
        this.categoryId = str;
        this.parentId = str2;
    }
}
