package com.ss.android.ugc.aweme.feed.model.playlet;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class FeedAdForcePlayletExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedAdForcePlayletExtraInfo> CREATOR = new C445510HSg(FeedAdForcePlayletExtraInfo.class);
    public boolean isForceVideo;
    public boolean isForceVideoNatureSlide;
    public boolean needCompensateVHSelected;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isForceVideo), Boolean.valueOf(this.isForceVideoNatureSlide), Boolean.valueOf(this.needCompensateVHSelected)};
    }

    public final FeedAdForcePlayletExtraInfo copy(boolean z, boolean z2, boolean z3) {
        return new FeedAdForcePlayletExtraInfo(z, z2, z3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedAdForcePlayletExtraInfo) {
            return CheckNpe.checkEqual(((FeedAdForcePlayletExtraInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedAdForcePlayletExtraInfo:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isForceVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isForceVideoNatureSlide ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needCompensateVHSelected ? (byte) 1 : (byte) 0);
    }

    public final boolean getNeedCompensateVHSelected() {
        return this.needCompensateVHSelected;
    }

    public final boolean isForceVideo() {
        return this.isForceVideo;
    }

    public final boolean isForceVideoNatureSlide() {
        return this.isForceVideoNatureSlide;
    }

    public FeedAdForcePlayletExtraInfo() {
        this(false, false, false);
    }

    public final void setForceVideo(boolean z) {
        this.isForceVideo = z;
    }

    public final void setForceVideoNatureSlide(boolean z) {
        this.isForceVideoNatureSlide = z;
    }

    public final void setNeedCompensateVHSelected(boolean z) {
        this.needCompensateVHSelected = z;
    }

    public FeedAdForcePlayletExtraInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        this(false, false, false);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isForceVideo = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isForceVideoNatureSlide = z2;
        this.needCompensateVHSelected = parcel.readByte() != 0;
    }

    public FeedAdForcePlayletExtraInfo(boolean z, boolean z2, boolean z3) {
        this.isForceVideo = z;
        this.isForceVideoNatureSlide = z2;
        this.needCompensateVHSelected = z3;
    }
}
