package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SimilarSticker implements Serializable, Parcelable {
    public static final Parcelable.Creator<SimilarSticker> CREATOR = new C445510HSg(SimilarSticker.class);

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;

    @SerializedName("user_count")
    public final int userCount;

    public final SimilarSticker copy(String str, String str2, UrlModel urlModel, int i) {
        return new SimilarSticker(str, str2, urlModel, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarSticker)) {
            return false;
        }
        SimilarSticker similarSticker = (SimilarSticker) obj;
        return Intrinsics.areEqual(this.id, similarSticker.id) && Intrinsics.areEqual(this.name, similarSticker.name) && Intrinsics.areEqual(this.iconUrl, similarSticker.iconUrl) && this.userCount == similarSticker.userCount;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.iconUrl;
        return ((iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0)) * 31) + this.userCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimilarSticker(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", userCount=");
        sb.append(this.userCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeInt(this.userCount);
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getUserCount() {
        return this.userCount;
    }

    public SimilarSticker() {
        this("", "", null, 0);
    }

    public SimilarSticker(Parcel parcel) {
        this("", "", null, 0);
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.userCount = parcel.readInt();
    }

    public SimilarSticker(String str, String str2, UrlModel urlModel, int i) {
        this.id = str;
        this.name = str2;
        this.iconUrl = urlModel;
        this.userCount = i;
    }
}
