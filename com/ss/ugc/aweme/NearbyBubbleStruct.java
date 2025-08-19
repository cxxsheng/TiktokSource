package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes17.dex */
public final class NearbyBubbleStruct implements Serializable, Parcelable {

    @SerializedName("bubble_after_search_mob")
    public String bubbleAfterSearchMob;

    @SerializedName("bubble_attribute")
    public int bubbleAttribute;

    @SerializedName("bubble_icon_url")
    public UrlModel bubbleIconUrl;

    @SerializedName("bubble_img_type")
    public int bubbleImgType;

    @SerializedName("bubble_img_url")
    public UrlModel bubbleImgUrl;

    @SerializedName("day_frequency")
    public int dayFrequency;

    @SerializedName("dot_style")
    public int dotStyle;

    @SerializedName("dot_text")
    public String dotText;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("festival_name")
    public String festivalName;

    @SerializedName("frequency")
    public int frequency;

    @SerializedName("guide_dsl")
    public String guideDsl;

    @SerializedName("life_bubble_show_condition")
    public List<Integer> lifeBubbleShowCondition;
    public String logId;

    @SerializedName("mall_bubble_impression_message")
    public String mallBubbleImpressionMessage;

    @SerializedName("nearby_diamond_message")
    public String nearbyDiamondMessage;
    public NearbyTabDotInfo nearbyDotInfo;
    public NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;

    @SerializedName("nearby_tab_bubble_message")
    public String nearbyTabBubbleMessage;

    @SerializedName("nearby_tab_bubble_mob_extra")
    public String nearbyTabBubbleMobExtra;
    public HashMap<String, String> nearbyTabBubbleMobExtraMap;

    @SerializedName("nearby_tab_bubble_moment")
    public String nearbyTabBubbleMoment;

    @SerializedName("nearby_tab_bubble_text")
    public String nearbyTabBubbleText;

    @SerializedName("nearby_tab_bubble_type")
    public Integer nearbyTabBubbleType;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("style")
    public int style;
    public static final Parcelable.Creator<NearbyBubbleStruct> CREATOR = new C445510HSg(NearbyBubbleStruct.class);
    public static final ProtoAdapter<NearbyBubbleStruct> ADAPTER = new ProtobufNearbyTabBubbleStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nearbyTabBubbleText);
        parcel.writeString(this.nearbyTabBubbleMessage);
        parcel.writeString(this.nearbyDiamondMessage);
        if (this.nearbyTabBubbleType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.nearbyTabBubbleType.intValue());
        }
        parcel.writeList(this.lifeBubbleShowCondition);
        parcel.writeString(this.mallBubbleImpressionMessage);
        parcel.writeString(this.nearbyTabBubbleMobExtra);
        parcel.writeString(this.bubbleAfterSearchMob);
        parcel.writeMap(this.nearbyTabBubbleMobExtraMap);
        parcel.writeString(this.logId);
        parcel.writeString(this.nearbyTabBubbleMoment);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeInt(this.frequency);
        parcel.writeInt(this.dayFrequency);
        parcel.writeString(this.festivalName);
        parcel.writeString(this.extra);
        parcel.writeInt(this.bubbleAttribute);
        parcel.writeInt(this.style);
        parcel.writeParcelable(this.bubbleImgUrl, i);
        parcel.writeInt(this.bubbleImgType);
        parcel.writeParcelable(this.bubbleIconUrl, i);
        parcel.writeInt(this.dotStyle);
        parcel.writeString(this.dotText);
        parcel.writeString(this.guideDsl);
        parcel.writeParcelable(this.nearbyGeneralBubbleStruct, i);
        parcel.writeParcelable(this.nearbyDotInfo, i);
    }

    public NearbyBubbleStruct() {
    }

    public int getAttributeSafety() {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.nearbyGeneralBubbleStruct;
        if (nearbyGeneralBubbleStruct != null && nearbyGeneralBubbleStruct.getAttribute() != 0) {
            return this.nearbyGeneralBubbleStruct.getAttribute();
        }
        return this.bubbleAttribute;
    }

    public int getTypeSafety() {
        if (this.nearbyTabBubbleType == null) {
            return 0;
        }
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.nearbyGeneralBubbleStruct;
        if (nearbyGeneralBubbleStruct != null && nearbyGeneralBubbleStruct.getType() != null && this.nearbyGeneralBubbleStruct.getType().intValue() > 0) {
            return this.nearbyGeneralBubbleStruct.getType().intValue();
        }
        return this.nearbyTabBubbleType.intValue();
    }

    public NearbyBubbleStruct(Parcel parcel) {
        Integer numValueOf;
        this.nearbyTabBubbleText = parcel.readString();
        this.nearbyTabBubbleMessage = parcel.readString();
        this.nearbyDiamondMessage = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.nearbyTabBubbleType = numValueOf;
        this.lifeBubbleShowCondition = parcel.readArrayList(NearbyBubbleStruct.class.getClassLoader());
        this.mallBubbleImpressionMessage = parcel.readString();
        this.nearbyTabBubbleMobExtra = parcel.readString();
        this.bubbleAfterSearchMob = parcel.readString();
        this.nearbyTabBubbleMobExtraMap = parcel.readHashMap(NearbyBubbleStruct.class.getClassLoader());
        this.logId = parcel.readString();
        this.nearbyTabBubbleMoment = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.frequency = parcel.readInt();
        this.dayFrequency = parcel.readInt();
        this.festivalName = parcel.readString();
        this.extra = parcel.readString();
        this.bubbleAttribute = parcel.readInt();
        this.style = parcel.readInt();
        this.bubbleImgUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bubbleImgType = parcel.readInt();
        this.bubbleIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dotStyle = parcel.readInt();
        this.dotText = parcel.readString();
        this.guideDsl = parcel.readString();
        this.nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) parcel.readParcelable(NearbyGeneralBubbleStruct.class.getClassLoader());
        this.nearbyDotInfo = (NearbyTabDotInfo) parcel.readParcelable(NearbyTabDotInfo.class.getClassLoader());
    }
}
