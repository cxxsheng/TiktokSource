package com.huawei.hms.kit.awareness.barrier.internal.a.f;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.barrier.internal.b.h;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes43.dex */
public abstract class f extends com.huawei.hms.kit.awareness.barrier.internal.a.c {
    public h k;

    public f() {
        this.k = new h();
    }

    public f(Parcel parcel) {
        super(parcel);
        this.k = new h();
    }

    public int a(long j, long j2, long j3) {
        if (j < j2) {
            this.q = j2;
            u();
            com.huawei.hms.kit.awareness.b.a.c.a("TimeCondition", "CurrentTime is lower than start!", new Object[0]);
            return 0;
        }
        if (j >= j3) {
            com.huawei.hms.kit.awareness.b.a.c.a("TimeCondition", "CurrentTime is bigger than stop!", new Object[0]);
            return 0;
        }
        this.q = j3;
        u();
        com.huawei.hms.kit.awareness.b.a.c.a("TimeCondition", "CurrentTime is between start and stop!", new Object[0]);
        return 1;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        if (a(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return !b(context, "android.permission.ACCESS_FINE_LOCATION") ? 10102 : 0;
        }
        return 10101;
    }

    public int a(TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        return calendar.get(7);
    }

    public void a(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        if (fVar instanceof h) {
            if (fVar.c()) {
                this.k = (h) fVar;
            }
            int iS = s();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rootConditionCheck check result:");
            sb.append(iS);
            com.huawei.hms.kit.awareness.b.a.c.a("TimeCondition", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        if (c(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return !d(context, "android.permission.ACCESS_FINE_LOCATION") ? 10102 : 0;
        }
        return 10101;
    }

    public void b() {
        int iS = s();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rootConditionCheck check result:");
        sb.append(iS);
        com.huawei.hms.kit.awareness.b.a.c.a("TimeCondition", StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public boolean c() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int d() {
        return 4;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        return 10;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
