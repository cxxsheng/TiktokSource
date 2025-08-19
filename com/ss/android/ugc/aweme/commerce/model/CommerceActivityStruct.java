package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class CommerceActivityStruct implements Serializable, Parcelable {

    @SerializedName("act_type")
    public int actType;

    @SerializedName("appear_time")
    public long appearTime;
    public String authorId;

    @SerializedName("click_track_url_list")
    public UrlModel clickTrackUrlList;

    @SerializedName("compliance_data")
    public String complianceData;

    @SerializedName("config_id")
    public String configId;

    @SerializedName("end_time")
    public long endTime;
    public String enterFrom;
    public String groupId;

    @SerializedName("image")
    public UrlModel image;

    @SerializedName("jump_open_url")
    public String jumpOpenUrl;

    @SerializedName("jump_web_url")
    public String jumpWebUrl;

    @SerializedName("lottie")
    public String sourceUrlLottie;

    @SerializedName("material_type")
    public int sourceUrlType;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("time_range")
    public List<ActivityTimeRange> timeRange;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_url_list")
    public UrlModel trackUrlList;
    public static final Parcelable.Creator<CommerceActivityStruct> CREATOR = new C445510HSg(CommerceActivityStruct.class);
    public static final ProtoAdapter<CommerceActivityStruct> ADAPTER = new ProtobufCommerceActivityStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.actType);
        parcel.writeInt(this.sourceUrlType);
        parcel.writeParcelable(this.image, i);
        parcel.writeString(this.sourceUrlLottie);
        parcel.writeString(this.jumpWebUrl);
        parcel.writeString(this.jumpOpenUrl);
        parcel.writeString(this.title);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeTypedList(this.timeRange);
        parcel.writeParcelable(this.trackUrlList, i);
        parcel.writeParcelable(this.clickTrackUrlList, i);
        parcel.writeLong(this.appearTime);
        parcel.writeString(this.groupId);
        parcel.writeString(this.authorId);
        parcel.writeString(this.enterFrom);
        parcel.writeString(this.configId);
        parcel.writeString(this.complianceData);
    }

    public int getActType() {
        return this.actType;
    }

    public long getAppearTime() {
        return this.appearTime;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public UrlModel getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public String getComplianceData() {
        return this.complianceData;
    }

    public String getConfigId() {
        return this.configId;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public UrlModel getImage() {
        return this.image;
    }

    public String getJumpOpenUrl() {
        return this.jumpOpenUrl;
    }

    public String getJumpWebUrl() {
        return this.jumpWebUrl;
    }

    public String getSourceUrlLottie() {
        return this.sourceUrlLottie;
    }

    public int getSourceUrlType() {
        return this.sourceUrlType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public List<ActivityTimeRange> getTimeRange() {
        return this.timeRange;
    }

    public String getTitle() {
        return this.title;
    }

    public UrlModel getTrackUrlList() {
        return this.trackUrlList;
    }

    public CommerceActivityStruct() {
        this.jumpWebUrl = "";
        this.jumpOpenUrl = "";
        this.title = "";
    }

    public void setActType(int i) {
        this.actType = i;
    }

    public void setAppearTime(long j) {
        this.appearTime = j;
    }

    public void setAuthorId(String str) {
        this.authorId = str;
    }

    public void setClickTrackUrlList(UrlModel urlModel) {
        this.clickTrackUrlList = urlModel;
    }

    public void setComplianceData(String str) {
        this.complianceData = str;
    }

    public void setConfigId(String str) {
        this.configId = str;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setImage(UrlModel urlModel) {
        this.image = urlModel;
    }

    public void setJumpOpenUrl(String str) {
        this.jumpOpenUrl = str;
    }

    public void setJumpWebUrl(String str) {
        this.jumpWebUrl = str;
    }

    public void setSourceUrlLottie(String str) {
        this.sourceUrlLottie = str;
    }

    public void setSourceUrlType(int i) {
        this.sourceUrlType = i;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void setTimeRange(List<ActivityTimeRange> list) {
        this.timeRange = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTrackUrlList(UrlModel urlModel) {
        this.trackUrlList = urlModel;
    }

    public CommerceActivityStruct(Parcel parcel) {
        this.jumpWebUrl = "";
        this.jumpOpenUrl = "";
        this.title = "";
        this.actType = parcel.readInt();
        this.sourceUrlType = parcel.readInt();
        this.image = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.sourceUrlLottie = parcel.readString();
        this.jumpWebUrl = parcel.readString();
        this.jumpOpenUrl = parcel.readString();
        this.title = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.timeRange = parcel.createTypedArrayList(ActivityTimeRange.CREATOR);
        this.trackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.clickTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.appearTime = parcel.readLong();
        this.groupId = parcel.readString();
        this.authorId = parcel.readString();
        this.enterFrom = parcel.readString();
        this.configId = parcel.readString();
        this.complianceData = parcel.readString();
    }
}
