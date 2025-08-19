package com.ss.android.ugc.aweme.model.router;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.router.Duration;
import com.ss.android.ugc.aweme.model.router.TCRMatchInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TCRMatchInfo implements Parcelable {
    public static final Parcelable.Creator<TCRMatchInfo> CREATOR = new Parcelable.Creator<TCRMatchInfo>() { // from class: X.0vne
        @Override // android.os.Parcelable.Creator
        public final TCRMatchInfo[] newArray(int i) {
            return new TCRMatchInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TCRMatchInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(Duration.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(Duration.CREATOR.createFromParcel(parcel));
                }
            }
            return new TCRMatchInfo(arrayList, arrayList2);
        }
    };

    @SerializedName("durations")
    public final List<Duration> a;

    @SerializedName("rdurations")
    public final List<Duration> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TCRMatchInfo)) {
            return false;
        }
        TCRMatchInfo tCRMatchInfo = (TCRMatchInfo) obj;
        return Intrinsics.areEqual(this.a, tCRMatchInfo.a) && Intrinsics.areEqual(this.b, tCRMatchInfo.b);
    }

    public final int hashCode() {
        List<Duration> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Duration> list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TCRMatchInfo(durations=");
        sb.append(this.a);
        sb.append(", rdurations=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Duration> list = this.a;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Duration> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        List<Duration> list2 = this.b;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<Duration> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
    }

    public TCRMatchInfo() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public TCRMatchInfo(List<Duration> list, List<Duration> list2) {
        this.a = list;
        this.b = list2;
    }
}
