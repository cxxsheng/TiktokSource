package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class FollowingListSecondaryInformationStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FollowingListSecondaryInformationStruct> CREATOR = new C445510HSg(FollowingListSecondaryInformationStruct.class);

    @SerializedName("secondary_information_priority")
    public int informationPriority;

    @SerializedName("secondary_information_recall_day")
    public int recallDay;

    @SerializedName("secondary_information_ecom_label_type")
    public String secondaryEcomLabelType;

    @SerializedName("secondary_information_group_list_text")
    public String secondaryGroupListText;

    @SerializedName("secondary_infomation_label_style")
    public SecondaryInformationLabelStyleStruct secondaryLabelStyle;

    @SerializedName("secondary_information_text")
    public String secondaryText;

    @SerializedName("secondary_information_text_type")
    public int secondaryTextType;

    @SerializedName("secondary_information_track_info")
    public String trackInfo;

    public interface InformationPriority {
    }

    public interface TextType {
    }

    public interface VerificationType {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.informationPriority);
        parcel.writeString(this.secondaryText);
        parcel.writeInt(this.secondaryTextType);
        parcel.writeString(this.secondaryEcomLabelType);
        parcel.writeParcelable(this.secondaryLabelStyle, i);
        parcel.writeString(this.secondaryGroupListText);
        parcel.writeString(this.trackInfo);
        parcel.writeInt(this.recallDay);
    }

    public int getInformationPriority() {
        return this.informationPriority;
    }

    public int getRecallDay() {
        return this.recallDay;
    }

    public String getSecondaryEcomLabelType() {
        return this.secondaryEcomLabelType;
    }

    public String getSecondaryGroupListText() {
        return this.secondaryGroupListText;
    }

    public SecondaryInformationLabelStyleStruct getSecondaryLabelStyle() {
        return this.secondaryLabelStyle;
    }

    public String getSecondaryText() {
        return this.secondaryText;
    }

    public int getSecondaryTextType() {
        return this.secondaryTextType;
    }

    public FollowingListSecondaryInformationStruct() {
        this.recallDay = 7;
    }

    public void setRecallDay(int i) {
        this.recallDay = i;
    }

    public FollowingListSecondaryInformationStruct(Parcel parcel) {
        this.recallDay = 7;
        this.informationPriority = parcel.readInt();
        this.secondaryText = parcel.readString();
        this.secondaryTextType = parcel.readInt();
        this.secondaryEcomLabelType = parcel.readString();
        this.secondaryLabelStyle = (SecondaryInformationLabelStyleStruct) parcel.readParcelable(SecondaryInformationLabelStyleStruct.class.getClassLoader());
        this.secondaryGroupListText = parcel.readString();
        this.trackInfo = parcel.readString();
        this.recallDay = parcel.readInt();
    }
}
