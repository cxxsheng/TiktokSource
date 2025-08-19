package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.Preview;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Preview implements Parcelable, Serializable {
    public static final Parcelable.Creator<Preview> CREATOR = new Parcelable.Creator<Preview>() { // from class: X.0L6D
        @Override // android.os.Parcelable.Creator
        public final Preview[] newArray(int i) {
            return new Preview[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Preview createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Preview(parcel.readString());
        }
    };

    @SerializedName("show_add_entrance_in_publish_preview")
    public String showAddEntranceInPublishPreview;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.showAddEntranceInPublishPreview);
    }

    public final String getShowAddEntranceInPublishPreview() {
        return this.showAddEntranceInPublishPreview;
    }

    public Preview() {
        this(null);
    }

    public final void setShowAddEntranceInPublishPreview(String str) {
        this.showAddEntranceInPublishPreview = str;
    }

    public Preview(String str) {
        this.showAddEntranceInPublishPreview = str;
    }
}
