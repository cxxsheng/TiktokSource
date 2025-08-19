package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class UrgeStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UrgeStruct> CREATOR = new C445510HSg(UrgeStruct.class);

    @SerializedName("block_urge_setting")
    public int blockUrgeSetting;

    @SerializedName("ctl_map")
    public String fansShakeData;

    @SerializedName("latest_aweme_time")
    public long latestAwemeTime;

    @SerializedName("latest_room_time")
    public long latestRoomTime;

    @SerializedName("urge_unread_count")
    public long urgeUnreadCount;

    @SerializedName("user_urged")
    public int userUrged;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.blockUrgeSetting);
        parcel.writeLong(this.urgeUnreadCount);
        parcel.writeInt(this.userUrged);
        parcel.writeLong(this.latestAwemeTime);
        parcel.writeLong(this.latestRoomTime);
        parcel.writeString(this.fansShakeData);
    }

    public UrgeStruct() {
    }

    public int getBlockUrgeSetting() {
        return this.blockUrgeSetting;
    }

    public long getLatestAwemeTime() {
        return this.latestAwemeTime;
    }

    public long getLatestRoomTime() {
        return this.latestRoomTime;
    }

    public long getUrgeUnreadCount() {
        return this.urgeUnreadCount;
    }

    public int getUserUrged() {
        return this.userUrged;
    }

    public boolean shouldHostShowTip() {
        if (this.blockUrgeSetting == 0 && this.urgeUnreadCount > 0) {
            return true;
        }
        return false;
    }

    public JSONObject getFansShakeData() {
        if (this.fansShakeData != null) {
            try {
                return new JSONObject(this.fansShakeData);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.urg2", "gfanshad", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public void setBlockUrgeSetting(int i) {
        this.blockUrgeSetting = i;
    }

    public void setFansShakeData(String str) {
        this.fansShakeData = str;
    }

    public void setLatestAwemeTime(long j) {
        this.latestAwemeTime = j;
    }

    public void setLatestRoomTime(long j) {
        this.latestRoomTime = j;
    }

    public void setUrgeUnreadCount(long j) {
        this.urgeUnreadCount = j;
    }

    public void setUserUrged(int i) {
        this.userUrged = i;
    }

    public UrgeStruct(Parcel parcel) {
        this.blockUrgeSetting = parcel.readInt();
        this.urgeUnreadCount = parcel.readLong();
        this.userUrged = parcel.readInt();
        this.latestAwemeTime = parcel.readLong();
        this.latestRoomTime = parcel.readLong();
        this.fansShakeData = parcel.readString();
    }
}
