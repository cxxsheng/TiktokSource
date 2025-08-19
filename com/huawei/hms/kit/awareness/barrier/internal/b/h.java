package com.huawei.hms.kit.awareness.barrier.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;

/* loaded from: classes30.dex */
public class h extends f implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new Parcelable.Creator<h>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.b.h.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i) {
            return new h[i];
        }
    };
    public int f;
    public int g;
    public long h;
    public List<Long> i;
    public long k;

    public h() {
        this.f = 2;
        this.g = 2;
        this.i = new ArrayList();
        this.k = -1L;
    }

    public h(Parcel parcel) {
        this.f = 2;
        this.g = 2;
        this.i = new ArrayList();
        this.k = -1L;
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readLong();
        parcel.readList(this.i, Long.class.getClassLoader());
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static long a(TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static boolean a(long j, long j2, TimeZone timeZone) {
        return Math.abs(j - j2) < 86400000 && (((long) timeZone.getOffset(j)) + j) / 86400000 == (((long) timeZone.getOffset(j2)) + j2) / 86400000;
    }

    public static TimeZone c(long j) {
        String str;
        TimeZone timeZone = TimeZone.getDefault();
        try {
            String[] availableIDs = TimeZone.getAvailableIDs((int) j);
            if (!com.huawei.hms.kit.awareness.barrier.internal.f.c.a((Object[]) availableIDs) && (str = availableIDs[0]) != null) {
                timeZone = TimeZone.getTimeZone(str);
                return timeZone;
            }
        } catch (Exception unused) {
            com.huawei.hms.kit.awareness.b.a.c.d("TimeInfo", "timezone getavailableids throw Exception", new Object[0]);
        }
        return timeZone;
    }

    public static long k() {
        return SystemClock.elapsedRealtime();
    }

    public int a(int i, TimeZone timeZone) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 6) {
            if (this.g == 2 || !a(this.h, jCurrentTimeMillis, timeZone)) {
                return 2;
            }
            return this.g == 0 ? 1 : 0;
        }
        if (i == 7 && this.g != 2 && a(this.h, jCurrentTimeMillis, timeZone)) {
            return this.g;
        }
        return 2;
    }

    public void a(int i) {
        this.f = i;
    }

    public void a(long j) {
        this.h = j;
    }

    public void b(int i) {
        this.g = i;
    }

    public void b(long j) {
        this.k = j;
    }

    public void b(List<Long> list) {
        if (list == null || list.size() != 3) {
            return;
        }
        this.i = list;
    }

    public boolean b() {
        return this.i.size() == 3;
    }

    public long c(int i) {
        if (!b()) {
            return 0L;
        }
        if (i == 0 || i == 1) {
            return this.i.get(i).longValue();
        }
        return 0L;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public final boolean c() {
        int i;
        int i2;
        return this.i.size() == 3 && (i = this.f) >= 0 && i <= 2 && (i2 = this.g) >= 0 && i2 <= 2;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public com.huawei.hms.kit.awareness.barrier.internal.type.f d() {
        return com.huawei.hms.kit.awareness.barrier.internal.type.f.TIME;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        if (b()) {
            return this.i.get(2).longValue();
        }
        return 0L;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return a(this.h, hVar.h, i()) && Objects.equals(this.i, hVar.i) && this.f == hVar.f && this.g == hVar.g;
    }

    public int h() {
        return this.g;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f), Integer.valueOf(this.g), Long.valueOf(this.h), this.i);
    }

    public TimeZone i() {
        return this.i.size() != 3 ? TimeZone.getDefault() : c(e());
    }

    public int j() {
        return this.f;
    }

    public TimeZone l() {
        long j = this.k;
        return j == -1 ? TimeZone.getDefault() : c(j);
    }

    public boolean m() {
        return a(this.h, a(), i());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeInfo{mIsHoliday=");
        sb.append(this.f);
        sb.append(", mIsWeekend=");
        sb.append(this.g);
        sb.append(", mSunTimeState=");
        sb.append(this.i);
        sb.append(", mTimeOfGetTimeInfoFromCloud=");
        sb.append(this.h);
        sb.append(", mTimeDifferenceStamp=");
        sb.append(this.k);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeLong(this.h);
        parcel.writeList(this.i);
    }
}
