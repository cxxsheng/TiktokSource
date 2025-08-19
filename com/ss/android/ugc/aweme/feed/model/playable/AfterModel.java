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

/* loaded from: classes7.dex */
public final class AfterModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AfterModel> CREATOR = new C445510HSg(AfterModel.class);

    @SerializedName("end_time")
    public final String endTime;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("start_time")
    public final String startTime;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("unit")
    public final String unit;

    @SerializedName("value")
    public final String value;

    public final AfterModel copy(UrlModel urlModel, String str, String str2, String str3, String str4, String str5) {
        return new AfterModel(urlModel, str, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AfterModel)) {
            return false;
        }
        AfterModel afterModel = (AfterModel) obj;
        return Intrinsics.areEqual(this.icon, afterModel.icon) && Intrinsics.areEqual(this.title, afterModel.title) && Intrinsics.areEqual(this.value, afterModel.value) && Intrinsics.areEqual(this.unit, afterModel.unit) && Intrinsics.areEqual(this.startTime, afterModel.startTime) && Intrinsics.areEqual(this.endTime, afterModel.endTime);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unit;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.startTime;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.endTime;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AfterModel(icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", unit=");
        sb.append(this.unit);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.value);
        parcel.writeString(this.unit);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getStartTime() {
        return this.startTime;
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

    public AfterModel() {
        this(null, null, null, null, null, null);
    }

    public AfterModel(Parcel parcel) {
        this(null, null, null, null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.value = parcel.readString();
        this.unit = parcel.readString();
        this.startTime = parcel.readString();
        this.endTime = parcel.readString();
    }

    public AfterModel(UrlModel urlModel, String str, String str2, String str3, String str4, String str5) {
        this.icon = urlModel;
        this.title = str;
        this.value = str2;
        this.unit = str3;
        this.startTime = str4;
        this.endTime = str5;
    }
}
