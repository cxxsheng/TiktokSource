package com.ss.android.ugc.aweme.services.composer.tools;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FaceImageCheckResult implements Parcelable, CheckResult {
    public static final Parcelable.Creator<FaceImageCheckResult> CREATOR = new Creator();
    public Double occlusionRate;
    public String path;
    public String subtitle;
    public String title;
    public boolean valid;

    public static final class Creator implements Parcelable.Creator<FaceImageCheckResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FaceImageCheckResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FaceImageCheckResult(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FaceImageCheckResult[] newArray(int i) {
            return new FaceImageCheckResult[i];
        }
    }

    public final FaceImageCheckResult copy(boolean z, String path, String str, String str2, Double d) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new FaceImageCheckResult(z, path, str, str2, d);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceImageCheckResult)) {
            return false;
        }
        FaceImageCheckResult faceImageCheckResult = (FaceImageCheckResult) obj;
        return this.valid == faceImageCheckResult.valid && Intrinsics.areEqual(this.path, faceImageCheckResult.path) && Intrinsics.areEqual(this.title, faceImageCheckResult.title) && Intrinsics.areEqual(this.subtitle, faceImageCheckResult.subtitle) && Intrinsics.areEqual((Object) this.occlusionRate, (Object) faceImageCheckResult.occlusionRate);
    }

    public int hashCode() {
        int iHashCode = (((this.valid ? 1231 : 1237) * 31) + this.path.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.occlusionRate;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FaceImageCheckResult(valid=");
        sb.append(this.valid);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", occlusionRate=");
        sb.append(this.occlusionRate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.valid ? 1 : 0);
        dest.writeString(this.path);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        Double d = this.occlusionRate;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
    }

    public final Double getOcclusionRate() {
        return this.occlusionRate;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final void setOcclusionRate(Double d) {
        this.occlusionRate = d;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setValid(boolean z) {
        this.valid = z;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public FaceImageCheckResult(boolean z, String path, String str, String str2, Double d) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.valid = z;
        this.path = path;
        this.title = str;
        this.subtitle = str2;
        this.occlusionRate = d;
    }
}
