package com.ss.android.ugc.aweme.feed.model.share;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ShareLocalData implements Serializable, Parcelable {
    public static final Parcelable.Creator<ShareLocalData> CREATOR = new C445510HSg(ShareLocalData.class);
    public int dailyPhotosSharePos;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.dailyPhotosSharePos)};
    }

    public final ShareLocalData copy(int i) {
        return new ShareLocalData(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareLocalData) {
            return CheckNpe.checkEqual(((ShareLocalData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareLocalData:%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.dailyPhotosSharePos);
    }

    public final int getDailyPhotosSharePos() {
        return this.dailyPhotosSharePos;
    }

    public ShareLocalData() {
        this(-1);
    }

    public final void setDailyPhotosSharePos(int i) {
        this.dailyPhotosSharePos = i;
    }

    public ShareLocalData(Parcel parcel) {
        this(-1);
        this.dailyPhotosSharePos = parcel.readInt();
    }

    public ShareLocalData(int i) {
        this.dailyPhotosSharePos = i;
    }
}
