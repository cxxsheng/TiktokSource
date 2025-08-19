package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.Activity;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Activity implements Parcelable, Serializable {
    public static final Parcelable.Creator<Activity> CREATOR = new Parcelable.Creator<Activity>() { // from class: X.0L8B
        @Override // android.os.Parcelable.Creator
        public final Activity[] newArray(int i) {
            return new Activity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Activity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Activity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("activity_extra_json")
    public String activityExtraJson;

    @SerializedName("activity_feed_json")
    public String activityFeedJson;

    @SerializedName("activity_mob_json")
    public String activityMobJson;

    @SerializedName("activity_video_type")
    public String activityVideoType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.activityVideoType);
        dest.writeString(this.activityMobJson);
        dest.writeString(this.activityExtraJson);
        dest.writeString(this.activityFeedJson);
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityFeedJson() {
        return this.activityFeedJson;
    }

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public Activity() {
        this(null, null, null, null);
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityFeedJson(String str) {
        this.activityFeedJson = str;
    }

    public final void setActivityMobJson(String str) {
        this.activityMobJson = str;
    }

    public final void setActivityVideoType(String str) {
        this.activityVideoType = str;
    }

    public Activity(String str, String str2, String str3, String str4) {
        this.activityVideoType = str;
        this.activityMobJson = str2;
        this.activityExtraJson = str3;
        this.activityFeedJson = str4;
    }
}
