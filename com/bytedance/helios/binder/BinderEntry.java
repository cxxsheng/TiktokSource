package com.bytedance.helios.binder;

import X.C1247580iSf;
import X.C1247720iSt;
import X.C1247740iSv;
import X.C1247770iSy;
import X.InterfaceC1248090iTU;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class BinderEntry {
    public static final BinderEntry LIZIZ = new BinderEntry();
    public static final long LIZJ;
    public final List<InterfaceC1248090iTU> LIZ = new CopyOnWriteArrayList();

    public static native void nativeInit();

    public static native void reserved0();

    public static native void reserved1();

    static {
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("helios_bm");
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.helios.binder");
            i = 0;
            parcelObtain.setDataPosition(0);
            do {
                if (parcelObtain.readInt() == 27) {
                    parcelObtain.setDataPosition(parcelObtain.dataPosition() - 4);
                    if ("com.bytedance.helios.binder".equals(parcelObtain.readString())) {
                        break;
                    }
                }
                i++;
            } while (i < 20);
        } finally {
            try {
                parcelObtain.recycle();
                i = -1;
                long j = i;
                LIZJ = j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init: token offset=");
                sb.append(j);
                C1247770iSy.LJ("BinderEntry", StringBuilderCache.release(sb));
                C1247720iSt c1247720iStLIZLLL = C1247720iSt.LIZLLL("helios_token_offset");
                c1247720iStLIZLLL.c.put("token_offset", Long.valueOf(j));
                C1247580iSf.LIZIZ(c1247720iStLIZLLL);
            } finally {
            }
        }
        parcelObtain.recycle();
        i = -1;
        long j2 = i;
        LIZJ = j2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init: token offset=");
        sb2.append(j2);
        C1247770iSy.LJ("BinderEntry", StringBuilderCache.release(sb2));
        C1247720iSt c1247720iStLIZLLL2 = C1247720iSt.LIZLLL("helios_token_offset");
        c1247720iStLIZLLL2.c.put("token_offset", Long.valueOf(j2));
        C1247580iSf.LIZIZ(c1247720iStLIZLLL2);
    }

    public final void LIZIZ(InterfaceC1248090iTU interfaceC1248090iTU) {
        if (!((CopyOnWriteArrayList) this.LIZ).contains(interfaceC1248090iTU)) {
            ((CopyOnWriteArrayList) this.LIZ).add(interfaceC1248090iTU);
        }
        nativeInit();
    }

    public static String LIZ(IBinder iBinder, Parcel parcel) {
        if (LIZJ >= 0) {
            parcel.setDataPosition(0);
            for (int i = 0; i < LIZJ; i++) {
                parcel.readInt();
            }
            String string = parcel.readString();
            parcel.setDataPosition(0);
            return string;
        }
        return iBinder.getInterfaceDescriptor();
    }

    public static Parcel getNewData(Object obj, int i, Parcel parcel) {
        BinderEntry binderEntry = LIZIZ;
        binderEntry.getClass();
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) binderEntry.LIZ;
            if (!copyOnWriteArrayList.isEmpty() && (obj instanceof IBinder)) {
                String strLIZ = LIZ((IBinder) obj, parcel);
                if (!TextUtils.isEmpty(strLIZ)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        Parcel parcelLIZIZ = ((InterfaceC1248090iTU) it.next()).LIZIZ(i, parcel, strLIZ);
                        if (parcelLIZIZ != null) {
                            return parcelLIZIZ;
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jCurrentTimeMillis2 >= 1) {
                        C1247580iSf.LIZIZ(C1247720iSt.LIZJ(jCurrentTimeMillis2, "Binder.getNewData"));
                        return null;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hel2.bin.BinderEntry", "getNewDataInner", "java/lang/Throwable", ProfileManager.VERSION);
            C1247580iSf.LIZIZ(new C1247740iSv(ThreadMethodProxy.currentThread(), th, "BinderEntry", (Map<String, String>) null, false));
            return null;
        }
    }

    public static boolean beforeTransact(Object obj, int i, Parcel parcel, Parcel parcel2) {
        BinderEntry binderEntry = LIZIZ;
        binderEntry.getClass();
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) binderEntry.LIZ;
            if (!copyOnWriteArrayList.isEmpty() && (obj instanceof IBinder)) {
                String strLIZ = LIZ((IBinder) obj, parcel);
                if (!TextUtils.isEmpty(strLIZ)) {
                    System.currentTimeMillis();
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC1248090iTU) it.next()).LIZ(strLIZ, i, parcel, parcel2)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hel2.bin.BinderEntry", "beforeTransactInner", "java/lang/Throwable", ProfileManager.VERSION);
            C1247580iSf.LIZIZ(new C1247740iSv(ThreadMethodProxy.currentThread(), th, "BinderEntry", (Map<String, String>) null, false));
            return false;
        }
    }
}
