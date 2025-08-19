package com.ss.android.ugc.campaign.api.coin.fusion;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FlamePopup {

    @SerializedName("amount")
    public final int amount;

    @SerializedName("amount_type")
    public final int amountType;

    @SerializedName("btn_schema")
    public final String btnSchema;

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName("btn_type")
    public final int btnType;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    @SerializedName("popup_key")
    public final String popupKey;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final FlamePopup copy(String str, String str2, String str3, int i, int i2, int i3, String str4, String str5, String str6) {
        return new FlamePopup(str, str2, str3, i, i2, i3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlamePopup)) {
            return false;
        }
        FlamePopup flamePopup = (FlamePopup) obj;
        return Intrinsics.areEqual(this.popupKey, flamePopup.popupKey) && Intrinsics.areEqual(this.title, flamePopup.title) && Intrinsics.areEqual(this.subTitle, flamePopup.subTitle) && this.amount == flamePopup.amount && this.amountType == flamePopup.amountType && this.btnType == flamePopup.btnType && Intrinsics.areEqual(this.btnSchema, flamePopup.btnSchema) && Intrinsics.areEqual(this.btnText, flamePopup.btnText) && Intrinsics.areEqual(this.lynxSchema, flamePopup.lynxSchema);
    }

    public int hashCode() {
        String str = this.popupKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTitle;
        int iHashCode3 = (((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.amount) * 31) + this.amountType) * 31) + this.btnType) * 31;
        String str4 = this.btnSchema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.btnText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lynxSchema;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlamePopup(popupKey=");
        sb.append(this.popupKey);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", amountType=");
        sb.append(this.amountType);
        sb.append(", btnType=");
        sb.append(this.btnType);
        sb.append(", btnSchema=");
        sb.append(this.btnSchema);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(", lynxSchema=");
        sb.append(this.lynxSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAmount() {
        return this.amount;
    }

    public final int getAmountType() {
        return this.amountType;
    }

    public final String getBtnSchema() {
        return this.btnSchema;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final int getBtnType() {
        return this.btnType;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final String getPopupKey() {
        return this.popupKey;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public FlamePopup(String str, String str2, String str3, int i, int i2, int i3, String str4, String str5, String str6) {
        this.popupKey = str;
        this.title = str2;
        this.subTitle = str3;
        this.amount = i;
        this.amountType = i2;
        this.btnType = i3;
        this.btnSchema = str4;
        this.btnText = str5;
        this.lynxSchema = str6;
    }
}
