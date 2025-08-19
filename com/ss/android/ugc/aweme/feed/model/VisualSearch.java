package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class VisualSearch implements Serializable, Parcelable {

    @SerializedName("entry_text")
    public String entryText;

    @SerializedName("visual_search_goods_label")
    public String visualSearchGoodsLabel;

    @SerializedName("visual_search_img")
    public UrlModel visualSearchImage;

    @SerializedName("visual_search_show_entry")
    public boolean visualSearchShowEntry;
    public static final Parcelable.Creator<VisualSearch> CREATOR = new C445510HSg(VisualSearch.class);
    public static final ProtoAdapter<VisualSearch> ADAPTER = new ProtobufVisualSearchStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.visualSearchShowEntry ? (byte) 1 : (byte) 0);
        parcel.writeString(this.visualSearchGoodsLabel);
        parcel.writeParcelable(this.visualSearchImage, i);
        parcel.writeString(this.entryText);
    }

    public VisualSearch() {
    }

    public String getVisualSearchGoodsLabel() {
        return this.visualSearchGoodsLabel;
    }

    public UrlModel getVisualSearchImage() {
        return this.visualSearchImage;
    }

    public boolean getVisualSearchShowEntry() {
        return this.visualSearchShowEntry;
    }

    public VisualSearch(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.visualSearchShowEntry = z;
        this.visualSearchGoodsLabel = parcel.readString();
        this.visualSearchImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.entryText = parcel.readString();
    }
}
