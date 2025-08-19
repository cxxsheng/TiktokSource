package com.bytedance.mira.hook.delegate;

import X.C02TL;
import X.C02TM;
import X.C0HD5;
import X.C437940Gzd;
import X.C438630H1u;
import X.C457450Hq0;
import X.C457530Hq8;
import X.C457700HqP;
import X.C457750HqU;
import X.C457880Hqh;
import X.C457930Hqm;
import X.C458010Hqu;
import X.C459510HtK;
import X.InterfaceC457710HqQ;
import android.app.servertransaction.ActivityLifecycleItem;
import android.app.servertransaction.ClientTransaction;
import android.app.servertransaction.ClientTransactionItem;
import android.app.servertransaction.LaunchActivityItem;
import android.app.servertransaction.ResumeActivityItem;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.CompatibilityInfo;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewRootImpl;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.MiraErrorBackupActivity;
import com.bytedance.mira.compat.o.ActivityConfigCallbackProxy;
import com.bytedance.mira.compat.p.HackHelper;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class MiraHandlerCallback implements Handler.Callback, InterfaceC457710HqQ {
    public Handler.Callback mOrigin;
    public Map<String, ServiceInfo> mServiceMap = new HashMap();
    public Map<String, ServiceInfo> mStubServiceMap = new HashMap();
    public Map<IBinder, String> mTokenStubServiceMap = new HashMap();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_mira_hook_delegate_MiraHandlerCallback_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // X.InterfaceC457710HqQ
    public void onHookInstall() {
        try {
            Handler handler = (Handler) C02TL.LIZIZ(C457750HqU.LIZIZ(), "mH");
            Handler.Callback callback = (Handler.Callback) C02TL.LIZIZ(handler, "mCallback");
            if (!(callback instanceof MiraHandlerCallback)) {
                this.mOrigin = callback;
                C02TL.LJ(handler, "mCallback", this);
                MiraLogger.LJ("mira/init", "MiraHandlerCallback.hook");
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "MiraHandlerCallback hook failed.", e);
        }
    }

    private void handleStopService(Object obj) {
        if ((obj instanceof IBinder) && this.mTokenStubServiceMap.containsKey(obj)) {
            String str = this.mTokenStubServiceMap.get(obj);
            ServiceInfo serviceInfo = this.mServiceMap.get(str);
            ServiceInfo serviceInfo2 = this.mStubServiceMap.get(str);
            if (serviceInfo2 != null && serviceInfo != null) {
                try {
                    C457450Hq0.LIZIZ().LJJJJZ(serviceInfo2, serviceInfo);
                } catch (Exception e) {
                    MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceDestroy failed.", e);
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraHandlerCallback handleStopService stub-target is null, ");
                sb.append(str);
                MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb), null);
            }
            this.mServiceMap.remove(str);
            this.mStubServiceMap.remove(str);
            this.mTokenStubServiceMap.remove(obj);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MiraHandlerCallback handleStopService clear map, ");
            sb2.append(serviceInfo);
            sb2.append(" <<>> ");
            sb2.append(serviceInfo2);
            MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
        }
    }

    private void protectByDefaultReceiver(Object obj) {
        try {
            ActivityInfo activityInfo = (ActivityInfo) C02TL.LIZIZ(obj, "info");
            if (activityInfo != null && !C438630H1u.LIZ(activityInfo.name)) {
                activityInfo.name = C437940Gzd.class.getName();
                Intent intent = (Intent) C02TL.LIZIZ(obj, "intent");
                if (intent != null) {
                    intent.setComponent(new ComponentName(intent.getComponent().getPackageName(), activityInfo.name));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraHandlerCallback protectByDefaultReceiver, receiverInfo = ");
                sb.append(activityInfo);
                MiraLogger.LIZJ("mira/receiver", StringBuilderCache.release(sb));
            }
        } catch (IllegalAccessException e) {
            MiraLogger.LIZIZ("mira/receiver", "MiraHandlerCallback protectByDefaultReceiver failed.", e);
        }
    }

    public boolean com_bytedance_mira_hook_delegate_MiraHandlerCallback_fork_by_async_handleMessage(Message message) throws Throwable {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraHandlerCallback handleMessage, msg = ");
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        MiraLogger.LIZ("mira", StringBuilderCache.release(sb));
        C0HD5 c0hd5 = C457700HqP.LIZ().LJ;
        if (c0hd5 != null) {
            c0hd5.LIZ(message);
        }
        int i = message.what;
        if (i == 100) {
            handleLaunchPluginActivity(message);
        } else if (i == 159) {
            Object obj = message.obj;
            if (obj instanceof ClientTransaction) {
                handleExecuteTransaction((ClientTransaction) obj);
            }
        } else if (i == 114) {
            if (message.obj != null) {
                handleCreateService(message.obj);
            }
        } else if (i == 116) {
            handleStopService(message.obj);
        } else if (i == 113) {
            Object obj2 = message.obj;
            if (obj2 != null) {
                protectByDefaultReceiver(obj2);
            }
        } else if (i == 134) {
            return true;
        }
        Handler.Callback callback = this.mOrigin;
        if (callback != null) {
            return callback.handleMessage(message);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.pm.ComponentInfo, android.content.pm.ServiceInfo, java.lang.Object] */
    private void handleCreateService(Object obj) throws Throwable {
        String strLJJIIJZLJL = "mira/pam";
        try {
            ServiceInfo serviceInfo = (ServiceInfo) C02TL.LIZIZ(obj, "info");
            IBinder iBinder = (IBinder) C02TL.LIZIZ(obj, "token");
            if (serviceInfo != null) {
                try {
                    if (C457450Hq0.LIZIZ().LJJJLIIL(serviceInfo)) {
                        try {
                            strLJJIIJZLJL = C457450Hq0.LIZIZ().LJJIIJZLJL(serviceInfo);
                            if (strLJJIIJZLJL != 0) {
                                if (!this.mServiceMap.containsKey(serviceInfo.name)) {
                                    this.mServiceMap.put(serviceInfo.name, strLJJIIJZLJL);
                                }
                                if (!this.mStubServiceMap.containsKey(serviceInfo.name)) {
                                    this.mStubServiceMap.put(serviceInfo.name, new ServiceInfo(serviceInfo));
                                }
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(((ServiceInfo) strLJJIIJZLJL).name);
                                } catch (ClassNotFoundException unused) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("MiraHandlerCallback ClassNotFound");
                                    sb.append(((ServiceInfo) strLJJIIJZLJL).name);
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb));
                                    MiraLogger.LIZ("mira/service", "MiraHandlerCallback handleCreateService, then launchPluginApp applicationInfo = " + ((ServiceInfo) strLJJIIJZLJL).applicationInfo);
                                    C458010Hqu.LIZIZ().LJFF.LJ(((ServiceInfo) strLJJIIJZLJL).applicationInfo.packageName, strLJJIIJZLJL);
                                }
                                this.mTokenStubServiceMap.put(iBinder, serviceInfo.name);
                                serviceInfo.name = ((ServiceInfo) strLJJIIJZLJL).name;
                                MiraLogger.LJ("mira/service", "MiraHandlerCallback handleCreateService, " + String.format("Target[%s] <<< Stub[%s]", ((ServiceInfo) strLJJIIJZLJL).name, serviceInfo.name));
                            }
                        } catch (Exception e) {
                            MiraLogger.LIZIZ(strLJJIIJZLJL, "PluginActivityManager getTargetService failed.", e);
                        }
                    }
                } catch (Exception e2) {
                    MiraLogger.LIZIZ("mira/pam", "PluginActivityManager isStubService failed.", e2);
                }
            }
        } catch (Exception e3) {
            MiraLogger.LIZIZ("mira/service", "MiraHandlerCallback handleCreateService failed.", e3);
        }
    }

    private void reportIfTimeout(Intent intent) {
        ApplicationInfo applicationInfo;
        try {
            if (C457530Hq8.LIZ(intent)) {
                return;
            }
            String stringExtra = intent.getStringExtra("stub_createinfo");
            Intent intent2 = (Intent) intent.getParcelableExtra("target_intent");
            ActivityInfo activityInfo = (ActivityInfo) intent.getParcelableExtra("target_activityinfo");
            if (!TextUtils.isEmpty(stringExtra)) {
                String[] strArrSplit = stringExtra.split("#");
                if (strArrSplit.length == 3 && System.currentTimeMillis() - Long.parseLong(strArrSplit[0]) > 20000) {
                    String str = "";
                    if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null) {
                        str = applicationInfo.sourceDir;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("intent from: ");
                    sb.append(stringExtra);
                    sb.append("\ntargetIntent: ");
                    sb.append(intent2);
                    sb.append("\ntargetActivityInfo: ");
                    sb.append(activityInfo);
                    sb.append("\ntargetActivityInfo.applicationInfo.sourceDir: ");
                    sb.append(str);
                    sb.append("\ncurrent: ");
                    sb.append(System.currentTimeMillis());
                    sb.append("#");
                    sb.append(Process.myPid());
                    sb.append("#");
                    sb.append(Mira.LIZ.getApplicationInfo().processName);
                    C459510HtK.LIZ("start_activity_timeout", StringBuilderCache.release(sb));
                }
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/activity", "MiraHandlerCallback reportIfTimeout failed.", e);
        }
    }

    private boolean handleLaunchPluginActivity(Message message) throws Throwable {
        Intent intent;
        Object obj;
        ClassLoader classLoader;
        int i;
        try {
            obj = message.obj;
            intent = (Intent) C02TL.LIZIZ(obj, "intent");
            try {
                intent.setExtrasClassLoader(getClass().getClassLoader());
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            intent = null;
        }
        if (C457530Hq8.LIZ(intent)) {
            return false;
        }
        if (Mira.LIZ.getClassLoader() != null) {
            classLoader = Mira.LIZ.getClassLoader();
        } else {
            classLoader = getClass().getClassLoader();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraHandlerCallback change intent classLoader to ");
        sb.append(classLoader);
        MiraLogger.LIZ("mira/activity", StringBuilderCache.release(sb));
        intent.setExtrasClassLoader(classLoader);
        Intent intent2 = (Intent) intent.getParcelableExtra("target_intent");
        ActivityInfo activityInfo = (ActivityInfo) intent.getParcelableExtra("target_activityinfo");
        ActivityInfo activityInfo2 = (ActivityInfo) intent.getParcelableExtra("stub_activityinfo");
        ActivityInfo activityInfo3 = (ActivityInfo) C02TL.LIZIZ(obj, "activityInfo");
        try {
        } catch (Exception e3) {
            e = e3;
            MiraLogger.LIZIZ("mira/activity", "MiraHandlerCallback handleLaunchPluginActivity failed.", e);
            if (intent != null && (e instanceof BadParcelableException)) {
                try {
                    C02TL.LJ(C02TL.LIZIZ(intent, "mExtras"), "mParcelledData", null);
                    return false;
                } catch (Throwable unused) {
                    intent.replaceExtras(new Bundle());
                }
            }
            return false;
        }
        if (activityInfo2 != null && activityInfo3 != null && !activityInfo2.exported && !activityInfo3.exported && TextUtils.equals(activityInfo2.packageName, activityInfo3.packageName) && TextUtils.equals(activityInfo2.name, activityInfo3.name)) {
            if (intent2 != null && activityInfo != null) {
                if (activityInfo.applicationInfo != null && !new File(activityInfo.applicationInfo.sourceDir).exists()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MiraHandlerCallback handleLaunchPluginActivity, targetActivityInfo.applicationInfo.sourceDir is not exists, ");
                    sb2.append(activityInfo.applicationInfo.sourceDir);
                    MiraLogger.LIZIZ("mira/activity", StringBuilderCache.release(sb2), null);
                    intent2.putExtra("extra_stub_intent", intent);
                    activityInfo.applicationInfo = Mira.LIZ.getApplicationInfo();
                    intent2.setClassName(Mira.LIZ, MiraErrorBackupActivity.class.getName());
                } else {
                    reportIfTimeout(intent);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("MiraHandlerCallback handleLaunchPluginActivity, then launchPluginApp applicationInfo = ");
                    sb3.append(activityInfo.applicationInfo);
                    MiraLogger.LIZ("mira/activity", StringBuilderCache.release(sb3));
                    if (activityInfo.applicationInfo != null) {
                        C458010Hqu.LIZIZ().LJFF.LJ(activityInfo.applicationInfo.packageName, activityInfo);
                    }
                    intent2.setClassName(C457880Hqh.LIZIZ(activityInfo.packageName), activityInfo.name);
                }
                intent2.setExtrasClassLoader(classLoader);
                C02TL.LJ(obj, "intent", intent2);
                C02TL.LJ(obj, "activityInfo", activityInfo);
                MiraLogger.LJ("mira/activity", "MiraHandlerCallback handleLaunchPluginActivity, " + String.format("Target[%s] <<< Stub[%s]", activityInfo.name, activityInfo2.name));
            }
            if (!C457700HqP.LIZ().LIZLLL.LJIILIIL && (i = Build.VERSION.SDK_INT) >= 26 && i <= 27) {
                try {
                    C02TL.LJ(obj, "configCallback", new ActivityConfigCallbackProxy((ViewRootImpl.ActivityConfigCallback) C02TL.LIZIZ(obj, "configCallback")));
                    MiraLogger.LIZJ("mira/activity", "MiraHandlerCallback hook replace ViewRootImpl.ActivityConfigCallback");
                    return false;
                } catch (Exception e4) {
                    MiraLogger.LIZIZ("mira/activity", "MiraHandlerCallback hook replace ViewRootImpl.ActivityConfigCallback failed.", e4);
                    return false;
                }
            }
            return false;
        }
        MiraLogger.LIZ("mira/activity", "MiraHandlerCallback Start source verification failed.");
        return false;
    }

    private void handleExecuteTransaction(ClientTransaction clientTransaction) {
        ClassLoader classLoader;
        try {
            Method method = HackHelper.getMethod(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]);
            if (method == null) {
                MiraLogger.LJ("mira/activity", "MiraHandlerCallback hook ClientTransaction.getLifecycleStateRequest() failed.");
                return;
            }
            if (((ActivityLifecycleItem) method.invoke(clientTransaction, new Object[0])) instanceof ResumeActivityItem) {
                Method method2 = HackHelper.getMethod(ClientTransaction.class, "getCallbacks", new Class[0]);
                if (method2 == null) {
                    MiraLogger.LJ("mira/activity", "MiraHandlerCallback hook ClientTransaction.getCallbacks() failed.");
                    return;
                }
                List list = (List) method2.invoke(clientTransaction, new Object[0]);
                if (list.size() == 0) {
                    MiraLogger.LIZ("mira/activity", "MiraHandlerCallback clientTransaction.getCallbacks() = 0");
                    return;
                }
                ClientTransactionItem clientTransactionItem = (ClientTransactionItem) list.get(0);
                if (clientTransactionItem instanceof LaunchActivityItem) {
                    Field field = HackHelper.getField(LaunchActivityItem.class, "mIntent");
                    Field field2 = HackHelper.getField(LaunchActivityItem.class, "mInfo");
                    if (field != null && field2 != null) {
                        Intent intent = (Intent) field.get(clientTransactionItem);
                        ActivityInfo activityInfo = (ActivityInfo) field2.get(clientTransactionItem);
                        if (Mira.LIZ.getClassLoader() != null) {
                            classLoader = Mira.LIZ.getClassLoader();
                        } else {
                            classLoader = getClass().getClassLoader();
                        }
                        intent.setExtrasClassLoader(classLoader);
                        intent.getComponent();
                        if (C457530Hq8.LIZ(intent)) {
                            return;
                        }
                        Intent intent2 = (Intent) intent.getParcelableExtra("target_intent");
                        ActivityInfo activityInfo2 = (ActivityInfo) intent.getParcelableExtra("target_activityinfo");
                        ActivityInfo activityInfo3 = (ActivityInfo) intent.getParcelableExtra("stub_activityinfo");
                        if (activityInfo3 != null && activityInfo != null && !activityInfo3.exported && !activityInfo.exported && TextUtils.equals(activityInfo3.packageName, activityInfo.packageName) && TextUtils.equals(activityInfo3.name, activityInfo.name)) {
                            if (intent2 != null && activityInfo2 != null) {
                                if (activityInfo2.applicationInfo != null && !new File(activityInfo2.applicationInfo.sourceDir).exists()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("MiraHandlerCallback handleExecuteTransaction, targetActivityInfo.applicationInfo.sourceDir is not exists, ");
                                    sb.append(activityInfo2.applicationInfo.sourceDir);
                                    MiraLogger.LIZIZ("mira/activity", StringBuilderCache.release(sb), null);
                                    intent2.putExtra("extra_stub_intent", intent);
                                    activityInfo2.applicationInfo = Mira.LIZ.getApplicationInfo();
                                    intent2.setClassName(Mira.LIZ, MiraErrorBackupActivity.class.getName());
                                } else {
                                    reportIfTimeout(intent);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("MiraHandlerCallback handleExecuteTransaction, then launchPluginApp applicationInfo = ");
                                    sb2.append(activityInfo2.applicationInfo);
                                    MiraLogger.LIZ("mira/activity", StringBuilderCache.release(sb2));
                                    if (activityInfo2.applicationInfo != null) {
                                        C458010Hqu.LIZIZ().LJFF.LJ(activityInfo2.applicationInfo.packageName, activityInfo2);
                                    }
                                    intent2.setClassName(C457880Hqh.LIZIZ(activityInfo2.packageName), activityInfo2.name);
                                }
                                field.set(clientTransactionItem, intent2);
                                field2.set(clientTransactionItem, activityInfo2);
                                MiraLogger.LJ("mira/activity", "MiraHandlerCallback handleExecuteTransaction, " + String.format("Target[%s] <<< Stub[%s]", activityInfo2.name, activityInfo3.name));
                                if (C457930Hqm.LJ()) {
                                    try {
                                        Object objLIZIZ = C457750HqU.LIZIZ();
                                        Object objInvoke = C02TM.LIZJ(objLIZIZ.getClass(), "getLaunchingActivity", IBinder.class).invoke(objLIZIZ, HackHelper.getMethod(ClientTransaction.class, "getActivityToken", new Class[0]).invoke(clientTransaction, new Object[0]));
                                        Class<?> cls = objInvoke.getClass();
                                        HackHelper.getField(cls, "intent").set(objInvoke, intent2);
                                        HackHelper.getField(cls, "activityInfo").set(objInvoke, activityInfo2);
                                        HackHelper.getField(cls, "packageInfo").set(objInvoke, HackHelper.getMethod(objLIZIZ.getClass(), "getPackageInfoNoCheck", ApplicationInfo.class, CompatibilityInfo.class).invoke(objLIZIZ, activityInfo2.applicationInfo, null));
                                        MiraLogger.LJ("mira/activity", "MiraHandlerCallback handleExecuteTransaction for adapter android12 success ~ ");
                                        return;
                                    } catch (Exception e) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("MiraHandlerCallback handleExecuteTransaction for adapter android12 error!!! >>> ");
                                        sb3.append(Log.getStackTraceString(e));
                                        MiraLogger.LJ("mira/activity", StringBuilderCache.release(sb3));
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        MiraLogger.LIZ("mira/activity", "MiraHandlerCallbackStart source verification failed.");
                    }
                }
            }
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/activity", "MiraHandlerCallback handleExecuteTransaction failed.", th);
        }
    }
}
