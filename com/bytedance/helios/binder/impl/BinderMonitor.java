package com.bytedance.helios.binder.impl;

import X.C02VW;
import X.C1247580iSf;
import X.C1247740iSv;
import X.C1248490iU8;
import X.InterfaceC1248090iTU;
import X.InterfaceC1248570iUG;
import android.content.Context;
import android.os.Parcel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.binder.BinderEntry;
import com.bytedance.helios.binder.HideApiCallSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class BinderMonitor implements InterfaceC1248090iTU {
    public String LIZJ;
    public static final Companion LJFF = new Companion();
    public static final BinderMonitor LJ = new BinderMonitor();
    public final List<InterfaceC1248570iUG> LIZ = new CopyOnWriteArrayList();
    public final HashMap<String, C02VW> LIZIZ = new HashMap<>();
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    @JvmStatic
    public static final BinderMonitor get() {
        return LJFF.get();
    }

    @Override // X.InterfaceC1248090iTU
    public final /* synthetic */ Parcel LIZIZ(int i, Parcel parcel, String str) {
        return null;
    }

    public static final class Companion {
        @JvmStatic
        public final BinderMonitor get() {
            return BinderMonitor.LJ;
        }
    }

    public final void LIZJ(C1248490iU8 c1248490iU8, Context context) {
        if (!c1248490iU8.LIZ() || this.LIZLLL.getAndSet(true)) {
            return;
        }
        HideApiCallSwitch.setSkipHiddenApiExemption(c1248490iU8.LJI());
        this.LIZJ = context.getPackageName();
        BinderEntry.LIZIZ.LIZIZ(this);
    }

    @Override // X.InterfaceC1248090iTU
    public final boolean LIZ(String str, int i, Parcel parcel, Parcel parcel2) {
        Method methodLIZ;
        C02VW c02vw = this.LIZIZ.get(str);
        if (c02vw != null && (methodLIZ = c02vw.LIZ(i)) != null) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.hel2.bin.im.bin10", "betra28", "java/lang/Throwable", ProfileManager.VERSION);
                    C1247580iSf.LIZIZ(new C1247740iSv(ThreadMethodProxy.currentThread(), th, "BinderMonitor", (Map) null, 24));
                }
                if (((InterfaceC1248570iUG) it.next()).LIZ(str, methodLIZ, parcel, parcel2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
