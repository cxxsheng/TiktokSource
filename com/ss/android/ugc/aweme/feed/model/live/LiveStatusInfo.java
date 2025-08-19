package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes51.dex */
public final class LiveStatusInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveStatusInfo> CREATOR = new C445510HSg(LiveStatusInfo.class);
    public static final Companion Companion = new Companion();

    @SerializedName("live_notify_light")
    public Map<Integer, LiveImageModel> liveNotifyLight;

    @SerializedName("live_status")
    public int liveStatus;

    @SerializedName("live_user")
    public com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser liveUser;

    @SerializedName("preview_text")
    public String previewText;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.liveStatus);
        parcel.writeParcelable(this.liveUser, i);
        parcel.writeMap(this.liveNotifyLight);
        parcel.writeString(this.previewText);
    }

    public final Map<Integer, LiveImageModel> getLiveNotifyLight() {
        return this.liveNotifyLight;
    }

    public final int getLiveStatus() {
        return this.liveStatus;
    }

    public final com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser getLiveUser() {
        return this.liveUser;
    }

    public final String getPreviewText() {
        return this.previewText;
    }

    public LiveStatusInfo() {
        this.liveNotifyLight = new LinkedHashMap();
        this.previewText = "";
    }

    public final void setLiveNotifyLight(Map<Integer, LiveImageModel> map) {
        this.liveNotifyLight = map;
    }

    public final void setLiveStatus(int i) {
        this.liveStatus = i;
    }

    public final void setLiveUser(com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser liveUser) {
        this.liveUser = liveUser;
    }

    public final void setPreviewText(String str) {
        this.previewText = str;
    }

    public LiveStatusInfo(Parcel parcel) {
        this.liveNotifyLight = new LinkedHashMap();
        this.previewText = "";
        this.liveStatus = parcel.readInt();
        this.liveUser = (com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser) parcel.readParcelable(com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser.class.getClassLoader());
        this.liveNotifyLight = parcel.readHashMap(LiveStatusInfo.class.getClassLoader());
        this.previewText = parcel.readString();
    }
}
