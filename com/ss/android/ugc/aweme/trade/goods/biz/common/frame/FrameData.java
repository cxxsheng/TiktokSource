package com.ss.android.ugc.aweme.trade.goods.biz.common.frame;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameData;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FrameData implements Parcelable {
    public static final Parcelable.Creator<FrameData> CREATOR = new Parcelable.Creator<FrameData>() { // from class: X.101q
        @Override // android.os.Parcelable.Creator
        public final FrameData[] newArray(int i) {
            return new FrameData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FrameData createFromParcel(Parcel parcel) {
            ConcurrentHashMap concurrentHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                concurrentHashMap = null;
            } else {
                int i = parcel.readInt();
                concurrentHashMap = new ConcurrentHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    concurrentHashMap.put(parcel.readString(), FrameInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new FrameData(concurrentHashMap, lValueOf);
        }
    };

    @SerializedName("data")
    public final ConcurrentHashMap<String, FrameInfo> a;

    @SerializedName("prevTs")
    public final Long b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameData)) {
            return false;
        }
        FrameData frameData = (FrameData) obj;
        return Intrinsics.areEqual(this.a, frameData.a) && Intrinsics.areEqual(this.b, frameData.b);
    }

    public final int hashCode() {
        ConcurrentHashMap<String, FrameInfo> concurrentHashMap = this.a;
        int iHashCode = (concurrentHashMap == null ? 0 : concurrentHashMap.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameData(data=");
        sb.append(this.a);
        sb.append(", prevTs=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ConcurrentHashMap<String, FrameInfo> concurrentHashMap = this.a;
        if (concurrentHashMap == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(concurrentHashMap.size());
            for (Map.Entry<String, FrameInfo> entry : concurrentHashMap.entrySet()) {
                dest.writeString(entry.getKey());
                entry.getValue().writeToParcel(dest, i);
            }
        }
        Long l = this.b;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final ConcurrentHashMap<String, FrameInfo> LIZ() {
        return this.a;
    }

    public final Long LIZIZ() {
        return this.b;
    }

    public FrameData(ConcurrentHashMap<String, FrameInfo> concurrentHashMap, Long l) {
        this.a = concurrentHashMap;
        this.b = l;
    }
}
