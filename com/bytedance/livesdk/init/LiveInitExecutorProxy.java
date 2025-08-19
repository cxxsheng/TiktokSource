package com.bytedance.livesdk.init;

import X.InterfaceC1486140ofR;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.init.ILiveInitExecutor;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveInitExecutorProxy implements ILiveInitExecutor {
    public static final LiveInitExecutorProxy INSTANCE = new LiveInitExecutorProxy();
    public static final String LOG_TAG = "LiveInitExecutor_";
    public static final String LiveInitExecutorName = "com.bytedance.android.livesdk.liveinit.LiveInitExecutor";
    public static InterfaceC1486140ofR hostService;
    public static Function1<? super String, Boolean> initAction;
    public static boolean isFromNewInit;

    public final InterfaceC1486140ofR getHostService() {
        return hostService;
    }

    public final String getLOG_TAG() {
        return LOG_TAG;
    }

    public final boolean isFromNewInit() {
        return isFromNewInit;
    }

    private final ILiveInitExecutor getLiveInitExecutor() {
        return buildLiveInitExecutor();
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void doCompleteInit() {
        getLiveInitExecutor().doCompleteInit();
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void doPreInit() {
        getLiveInitExecutor().doPreInit();
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public int getInitStatus() {
        return getLiveInitExecutor().getInitStatus();
    }

    private final ILiveInitExecutor buildLiveInitExecutor() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LiveInitExecutorName).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof ILiveInitExecutor) {
                ILiveInitExecutor iLiveInitExecutor = (ILiveInitExecutor) objNewInstance;
                if (iLiveInitExecutor != null) {
                    return iLiveInitExecutor;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.ini.LiveInitExecutorProxy", "buildLiveInitExecutor", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i(LOG_TAG, "LiveInitExecutorProxy   retLiveInitExecutor  err  " + e + "  thread =  " + ThreadMethodProxy.currentThread().getName());
        }
        return new ILiveInitExecutor() { // from class: X.1G8u
            @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
            public final void doCompleteInit() {
                String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveInitExecutorProxy   retLiveInitExecutor  err  doCompleteInit    thread =  ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i(log_tag, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
            public final void doPreInit() {
                String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveInitExecutorProxy   retLiveInitExecutor  err  doPreInit    thread =  ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i(log_tag, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
            public final int getInitStatus() {
                String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveInitExecutorProxy   retLiveInitExecutor  err  getInitStatus    thread =  ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i(log_tag, StringBuilderCache.release(sb));
                return 0;
            }

            @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
            public final void doInitSpecificUnits(List<? extends LiveInitUnitKey> liveUnitKeyList) {
                Intrinsics.checkNotNullParameter(liveUnitKeyList, "liveUnitKeyList");
                String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveInitExecutorProxy   retLiveInitExecutor  err  doInitSpecificUnits    thread =  ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i(log_tag, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
            public final void ensureLazy(String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                String log_tag = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveInitExecutorProxy   retLiveInitExecutor  err  ensureLazy    thread =  ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i(log_tag, StringBuilderCache.release(sb));
            }
        };
    }

    public final void setFromNewInit(boolean z) {
        isFromNewInit = z;
    }

    public final void setHostService(InterfaceC1486140ofR interfaceC1486140ofR) {
        hostService = interfaceC1486140ofR;
    }

    public final void setLiveInitAction(Function1<? super String, Boolean> function1) {
        initAction = function1;
    }

    public final void doInitActionFromBack(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Function1<? super String, Boolean> function1 = initAction;
        if (function1 != null) {
            function1.invoke(from);
        }
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void doInitSpecificUnits(List<? extends LiveInitUnitKey> liveUnitKeyList) {
        Intrinsics.checkNotNullParameter(liveUnitKeyList, "liveUnitKeyList");
        if (!isFromNewInit) {
            return;
        }
        getLiveInitExecutor().doInitSpecificUnits(liveUnitKeyList);
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void ensureLazy(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!isFromNewInit) {
            return;
        }
        getLiveInitExecutor().ensureLazy(from);
    }
}
