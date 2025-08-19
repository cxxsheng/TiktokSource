package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class RecommendAwemeItem implements Serializable, Parcelable {

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("dynamic_cover")
    public UrlModel dynamicCover;

    @SerializedName("media_type")
    public Long mediaType;
    public static final Parcelable.Creator<RecommendAwemeItem> CREATOR = new C445510HSg(RecommendAwemeItem.class);
    public static final ProtoAdapter<RecommendAwemeItem> ADAPTER = new ProtobufRecommendItemStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aid);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.dynamicCover, i);
        if (this.mediaType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.mediaType.longValue());
        }
    }

    public RecommendAwemeItem() {
    }

    public String getAid() {
        return this.aid;
    }

    public UrlModel getCover() {
        return this.cover;
    }

    public UrlModel getDynamicCover() {
        return this.dynamicCover;
    }

    public String getMediaType() {
        Long l = this.mediaType;
        if (l == null) {
            return "";
        }
        return String.valueOf(l);
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setDynamicCover(UrlModel urlModel) {
        this.dynamicCover = urlModel;
    }

    public void setMediaType(long j) {
        this.mediaType = Long.valueOf(j);
    }

    public RecommendAwemeItem(Parcel parcel) {
        Long lValueOf;
        this.aid = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dynamicCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.mediaType = lValueOf;
    }
}
