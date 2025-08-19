package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class AdFeedbackTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdFeedbackTag> CREATOR = new C445510HSg(AdFeedbackTag.class);
    public Integer disLikeReasonPosition;
    public Integer icon;

    @SerializedName("id")
    public String id;
    public boolean isDetailItem;
    public boolean isSelect;
    public int itemType;

    @SerializedName("name")
    public String name;

    @SerializedName("is_positive")
    public Integer positive;

    @SerializedName("sub_filter_words")
    public List<? extends AdFeedbackTag> subAdFeedbackTag;
    public String subInputReason;

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        if (this.positive == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.positive.intValue());
        }
        parcel.writeTypedList(this.subAdFeedbackTag);
        if (this.icon == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.icon.intValue());
        }
        if (this.disLikeReasonPosition == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.disLikeReasonPosition.intValue());
        }
        parcel.writeInt(this.itemType);
        parcel.writeByte(this.isSelect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDetailItem ? (byte) 1 : (byte) 0);
        parcel.writeString(this.subInputReason);
    }

    public final Integer getDisLikeReasonPosition() {
        return this.disLikeReasonPosition;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getPositive() {
        return this.positive;
    }

    public String getReportName() {
        return this.name;
    }

    public final List<AdFeedbackTag> getSubAdFeedbackTag() {
        return this.subAdFeedbackTag;
    }

    public final String getSubInputReason() {
        return this.subInputReason;
    }

    public final boolean isDetailItem() {
        return this.isDetailItem;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final int getItemType() {
        int i = this.itemType;
        if (i == -1) {
            return 1;
        }
        return i;
    }

    public final boolean isHeader() {
        if (this.id == null) {
            return true;
        }
        return false;
    }

    public final boolean isPositive() {
        Integer num = this.positive;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public AdFeedbackTag() {
        this.positive = -1;
        this.disLikeReasonPosition = -1;
        this.itemType = -1;
        this.subInputReason = "";
    }

    public final void setDetailItem(boolean z) {
        this.isDetailItem = z;
    }

    public final void setDisLikeReasonPosition(Integer num) {
        this.disLikeReasonPosition = num;
    }

    public final void setIcon(Integer num) {
        this.icon = num;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPositive(Integer num) {
        this.positive = num;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setSubAdFeedbackTag(List<? extends AdFeedbackTag> list) {
        this.subAdFeedbackTag = list;
    }

    public final void setSubInputReason(String str) {
        this.subInputReason = str;
    }

    public AdFeedbackTag(Parcel parcel) {
        boolean z;
        this.positive = -1;
        this.disLikeReasonPosition = -1;
        this.itemType = -1;
        this.subInputReason = "";
        this.id = parcel.readString();
        this.name = parcel.readString();
        if (parcel.readByte() == 0) {
            this.positive = null;
        } else {
            this.positive = Integer.valueOf(parcel.readInt());
        }
        this.subAdFeedbackTag = parcel.createTypedArrayList(CREATOR);
        if (parcel.readByte() == 0) {
            this.icon = null;
        } else {
            this.icon = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.disLikeReasonPosition = null;
        } else {
            this.disLikeReasonPosition = Integer.valueOf(parcel.readInt());
        }
        this.itemType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isSelect = z;
        this.isDetailItem = parcel.readByte() != 0;
        this.subInputReason = parcel.readString();
    }
}
