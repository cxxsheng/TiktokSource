package com.bytedance.bdauditsdkbase.core;

import X.C832730Weq;
import X.InterfaceC832530WeW;
import X.InterfaceC832540WeX;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TimonAmsDelegate implements Handler.Callback, InvocationHandler {
    public static Object binder;
    public static boolean isInitial;
    public static Handler.Callback mOriCallback;
    public static final TimonAmsDelegate INSTANCE = new TimonAmsDelegate();
    public static List<InterfaceC832540WeX> activityThreadHandlerList = new ArrayList();
    public static List<InterfaceC832530WeW> activityManagerInvokerList = new ArrayList();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_bdauditsdkbase_core_TimonAmsDelegate_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final List<InterfaceC832530WeW> getActivityManagerInvokerList$process_killer_impl_release() {
        return activityManagerInvokerList;
    }

    public final List<InterfaceC832540WeX> getActivityThreadHandlerList$process_killer_impl_release() {
        return activityThreadHandlerList;
    }

    public final Object getBinder() {
        return binder;
    }

    public final boolean isInitial() {
        return isInitial;
    }

    public final boolean initial() {
        boolean z = true;
        if (isInitial) {
            return true;
        }
        if (!hookActivityManager() || !delegate()) {
            z = false;
        }
        isInitial = z;
        return z;
    }

    private final Object getDefault() throws NoSuchFieldException, SecurityException {
        try {
            Field field = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
            Intrinsics.checkExpressionValueIsNotNull(field, "field");
            field.setAccessible(true);
            return field.get(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bda.co.TimonAmsDelegate", "gdef", "java/lang/Exception", ProfileManager.VERSION);
            C832730Weq.LIZIZ(e);
            return null;
        }
    }

    private final Object getIActivityManagerSingleton() throws NoSuchFieldException, SecurityException {
        try {
            Field field = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            Intrinsics.checkExpressionValueIsNotNull(field, "field");
            field.setAccessible(true);
            return field.get(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bda.co.TimonAmsDelegate", "getIActivityManagerSingleton", "java/lang/Exception", ProfileManager.VERSION);
            C832730Weq.LIZIZ(e);
            return null;
        }
    }

    private final synchronized boolean delegate() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Method currentActivityThreadMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("currentActivityThread", new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(currentActivityThreadMethod, "currentActivityThreadMethod");
            currentActivityThreadMethod.setAccessible(true);
            Object objInvoke = currentActivityThreadMethod.invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
            Field mHField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mH");
            Intrinsics.checkExpressionValueIsNotNull(mHField, "mHField");
            mHField.setAccessible(true);
            Handler handler = (Handler) mHField.get(objInvoke);
            Field callbackField = Handler.class.getDeclaredField("mCallback");
            Intrinsics.checkExpressionValueIsNotNull(callbackField, "callbackField");
            callbackField.setAccessible(true);
            Handler.Callback callback = (Handler.Callback) callbackField.get(handler);
            if (!(callback instanceof TimonAmsDelegate)) {
                mOriCallback = callback;
                callbackField.set(handler, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bda.co.TimonAmsDelegate", "del2", "java/lang/Exception", ProfileManager.VERSION);
            C832730Weq.LIZIZ(e);
            return false;
        }
        return true;
    }

    private final boolean hookActivityManager() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object iActivityManagerSingleton;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                iActivityManagerSingleton = getIActivityManagerSingleton();
            } else {
                iActivityManagerSingleton = getDefault();
            }
            if (iActivityManagerSingleton == null) {
                return false;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton");
            Field instanceField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInstance");
            Intrinsics.checkExpressionValueIsNotNull(instanceField, "instanceField");
            instanceField.setAccessible(true);
            Object objInvoke = instanceField.get(iActivityManagerSingleton);
            if (objInvoke != null || (objInvoke = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, new Class[0]).invoke(iActivityManagerSingleton, new Object[0])) != null) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager");
                binder = objInvoke;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                instanceField.set(iActivityManagerSingleton, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(threadCurrentThread.getContextClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, this));
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bda.co.TimonAmsDelegate", "hookActivityManager", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hookActivityManager failed: ");
            sb.append(Log.getStackTraceString(e));
            C832730Weq.LIZ(StringBuilderCache.release(sb));
            return false;
        }
    }

    public final void setActivityManagerInvokerList$process_killer_impl_release(List<InterfaceC832530WeW> list) {
        activityManagerInvokerList = list;
    }

    public final void setActivityThreadHandlerList$process_killer_impl_release(List<InterfaceC832540WeX> list) {
        activityThreadHandlerList = list;
    }

    public final void setBinder(Object obj) {
        binder = obj;
    }

    public final void setInitial(boolean z) {
        isInitial = z;
    }

    public final void addActivityManagerInvoker(InterfaceC832530WeW interfaceC832530WeW) {
        activityManagerInvokerList.add(interfaceC832530WeW);
    }

    public final void addActivityThreadHandler(InterfaceC832540WeX interfaceC832540WeX) {
        activityThreadHandlerList.add(interfaceC832540WeX);
    }

    public boolean com_bytedance_bdauditsdkbase_core_TimonAmsDelegate_fork_by_async_handleMessage(Message message) {
        Iterator<T> it = activityThreadHandlerList.iterator();
        while (it.hasNext()) {
            ((InterfaceC832540WeX) it.next()).handleMessage(message);
        }
        Handler.Callback callback = mOriCallback;
        if (callback != null) {
            return callback.handleMessage(message);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean verifyArgs(String str, Object obj, Object[] objArr) {
        if (str != null && obj != null && objArr != null) {
            switch (str.hashCode()) {
                case -1931767589:
                    if (str.equals("serviceDoneExecuting") && objArr.length == 4 && objArr[0] != null && (objArr[1] instanceof Integer) && (objArr[2] instanceof Integer) && (objArr[3] instanceof Integer)) {
                        return true;
                    }
                    break;
                case -379822753:
                    if (!str.equals("bindIsolatedService") || objArr.length != 9 || !(objArr[5] instanceof Integer) || !(objArr[2] instanceof Intent) || objArr[4] == null) {
                        return false;
                    }
                    return true;
                case 1342909549:
                    if (str.equals("bindServiceInstance")) {
                        if (objArr.length == 9 && (objArr[5] instanceof Integer)) {
                            boolean z = objArr[2] instanceof Intent;
                        }
                        return true;
                    }
                    break;
                case 1418030008:
                    if (!str.equals("bindService") || objArr.length != 8 || !(objArr[5] instanceof Integer) || !(objArr[2] instanceof Intent) || objArr[4] == null) {
                        return false;
                    }
                    return true;
                case 1849706483:
                    if (str.equals("startService")) {
                        int i = Build.VERSION.SDK_INT;
                        if (i > 29) {
                            if (objArr.length != 7 || !(objArr[1] instanceof Intent) || !(objArr[3] instanceof Boolean)) {
                                return false;
                            }
                        } else if (i >= 26) {
                            if (objArr.length != 6 || !(objArr[1] instanceof Intent) || !(objArr[3] instanceof Boolean)) {
                                return false;
                            }
                        } else if (objArr.length != 5 || !(objArr[1] instanceof Intent)) {
                            return false;
                        }
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name;
        Object[] objArr2;
        Object obj2;
        Object[] objArr3;
        Pair pairLIZIZ = null;
        try {
            name = method.getName();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bda.co.TimonAmsDelegate", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C832730Weq.LIZIZ(e);
        }
        if (!verifyArgs(name, binder, objArr)) {
            Object obj3 = binder;
            if (objArr != null) {
                objArr3 = objArr;
            } else {
                objArr3 = new Object[0];
            }
            return method.invoke(obj3, Arrays.copyOf(objArr3, objArr3.length));
        }
        if (Intrinsics.areEqual(name, "serviceDoneExecuting")) {
            if (objArr == null) {
                obj2 = null;
            } else {
                obj2 = objArr[1];
            }
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            Integer num = (Integer) obj2;
            if (num != null && num.intValue() == 1) {
                Object obj4 = objArr[3];
                if (obj4 != null) {
                    if (((Integer) obj4).intValue() == 1000) {
                        C832730Weq.LIZ("system TaskRemoved called");
                        Message messageObtain = Message.obtain();
                        messageObtain.what = -1010;
                        Iterator<T> it = activityThreadHandlerList.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC832540WeX) it.next()).handleMessage(messageObtain);
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
            }
        }
        for (InterfaceC832530WeW interfaceC832530WeW : activityManagerInvokerList) {
            if (objArr != null) {
                objArr2 = objArr;
            } else {
                objArr2 = new Object[0];
            }
            pairLIZIZ = interfaceC832530WeW.LIZIZ(method, objArr2);
            if (pairLIZIZ != null) {
                ((Boolean) pairLIZIZ.getFirst()).booleanValue();
            }
        }
        if (pairLIZIZ != null && ((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
            return pairLIZIZ.getSecond();
        }
        Object obj5 = binder;
        if (objArr == null) {
            objArr = new Object[0];
        }
        return method.invoke(obj5, Arrays.copyOf(objArr, objArr.length));
    }
}
