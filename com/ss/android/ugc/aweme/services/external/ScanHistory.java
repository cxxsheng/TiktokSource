package com.ss.android.ugc.aweme.services.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanHistory implements Parcelable {
    public static final Parcelable.Creator<ScanHistory> CREATOR = new Creator();

    @SerializedName("crops")
    public final List<ScanResultCrop> crops;

    @SerializedName("scan_id")
    public final String id;

    @SerializedName("rotate_degree")
    public Integer rotateDegree;

    @SerializedName("src_image")
    public final String srcImage;

    @SerializedName("timestamp")
    public final long timestamp;

    public static final class Creator implements Parcelable.Creator<ScanHistory> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScanHistory createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            long j = parcel.readLong();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(ScanResultCrop.CREATOR.createFromParcel(parcel));
                }
            }
            return new ScanHistory(string, j, string2, arrayList, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScanHistory[] newArray(int i) {
            return new ScanHistory[i];
        }
    }

    public final ScanHistory copy(String str, long j, String str2, List<ScanResultCrop> list, Integer num) {
        return new ScanHistory(str, j, str2, list, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanHistory)) {
            return false;
        }
        ScanHistory scanHistory = (ScanHistory) obj;
        return Intrinsics.areEqual(this.id, scanHistory.id) && this.timestamp == scanHistory.timestamp && Intrinsics.areEqual(this.srcImage, scanHistory.srcImage) && Intrinsics.areEqual(this.crops, scanHistory.crops) && Intrinsics.areEqual(this.rotateDegree, scanHistory.rotateDegree);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.timestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.srcImage;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ScanResultCrop> list = this.crops;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.rotateDegree;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanHistory(id=");
        sb.append(this.id);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", srcImage=");
        sb.append(this.srcImage);
        sb.append(", crops=");
        sb.append(this.crops);
        sb.append(", rotateDegree=");
        sb.append(this.rotateDegree);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeLong(this.timestamp);
        dest.writeString(this.srcImage);
        List<ScanResultCrop> list = this.crops;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ScanResultCrop> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        Integer num = this.rotateDegree;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final List<ScanResultCrop> getCrops() {
        return this.crops;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getRotateDegree() {
        return this.rotateDegree;
    }

    public final String getSrcImage() {
        return this.srcImage;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public ScanHistory() {
        this("", 0L, "", null, null);
    }

    public final void setRotateDegree(Integer num) {
        this.rotateDegree = num;
    }

    public ScanHistory(String str, long j, String str2, List<ScanResultCrop> list, Integer num) {
        this.id = str;
        this.timestamp = j;
        this.srcImage = str2;
        this.crops = list;
        this.rotateDegree = num;
    }
}
