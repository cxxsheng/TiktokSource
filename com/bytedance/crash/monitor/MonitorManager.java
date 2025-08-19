package com.bytedance.crash.monitor;

import X.C1264410ito;
import X.C1264590iu6;
import X.C1264620iu9;
import X.C1264990iuk;
import X.C1265480ivX;
import X.C1265510iva;
import X.C1265520ivb;
import X.C1265600ivj;
import X.HandlerThreadC1252510iac;
import X.RunnableC1264070itG;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.crash.ICommonParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class MonitorManager {
    public static C1265600ivj sAppMonitor;
    public static RunnableC1264070itG sDeliverer;

    public static C1265600ivj getAppMonitor() {
        return sAppMonitor;
    }

    public static C1264590iu6 getAppMonitorUserDataCenter() {
        return C1265600ivj.LIZLLL;
    }

    public static ArrayList<C1265510iva> getCrashListenerList() {
        return C1265510iva.LIZJ;
    }

    public static String getAppMonitorAid() {
        C1265600ivj c1265600ivj = sAppMonitor;
        if (c1265600ivj != null) {
            return c1265600ivj.getAppId();
        }
        return null;
    }

    public static RunnableC1264070itG getAppEnsureManager() {
        if (sDeliverer == null) {
            synchronized (MonitorManager.class) {
                if (sDeliverer == null) {
                    sDeliverer = new RunnableC1264070itG(sAppMonitor);
                }
            }
        }
        return sDeliverer;
    }

    public static EventMonitor getCrashListenerByAid(String str) {
        Iterator<C1265510iva> it = C1265510iva.LIZJ.iterator();
        while (it.hasNext()) {
            C1265510iva next = it.next();
            if (str.equals(next.getAppId())) {
                return next;
            }
        }
        return null;
    }

    public static C1265600ivj createInnerAppMonitor(Context context, ICommonParams iCommonParams) {
        C1264990iuk.LJII(context);
        synchronized (C1265600ivj.class) {
            C1265600ivj c1265600ivj = sAppMonitor;
            if (c1265600ivj != null) {
                return c1265600ivj;
            }
            C1265520ivb c1265520ivb = new C1265520ivb(iCommonParams);
            sAppMonitor = c1265520ivb;
            RunnableC1264070itG runnableC1264070itG = sDeliverer;
            if (runnableC1264070itG != null) {
                runnableC1264070itG.d = c1265520ivb;
            }
            File fileLJFF = C1264990iuk.LJFF();
            if (fileLJFF == null) {
                fileLJFF = C1265480ivX.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "npth");
            }
            C1264620iu9.LIZIZ(context, fileLJFF);
            return sAppMonitor;
        }
    }

    public static C1265600ivj createAppMonitor(Context context, String str, String str2, long j) {
        C1264990iuk.LJII(context);
        synchronized (C1265600ivj.class) {
            C1265600ivj c1265600ivj = sAppMonitor;
            if (c1265600ivj != null) {
                return c1265600ivj;
            }
            final C1265600ivj c1265600ivj2 = new C1265600ivj(str, str2, j);
            sAppMonitor = c1265600ivj2;
            RunnableC1264070itG runnableC1264070itG = sDeliverer;
            if (runnableC1264070itG != null) {
                runnableC1264070itG.d = c1265600ivj2;
            }
            C1264620iu9.LIZIZ(context, C1264990iuk.LJFF());
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0ith
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new C1264460itt(c1265600ivj2).LIZJ();
                }
            });
            return sAppMonitor;
        }
    }

    public static synchronized EventMonitor createEventMonitor(Context context, String str, long j, long j2, String str2) {
        final EventMonitor eventMonitor;
        C1264990iuk.LJII(context);
        eventMonitor = new EventMonitor(str, str2, j, j2, 0L);
        C1264620iu9.LIZJ();
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                new C1264310ite(eventMonitor).LIZJ();
            }
        });
        return eventMonitor;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ito] */
    public static C1264410ito createSdkMonitor(Context context, final String str, final String str2, final long j, String[] strArr, String[] strArr2) {
        C1264990iuk.LJII(context);
        final ?? r1 = new C1265510iva(str, str2, j) { // from class: X.0ito
        };
        C1264620iu9.LIZIZ(context, C1264990iuk.LJFF());
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                new C1264310ite(r1).LIZJ();
            }
        });
        return r1;
    }
}
