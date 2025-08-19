package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class SearchTextCopyParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchTextCopyParams> CREATOR = new C445510HSg(SearchTextCopyParams.class);

    @SerializedName("botton_text")
    public final String buttonText;

    @SerializedName("contents")
    public final List<SearchTextCopyItem> contents;

    @SerializedName("has_copy_write")
    public final Boolean hasTextCopy;

    @SerializedName("show_delay")
    public final Integer showDelay;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.hasTextCopy == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasTextCopy.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.showDelay == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showDelay.intValue());
        }
        parcel.writeString(this.buttonText);
        parcel.writeTypedList(this.contents);
    }

    public SearchTextCopyParams() {
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final List<SearchTextCopyItem> getContents() {
        return this.contents;
    }

    public final Boolean getHasTextCopy() {
        return this.hasTextCopy;
    }

    public final Integer getShowDelay() {
        return this.showDelay;
    }

    public SearchTextCopyParams(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.hasTextCopy = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.hasTextCopy = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.showDelay = null;
        } else {
            this.showDelay = Integer.valueOf(parcel.readInt());
        }
        this.buttonText = parcel.readString();
        this.contents = parcel.createTypedArrayList(SearchTextCopyItem.CREATOR);
    }
}
