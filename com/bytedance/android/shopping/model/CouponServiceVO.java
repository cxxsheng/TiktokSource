package com.bytedance.android.shopping.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CouponServiceVO {
    public String id;
    public String tag;
    public String tagHeader;
    public int type;

    public final CouponServiceVO copy(String str, String str2, int i, String str3) {
        return new CouponServiceVO(str, str2, i, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponServiceVO)) {
            return false;
        }
        CouponServiceVO couponServiceVO = (CouponServiceVO) obj;
        return Intrinsics.areEqual(this.tag, couponServiceVO.tag) && Intrinsics.areEqual(this.tagHeader, couponServiceVO.tagHeader) && this.type == couponServiceVO.type && Intrinsics.areEqual(this.id, couponServiceVO.id);
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagHeader;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type) * 31;
        String str3 = this.id;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponServiceVO(tag=");
        sb.append(this.tag);
        sb.append(", tagHeader=");
        sb.append(this.tagHeader);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTagHeader() {
        return this.tagHeader;
    }

    public final int getType() {
        return this.type;
    }

    public CouponServiceVO() {
        this("", "", 1, "");
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTagHeader(String str) {
        this.tagHeader = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public CouponServiceVO(String str, String str2, int i, String str3) {
        this.tag = str;
        this.tagHeader = str2;
        this.type = i;
        this.id = str3;
    }
}
