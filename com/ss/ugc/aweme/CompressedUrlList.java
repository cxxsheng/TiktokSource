package com.ss.ugc.aweme;

import X.C0E82;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.util.List;
import kotlinx.serialization.Serializable;

@Serializable(with = C0E82.class)
/* loaded from: classes36.dex */
public final class CompressedUrlList implements java.io.Serializable, Parcelable {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("param_common")
    public String paramCommon;

    @SerializedName("uri_common")
    public String uriCommon;

    @SerializedName("url_list")
    public List<String> urlList;
    public static final Parcelable.Creator<CompressedUrlList> CREATOR = new C445510HSg(CompressedUrlList.class);
    public static final ProtoAdapter<CompressedUrlList> ADAPTER = new ProtobufCompressedUrlListV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeString(this.uriCommon);
        parcel.writeString(this.paramCommon);
        parcel.writeStringList(this.urlList);
    }

    public CompressedUrlList() {
    }

    public String getParamCommon() {
        return this.paramCommon;
    }

    public String getUriCommon() {
        return this.uriCommon;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public Boolean getEnable() {
        return Boolean.valueOf(this.enable);
    }

    public CompressedUrlList(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        this.uriCommon = parcel.readString();
        this.paramCommon = parcel.readString();
        this.urlList = parcel.createStringArrayList();
    }
}
