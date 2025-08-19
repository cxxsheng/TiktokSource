package com.ss.android.ad.splash.core.realtime.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdRealtimeInfoWrapper implements Parcelable {
    public static final Parcelable.Creator<SplashAdRealtimeInfoWrapper> CREATOR = new Parcelable.Creator<SplashAdRealtimeInfoWrapper>() { // from class: X.18Sh
        @Override // android.os.Parcelable.Creator
        public final SplashAdRealtimeInfoWrapper[] newArray(int i) {
            return new SplashAdRealtimeInfoWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SplashAdRealtimeInfoWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(SplashAdRealtimeInfo.CREATOR.createFromParcel(parcel));
            }
            return new SplashAdRealtimeInfoWrapper(arrayList);
        }
    };
    public final List<SplashAdRealtimeInfo> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        List<SplashAdRealtimeInfo> list = this.a;
        out.writeInt(list.size());
        Iterator<SplashAdRealtimeInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i);
        }
    }

    public SplashAdRealtimeInfoWrapper(List<SplashAdRealtimeInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }
}
