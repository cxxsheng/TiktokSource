package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProfileNewFollowerNotice implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileNewFollowerNotice> CREATOR = new C445510HSg(ProfileNewFollowerNotice.class);

    @SerializedName("count")
    public final Integer count;

    @SerializedName("read_time")
    public final Long readTime;

    public final ProfileNewFollowerNotice copy(Integer num, Long l) {
        return new ProfileNewFollowerNotice(num, l);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNewFollowerNotice)) {
            return false;
        }
        ProfileNewFollowerNotice profileNewFollowerNotice = (ProfileNewFollowerNotice) obj;
        return Intrinsics.areEqual(this.count, profileNewFollowerNotice.count) && Intrinsics.areEqual(this.readTime, profileNewFollowerNotice.readTime);
    }

    public int hashCode() {
        Integer num = this.count;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.readTime;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNewFollowerNotice(count=");
        sb.append(this.count);
        sb.append(", readTime=");
        sb.append(this.readTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.count == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.count.intValue());
        }
        if (this.readTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.readTime.longValue());
        }
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Long getReadTime() {
        return this.readTime;
    }

    public ProfileNewFollowerNotice() {
        this(null, null);
    }

    public ProfileNewFollowerNotice(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.count = null;
        } else {
            this.count = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.readTime = null;
        } else {
            this.readTime = Long.valueOf(parcel.readLong());
        }
    }

    public ProfileNewFollowerNotice(Integer num, Long l) {
        this.count = num;
        this.readTime = l;
    }
}
