package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class HotSearchAdData implements Serializable, Parcelable {
    public static final Parcelable.Creator<HotSearchAdData> CREATOR = new C445510HSg(HotSearchAdData.class);

    @SerializedName("click_track_url_list")
    public UrlModel clickTrackUrl;

    @SerializedName("creative_id")
    public long creativeId;

    @SerializedName("is_preview")
    public boolean isPreiew;

    @SerializedName("item_id_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String itemIdList;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("track_url_list")
    public UrlModel trackUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.creativeId);
        parcel.writeString(this.logExtra);
        parcel.writeParcelable(this.clickTrackUrl, i);
        parcel.writeParcelable(this.trackUrl, i);
        parcel.writeByte(this.isPreiew ? (byte) 1 : (byte) 0);
        parcel.writeString(this.itemIdList);
    }

    public HotSearchAdData() {
    }

    public UrlModel getClickTrackUrl() {
        return this.clickTrackUrl;
    }

    public long getCreativeId() {
        return this.creativeId;
    }

    public String getItemIdList() {
        return this.itemIdList;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public UrlModel getTrackUrl() {
        return this.trackUrl;
    }

    public boolean isPreiew() {
        return this.isPreiew;
    }

    public HotSearchAdData(Parcel parcel) {
        boolean z;
        this.creativeId = parcel.readLong();
        this.logExtra = parcel.readString();
        this.clickTrackUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.trackUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isPreiew = z;
        this.itemIdList = parcel.readString();
    }
}
