package com.ss.android.ugc.aweme.tc21.picture;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ViewInfo {

    @SerializedName("avatar")
    public final LayoutStyle avatar;

    @SerializedName("desc")
    public final LayoutStyle desc;

    @SerializedName("line")
    public final LayoutStyle line;

    @SerializedName("logo")
    public final LayoutStyle logo;

    @SerializedName("name")
    public final LayoutStyle name;

    @SerializedName("qrcode")
    public final LayoutStyle qrcode;

    public final ViewInfo copy(LayoutStyle layoutStyle, LayoutStyle layoutStyle2, LayoutStyle layoutStyle3, LayoutStyle layoutStyle4, LayoutStyle layoutStyle5, LayoutStyle layoutStyle6) {
        return new ViewInfo(layoutStyle, layoutStyle2, layoutStyle3, layoutStyle4, layoutStyle5, layoutStyle6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewInfo)) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        return Intrinsics.areEqual(this.logo, viewInfo.logo) && Intrinsics.areEqual(this.avatar, viewInfo.avatar) && Intrinsics.areEqual(this.name, viewInfo.name) && Intrinsics.areEqual(this.desc, viewInfo.desc) && Intrinsics.areEqual(this.line, viewInfo.line) && Intrinsics.areEqual(this.qrcode, viewInfo.qrcode);
    }

    public int hashCode() {
        LayoutStyle layoutStyle = this.logo;
        int iHashCode = (layoutStyle == null ? 0 : layoutStyle.hashCode()) * 31;
        LayoutStyle layoutStyle2 = this.avatar;
        int iHashCode2 = (iHashCode + (layoutStyle2 == null ? 0 : layoutStyle2.hashCode())) * 31;
        LayoutStyle layoutStyle3 = this.name;
        int iHashCode3 = (iHashCode2 + (layoutStyle3 == null ? 0 : layoutStyle3.hashCode())) * 31;
        LayoutStyle layoutStyle4 = this.desc;
        int iHashCode4 = (iHashCode3 + (layoutStyle4 == null ? 0 : layoutStyle4.hashCode())) * 31;
        LayoutStyle layoutStyle5 = this.line;
        int iHashCode5 = (iHashCode4 + (layoutStyle5 == null ? 0 : layoutStyle5.hashCode())) * 31;
        LayoutStyle layoutStyle6 = this.qrcode;
        return iHashCode5 + (layoutStyle6 != null ? layoutStyle6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewInfo(logo=");
        sb.append(this.logo);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", line=");
        sb.append(this.line);
        sb.append(", qrcode=");
        sb.append(this.qrcode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LayoutStyle getAvatar() {
        return this.avatar;
    }

    public final LayoutStyle getDesc() {
        return this.desc;
    }

    public final LayoutStyle getLine() {
        return this.line;
    }

    public final LayoutStyle getLogo() {
        return this.logo;
    }

    public final LayoutStyle getName() {
        return this.name;
    }

    public final LayoutStyle getQrcode() {
        return this.qrcode;
    }

    public ViewInfo(LayoutStyle layoutStyle, LayoutStyle layoutStyle2, LayoutStyle layoutStyle3, LayoutStyle layoutStyle4, LayoutStyle layoutStyle5, LayoutStyle layoutStyle6) {
        this.logo = layoutStyle;
        this.avatar = layoutStyle2;
        this.name = layoutStyle3;
        this.desc = layoutStyle4;
        this.line = layoutStyle5;
        this.qrcode = layoutStyle6;
    }
}
