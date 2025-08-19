package com.bytedance.android.livesdk.summer;

import O.O;
import X.AbstractC285190Azq;
import X.C1126204Lx;
import X.C1408490meC;
import X.C1646610sqG;
import X.InterfaceRunnableC2272951Dr8;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.effect.gift.GiftEffectResourceServiceHolder;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.config.LIVE_OPT_LOAD_LIVECORE_SO;
import com.bytedance.android.livesdkapi.service.ISummerService;
import com.bytedance.android.livesdkapi.service.ISummerServiceForSaas;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes46.dex */
public class SummerService implements ISummerService {
    public int liveTheme;
    public volatile ThreadPoolExecutor mExecutor;
    public final Handler mMainHandler;
    public Map<String, Boolean> strategyMap;
    public final ConcurrentHashMap<Integer, InterfaceRunnableC2272951Dr8> mAllTasks = new ConcurrentHashMap<>();
    public final ConcurrentHashSet<Integer> mPendingCancelTasks = new ConcurrentHashSet<>();
    public final CopyOnWriteArrayList<Integer> mHighPriorityTasks = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Integer> mNormalPriorityTasks = new CopyOnWriteArrayList<>();

    @Override // com.bytedance.android.livesdkapi.service.ISummerServiceForSaas
    public final /* synthetic */ void onHostTriggerByActivity() {
        ISummerServiceForSaas.CC.$default$onHostTriggerByActivity(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public int getLiveTheme() {
        return this.liveTheme;
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public Map<String, Boolean> getStrategyMap() {
        return this.strategyMap;
    }

    private boolean enable() {
        return C1646610sqG.LIZ.getValue().LIZ;
    }

    private void ensureThreadPool() {
        if (this.mExecutor == null) {
            this.mExecutor = new TransmitThreadPoolExecutor(1, 5, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(50));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this.mExecutor, true);
        }
    }

    public long getHighPriorityDelay() {
        long j = C1646610sqG.LIZ.getValue().LIZIZ;
        if (j <= 0) {
            return 0L;
        }
        return j;
    }

    public long getNormalPriorityDelay() {
        long j = C1646610sqG.LIZ.getValue().LIZJ;
        if (j <= 0) {
            return 60000L;
        }
        return j;
    }

    public void triggerHighPriorityTasks() {
        ALogger.i("BDLog", "summer triggerHighPriorityTasks");
        Iterator<Integer> it = this.mHighPriorityTasks.iterator();
        while (it.hasNext()) {
            processTask(it.next().intValue());
        }
    }

    public void triggerNormalPriorityTasks() {
        ALogger.i("BDLog", "summer triggerNormalPriorityTasks");
        Iterator<Integer> it = this.mNormalPriorityTasks.iterator();
        while (it.hasNext()) {
            processTask(it.next().intValue());
        }
    }

    public SummerService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SummerService_<init>_mMainHandler");
        this.mMainHandler = transmitHandler;
        this.mExecutor = null;
        this.strategyMap = null;
        ServiceManager.registerService(ISummerService.class, this);
        ALogger.i("BDLog", "summer service registered");
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public void onHostTrigger() {
        if (!enable()) {
            return;
        }
        ALogger.i("BDLog", "summer trigger");
        if (!C1126204Lx.LIZ.getValue().booleanValue()) {
            ((ISummerService) ServiceManager.getService(ISummerService.class)).registerTask(1, new AbstractC285190Azq() { // from class: X.1Dqs
                public CallbackRunnable _d_p;
                public C187O d = C187O.LIZJ();
                public LayoutInflater e;
                public FrameLayout f;

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final int getPriority() {
                    return 0;
                }

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final int getTaskType() {
                    return 1;
                }

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final void onRelease() {
                    ALogger.i("BDLog", "WidgetAsyncPreloadTask onRelease");
                    C2272811Dqu.LIZ.clear();
                    ((HashSet) C2272811Dqu.LIZJ).clear();
                    this.d = null;
                    this.e = null;
                    this.f = null;
                }

                @Override // X.AbstractC285190Azq, java.lang.Runnable
                public final void run() throws Throwable {
                    if (((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap() != null) {
                        Map<String, Boolean> strategyMap = ((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap();
                        if (strategyMap.get("widget_preload") != null && Boolean.FALSE.equals(strategyMap.get("widget_preload"))) {
                            ALogger.i("BDLog", "widget_preload is false");
                            return;
                        }
                    }
                    if (!C274420AiT.LIZ.getValue().booleanValue()) {
                        return;
                    }
                    ISummerService iSummerService = (ISummerService) ServiceManager.getService(ISummerService.class);
                    int i = 1;
                    if (iSummerService == null) {
                        ALogger.i("BDLog", "WidgetAsyncPreloadTask summerService is null");
                        ALogger.e("BDLog", "WidgetAsyncPreloadTask init failed");
                        return;
                    }
                    Context context = C1606010rmm.LIZIZ.appContext().context();
                    ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iSummerService.getLiveTheme());
                    this.f = new FrameLayout(context);
                    this.e = LayoutInflater.from(contextThemeWrapper);
                    ALogger.i("BDLog", "asyncPreloadWidgetBeforeEnterRoom");
                    Iterator<String> it = C2272811Dqu.LIZ().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (this.a != 3 && !LIZ()) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(next);
                                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                                    Object objLIZ = this.d.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                                    if ((objLIZ instanceof LiveRecyclableWidget) && !((HashSet) C2272811Dqu.LIZIZ()).contains(next)) {
                                        int layoutId = ((Widget) objLIZ).getLayoutId();
                                        ALogger.i("BDLog", objLIZ.getClass().getSimpleName() + " layoutId: " + layoutId);
                                        if (layoutId > 0) {
                                            try {
                                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.e, layoutId, this.f, false);
                                                ((LiveRecyclableWidget) objLIZ).contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.su.tas.wid7", "pu", "java/lang/Exception", ProfileManager.VERSION);
                                                ALogger.e("BDLog", objLIZ.getClass().getSimpleName().concat(" PRE inflate failed"));
                                            }
                                        }
                                        ALogger.i("BDLog", i + " : " + objLIZ.getClass().getSimpleName() + " | PRE inflate: " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    }
                                }
                            } catch (ClassNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.li.su.tas.wid7", "gpro3cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                                ALogger.e("BDLog", "ClassNotFoundException: " + e2.getMessage());
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            });
            ((ISummerService) ServiceManager.getService(ISummerService.class)).registerTask(2, new AbstractC285190Azq() { // from class: X.1Dqq
                public CallbackRunnable _d_p;
                public C187O d = C187O.LIZJ();
                public AsyncLayoutInflater e;
                public FrameLayout f;

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final int getPriority() {
                    return 0;
                }

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final int getTaskType() {
                    return 0;
                }

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final void onRelease() {
                    ALogger.i("BDLog", "WidgetSyncPreloadTask onRelease");
                    C2272811Dqu.LIZIZ.clear();
                    this.d = null;
                    this.e = null;
                    this.f = null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC285190Azq, java.lang.Runnable
                public final void run() throws IllegalAccessException, InstantiationException {
                    int layoutId;
                    if (!C274430AiU.LIZ.getValue().booleanValue()) {
                        return;
                    }
                    ISummerService iSummerService = (ISummerService) ServiceManager.getService(ISummerService.class);
                    if (iSummerService == null) {
                        ALogger.e("BDLog", "WidgetSyncPreloadTask summerService is null");
                        ALogger.e("BDLog", "WidgetSyncPreloadTask init failed");
                        return;
                    }
                    Context context = C1606010rmm.LIZIZ.appContext().context();
                    ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iSummerService.getLiveTheme());
                    this.f = new FrameLayout(context);
                    this.e = new AsyncLayoutInflater(contextThemeWrapper);
                    ALogger.i("BDLog", "syncPreloadWidgetBeforeEnterRoom");
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = C2272811Dqu.LIZIZ;
                    copyOnWriteArrayList.add("com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerWidget");
                    copyOnWriteArrayList.add("com.bytedance.android.live.media.impl.portrait.MediaIntroductionWidget");
                    Iterator<String> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (this.a != 3 && !LIZ()) {
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(next);
                                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                                    final C187Q c187qLIZ = this.d.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                                    if ((c187qLIZ instanceof LiveRecyclableWidget) && (layoutId = ((Widget) c187qLIZ).getLayoutId()) > 0) {
                                        try {
                                            this.e.inflate(layoutId, this.f, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.187T
                                                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                                public final /* synthetic */ void onCancel(int i) {
                                                    AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                                                }

                                                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                                public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                                                    Object obj = c187qLIZ;
                                                    ((Widget) obj).contentView = view;
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(obj.getClass().getSimpleName());
                                                    sb.append(" | PRE inflate: ");
                                                    sb.append(view);
                                                    ALogger.i("BDLog", StringBuilderCache.release(sb));
                                                }
                                            });
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.li.su.tas.wid8", "pu", "java/lang/Exception", ProfileManager.VERSION);
                                            ALogger.e("BDLog", c187qLIZ.getClass().getSimpleName().concat(" PRE inflate failed"));
                                        }
                                    }
                                }
                            } catch (ClassNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.li.su.tas.wid8", "gpro3cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                                ALogger.e("BDLog", O.C("ClassNotFoundException: ", e2.getMessage()));
                            }
                        } else {
                            return;
                        }
                    }
                }
            });
            if (C1408490meC.LIZ.getValue().booleanValue()) {
                ((ISummerService) ServiceManager.getService(ISummerService.class)).registerTask(3, new AbstractC285190Azq() { // from class: X.0oVk
                    public static final String[] d = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "audioeffect", "byteaudio", "gaia_lib", "effect"};
                    public static final String[] e = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "IESSaliency", "audioeffect", "byteaudio", "gaia_lib", "effect"};
                    public CallbackRunnable _d_p;

                    @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                    public final int getPriority() {
                        return 0;
                    }

                    @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                    public final int getTaskType() {
                        return 1;
                    }

                    @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                    public final void onRelease() {
                        ALogger.i("BDLog", "AssetsManagerAsyncPreloadTask onRelease");
                    }

                    @Override // X.AbstractC285190Azq, java.lang.Runnable
                    public final void run() {
                        if (((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap() != null) {
                            Map<String, Boolean> strategyMap = ((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap();
                            if (strategyMap.get("assets_manager_preload") != null && Boolean.FALSE.equals(strategyMap.get("assets_manager_preload"))) {
                                ALogger.i("BDLog", "assets_manager_preload is false");
                                return;
                            }
                        }
                        boolean z = false;
                        if (ServiceManager.getService(ISummerService.class) == null) {
                            ALogger.i("BDLog", "AssetsManagerAsyncPreloadTask summerService is null");
                            ALogger.e("BDLog", "AssetsManagerAsyncPreloadTask init failed");
                            return;
                        }
                        try {
                            EffectSDKUtils.getSdkVersion();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.su.tas.ass13", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                if (LiveFlavorUtils.isDouyinOnly) {
                                    LIZIZ(1, e);
                                } else if (!LiveFlavorUtils.isDylite) {
                                    LIZIZ(2, d);
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.li.su.tas.ass13", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            try {
                                EffectSDKUtils.getSdkVersion();
                                z = true;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.a.li.su.tas.ass13", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (z) {
                                ALogger.d("BEFViewLogger", "try load effect so success");
                            } else {
                                ALogger.d("BEFViewLogger", "try load effect so fail");
                            }
                        }
                        Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
                        if (C1455320nrj.LIZ() != null) {
                            C1455320nrj.LIZ().LIZIZ();
                        }
                    }

                    public final void LIZIZ(int i, String[] strArr) {
                        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                        for (String str : strArr) {
                            try {
                                String hostPackageName = iHostPlugin.getHostPackageName();
                                if (LIVE_OPT_LOAD_LIVECORE_SO.INSTANCE.getValue().booleanValue()) {
                                    iHostPlugin.loadLibraryV2(i, C1621630sBy.LJI(), hostPackageName, str, C1480130oVk.class.getClassLoader());
                                } else {
                                    iHostPlugin.loadLibrary(i, C1621630sBy.LJI(), hostPackageName, str, C1480130oVk.class.getClassLoader());
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.su.tas.ass13", "lolib3", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }
                });
            }
            ((ISummerService) ServiceManager.getService(ISummerService.class)).registerTask(4, new AbstractC285190Azq() { // from class: X.0Azo
                public CallbackRunnable _d_p;
                public final Integer[] d;
                public final Integer[] e;

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final int getPriority() {
                    return 0;
                }

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final int getTaskType() {
                    return 1;
                }

                @Override // X.AbstractC285190Azq, X.InterfaceRunnableC2272951Dr8
                public final void onRelease() {
                }

                @Override // X.AbstractC285190Azq, java.lang.Runnable
                public final void run() {
                    Boolean bool;
                    Map<String, Boolean> strategyMap = ((ISummerService) ServiceManager.LJIIJ(ISummerService.class)).getStrategyMap();
                    Object objCreateFailure = null;
                    if (strategyMap != null && (bool = strategyMap.get("assets_preload")) != null && !bool.booleanValue()) {
                        ALogger.i("BDLog", "assets_preload is false");
                        return;
                    }
                    if (!C273460Agv.LIZ.getValue().booleanValue()) {
                        ALogger.i("AssetsAsyncPreloadTask", "assets no preload");
                        return;
                    }
                    if (ServiceManager.getService(ISummerService.class) == null) {
                        ALogger.i("AssetsAsyncPreloadTask", "AssetsManagerAsyncPreloadTask summerService is null");
                        return;
                    }
                    ALogger.i("AssetsAsyncPreloadTask", "assets start preload");
                    Resources resources = C1606010rmm.LIZIZ.appContext().context().getResources();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (resources != null) {
                        try {
                            Integer[] numArr = this.d;
                            int length = numArr.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    int iIntValue = numArr[i].intValue();
                                    if (this.a == 3 || LIZ()) {
                                        break;
                                    }
                                    if (iIntValue > 0) {
                                        resources.getLayout(iIntValue);
                                    }
                                    i++;
                                } else {
                                    for (Integer num : this.e) {
                                        int iIntValue2 = num.intValue();
                                        if (this.a == 3 || LIZ()) {
                                            break;
                                        }
                                        if (iIntValue2 > 0) {
                                            resources.getDrawable(iIntValue2);
                                        }
                                    }
                                }
                            }
                            objCreateFailure = resources;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.su.tas.ass37", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("assets preload error:");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogger.i("AssetsAsyncPreloadTask", StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                    ALogger.e("AssetsAsyncPreloadTask", "assets preload time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }

                {
                    Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3e2a);
                    this.d = new Integer[]{numValueOf, Integer.valueOf(R.layout.__res_0x7f0d37b0), Integer.valueOf(R.layout.__res_0x7f0d3e0b), Integer.valueOf(R.layout.__res_0x7f0d4198), Integer.valueOf(R.layout.__res_0x7f0d4164), Integer.valueOf(R.layout.__res_0x7f0d4290), Integer.valueOf(R.layout.__res_0x7f0d42f9), Integer.valueOf(R.layout.__res_0x7f0d42f7), Integer.valueOf(R.layout.__res_0x7f0d42f5), Integer.valueOf(R.layout.__res_0x7f0d3ed9), Integer.valueOf(R.layout.__res_0x7f0d3ea0), Integer.valueOf(R.layout.__res_0x7f0d4163), Integer.valueOf(R.layout.__res_0x7f0d3ea1), Integer.valueOf(R.layout.__res_0x7f0d3ed8), Integer.valueOf(R.layout.__res_0x7f0d3e23), Integer.valueOf(R.layout.__res_0x7f0d420f), Integer.valueOf(R.layout.__res_0x7f0d37f6), Integer.valueOf(R.layout.__res_0x7f0d3bd4), Integer.valueOf(R.layout.__res_0x7f0d37f5), Integer.valueOf(R.layout.__res_0x7f0d3bd0), Integer.valueOf(R.layout.__res_0x7f0d4296), numValueOf, Integer.valueOf(R.layout.__res_0x7f0d41b2), Integer.valueOf(R.layout.__res_0x7f0d42fe), Integer.valueOf(R.layout.__res_0x7f0d42ef), Integer.valueOf(R.layout.__res_0x7f0d41b7), Integer.valueOf(R.layout.__res_0x7f0d3c18), Integer.valueOf(R.layout.__res_0x7f0d41b4), Integer.valueOf(R.layout.__res_0x7f0d41b5), Integer.valueOf(R.layout.__res_0x7f0d42ec), Integer.valueOf(R.layout.__res_0x7f0d42ed), Integer.valueOf(R.layout.__res_0x7f0d3ed1), Integer.valueOf(R.layout.__res_0x7f0d42f6), Integer.valueOf(R.layout.__res_0x7f0d3ed3), Integer.valueOf(R.layout.__res_0x7f0d4306)};
                    Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f086a0f);
                    Integer numValueOf3 = Integer.valueOf(R.drawable.__res_0x7f0864f3);
                    this.e = new Integer[]{numValueOf2, Integer.valueOf(R.drawable.__res_0x7f086bd4), Integer.valueOf(R.drawable.__res_0x7f086a72), Integer.valueOf(R.drawable.__res_0x7f08717e), Integer.valueOf(R.drawable.__res_0x7f08694f), numValueOf3, Integer.valueOf(R.drawable.__res_0x7f086308), Integer.valueOf(R.drawable.__res_0x7f086941), Integer.valueOf(R.drawable.__res_0x7f086a7e), Integer.valueOf(R.drawable.__res_0x7f0868d6), Integer.valueOf(R.drawable.__res_0x7f0868d7), Integer.valueOf(R.drawable.__res_0x7f086d28), Integer.valueOf(R.drawable.__res_0x7f086a1f), Integer.valueOf(R.drawable.__res_0x7f0867c8), numValueOf2, Integer.valueOf(R.drawable.__res_0x7f086a77), Integer.valueOf(R.drawable.__res_0x7f087242), Integer.valueOf(R.drawable.__res_0x7f086b38), numValueOf3, Integer.valueOf(R.drawable.__res_0x7f08637b)};
                }
            });
        }
        Observable.create(new ObservableOnSubscribe<Map<String, Boolean>>() { // from class: X.04Ro
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Map<String, Boolean>> observableEmitter) {
                IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                if (iStrategyService != null) {
                    LiveData factor = iStrategyService.getFactor("live_preload", (String) new LinkedHashMap(), true, true);
                    if (factor != null) {
                        observableEmitter.onNext(factor.getValue());
                        return;
                    } else {
                        observableEmitter.onNext(new LinkedHashMap());
                        return;
                    }
                }
                observableEmitter.onNext(new LinkedHashMap());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.computation()).subscribe(new AConsumerS136S0100000_49(this, 75));
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public void setLiveTheme(int i) {
        this.liveTheme = i;
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public InterfaceRunnableC2272951Dr8 findTask(int i) {
        return this.mAllTasks.get(Integer.valueOf(i));
    }

    private CopyOnWriteArrayList<Integer> getTargetTaskList(InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8) {
        if (interfaceRunnableC2272951Dr8 == null) {
            return null;
        }
        if (interfaceRunnableC2272951Dr8.getPriority() == 0) {
            return this.mHighPriorityTasks;
        }
        if (interfaceRunnableC2272951Dr8.getPriority() != 1) {
            return null;
        }
        return this.mNormalPriorityTasks;
    }

    private void processTask(int i) {
        InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8 = this.mAllTasks.get(Integer.valueOf(i));
        if (interfaceRunnableC2272951Dr8 == null) {
            return;
        }
        if (interfaceRunnableC2272951Dr8.getTaskType() == 0) {
            this.mMainHandler.post(getTaskWrapper(i, interfaceRunnableC2272951Dr8));
        } else {
            ensureThreadPool();
            this.mExecutor.submit(getTaskWrapper(i, interfaceRunnableC2272951Dr8));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public void cancelTask(int i) {
        InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8 = this.mAllTasks.get(Integer.valueOf(i));
        if (interfaceRunnableC2272951Dr8 != null) {
            interfaceRunnableC2272951Dr8.cancelTask();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel summer task : ");
            sb.append(interfaceRunnableC2272951Dr8.toString());
            ALogger.i("BDLog", StringBuilderCache.release(sb));
            return;
        }
        this.mPendingCancelTasks.add(Integer.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add pending cancel summer task id=");
        sb2.append(i);
        ALogger.i("BDLog", StringBuilderCache.release(sb2));
    }

    private Runnable getTaskWrapper(final int i, final InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8) {
        return new Runnable() { // from class: X.1Dr6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (interfaceRunnableC2272951Dr8 == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("summer task process: ");
                sb.append(interfaceRunnableC2272951Dr8.toString());
                sb.append("; in ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i("BDLog", StringBuilderCache.release(sb));
                if (this.c.mPendingCancelTasks.contains(Integer.valueOf(i))) {
                    interfaceRunnableC2272951Dr8.cancelTask();
                    this.c.mPendingCancelTasks.remove(Integer.valueOf(i));
                }
                interfaceRunnableC2272951Dr8.IS();
                interfaceRunnableC2272951Dr8.Gg();
                this.c.mAllTasks.remove(Integer.valueOf(i));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("summer sync task end: ");
                sb2.append(interfaceRunnableC2272951Dr8.toString());
                ALogger.i("BDLog", StringBuilderCache.release(sb2));
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.service.ISummerService
    public void registerTask(int i, InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8) {
        if (interfaceRunnableC2272951Dr8 != null) {
            if (this.mPendingCancelTasks.contains(Integer.valueOf(i))) {
                interfaceRunnableC2272951Dr8.cancelTask();
                this.mPendingCancelTasks.remove(Integer.valueOf(i));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("summer register task : ");
            sb.append(interfaceRunnableC2272951Dr8.toString());
            ALogger.i("BDLog", StringBuilderCache.release(sb));
            CopyOnWriteArrayList<Integer> targetTaskList = getTargetTaskList(interfaceRunnableC2272951Dr8);
            if (targetTaskList != null) {
                targetTaskList.addIfAbsent(Integer.valueOf(i));
                this.mAllTasks.put(Integer.valueOf(i), interfaceRunnableC2272951Dr8);
            }
        }
    }
}
