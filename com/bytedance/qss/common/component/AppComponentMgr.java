package com.bytedance.qss.common.component;

import X.C0G0I;
import X.InterfaceComponentCallbacks2C856640XcJ;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.bytedance.qss.logger.LLog;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class AppComponentMgr implements ComponentCallbacks2 {
    public static volatile boolean b;
    public static final AppComponentMgr c = new AppComponentMgr();
    public static final Lazy a = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(130));

    public static Set LIZ() {
        return (Set) a.getValue();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        try {
            synchronized (this) {
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceComponentCallbacks2C856640XcJ) it.next()).onLowMemory();
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppComponentMgr", th, "", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        try {
            synchronized (this) {
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceComponentCallbacks2C856640XcJ) it.next()).LLILLJJLI();
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppComponentMgr", th, "", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        try {
            synchronized (this) {
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceComponentCallbacks2C856640XcJ) it.next()).F();
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppComponentMgr", th, "", new Object[0]);
        }
    }
}
