package com.ss.android.ugc.aweme.gold.newgold;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.gold.newgold.CoinHistoryData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoinHistoryData implements Parcelable {
    public static final Parcelable.Creator<CoinHistoryData> CREATOR = new Parcelable.Creator<CoinHistoryData>() { // from class: X.0Flx
        @Override // android.os.Parcelable.Creator
        public final CoinHistoryData[] newArray(int i) {
            return new CoinHistoryData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoinHistoryData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            return new CoinHistoryData(arrayList);
        }
    };
    public final List<Pair<String, String>> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Pair<String, String>> list = this.a;
        dest.writeInt(list.size());
        Iterator<Pair<String, String>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
    }

    public CoinHistoryData() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public CoinHistoryData(List<Pair<String, String>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }
}
