package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiOpCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiOpCardStruct> CREATOR = new C445510HSg(PoiOpCardStruct.class);

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("location_index")
    public long locationIndex;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public PoiOpCardStruct(Parcel parcel) {
        this.title = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.description = parcel.readString();
        this.locationIndex = parcel.readLong();
        this.schema = parcel.readString();
        this.cardId = parcel.readString();
    }

    public final PoiOpCardStruct copy(String str, UrlModel urlModel, String str2, long j, String str3, String str4) {
        return new PoiOpCardStruct(str, urlModel, str2, j, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiOpCardStruct)) {
            return false;
        }
        PoiOpCardStruct poiOpCardStruct = (PoiOpCardStruct) obj;
        return Intrinsics.areEqual(this.title, poiOpCardStruct.title) && Intrinsics.areEqual(this.cover, poiOpCardStruct.cover) && Intrinsics.areEqual(this.description, poiOpCardStruct.description) && this.locationIndex == poiOpCardStruct.locationIndex && Intrinsics.areEqual(this.schema, poiOpCardStruct.schema) && Intrinsics.areEqual(this.cardId, poiOpCardStruct.cardId);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.cover;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j = this.locationIndex;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.schema;
        int iHashCode4 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiOpCardStruct(title=");
        sb.append(this.title);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", locationIndex=");
        sb.append(this.locationIndex);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeParcelable(this.cover, i);
        parcel.writeString(this.description);
        parcel.writeLong(this.locationIndex);
        parcel.writeString(this.schema);
        parcel.writeString(this.cardId);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final long getLocationIndex() {
        return this.locationIndex;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setLocationIndex(long j) {
        this.locationIndex = j;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public PoiOpCardStruct(String str, UrlModel urlModel, String str2, long j, String str3, String str4) {
        this.title = str;
        this.cover = urlModel;
        this.description = str2;
        this.locationIndex = j;
        this.schema = str3;
        this.cardId = str4;
    }
}
