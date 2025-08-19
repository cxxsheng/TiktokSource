package com.bytedance.oscar.common.component;

import X.C0G0J;
import X.InterfaceComponentCallbacks2C856760XcV;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class AppComponentMgr implements ComponentCallbacks2 {
    public static final /* synthetic */ KProperty[] a;
    public static final Lazy b;
    public static volatile boolean c;
    public static final AppComponentMgr d;

    public static Set LIZ() {
        Lazy lazy = b;
        KProperty[] kPropertyArr = a;
        return (Set) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppComponentMgr.class), "mLifeListeners", "getMLifeListeners()Ljava/util/Set;");
        Reflection.property1(propertyReference1Impl);
        a = new KProperty[]{propertyReference1Impl};
        d = new AppComponentMgr();
        b = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(102));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        try {
            synchronized (this) {
                d.getClass();
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceComponentCallbacks2C856760XcV) it.next()).onLowMemory();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.com.com3.AppComponentMgr", "onLowMemory", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.com3.AppComponentMgr", "onLowMemory", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppComponentMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        try {
            synchronized (this) {
                d.getClass();
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceComponentCallbacks2C856760XcV) it.next()).LLILLJJLI();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.com.com3.AppComponentMgr", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.com3.AppComponentMgr", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppComponentMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        try {
            synchronized (this) {
                d.getClass();
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceComponentCallbacks2C856760XcV) it.next()).F();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.com.com3.AppComponentMgr", "onTrimMemory", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.com3.AppComponentMgr", "onTrimMemory", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppComponentMgr", th2, "", new Object[0]);
        }
    }
}
