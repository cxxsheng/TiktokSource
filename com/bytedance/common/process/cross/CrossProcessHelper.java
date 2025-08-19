package com.bytedance.common.process.cross;

import X.C0HAY;
import X.C0HBA;
import X.C0HBB;
import X.C0HKM;
import X.C0HZA;
import X.C440770HAa;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.model.MethodCallRecord;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.service.CrossProcessServiceForMain;
import com.bytedance.common.process.service.CrossProcessServiceForPush;
import com.bytedance.common.process.service.CrossProcessServiceForPushService;
import com.bytedance.common.process.service.CrossProcessServiceForSmp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.IPushCommonInitConfigProvider;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class CrossProcessHelper {
    public static volatile CrossProcessHelper instance = null;
    public static boolean sEnableCrossProcess = true;
    public Context mContext;
    public ProcessEnum mCurProcess;
    public volatile Map<String, IMethodObserver> mMethodObserverMap;
    public Map<ProcessEnum, String> mTargetProcessServiceMap;
    public final String TAG = "CrossProcessHelper";
    public final AtomicBoolean mInit = new AtomicBoolean(false);
    public ServiceConnection mServiceConnection = new DefaultServiceConnection();
    public final Map<ProcessEnum, Set<ICrossProcessAbilityInitListener>> crossProcessAbilityInitListenerMap = new HashMap();
    public Map<ProcessEnum, C0HBA> mICrossProcessAIDLMap = new HashMap();
    public Map<ProcessEnum, List<MethodCallRecord>> mNeedToCallMethod = new HashMap();

    public static void disableCrossProcess() {
        sEnableCrossProcess = false;
    }

    public static CrossProcessHelper getInstance() {
        if (instance == null) {
            synchronized (CrossProcessHelper.class) {
                if (instance == null) {
                    instance = new CrossProcessHelper();
                }
            }
        }
        return instance;
    }

    public CrossProcessHelper() {
        HashMap map = new HashMap();
        this.mTargetProcessServiceMap = map;
        map.put(ProcessEnum.MAIN, CrossProcessServiceForMain.class.getName());
        this.mTargetProcessServiceMap.put(ProcessEnum.PUSH, CrossProcessServiceForPush.class.getName());
        this.mTargetProcessServiceMap.put(ProcessEnum.PUSH_SERVICE, CrossProcessServiceForPushService.class.getName());
        this.mTargetProcessServiceMap.put(ProcessEnum.SMP, CrossProcessServiceForSmp.class.getName());
        Application application = C0HAY.LIZ;
        this.mContext = application;
        this.mCurProcess = ToolUtils.LJII(application);
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: com.bytedance.common.process.cross.CrossProcessHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CrossProcessHelper.this.init();
            }
        });
    }

    private Map<String, IMethodObserver> getMethodObserverMap() {
        if (this.mMethodObserverMap == null) {
            synchronized (this) {
                if (this.mMethodObserverMap == null) {
                    this.mMethodObserverMap = new HashMap();
                    IPushCommonInitConfigProvider iPushCommonInitConfigProvider = (IPushCommonInitConfigProvider) C0HKM.LIZ(IPushCommonInitConfigProvider.class);
                    if (iPushCommonInitConfigProvider != null && iPushCommonInitConfigProvider.getMethodObservers() != null) {
                        for (IMethodObserver iMethodObserver : iPushCommonInitConfigProvider.getMethodObservers()) {
                            this.mMethodObserverMap.put(iMethodObserver.getMethodName(), iMethodObserver);
                        }
                    }
                }
            }
        }
        return this.mMethodObserverMap;
    }

    public void init() {
        if (this.mInit.getAndSet(true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init is called in ");
        sb.append(this.mCurProcess);
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
        if (!sEnableCrossProcess) {
            C0HZA.LIZIZ("CrossProcessHelper", "sEnableCrossProcess is false,do nothing");
            return;
        }
        if (!this.mTargetProcessServiceMap.keySet().contains(this.mCurProcess)) {
            return;
        }
        List<String> processList = getProcessList(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication);
        String packageName = this.mContext.getPackageName();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("process list size:");
        sb2.append(processList.size());
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb2));
        Iterator<String> it = processList.iterator();
        while (it.hasNext()) {
            ProcessEnum process = ProcessEnum.parseProcess(it.next(), packageName);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("itemProcess is ");
            sb3.append(process);
            C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb3));
            if (this.mCurProcess != process) {
                bindTargetProcess(process, false);
            }
        }
    }

    public class DefaultServiceConnection implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_common_process_cross_CrossProcessHelper$DefaultServiceConnection_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public DefaultServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            String actualComponentName = CrossProcessHelper.this.getActualComponentName(componentName);
            for (Map.Entry<ProcessEnum, String> entry : CrossProcessHelper.this.mTargetProcessServiceMap.entrySet()) {
                if (TextUtils.equals(entry.getValue(), actualComponentName)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(CrossProcessHelper.this.mCurProcess);
                    sb.append(" process delete");
                    sb.append(entry.getKey());
                    sb.append(" process handle");
                    C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
                    CrossProcessHelper.this.mICrossProcessAIDLMap.remove(entry.getKey());
                    return;
                }
            }
        }

        public void com_bytedance_common_process_cross_CrossProcessHelper$DefaultServiceConnection_fork_by_transmit_onServiceConnected(final ComponentName componentName, final IBinder iBinder) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.process.cross.CrossProcessHelper.DefaultServiceConnection.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        CrossProcessHelper.this.handleServiceConnectedOnChildThread(componentName, iBinder);
                    }
                });
            } else {
                CrossProcessHelper.this.handleServiceConnectedOnChildThread(componentName, iBinder);
            }
        }
    }

    public void registerMethodObserver(IMethodObserver iMethodObserver) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mCurProcess);
        sb.append(" register ");
        sb.append(iMethodObserver.getMethodName());
        sb.append(" observer:");
        sb.append(iMethodObserver.toString());
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
        getMethodObserverMap().put(iMethodObserver.getMethodName(), iMethodObserver);
    }

    public void unRegisterMethodObserver(IMethodObserver iMethodObserver) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mCurProcess);
        sb.append(" unregister ");
        sb.append(iMethodObserver.getMethodName());
        sb.append(" observer:");
        sb.append(iMethodObserver.toString());
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
        getMethodObserverMap().remove(iMethodObserver.getMethodName());
    }

    public List<String> getProcessList(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pro3.cross.CrossProcessHelper", "getProcessList", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("CrossProcessHelper", "[getProcessList]exception ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!ToolUtils.LJIJJLI(context)) {
            C0HZA.LIZIZ("CrossProcessHelper", "[getProcessList]return empty list because cur is not active user");
            return arrayList;
        }
        List<ActivityManager.RunningAppProcessInfo> listLJIILLIIL = ToolUtils.LJIILLIIL();
        if (listLJIILLIIL == null) {
            return arrayList;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = listLJIILLIIL.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().processName);
        }
        return arrayList;
    }

    public void onServiceBind(String str) {
        ProcessEnum process = ProcessEnum.parseProcess(str);
        boolean zContains = this.mTargetProcessServiceMap.keySet().contains(process);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mCurProcess.processSuffix);
        sb.append(" process be bind by ");
        sb.append(str);
        sb.append(" processEnumsContainsOriginProcess is ");
        sb.append(zContains);
        sb.append(" aidl is ");
        sb.append(this.mICrossProcessAIDLMap.get(process));
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
        if (zContains && this.mICrossProcessAIDLMap.get(process) == null) {
            bindTargetProcess(process, true);
        }
    }

    public String getActualComponentName(ComponentName componentName) {
        String className = componentName.getClassName();
        if (this.mTargetProcessServiceMap.values().contains(className)) {
            return className;
        }
        try {
            ServiceInfo[] serviceInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.mContext.getPackageManager(), this.mContext.getPackageName(), 4).services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (TextUtils.equals(className, serviceInfo.name)) {
                        ProcessEnum process = ProcessEnum.parseProcess(serviceInfo.processName, this.mContext.getPackageName());
                        String str = this.mTargetProcessServiceMap.get(process);
                        C0HZA.LIZIZ("CrossProcessHelper", "[getActualComponentName]actualComponent process:" + process + " actualComponentName:" + str);
                        return str;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pro3.cross.CrossProcessHelper", "getActualComponentName", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("CrossProcessHelper", "[getActualComponentName]exception:" + th.getLocalizedMessage());
        }
        return className;
    }

    public void addTargetProcessAbilityInitListener(ProcessEnum processEnum, ICrossProcessAbilityInitListener iCrossProcessAbilityInitListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTargetProcessAbilityInitListener for ");
        sb.append(processEnum);
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
        if (this.mICrossProcessAIDLMap.get(processEnum) != null) {
            iCrossProcessAbilityInitListener.initFinished();
            return;
        }
        synchronized (this.crossProcessAbilityInitListenerMap) {
            Set<ICrossProcessAbilityInitListener> hashSet = this.crossProcessAbilityInitListenerMap.get(processEnum);
            if (hashSet == null) {
                hashSet = new HashSet<>();
            }
            hashSet.add(iCrossProcessAbilityInitListener);
            this.crossProcessAbilityInitListenerMap.put(processEnum, hashSet);
        }
    }

    private void handlePreMethodCall(ProcessEnum processEnum, ProcessEnum processEnum2) {
        List<MethodCallRecord> nextBatchRecords = CrossProcessDatabaseHelper.getInstance(this.mContext).getNextBatchRecords(processEnum, processEnum2);
        String strCallMethod = "error";
        while (nextBatchRecords != null && nextBatchRecords.size() > 0) {
            for (MethodCallRecord methodCallRecord : nextBatchRecords) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handlePreMethodCall :");
                sb.append(methodCallRecord.toString());
                C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
                strCallMethod = callMethod(processEnum2, methodCallRecord.getMethodName(), methodCallRecord.getListArgs());
                if (TextUtils.equals(strCallMethod, "error")) {
                    break;
                } else {
                    CrossProcessDatabaseHelper.getInstance(this.mContext).deleteRecord(methodCallRecord.getId());
                }
            }
            if (!TextUtils.equals(strCallMethod, "error")) {
                nextBatchRecords = CrossProcessDatabaseHelper.getInstance(this.mContext).getNextBatchRecords(processEnum, processEnum2);
            } else {
                return;
            }
        }
    }

    private void bindTargetProcess(ProcessEnum processEnum, boolean z) {
        try {
            String str = this.mTargetProcessServiceMap.get(processEnum);
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str) != null) {
                        ServiceConnection serviceConnection = this.mServiceConnection;
                        if (processEnum == ProcessEnum.MAIN) {
                            serviceConnection = new DefaultServiceConnection() { // from class: com.bytedance.common.process.cross.CrossProcessHelper.2
                                public AsyncContext _async_context;

                                @Override // com.bytedance.common.process.cross.CrossProcessHelper.DefaultServiceConnection, android.content.ServiceConnection
                                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        com_bytedance_common_process_cross_CrossProcessHelper$2_fork_by_transmit_onServiceConnected(componentName, iBinder);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public void com_bytedance_common_process_cross_CrossProcessHelper$2_fork_by_transmit_onServiceConnected(ComponentName componentName, final IBinder iBinder) {
                                    super.onServiceConnected(componentName, iBinder);
                                    C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: com.bytedance.common.process.cross.CrossProcessHelper.2.1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (!ToolUtils.LJJIIZ(CrossProcessHelper.this.mContext)) {
                                                PushCommonSupport.getInstance().getSecurityService().onHoldMainProcessBinder(iBinder);
                                            }
                                        }
                                    });
                                }
                            };
                        }
                        C0HZA.LIZIZ("CrossProcessHelper", this.mCurProcess + " process bind the " + processEnum + " of service , targetService is " + str);
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(this.mContext.getPackageName(), str));
                        intent.putExtra("process", this.mCurProcess.processSuffix);
                        intent.putExtra("is_from_on_bind", z);
                        intent.setType(this.mCurProcess.processSuffix);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.mContext, intent, serviceConnection, 1);
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro3.cross.CrossProcessHelper", "bindTargetProcess", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C0HZA.LJ("CrossProcessHelper", str + " is invalid,not bind");
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.com.pro3.cross.CrossProcessHelper", "bindTargetProcess", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("CrossProcessHelper", "error to bindTargetProcess" + th2.getMessage());
        }
    }

    public void handleServiceConnectedOnChildThread(ComponentName componentName, IBinder iBinder) {
        int size;
        String actualComponentName = getActualComponentName(componentName);
        for (Map.Entry<ProcessEnum, String> entry : this.mTargetProcessServiceMap.entrySet()) {
            if (TextUtils.equals(entry.getValue(), actualComponentName)) {
                ProcessEnum key = entry.getKey();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mCurProcess);
                sb.append(" process holds ");
                sb.append(key);
                sb.append(" process handle");
                C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
                this.mICrossProcessAIDLMap.put(key, C0HBB.asInterface(iBinder));
                synchronized (this.crossProcessAbilityInitListenerMap) {
                    Set<ICrossProcessAbilityInitListener> set = this.crossProcessAbilityInitListenerMap.get(key);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("callback InitListener for ");
                    sb2.append(key);
                    sb2.append(",listener size:");
                    if (set == null) {
                        size = 0;
                    } else {
                        size = set.size();
                    }
                    sb2.append(size);
                    C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb2));
                    if (set != null) {
                        Iterator<ICrossProcessAbilityInitListener> it = set.iterator();
                        while (it.hasNext()) {
                            it.next().initFinished();
                        }
                    }
                    this.crossProcessAbilityInitListenerMap.remove(key);
                }
                handlePreMethodCall(this.mCurProcess, key);
                return;
            }
        }
    }

    public String onMethodCall(ProcessEnum processEnum, String str, List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mCurProcess);
        sb.append(" receive method call ");
        sb.append(str);
        sb.append(" from ");
        sb.append(processEnum);
        C0HZA.LIZIZ("CrossProcessHelper", StringBuilderCache.release(sb));
        IMethodObserver iMethodObserver = getMethodObserverMap().get(str);
        if (iMethodObserver != null) {
            return iMethodObserver.onMethodCall(processEnum, list);
        }
        return "error";
    }

    public String callMethod(ProcessEnum processEnum, String str, List list) {
        if (processEnum == this.mCurProcess) {
            C0HZA.LIZIZ("CrossProcessHelper", "[callMethod]targetProcess==mCurProcess,invoke onMethodCall,method:" + str);
            return onMethodCall(this.mCurProcess, str, list);
        }
        C0HBA c0hba = this.mICrossProcessAIDLMap.get(processEnum);
        if (c0hba == null) {
            C0HZA.LJIIIZ("CrossProcessHelper", this.mCurProcess + " process callMethod failed because iCrossProcessAIDL is null, targetProcess is " + processEnum + " method is " + str);
            return "error";
        }
        try {
            return c0hba.invoke(str, this.mCurProcess.processSuffix, list);
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro3.cross.CrossProcessHelper", "calmet", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "error";
        }
    }

    public String callMethod(ProcessEnum processEnum, String str, List list, boolean z) {
        return callMethodInternal(processEnum, str, list, z);
    }

    private String callMethodInternal(ProcessEnum processEnum, String str, List list, boolean z) {
        String strCallMethod = callMethod(processEnum, str, list);
        if (z && TextUtils.equals(strCallMethod, "error")) {
            C0HZA.LIZIZ("CrossProcessHelper", "callMethod Failed , write it to database");
            CrossProcessDatabaseHelper.getInstance(this.mContext).insertMethodRecord(new MethodCallRecord(this.mCurProcess.processSuffix, processEnum.processSuffix, str, list));
            return "later_success";
        }
        return strCallMethod;
    }
}
