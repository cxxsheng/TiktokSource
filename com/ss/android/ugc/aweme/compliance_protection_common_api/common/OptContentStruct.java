package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OptContentStruct implements Serializable {

    @SerializedName("background_image")
    public final String backgroundImage;

    @SerializedName("category")
    public final String category;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("logo_image")
    public final String logoImage;

    @SerializedName("show_dash")
    public final boolean showDash;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final OptContentStruct copy(String str, String str2, String str3, String str4, String str5, boolean z) {
        return new OptContentStruct(str, str2, str3, str4, str5, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptContentStruct)) {
            return false;
        }
        OptContentStruct optContentStruct = (OptContentStruct) obj;
        return Intrinsics.areEqual(this.title, optContentStruct.title) && Intrinsics.areEqual(this.category, optContentStruct.category) && Intrinsics.areEqual(this.content, optContentStruct.content) && Intrinsics.areEqual(this.logoImage, optContentStruct.logoImage) && Intrinsics.areEqual(this.backgroundImage, optContentStruct.backgroundImage) && this.showDash == optContentStruct.showDash;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logoImage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundImage;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.showDash ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptContentStruct(title=");
        sb.append(this.title);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", logoImage=");
        sb.append(this.logoImage);
        sb.append(", backgroundImage=");
        sb.append(this.backgroundImage);
        sb.append(", showDash=");
        sb.append(this.showDash);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getLogoImage() {
        return this.logoImage;
    }

    public final boolean getShowDash() {
        return this.showDash;
    }

    public final String getTitle() {
        return this.title;
    }

    public OptContentStruct() {
        this("", "", "", "", "", false);
    }

    public OptContentStruct(String str, String str2, String str3, String str4, String str5, boolean z) {
        this.title = str;
        this.category = str2;
        this.content = str3;
        this.logoImage = str4;
        this.backgroundImage = str5;
        this.showDash = z;
    }
}
