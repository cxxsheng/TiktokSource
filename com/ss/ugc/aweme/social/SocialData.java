package com.ss.ugc.aweme.social;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.model.SocialModel;
import com.ss.ugc.aweme.social.SocialData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SocialData implements Parcelable, Serializable {
    public static final Parcelable.Creator<SocialData> CREATOR = new Parcelable.Creator<SocialData>() { // from class: X.0LBP
        @Override // android.os.Parcelable.Creator
        public final SocialData[] newArray(int i) {
            return new SocialData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SocialData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            SocialModel socialModel = (SocialModel) parcel.readParcelable(SocialData.class.getClassLoader());
            int i = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new SocialData(string, socialModel, i, string2, string3, string4, numValueOf, boolValueOf);
        }
    };

    @SerializedName("delivered_music_id")
    public String deliveredMusicId;

    @SerializedName("distribute_circle")
    public Integer distributeCircle;

    @SerializedName("extra_social_express_type")
    public int extraSocialExpressType;

    @SerializedName("fake_distribute_circle")
    public Boolean fakeDistributeCircle;

    @SerializedName("group_type")
    public String groupType;

    @SerializedName("school_id")
    public String schoolId;

    @SerializedName("social_data")
    public String socialData;

    @SerializedName("socialModel")
    public SocialModel socialmodel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.socialData);
        dest.writeParcelable(this.socialmodel, i);
        dest.writeInt(this.extraSocialExpressType);
        dest.writeString(this.deliveredMusicId);
        dest.writeString(this.groupType);
        dest.writeString(this.schoolId);
        Integer num = this.distributeCircle;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.fakeDistributeCircle;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final String getDeliveredMusicId() {
        return this.deliveredMusicId;
    }

    public final Integer getDistributeCircle() {
        return this.distributeCircle;
    }

    public final int getExtraSocialExpressType() {
        return this.extraSocialExpressType;
    }

    public final Boolean getFakeDistributeCircle() {
        return this.fakeDistributeCircle;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getSchoolId() {
        return this.schoolId;
    }

    public final String getSocialData() {
        return this.socialData;
    }

    public final SocialModel getSocialmodel() {
        return this.socialmodel;
    }

    public SocialData() {
        this(null, null, 0, null, null, null, null, null);
    }

    public final void setDeliveredMusicId(String str) {
        this.deliveredMusicId = str;
    }

    public final void setDistributeCircle(Integer num) {
        this.distributeCircle = num;
    }

    public final void setExtraSocialExpressType(int i) {
        this.extraSocialExpressType = i;
    }

    public final void setFakeDistributeCircle(Boolean bool) {
        this.fakeDistributeCircle = bool;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setSchoolId(String str) {
        this.schoolId = str;
    }

    public final void setSocialData(String str) {
        this.socialData = str;
    }

    public final void setSocialmodel(SocialModel socialModel) {
        this.socialmodel = socialModel;
    }

    public SocialData(String str, SocialModel socialModel, int i, String str2, String str3, String str4, Integer num, Boolean bool) {
        this.socialData = str;
        this.socialmodel = socialModel;
        this.extraSocialExpressType = i;
        this.deliveredMusicId = str2;
        this.groupType = str3;
        this.schoolId = str4;
        this.distributeCircle = num;
        this.fakeDistributeCircle = bool;
    }
}
