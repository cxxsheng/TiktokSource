package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.ugc.aweme.ActivityButtonStruct;
import com.ss.ugc.aweme.TextContentStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class AwemeActivity implements Serializable, Parcelable {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("activity_tag")
    public String activityTag;

    @SerializedName("activity_type")
    public String activityType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public TextContentStruct content;

    @SerializedName("primary_btn")
    public ActivityButtonStruct primaryBtn;

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName("show_delay_time")
    public Long showDelayTime;
    public static final Parcelable.Creator<AwemeActivity> CREATOR = new C445510HSg(AwemeActivity.class);
    public static final ProtoAdapter<AwemeActivity> ADAPTER = new ProtobufAwemeActivityStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.activityId);
        if (this.showDelayTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.showDelayTime.longValue());
        }
        parcel.writeString(this.activityType);
        parcel.writeString(this.activityTag);
        parcel.writeString(this.schemaUrl);
        parcel.writeParcelable(this.content, i);
        parcel.writeParcelable(this.primaryBtn, i);
    }

    public AwemeActivity() {
    }

    public String getActivityId() {
        return this.activityId;
    }

    public String getActivityTag() {
        return this.activityTag;
    }

    public String getActivityType() {
        return this.activityType;
    }

    public Long getShowDelayTime() {
        return this.showDelayTime;
    }

    public AwemeActivity(Parcel parcel) {
        Long lValueOf;
        this.activityId = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.showDelayTime = lValueOf;
        this.activityType = parcel.readString();
        this.activityTag = parcel.readString();
        this.schemaUrl = parcel.readString();
        this.content = (TextContentStruct) parcel.readParcelable(TextContentStruct.class.getClassLoader());
        this.primaryBtn = (ActivityButtonStruct) parcel.readParcelable(ActivityButtonStruct.class.getClassLoader());
    }

    public AwemeActivity(String str, Long l) {
        this.activityId = str;
        this.showDelayTime = l;
    }
}
