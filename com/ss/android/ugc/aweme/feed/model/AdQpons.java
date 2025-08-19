package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes35.dex */
public final class AdQpons implements Parcelable {
    public static final Parcelable.Creator<AdQpons> CREATOR = new C445510HSg(AdQpons.class);

    @SerializedName("action_type")
    public final int actionType;

    @SerializedName("qpon_label_img_card")
    public final String card_icon;

    @SerializedName("qpon_label_img")
    public final String icon;

    @SerializedName("qpon_industry")
    public final String industry;

    @SerializedName("qpon_label")
    public final String label;

    @SerializedName("show_time")
    public final int showTime;

    @SerializedName("qpon_tag")
    public final String tag;

    @SerializedName("qpon_text")
    public final String title;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdQpons)) {
            return false;
        }
        AdQpons adQpons = (AdQpons) obj;
        return Intrinsics.areEqual(this.label, adQpons.label) && Intrinsics.areEqual(this.title, adQpons.title) && Intrinsics.areEqual(this.tag, adQpons.tag) && this.showTime == adQpons.showTime && this.actionType == adQpons.actionType && Intrinsics.areEqual(this.icon, adQpons.icon) && Intrinsics.areEqual(this.card_icon, adQpons.card_icon) && Intrinsics.areEqual(this.industry, adQpons.industry);
    }

    public final int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tag;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.showTime) * 31) + this.actionType) * 31;
        String str4 = this.icon;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.card_icon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.industry;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdQpons(label=");
        sb.append(this.label);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", showTime=");
        sb.append(this.showTime);
        sb.append(", actionType=");
        sb.append(this.actionType);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", card_icon=");
        sb.append(this.card_icon);
        sb.append(", industry=");
        sb.append(this.industry);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.label);
        parcel.writeString(this.title);
        parcel.writeString(this.tag);
        parcel.writeInt(this.showTime);
        parcel.writeInt(this.actionType);
        parcel.writeString(this.icon);
        parcel.writeString(this.card_icon);
        parcel.writeString(this.industry);
    }

    public final int LIZ() {
        return this.actionType;
    }

    public final String LIZLLL() {
        return this.icon;
    }

    public final String LJ() {
        return this.label;
    }

    public final int LJFF() {
        return this.showTime;
    }

    public final String LJI() {
        return this.title;
    }

    public AdQpons() {
        this("", "", "", 0, 0, "", "", "");
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.label);
        sb.append((char) 65372);
        sb.append(this.title);
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        String str = this.icon;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append("｜");
        } else {
            String str2 = this.label;
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.label);
                sb2.append((char) 65372);
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        sb.append(this.title);
        String str3 = this.tag;
        if (str3 != null && str3.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((char) 65372);
            sb3.append(this.tag);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getQponBonusCoinText() {
        Integer intOrNull;
        String strValueOf;
        String str = this.title;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            int iIntValue = intOrNull.intValue();
            if (iIntValue >= 10000) {
                double d = iIntValue / 10000.0d;
                if (((int) (10 * d)) % 10 == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((int) d);
                    sb.append((char) 19975);
                    strValueOf = StringBuilderCache.release(sb);
                } else {
                    String str2 = String.format("%.1f万", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    return str2;
                }
            } else {
                strValueOf = String.valueOf(iIntValue);
            }
            if (strValueOf != null) {
                return strValueOf;
            }
        }
        return "";
    }

    public AdQpons(Parcel parcel) {
        this("", "", "", 0, 0, "", "", "");
        this.label = parcel.readString();
        this.title = parcel.readString();
        this.tag = parcel.readString();
        this.showTime = parcel.readInt();
        this.actionType = parcel.readInt();
        this.icon = parcel.readString();
        this.card_icon = parcel.readString();
        this.industry = parcel.readString();
    }

    public AdQpons(String str, String str2, String str3, int i, int i2, String str4, String str5, String str6) {
        this.label = str;
        this.title = str2;
        this.tag = str3;
        this.showTime = i;
        this.actionType = i2;
        this.icon = str4;
        this.card_icon = str5;
        this.industry = str6;
    }
}
