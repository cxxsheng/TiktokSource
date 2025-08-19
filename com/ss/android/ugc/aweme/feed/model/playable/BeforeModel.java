package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BeforeModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<BeforeModel> CREATOR = new C445510HSg(BeforeModel.class);

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("unit")
    public final String unit;

    @SerializedName("value")
    public final String value;

    public final BeforeModel copy(UrlModel urlModel, String str, String str2, String str3) {
        return new BeforeModel(urlModel, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BeforeModel)) {
            return false;
        }
        BeforeModel beforeModel = (BeforeModel) obj;
        return Intrinsics.areEqual(this.icon, beforeModel.icon) && Intrinsics.areEqual(this.title, beforeModel.title) && Intrinsics.areEqual(this.value, beforeModel.value) && Intrinsics.areEqual(this.unit, beforeModel.unit);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unit;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeforeModel(icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", unit=");
        sb.append(this.unit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.value);
        parcel.writeString(this.unit);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final String getValue() {
        return this.value;
    }

    public BeforeModel() {
        this(null, null, null, null);
    }

    public BeforeModel(Parcel parcel) {
        this(null, null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.value = parcel.readString();
        this.unit = parcel.readString();
    }

    public BeforeModel(UrlModel urlModel, String str, String str2, String str3) {
        this.icon = urlModel;
        this.title = str;
        this.value = str2;
        this.unit = str3;
    }
}
