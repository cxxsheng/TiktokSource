package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes54.dex */
public final class SearchTextCopyItem implements Parcelable {
    public static final Parcelable.Creator<SearchTextCopyItem> CREATOR = new C445510HSg(SearchTextCopyItem.class);

    @SerializedName("count")
    public Long count;

    @SerializedName("id")
    public Long id;
    public boolean isChecked;

    @SerializedName("name")
    public String text;

    @SerializedName("url_list")
    public List<? extends UrlModel> urlList;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.text);
        if (this.count == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.count.longValue());
        }
        parcel.writeTypedList(this.urlList);
        parcel.writeByte(this.isChecked ? (byte) 1 : (byte) 0);
    }

    public SearchTextCopyItem() {
    }

    public final Long LIZ() {
        return this.id;
    }

    public final String LIZIZ() {
        return this.text;
    }

    public final List<UrlModel> LIZJ() {
        return this.urlList;
    }

    public final boolean LIZLLL() {
        return this.isChecked;
    }

    public final void LJ(boolean z) {
        this.isChecked = z;
    }

    public SearchTextCopyItem(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.text = parcel.readString();
        if (parcel.readByte() == 0) {
            this.count = null;
        } else {
            this.count = Long.valueOf(parcel.readLong());
        }
        this.urlList = parcel.createTypedArrayList(UrlModel.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isChecked = z;
    }
}
