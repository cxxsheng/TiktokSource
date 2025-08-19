package com.ss.android.ugc.route_monitor.impl.route_out;

import X.C1251210iYW;
import X.C1251250iYa;
import X.C621302Ns;
import X.InterfaceC1251240iYZ;
import X.InterfaceC1251260iYb;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ProxyInvoker implements InvocationHandler {
    public final Object mTarget;

    public ProxyInvoker(Object obj) {
        this.mTarget = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(final Object obj, final Method method, final Object[] objArr) {
        String name = method.getName();
        try {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            try {
                C1251250iYa c1251250iYa = (C1251250iYa) ((ConcurrentHashMap) C1251210iYW.LIZ).get(name);
                if (c1251250iYa != null) {
                    c1251250iYa.LIZIZ(new InterfaceC1251260iYb<InterfaceC1251240iYZ>(obj, method, objArr) { // from class: X.0iYX
                        public final /* synthetic */ Object LIZ;
                        public final /* synthetic */ Object[] LIZIZ;

                        @Override // X.InterfaceC1251260iYb
                        public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                            ((InterfaceC1251240iYZ) interfaceC454280Hkt).LJIIJ();
                        }

                        {
                            this.LIZIZ = objArr;
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.ProxyInvoker", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke IActivityManagerListener#onBeforeMethodInvoke method error!!! methodName = ");
                sb.append(name);
                logger.i("ProxyInvoker", StringBuilderCache.release(sb));
                logger.LIZ(th);
            }
            final Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mTarget, objArr);
            try {
                C1251250iYa c1251250iYa2 = (C1251250iYa) ((ConcurrentHashMap) C1251210iYW.LIZ).get(name);
                if (c1251250iYa2 != null) {
                    c1251250iYa2.LIZIZ(new InterfaceC1251260iYb<InterfaceC1251240iYZ>(obj, method, objArr, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) { // from class: X.0iYY
                        public final /* synthetic */ Object LIZ;
                        public final /* synthetic */ Object[] LIZIZ;
                        public final /* synthetic */ Object LIZJ;

                        @Override // X.InterfaceC1251260iYb
                        public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                            ((InterfaceC1251240iYZ) interfaceC454280Hkt).LJI(this.LIZIZ);
                        }

                        {
                            this.LIZIZ = objArr;
                            this.LIZJ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        }
                    });
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.im.route_out.ProxyInvoker", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Logger logger2 = Logger.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invoke IActivityManagerListener#onAfterMethodInvoke method error!!! methodName = ");
                sb2.append(name);
                logger2.i("ProxyInvoker", StringBuilderCache.release(sb2));
                logger2.LIZ(th2);
            }
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                Class<?> returnType = method.getReturnType();
                if (!returnType.isPrimitive() && (returnType = (Class) ((HashMap) C621302Ns.LIZ).get(returnType)) == null) {
                    return null;
                }
                if (returnType == Boolean.TYPE) {
                    return Boolean.FALSE;
                }
                if (returnType == Void.TYPE) {
                    return new Object();
                }
                return 0;
            }
            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.route_monitor.im.route_out.ProxyInvoker", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Logger logger3 = Logger.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invoke method error!!!, methodName = ");
            sb3.append(name);
            logger3.i("ProxyInvoker", StringBuilderCache.release(sb3));
            logger3.LIZ(th3);
            throw th3;
        }
    }
}
