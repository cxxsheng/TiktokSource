package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.DownloadAwemeDefaultType;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PublishSettings implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishSettings> CREATOR = new Parcelable.Creator<PublishSettings>() { // from class: X.0L67
        @Override // android.os.Parcelable.Creator
        public final PublishSettings[] newArray(int i) {
            return new PublishSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishSettings createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            DownloadAwemeDefaultType downloadAwemeDefaultTypeValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                downloadAwemeDefaultTypeValueOf = DownloadAwemeDefaultType.valueOf(parcel.readString());
            }
            return new PublishSettings(boolValueOf, downloadAwemeDefaultTypeValueOf);
        }
    };

    @SerializedName("download_type")
    public DownloadAwemeDefaultType downloadType;

    @SerializedName("visible_in_post_list")
    public Boolean visibleInPostList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.visibleInPostList;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        DownloadAwemeDefaultType downloadAwemeDefaultType = this.downloadType;
        if (downloadAwemeDefaultType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(downloadAwemeDefaultType.name());
        }
    }

    public final DownloadAwemeDefaultType getDownloadType() {
        return this.downloadType;
    }

    public final Boolean getVisibleInPostList() {
        return this.visibleInPostList;
    }

    public PublishSettings() {
        this(null, null);
    }

    public final void setDownloadType(DownloadAwemeDefaultType downloadAwemeDefaultType) {
        this.downloadType = downloadAwemeDefaultType;
    }

    public final void setVisibleInPostList(Boolean bool) {
        this.visibleInPostList = bool;
    }

    public PublishSettings(Boolean bool, DownloadAwemeDefaultType downloadAwemeDefaultType) {
        this.visibleInPostList = bool;
        this.downloadType = downloadAwemeDefaultType;
    }
}
