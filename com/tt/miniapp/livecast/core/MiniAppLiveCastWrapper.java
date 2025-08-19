package com.tt.miniapp.livecast.core;

import android.app.Activity;
import android.app.Application;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster;
import com.tt.miniapp.livecast.core.LiveBizActionHandler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppLiveCastWrapper implements LiveBizActionHandler.OnLiveBizEventListener {
    public final LiveBizActionHandler actionHandler;
    public final String appId;
    public Application context;
    public final AbsMiniAppLiveCaster liveCaster;
    public BdpAppContext mAppContext;
    public final LiveCastController.OnBeforeBackgroundListener mBeforeBackgroundListener;
    public Throwable mError;
    public final MiniAppLiveCastWrapper$mErrorListener$1 mErrorListener;
    public final Object mLock;
    public final MiniAppLiveCastWrapper$mObserver$1 mObserver;
    public Rect mRect;
    public LiveCastStatus mStatus;
    public final MiniAppLiveCastWrapper$mSystemKeyListener$1 mSystemKeyListener;
    public final int screenHeight;
    public final int screenWidth;
    public final CopyOnWriteArrayList<ILiveCastStateListener> statusListeners;

    public final BdpAppContext getMAppContext() {
        return this.mAppContext;
    }

    public final LiveCastController.OnBeforeBackgroundListener getMBeforeBackgroundListener() {
        return this.mBeforeBackgroundListener;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final boolean isLiveCasting() {
        return this.actionHandler.isLiveCasting();
    }

    public final boolean isValidate() {
        if (this.mError != null) {
            return true;
        }
        return false;
    }

    public final LiveCastStatus getStatus() {
        LiveCastStatus liveCastStatus;
        synchronized (this.mLock) {
            liveCastStatus = this.mStatus;
        }
        return liveCastStatus;
    }

    public final boolean shouldResumeLiveCast() {
        BdpAppContext bdpAppContext;
        if (this.mStatus != LiveCastStatus.PAUSED || (bdpAppContext = this.mAppContext) == null) {
            return false;
        }
        return !isAppBackground(bdpAppContext);
    }

    public final void disposeAppContext() {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            if (currentActivity instanceof MiniAppBaseContainerActivity) {
                ((MiniAppBaseContainerActivity) currentActivity).setMLiveCastBackgroundListener(null);
            }
            bdpAppContext.removeLifeObserver(this.mObserver);
            synchronized (this.mLock) {
                this.mAppContext = null;
            }
        }
        SystemEventCapture.INSTANCE.removeSystemEventListener(this.mSystemKeyListener);
    }

    public final void resumeScreencast() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeScreencast currentStatus: ");
        sb.append(this.mStatus.getValue());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnLogic(300L);
        chainCreate.lock(this.mLock);
        Chain chainCertain = chainCreate.join(new ALambdaS948S0100000_11(this, 584)).certain(AFLambdaS473S0000000_11.get$arr$(32));
        chainCertain.unlock(this.mLock);
        chainCertain.start();
    }

    public final void setMAppContext(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public final void setPreferredFps(int i) {
        this.liveCaster.setPreferredFps(i);
    }

    public final void addStateChangedListener(ILiveCastStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.statusListeners.addIfAbsent(listener);
    }

    public final void removeStateChangedListener(ILiveCastStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.statusListeners.remove(listener);
    }

    public final void dispatchToAll(Function1<? super ILiveCastStateListener, Unit> function1) {
        Iterator<ILiveCastStateListener> it = this.statusListeners.iterator();
        while (it.hasNext()) {
            ILiveCastStateListener it2 = it.next();
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            function1.invoke(it2);
        }
    }

    public final boolean isAppBackground(BdpAppContext bdpAppContext) {
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class);
        if (!foreBackgroundService.isBackgroundOrGoingBackground() && !foreBackgroundService.isBackground()) {
            return false;
        }
        return true;
    }

    public final Chain<Surface> prepareLiveBiz(Rect rect) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS587S0200000_11(this, rect, 245));
    }

    public final void observerAppContextLifeCycle(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (Intrinsics.areEqual(appContext, this.mAppContext)) {
            return;
        }
        disposeAppContext();
        appContext.addLifeObserver(this.mObserver);
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity instanceof MiniAppBaseContainerActivity) {
            ((MiniAppBaseContainerActivity) currentActivity).setMLiveCastBackgroundListener(this.mBeforeBackgroundListener);
        }
        SystemEventCapture.INSTANCE.addSystemEventListener(this.mSystemKeyListener);
        synchronized (this.mLock) {
            this.mAppContext = appContext;
        }
    }

    public final void pauseScreencast(Function0<Unit> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseScreencast currentStatus: ");
        sb.append(this.mStatus.getValue());
        sb.append(" callback:");
        sb.append(function0);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            if (this.mStatus != LiveCastStatus.CASTING) {
                if (function0 != null) {
                    function0.invoke();
                }
                return;
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.lock(this.mLock);
            Chain chainCertain = chainCreate.join(new ALambdaS587S0200000_11(this, (MiniAppLiveCastWrapper) function0, (Function0<Unit>) 244)).certain(new ALambdaS998S0100000_11(function0, (Function0<Unit>) 76));
            chainCertain.unlock(this.mLock);
            chainCertain.start();
        }
    }

    @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler.OnLiveBizEventListener
    public void onCastStopReceived(boolean z, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCastStopReceived from liveBiz success:");
        sb.append(z);
        sb.append(" extraParam:");
        String strOptString = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("live_cast_importance_key", objArr);
        if (jSONObject != null) {
            strOptString = jSONObject.optString("key_stop_reason");
        }
        stopLiveCast(false, strOptString).certain(new ALambdaS998S0100000_11(this, 75)).start();
    }

    public final Chain<Throwable> startLiveCast(BdpAppContext appContext, Rect liveCastRect) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(liveCastRect, "liveCastRect");
        Throwable th = this.mError;
        if (th != null) {
            return Chain.Companion.simple(th);
        }
        BdpLogger.i("live_cast_importance_key", "MiniAppLiveCastWrapper startScreencast");
        synchronized (this.mLock) {
            if (this.mStatus.compareTo(LiveCastStatus.INIT) > 0) {
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiniAppLiveCastWrapper appId:");
                sb.append(this.appId);
                sb.append(" has started current status:");
                sb.append(this.mStatus.getValue());
                return companion.simple(new IllegalStateException(StringBuilderCache.release(sb)));
            }
            Activity currentActivity = appContext.getCurrentActivity();
            if (currentActivity == null) {
                return Chain.Companion.simple(new IllegalStateException("current activity is null"));
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.lock(this.mLock);
            Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS172S0400000_11(this, liveCastRect, appContext, currentActivity, 36)).join(new ALambdaS172S0400000_11(this, appContext, currentActivity, liveCastRect, 37)).certain(new ALambdaS632S0200000_11(this, currentActivity, 11));
            chainCertain.unlock(this.mLock);
            return chainCertain;
        }
    }

    public final Chain<Throwable> stopLiveCast(boolean z, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopScreencast currentStatus: ");
        sb.append(this.mStatus.getValue());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            if (this.mStatus == LiveCastStatus.STOPPED) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cast is stopped current: ");
                sb2.append(this.mStatus.getValue());
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("live cast has stopped current status:");
                sb3.append(this.mStatus.getValue());
                return companion.simple(new IllegalStateException(StringBuilderCache.release(sb3)));
            }
            this.mStatus = LiveCastStatus.STOPPING;
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.lock(this.mLock);
            chainCreate.runOnAsync();
            Chain chainJoin = chainCreate.map(new ALambdaS163S0110000_11(z, this, 10)).join(new ALambdaS230S1100000_11(this, str, 109));
            chainJoin.unlock(this.mLock);
            return chainJoin.certain(new ALambdaS998S0100000_11(this, 77));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster$OnLiveCastErrorListener, com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mErrorListener$1] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mObserver$1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mSystemKeyListener$1] */
    public MiniAppLiveCastWrapper(String appId, AbsMiniAppLiveCaster liveCaster, LiveBizActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(liveCaster, "liveCaster");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.appId = appId;
        this.liveCaster = liveCaster;
        this.actionHandler = actionHandler;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        this.context = hostApplication;
        this.screenWidth = UIUtils.getScreenWidth(hostApplication);
        this.screenHeight = UIUtils.getScreenHeightWithNavBar(this.context);
        this.statusListeners = new CopyOnWriteArrayList<>();
        this.mStatus = LiveCastStatus.INIT;
        this.mLock = new Object();
        ?? r0 = new AbsMiniAppLiveCaster.OnLiveCastErrorListener() { // from class: com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mErrorListener$1
            @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster.OnLiveCastErrorListener
            public void onLiveCastError(Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                MiniAppLiveCastWrapper miniAppLiveCastWrapper = this.this$0;
                miniAppLiveCastWrapper.mError = tr;
                LiveBizActionHandler liveBizActionHandler = miniAppLiveCastWrapper.actionHandler;
                String message = tr.getMessage();
                if (message == null) {
                    message = "";
                }
                liveBizActionHandler.notifyErrorToLiveBiz(message);
            }
        };
        this.mErrorListener = r0;
        actionHandler.setListener(this);
        liveCaster.setOnLiveCastErrorListener(r0);
        this.mBeforeBackgroundListener = new LiveCastController.OnBeforeBackgroundListener() { // from class: com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mBeforeBackgroundListener$1
            @Override // com.tt.miniapp.livecast.LiveCastController.OnBeforeBackgroundListener
            public void onSlideScrollStart(String appId2) {
                Intrinsics.checkNotNullParameter(appId2, "appId");
                if (!Intrinsics.areEqual(appId2, this.this$0.appId)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBeforeBackground appId:");
                sb.append(this.this$0.appId);
                sb.append(" onSlideScrollStart");
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                this.this$0.pauseScreencast(null);
            }

            @Override // com.tt.miniapp.livecast.LiveCastController.OnBeforeBackgroundListener
            public void onSlideScrollEnd(String appId2, boolean z) {
                Intrinsics.checkNotNullParameter(appId2, "appId");
                if (!Intrinsics.areEqual(appId2, this.this$0.appId)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBeforeBackground appId:");
                sb.append(this.this$0.appId);
                sb.append(" onSlideScrollEnd exit:");
                sb.append(z);
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                if (z) {
                    this.this$0.pauseScreencast(null);
                } else {
                    this.this$0.resumeScreencast();
                }
            }

            @Override // com.tt.miniapp.livecast.LiveCastController.OnBeforeBackgroundListener
            public void onBeforeBackground(String appId2, ExitReason exitReason, Function0<Unit> callBack) {
                Intrinsics.checkNotNullParameter(appId2, "appId");
                Intrinsics.checkNotNullParameter(exitReason, "exitReason");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBeforeBackground appId:");
                sb.append(appId2);
                sb.append(" exitReason:");
                sb.append(exitReason.getValue());
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                this.this$0.pauseScreencast(callBack);
            }
        };
        this.mObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mObserver$1

            /* loaded from: classes45.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.MiniAppLiveCastWrapper$mObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.liv7.co.MiniAppLiveCastWrapper$mObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.tt.m.liv7.co.MiniAppLiveCastWrapper$mObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.tt.m.liv7.co.MiniAppLiveCastWrapper$mObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                String schema;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        if (i != 4) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" lifecycle stateChanged: ");
                            sb.append(event.name());
                            BdpLogger.i("MiniAppLiveCastWrapper", StringBuilderCache.release(sb));
                            return;
                        }
                        BdpAppContext mAppContext = this.this$0.getMAppContext();
                        if (mAppContext != null) {
                            ExitReasonEntity exitReason = ((ExitReasonService) mAppContext.getService(ExitReasonService.class)).getExitReason();
                            Object[] objArr = new Object[1];
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("lifecycle stateChanged onAppDestroy exitReason: ");
                            sb2.append(exitReason.getExitReason());
                            sb2.append(" subExitReason:");
                            sb2.append(exitReason.getSubExitReason());
                            sb2.append(' ');
                            SchemaInfo schemeInfo = mAppContext.getAppInfo().getSchemeInfo();
                            if (schemeInfo != null) {
                                schema = schemeInfo.toSchema();
                            } else {
                                schema = null;
                            }
                            sb2.append(schema);
                            sb2.append(' ');
                            objArr[0] = StringBuilderCache.release(sb2);
                            BdpLogger.i("MiniAppLiveCastWrapper", objArr);
                        }
                        this.this$0.pauseScreencast(null);
                        this.this$0.disposeAppContext();
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("lifecycle stateChanged onAppPause ");
                    sb3.append(SystemClock.elapsedRealtime());
                    BdpLogger.i("MiniAppLiveCastWrapper", StringBuilderCache.release(sb3));
                    this.this$0.pauseScreencast(null);
                    return;
                }
                BdpLogger.i("MiniAppLiveCastWrapper", "lifecycle stateChanged onAppResume");
                this.this$0.resumeScreencast();
            }
        };
        this.mSystemKeyListener = new SystemEventCapture.OnSystemEventListenerAdapter() { // from class: com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$mSystemKeyListener$1
            @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListenerAdapter, com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
            public void onHome() {
                BdpLogger.i("MiniAppLiveCastWrapper", "mSystemKeyListener onHome", Long.valueOf(SystemClock.elapsedRealtime()));
                this.this$0.pauseScreencast(null);
            }

            @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListenerAdapter, com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
            public void onRecentApps() {
                BdpLogger.i("MiniAppLiveCastWrapper", "mSystemKeyListener onRecentApps");
                this.this$0.pauseScreencast(null);
            }

            @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListenerAdapter, com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
            public void onScreenOff() {
                BdpLogger.i("MiniAppLiveCastWrapper", "mSystemKeyListener onScreenOff");
                this.this$0.pauseScreencast(null);
            }
        };
    }
}
