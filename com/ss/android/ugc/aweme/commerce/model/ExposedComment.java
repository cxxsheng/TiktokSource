package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ExposedComment implements Serializable, Parcelable {
    public static final Parcelable.Creator<ExposedComment> CREATOR = new C445510HSg(ExposedComment.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("count")
    public final long count;

    @SerializedName("good_rate")
    public final long goodRate;

    @SerializedName("id")
    public final long id;

    @SerializedName("rank")
    public final int rank;

    public ExposedComment(Parcel parcel) {
        this.id = parcel.readLong();
        this.content = parcel.readString();
        this.count = parcel.readLong();
        this.rank = parcel.readInt();
        this.goodRate = parcel.readLong();
    }

    public final ExposedComment copy(long j, String str, long j2, int i, long j3) {
        return new ExposedComment(j, str, j2, i, j3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExposedComment)) {
            return false;
        }
        ExposedComment exposedComment = (ExposedComment) obj;
        return this.id == exposedComment.id && Intrinsics.areEqual(this.content, exposedComment.content) && this.count == exposedComment.count && this.rank == exposedComment.rank && this.goodRate == exposedComment.goodRate;
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.content;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.count;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.rank) * 31;
        long j3 = this.goodRate;
        return i2 + ((int) ((j3 >>> 32) ^ j3));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposedComment(id=");
        sb.append(this.id);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(", goodRate=");
        sb.append(this.goodRate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.content);
        parcel.writeLong(this.count);
        parcel.writeInt(this.rank);
        parcel.writeLong(this.goodRate);
    }

    public final String getContent() {
        return this.content;
    }

    public final long getCount() {
        return this.count;
    }

    public final long getGoodRate() {
        return this.goodRate;
    }

    public final long getId() {
        return this.id;
    }

    public final int getRank() {
        return this.rank;
    }

    public ExposedComment(long j, String str, long j2, int i, long j3) {
        this.id = j;
        this.content = str;
        this.count = j2;
        this.rank = i;
        this.goodRate = j3;
    }
}
