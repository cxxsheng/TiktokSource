package com.ss.android.ugc.aweme.commerce.service.models;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class PreloadBGImageConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreloadBGImageConfig> CREATOR = new C445510HSg(PreloadBGImageConfig.class);

    @SerializedName("biz_tag")
    public String bizTag;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("image_map")
    public Map<String, ? extends List<String>> imageUrls;

    @SerializedName("scene_tag")
    public String sceneTag;

    @SerializedName("start_time")
    public Long startTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.startTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startTime.longValue());
        }
        if (this.endTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.endTime.longValue());
        }
        parcel.writeString(this.bizTag);
        parcel.writeString(this.sceneTag);
        parcel.writeMap(this.imageUrls);
    }

    public PreloadBGImageConfig() {
    }

    public final String getBizTag() {
        return this.bizTag;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Map<String, List<String>> getImageUrls() {
        return this.imageUrls;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final void setBizTag(String str) {
        this.bizTag = str;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setImageUrls(Map<String, ? extends List<String>> map) {
        this.imageUrls = map;
    }

    public final void setSceneTag(String str) {
        this.sceneTag = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public PreloadBGImageConfig(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.startTime = null;
        } else {
            this.startTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.endTime = null;
        } else {
            this.endTime = Long.valueOf(parcel.readLong());
        }
        this.bizTag = parcel.readString();
        this.sceneTag = parcel.readString();
        this.imageUrls = parcel.readHashMap(PreloadBGImageConfig.class.getClassLoader());
    }
}
