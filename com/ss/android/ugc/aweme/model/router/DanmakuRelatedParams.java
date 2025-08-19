package com.ss.android.ugc.aweme.model.router;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.router.DanmakuRelatedParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DanmakuRelatedParams implements Parcelable {
    public static final Parcelable.Creator<DanmakuRelatedParams> CREATOR = new Parcelable.Creator<DanmakuRelatedParams>() { // from class: X.101f
        @Override // android.os.Parcelable.Creator
        public final DanmakuRelatedParams[] newArray(int i) {
            return new DanmakuRelatedParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DanmakuRelatedParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j = parcel.readLong();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new DanmakuRelatedParams(string, string2, j, i, z, parcel.readString(), parcel.readLong(), parcel.readInt());
        }
    };

    @SerializedName("danmaku_aid")
    public String a;

    @SerializedName("danmaku_id")
    public String b;

    @SerializedName("danmaku_offset")
    public long c;

    @SerializedName("status")
    public int d;

    @SerializedName("danmaku_staus_toast")
    public boolean e;

    @SerializedName("parent_danmaku_id")
    public String f;

    @SerializedName("parent_danmaku_offset")
    public long g;

    @SerializedName("parent_danmaku_status")
    public int h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeLong(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeString(this.f);
        dest.writeLong(this.g);
        dest.writeInt(this.h);
    }

    public DanmakuRelatedParams() {
        this("", null, 0L, 0, false, null, 0L, 0);
    }

    public DanmakuRelatedParams(String str, String str2, long j, int i, boolean z, String str3, long j2, int i2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = str3;
        this.g = j2;
        this.h = i2;
    }
}
