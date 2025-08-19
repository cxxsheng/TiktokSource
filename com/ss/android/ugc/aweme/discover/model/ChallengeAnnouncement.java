package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class ChallengeAnnouncement implements Serializable, Parcelable {

    @SerializedName("body")
    public String content;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<ChallengeAnnouncement> CREATOR = new C445510HSg(ChallengeAnnouncement.class);
    public static final ProtoAdapter<ChallengeAnnouncement> ADAPTER = new ProtobufAnnouncementStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.content);
    }

    public ChallengeAnnouncement() {
    }

    public String getContent() {
        return this.content;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public ChallengeAnnouncement(Parcel parcel) {
        this.title = parcel.readString();
        this.content = parcel.readString();
    }
}
