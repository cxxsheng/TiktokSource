package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;

/* loaded from: classes51.dex */
public class NewEpisodeStruct extends Episode {
    public static final Parcelable.Creator<NewEpisodeStruct> CREATOR = new C445510HSg(NewEpisodeStruct.class);

    @SerializedName("priority_camera")
    public NewVSCameraInfo newPriorityCameraInfo;

    public NewEpisodeStruct(Parcel parcel) {
        super(parcel);
        this.newPriorityCameraInfo = (NewVSCameraInfo) parcel.readParcelable(NewVSCameraInfo.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.feed.model.live.vs.Episode, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.live.vs.Episode, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.newPriorityCameraInfo, i);
    }

    public NewEpisodeStruct() {
    }
}
