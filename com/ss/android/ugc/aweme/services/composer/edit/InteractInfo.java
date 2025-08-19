package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class InteractInfo implements Slab, Serializable, Parcelable {
    public static final Parcelable.Creator<InteractInfo> CREATOR = new Creator();
    public boolean enable;
    public VideoShareInfoStruct videoShareInfo;

    public static final class Creator implements Parcelable.Creator<InteractInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new InteractInfo();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractInfo[] newArray(int i) {
            return new InteractInfo[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final VideoShareInfoStruct getVideoShareInfo() {
        return this.videoShareInfo;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setVideoShareInfo(VideoShareInfoStruct videoShareInfoStruct) {
        this.videoShareInfo = videoShareInfoStruct;
    }
}
