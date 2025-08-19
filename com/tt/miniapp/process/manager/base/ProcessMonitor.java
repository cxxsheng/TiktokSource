package com.tt.miniapp.process.manager.base;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IDispatcher;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ProcessMonitor {
    public final String TAG;
    public BdpIPC bdpIPC;
    public final Context context;
    public Function0<? extends List<String>> getLastBindAppId;
    public boolean mForceNoRebind;
    public final Object mLock;
    public final CopyOnWriteArrayList<ProcessStatusListener> mStatusListeners;
    public AbsentValue<BindProcessInfo> mWaitConnected;
    public final String processIdentity;
    public final String processName;
    public final ProcessType processType;
    public final Class<? extends Service> service;

    public final Function0<List<String>> getGetLastBindAppId() {
        return this.getLastBindAppId;
    }

    public final void stopMonitor() {
        BdpIPC bdpIPC = this.bdpIPC;
        if (bdpIPC != null) {
            bdpIPC.unbind();
        }
    }

    public final boolean isConnected() {
        BdpIPC bdpIPC = this.bdpIPC;
        if (bdpIPC != null) {
            return bdpIPC.isConnected();
        }
        return false;
    }

    public final boolean isProcessExist() {
        return ProcessUtil.checkProcessExist(this.context, this.processName);
    }

    public final BdpIPC startMonitor() {
        return startMonitor(AFLambdaS364S0000000_11.get$arr$(90));
    }

    public final Chain<Boolean> waitConnected() {
        return waitBindInfo().map(new ALambdaS948S0100000_11(this, 610));
    }

    public final BdpIPC getBdpIpc() {
        BdpIPC bdpIPC = this.bdpIPC;
        if (bdpIPC != null) {
            return bdpIPC;
        }
        synchronized (this.mLock) {
            BdpIPC bdpIPC2 = this.bdpIPC;
            if (bdpIPC2 != null) {
                return bdpIPC2;
            }
            return startMonitor(AFLambdaS364S0000000_11.get$arr$(89));
        }
    }

    public final Chain<BindProcessInfo> waitBindInfo() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.waitIfAbsent(this.mWaitConnected, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void setForceNoRebind(boolean z) {
        this.mForceNoRebind = z;
    }

    public final void setGetLastBindAppId(Function0<? extends List<String>> function0) {
        this.getLastBindAppId = function0;
    }

    public final void addStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mStatusListeners.add(listener);
    }

    public final void removeStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mStatusListeners.remove(listener);
    }

    private final BdpIPC prepareIpc(final Context context) {
        BdpIPC.Builder bdpIpcBuilder = ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getBdpIpcBuilder(context);
        bdpIpcBuilder.dispatcher(new IDispatcher() { // from class: com.tt.miniapp.process.manager.base.ProcessMonitor$prepareIpc$ipc$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IDispatcher
            public final void enqueue(Runnable task) {
                Intrinsics.checkNotNullExpressionValue(task, "task");
                BdpPool.postIOQuickly(task);
            }
        });
        bdpIpcBuilder.className(this.service.getName());
        final BdpIPC bdpIPCBuild = bdpIpcBuilder.build();
        bdpIPCBuild.setBindCallback(new BdpIPC.BindCallback() { // from class: com.tt.miniapp.process.manager.base.ProcessMonitor.prepareIpc.1
            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public void onUnBind() {
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public boolean isBindEnable() {
                return ProcessUtil.checkProcessExist(context, this.processName);
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public void binderDied() {
                List<String> list;
                this.mWaitConnected = new AbsentValue<>();
                Function0<List<String>> getLastBindAppId = this.getGetLastBindAppId();
                if (getLastBindAppId == null || (list = getLastBindAppId.invoke()) == null) {
                    list = Collections.emptyList();
                }
                ProcessMonitor processMonitor = this;
                Iterator<ProcessStatusListener> it = processMonitor.mStatusListeners.iterator();
                while (it.hasNext()) {
                    ProcessStatusListener next = it.next();
                    Intrinsics.checkNotNullExpressionValue(list, "list");
                    next.onDied(list, processMonitor);
                }
                if (isBindEnable()) {
                    ProcessMonitor processMonitor2 = this;
                    if (processMonitor2.mForceNoRebind) {
                        String str = processMonitor2.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.processName);
                        sb.append("-bdpIpc.binderDied(), process exist but force not rebind");
                        BdpLogger.w(str, StringBuilderCache.release(sb));
                        bdpIPCBuild.unbind();
                        return;
                    }
                    String str2 = processMonitor2.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.processName);
                    sb2.append("-bdpIpc.binderDied(), process exist, try to rebind");
                    BdpLogger.w(str2, StringBuilderCache.release(sb2));
                    bdpIPCBuild.bind();
                    return;
                }
                String str3 = this.TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.processName);
                sb3.append("-bdpIpc.binderDied(), process not exist, not rebind");
                BdpLogger.w(str3, StringBuilderCache.release(sb3));
                bdpIPCBuild.unbind();
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public void onBind(boolean z) {
                this.mWaitConnected.setValueIfAbsent(new BindProcessInfo(System.currentTimeMillis(), ProcessUtil.getPidFromProcessName(context, this.processName)));
                ProcessMonitor processMonitor = this;
                Iterator<ProcessStatusListener> it = processMonitor.mStatusListeners.iterator();
                while (it.hasNext()) {
                    it.next().onAlive(processMonitor);
                }
            }

            @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.BindCallback
            public void onRemoteCallException(boolean z, Exception e, String className, String methodName) {
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(className, "className");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                if (!z) {
                    BdpExceptionMonitor.reportIPCCustomException(null, null, "ProcessMonitor_onRemoteCallException", className, methodName, e, null, null);
                }
            }
        });
        return bdpIPCBuild;
    }

    public final BdpIPC startMonitor(final Function1<? super Intent, Unit> function1) {
        synchronized (this.mLock) {
            BdpIPC bdpIPC = this.bdpIPC;
            if (bdpIPC != null && bdpIPC.isConnected()) {
                return bdpIPC;
            }
            BdpIPC bdpIPCPrepareIpc = this.bdpIPC;
            if (bdpIPCPrepareIpc == null) {
                Context appContext = this.context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                bdpIPCPrepareIpc = prepareIpc(appContext);
                this.bdpIPC = bdpIPCPrepareIpc;
            }
            if (function1 != null) {
                bdpIPCPrepareIpc.setIntentConfig(new BdpIPC.IntentConfig() { // from class: com.tt.miniapp.process.manager.base.ProcessMonitor$startMonitor$2$3
                    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC.IntentConfig
                    public final void config(Intent it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        function1.invoke(it);
                    }
                });
            }
            bdpIPCPrepareIpc.bind();
            bdpIPCPrepareIpc.setIntentConfig(null);
            return bdpIPCPrepareIpc;
        }
    }

    public ProcessMonitor(Context context, Class<? extends Service> service, String processName, String processIdentity, ProcessType processType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(processName, "processName");
        Intrinsics.checkNotNullParameter(processIdentity, "processIdentity");
        Intrinsics.checkNotNullParameter(processType, "processType");
        this.context = context;
        this.service = service;
        this.processName = processName;
        this.processIdentity = processIdentity;
        this.processType = processType;
        this.TAG = "ProcessMonitor";
        this.mLock = new Object();
        this.mStatusListeners = new CopyOnWriteArrayList<>();
        this.mWaitConnected = new AbsentValue<>();
    }
}
