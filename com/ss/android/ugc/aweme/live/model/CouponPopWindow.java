package com.ss.android.ugc.aweme.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CouponPopWindow implements Serializable {

    @SerializedName("background_url")
    public final String bgUrl;

    @SerializedName("can_use_date")
    public final String canUseDate;

    @SerializedName("click_btn_txt")
    public final String clickButtonText;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String text;

    public final CouponPopWindow copy(String str, String str2, String str3, String str4) {
        return new CouponPopWindow(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponPopWindow)) {
            return false;
        }
        CouponPopWindow couponPopWindow = (CouponPopWindow) obj;
        return Intrinsics.areEqual(this.text, couponPopWindow.text) && Intrinsics.areEqual(this.canUseDate, couponPopWindow.canUseDate) && Intrinsics.areEqual(this.clickButtonText, couponPopWindow.clickButtonText) && Intrinsics.areEqual(this.bgUrl, couponPopWindow.bgUrl);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.canUseDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponPopWindow(text=");
        sb.append(this.text);
        sb.append(", canUseDate=");
        sb.append(this.canUseDate);
        sb.append(", clickButtonText=");
        sb.append(this.clickButtonText);
        sb.append(", bgUrl=");
        sb.append(this.bgUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgUrl() {
        return this.bgUrl;
    }

    public final String getCanUseDate() {
        return this.canUseDate;
    }

    public final String getClickButtonText() {
        return this.clickButtonText;
    }

    public final String getText() {
        return this.text;
    }

    public CouponPopWindow() {
        this(null, null, null, null);
    }

    public CouponPopWindow(String str, String str2, String str3, String str4) {
        this.text = str;
        this.canUseDate = str2;
        this.clickButtonText = str3;
        this.bgUrl = str4;
    }
}
