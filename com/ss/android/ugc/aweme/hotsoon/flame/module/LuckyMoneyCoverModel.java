package com.ss.android.ugc.aweme.hotsoon.flame.module;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LuckyMoneyCoverModel implements Serializable {

    @SerializedName("amount")
    public final String amount;

    @SerializedName("bottom_text")
    public final String bottomText;

    @SerializedName("open_schema")
    public final String openSchema;

    @SerializedName("tag")
    public final UrlModel tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("unit")
    public final String unit;

    public final LuckyMoneyCoverModel copy(String str, String str2, String str3, UrlModel urlModel, String str4, String str5) {
        return new LuckyMoneyCoverModel(str, str2, str3, urlModel, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LuckyMoneyCoverModel)) {
            return false;
        }
        LuckyMoneyCoverModel luckyMoneyCoverModel = (LuckyMoneyCoverModel) obj;
        return Intrinsics.areEqual(this.title, luckyMoneyCoverModel.title) && Intrinsics.areEqual(this.amount, luckyMoneyCoverModel.amount) && Intrinsics.areEqual(this.unit, luckyMoneyCoverModel.unit) && Intrinsics.areEqual(this.tag, luckyMoneyCoverModel.tag) && Intrinsics.areEqual(this.bottomText, luckyMoneyCoverModel.bottomText) && Intrinsics.areEqual(this.openSchema, luckyMoneyCoverModel.openSchema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.amount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unit;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.tag;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.bottomText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.openSchema;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyMoneyCoverModel(title=");
        sb.append(this.title);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", unit=");
        sb.append(this.unit);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", bottomText=");
        sb.append(this.bottomText);
        sb.append(", openSchema=");
        sb.append(this.openSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBottomText() {
        return this.bottomText;
    }

    public final String getOpenSchema() {
        return this.openSchema;
    }

    public final UrlModel getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUnit() {
        return this.unit;
    }

    public LuckyMoneyCoverModel() {
        this("", "", "", null, "", null);
    }

    public LuckyMoneyCoverModel(String str, String str2, String str3, UrlModel urlModel, String str4, String str5) {
        this.title = str;
        this.amount = str2;
        this.unit = str3;
        this.tag = urlModel;
        this.bottomText = str4;
        this.openSchema = str5;
    }
}
