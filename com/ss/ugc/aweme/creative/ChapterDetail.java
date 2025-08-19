package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ChapterDetail implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChapterDetail> CREATOR = new Parcelable.Creator<ChapterDetail>() { // from class: X.0Fg0
        @Override // android.os.Parcelable.Creator
        public final ChapterDetail[] newArray(int i) {
            return new ChapterDetail[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterDetail createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            long j = parcel.readLong();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(ChapterDetail.class.getClassLoader()));
            }
            return new ChapterDetail(string, j, string2, arrayList);
        }
    };

    @SerializedName("desc")
    public String desc;

    @SerializedName("detail")
    public String detail;

    @SerializedName("points")
    public List<ChapterPoint> points;

    @SerializedName("timestamp")
    public long timestamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.desc);
        dest.writeLong(this.timestamp);
        dest.writeString(this.detail);
        List<ChapterPoint> list = this.points;
        dest.writeInt(list.size());
        Iterator<ChapterPoint> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final List<ChapterPoint> getPoints() {
        return this.points;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public ChapterDetail() {
        this(null, 0L, null, new ArrayList());
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDetail(String str) {
        this.detail = str;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setPoints(List<ChapterPoint> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.points = list;
    }

    public ChapterDetail(String str, long j, String str2, List<ChapterPoint> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.desc = str;
        this.timestamp = j;
        this.detail = str2;
        this.points = points;
    }
}
