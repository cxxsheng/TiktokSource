package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordPerfData implements Parcelable {
    public static final Parcelable.Creator<RecordPerfData> CREATOR = new Parcelable.Creator<RecordPerfData>() { // from class: X.0QQ1
        @Override // android.os.Parcelable.Creator
        public final RecordPerfData[] newArray(int i) {
            return new RecordPerfData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordPerfData createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new RecordPerfData(string, lValueOf);
        }
    };
    public String prePage;
    public Long startTime;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.prePage);
        Long l = this.startTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final String getPrePage() {
        return this.prePage;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public RecordPerfData() {
        this(null, null);
    }

    public final void setPrePage(String str) {
        this.prePage = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public RecordPerfData(String str, Long l) {
        this.prePage = str;
        this.startTime = l;
    }
}
