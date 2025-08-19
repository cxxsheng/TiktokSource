package com.ss.android.ad.splash.core.realtime.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ad.splash.core.model.SplashAdPeriod;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdRealtimeInfo implements Parcelable {
    public static final Parcelable.Creator<SplashAdRealtimeInfo> CREATOR = new Parcelable.Creator<SplashAdRealtimeInfo>() { // from class: X.0FmD
        @Override // android.os.Parcelable.Creator
        public final SplashAdRealtimeInfo[] newArray(int i) {
            return new SplashAdRealtimeInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SplashAdRealtimeInfo createFromParcel(Parcel parcel) {
            boolean z;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(SplashAdRealtimeInfo.class.getClassLoader()));
                }
            }
            return new SplashAdRealtimeInfo(string, string2, j, j2, z, arrayList, parcel.readInt());
        }
    };
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final boolean e;
    public final List<SplashAdPeriod> f;
    public final int g;
    public long h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.a);
        out.writeString(this.b);
        out.writeLong(this.c);
        out.writeLong(this.d);
        out.writeInt(this.e ? 1 : 0);
        List<SplashAdPeriod> list = this.f;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator<SplashAdPeriod> it = list.iterator();
            while (it.hasNext()) {
                out.writeParcelable(it.next(), i);
            }
        }
        out.writeInt(this.g);
    }

    public final long LIZ() {
        if (this.g == 6) {
            List<SplashAdPeriod> list = this.f;
            long jMax = 0;
            if (list == null) {
                return 0L;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jMax = Math.max(((SplashAdPeriod) it.next()).b, jMax);
            }
            return jMax;
        }
        return this.d;
    }

    public final long LIZIZ() {
        long j = this.h;
        long jMin = 0;
        if (j <= 0) {
            if (this.g == 6) {
                List<SplashAdPeriod> list = this.f;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        jMin = Math.min(((SplashAdPeriod) it.next()).a, jMin);
                    }
                }
                return jMin;
            }
            return this.c;
        }
        return j;
    }

    public SplashAdRealtimeInfo(String cid, String adId, long j, long j2, boolean z, List<SplashAdPeriod> list, int i) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.a = cid;
        this.b = adId;
        this.c = j;
        this.d = j2;
        this.e = z;
        this.f = list;
        this.g = i;
    }
}
