package com.huawei.hms.kit.awareness.barrier.internal.a;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import androidx.core.content.ContextCompat;
import androidx.core.content.PermissionChecker;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.barrier.AwarenessBarrier;
import com.huawei.hms.kit.awareness.barrier.BarrierStatus;
import com.huawei.hms.kit.awareness.barrier.internal.b.h;
import com.huawei.hms.kit.awareness.barrier.internal.d.f;
import com.huawei.hms.kit.awareness.barrier.internal.e.b;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes43.dex */
public abstract class c extends AwarenessBarrier implements com.huawei.hms.kit.awareness.barrier.internal.e.b {
    public f n;
    public static final AtomicLong l = new AtomicLong(0);
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.c.1
        private ClassLoader a(String str) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getClassLoader();
            } catch (ClassNotFoundException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ClassNotFound: ");
                sb.append(str);
                com.huawei.hms.kit.awareness.b.a.c.d("Condition", StringBuilderCache.release(sb), new Object[0]);
                return null;
            }
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            ClassLoader classLoaderA = a(parcel.readString());
            if (classLoaderA == null) {
                return null;
            }
            parcel.setDataPosition(iDataPosition);
            return (c) parcel.readParcelable(classLoaderA);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final String f8189m = Long.toString(l.incrementAndGet());
    public BarrierStatus h = com.huawei.hms.kit.awareness.barrier.internal.c.b.a();
    public a i = com.huawei.hms.kit.awareness.barrier.internal.c.a.h();
    public volatile long q = h.a();

    public c() {
    }

    public c(Parcel parcel) {
        parcel.readString();
    }

    public static int com_huawei_hms_kit_awareness_barrier_internal_a_c_5834190_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(5834190));
        extraInfo.setHashTokenValue(5834190);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public final String A() {
        return n().o();
    }

    public final void B() {
        this.i.i().a(l(), 102);
    }

    public abstract int a();

    public abstract int a(Context context);

    public final <T extends f> T a(Class<T> cls) {
        return cls.cast(this.n);
    }

    public final void a(long j) {
        this.q = j;
    }

    public final void a(a aVar) {
        d.a(this, aVar);
    }

    public final void a(f fVar) {
        this.n = fVar;
    }

    public abstract int b(Context context);

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public final void b(int i) {
        n().a(i);
    }

    public final void b(long j) {
        this.q = h.a() + j;
        u();
        com.huawei.hms.kit.awareness.b.a.c.a("Condition", "barrier: {0}, nextTime: {1}", l(), Long.valueOf(this.q));
    }

    public /* synthetic */ void b(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        b.CC.$default$b(this, fVar);
    }

    public final boolean b(Context context, String str) {
        return (!com.huawei.hms.kit.awareness.barrier.internal.f.c.a(n().o()) || "android.permission.ACCESS_FINE_LOCATION".equals(str) || "android.permission.ACCESS_COARSE_LOCATION".equals(str)) ? ContextCompat.checkSelfPermission(context, str) == 0 : ContextCompat.checkSelfPermission(context, str) == 0;
    }

    public abstract boolean c();

    public final boolean c(Context context, String str) {
        String strN = n().n();
        return !com.huawei.hms.kit.awareness.barrier.internal.f.c.a(strN) && context.getPackageManager().checkPermission(str, strN) == 0;
    }

    public abstract int d();

    public final boolean d(Context context, String str) {
        return com_huawei_hms_kit_awareness_barrier_internal_a_c_5834190_android_content_Context_checkSelfPermission(context, str) == 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return 1;
    }

    public boolean f() {
        return true;
    }

    public List<c> g() {
        return null;
    }

    public int h() {
        return 0;
    }

    public boolean j() {
        return i().g();
    }

    public final String k() {
        return this.f8189m;
    }

    public final String l() {
        return this.i.d();
    }

    public final BarrierStatus m() {
        return this.h;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public final a n() {
        return this.i;
    }

    public abstract int o();

    public int p() {
        return 1;
    }

    public final void q() {
        d.b(this);
    }

    public final int r() {
        return d.c(this);
    }

    public final int s() {
        if (!f()) {
            return 2;
        }
        int iA = a();
        d.a(this, iA);
        return iA;
    }

    public final void t() {
        d.a(this, 0);
    }

    public final void u() {
        this.i.i().a(this, 8);
    }

    public final void v() {
        this.i.i().a(this, d());
    }

    @Override // com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getClass().getName());
    }

    public final long z() {
        return this.q;
    }

    public final boolean a(Context context, String str) {
        String strN = n().n();
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a(strN)) {
            return false;
        }
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a(n().o()) && !"android.permission.ACCESS_FINE_LOCATION".equals(str) && !"android.permission.ACCESS_COARSE_LOCATION".equals(str)) {
            if (Binder.getCallingPid() == Process.myPid() || PermissionChecker.LIZ(context, Binder.getCallingPid(), Binder.getCallingUid(), str, strN) != 0) {
                return false;
            }
            return true;
        }
        if (context.getPackageManager().checkPermission(str, strN) != 0) {
            return false;
        }
        return true;
    }
}
