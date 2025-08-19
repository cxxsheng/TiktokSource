package com.ss.android.ugc.aweme.miniluna.idl.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLimitedFreeInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NetLimitedFreeInfo implements Parcelable {
    public static final Parcelable.Creator<NetLimitedFreeInfo> CREATOR = new Parcelable.Creator<NetLimitedFreeInfo>() { // from class: X.03Vl
        @Override // android.os.Parcelable.Creator
        public final NetLimitedFreeInfo[] newArray(int i) {
            return new NetLimitedFreeInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetLimitedFreeInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new NetLimitedFreeInfo();
        }
    };

    @SerializedName("queue_types")
    public final List<String> queueTypes;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<String> getQueueTypes() {
        return this.queueTypes;
    }

    public int hashCode() {
        List<String> list = this.queueTypes;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        Integer numValueOf;
        if (!(obj instanceof NetLimitedFreeInfo)) {
            return false;
        }
        List<String> list = this.queueTypes;
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        NetLimitedFreeInfo netLimitedFreeInfo = (NetLimitedFreeInfo) obj;
        List<String> list2 = netLimitedFreeInfo.queueTypes;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return false;
        }
        List<String> list3 = this.queueTypes;
        if (list3 != null) {
            for (Object obj2 : list3) {
                List<String> list4 = netLimitedFreeInfo.queueTypes;
                if (list4 == null || !list4.contains(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
