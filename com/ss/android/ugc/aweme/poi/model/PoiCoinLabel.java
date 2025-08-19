package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiCoinLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiCoinLabel> CREATOR = new C445510HSg(PoiCoinLabel.class);

    @SerializedName("amount")
    public final int amount;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("style")
    public final int style;

    @SerializedName("text")
    public final String text;

    public final PoiCoinLabel copy(int i, String str, int i2, String str2) {
        return new PoiCoinLabel(i, str, i2, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCoinLabel)) {
            return false;
        }
        PoiCoinLabel poiCoinLabel = (PoiCoinLabel) obj;
        return this.style == poiCoinLabel.style && Intrinsics.areEqual(this.text, poiCoinLabel.text) && this.amount == poiCoinLabel.amount && Intrinsics.areEqual(this.iconUrl, poiCoinLabel.iconUrl);
    }

    public int hashCode() {
        int i = this.style * 31;
        String str = this.text;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.amount) * 31;
        String str2 = this.iconUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCoinLabel(style=");
        sb.append(this.style);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.style);
        parcel.writeString(this.text);
        parcel.writeInt(this.amount);
        parcel.writeString(this.iconUrl);
    }

    public final int getAmount() {
        return this.amount;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public PoiCoinLabel() {
        this(0, null, 0, null);
    }

    public PoiCoinLabel(Parcel parcel) {
        this(0, null, 0, null);
        this.style = parcel.readInt();
        this.text = parcel.readString();
        this.amount = parcel.readInt();
        this.iconUrl = parcel.readString();
    }

    public PoiCoinLabel(int i, String str, int i2, String str2) {
        this.style = i;
        this.text = str;
        this.amount = i2;
        this.iconUrl = str2;
    }
}
