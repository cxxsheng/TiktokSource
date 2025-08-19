package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes16.dex */
public class BottomBarShowStrategy implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarShowStrategy> CREATOR = new C445510HSg(BottomBarShowStrategy.class);

    @SerializedName("display_identity_status")
    public int displayIdentityStatus;

    @SerializedName("black_list")
    public List<String> eventTypeBlacklist;

    @SerializedName("white_list")
    public List<String> eventTypeWhitelist;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.displayIdentityStatus);
        parcel.writeStringList(this.eventTypeWhitelist);
        parcel.writeStringList(this.eventTypeBlacklist);
    }

    public BottomBarShowStrategy() {
    }

    public BottomBarShowStrategy(Parcel parcel) {
        this.displayIdentityStatus = parcel.readInt();
        this.eventTypeWhitelist = parcel.createStringArrayList();
        this.eventTypeBlacklist = parcel.createStringArrayList();
    }
}
