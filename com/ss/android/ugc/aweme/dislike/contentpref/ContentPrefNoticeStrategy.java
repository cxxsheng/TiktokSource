package com.ss.android.ugc.aweme.dislike.contentpref;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ContentPrefNoticeStrategy implements Parcelable {
    public static final Parcelable.Creator<ContentPrefNoticeStrategy> CREATOR = new C445510HSg(ContentPrefNoticeStrategy.class);

    @SerializedName("last_operate_days")
    public final int a;

    @SerializedName("cold_boot_interval")
    public final int b;

    @SerializedName("hot_boot_interval")
    public final int c;

    @SerializedName("skip_video_count")
    public final int d;

    @SerializedName("last_shown_days")
    public final int e;

    @SerializedName("shown_exceed_times")
    public final int f;

    @SerializedName("active_close_or_shown_exceed_days")
    public final int g;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentPrefNoticeStrategy) {
            return CheckNpe.checkEqual(((ContentPrefNoticeStrategy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentPrefNoticeStrategy:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }

    public ContentPrefNoticeStrategy() {
        this(7, 5, 5, 2, 7, 3, 14);
    }

    public ContentPrefNoticeStrategy(Parcel parcel) {
        this(7, 5, 5, 2, 7, 3, 14);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
    }

    public ContentPrefNoticeStrategy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }
}
