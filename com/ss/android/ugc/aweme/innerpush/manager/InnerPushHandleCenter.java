package com.ss.android.ugc.aweme.innerpush.manager;

import X.C03HC;
import X.C0WBQ;
import X.C21337218Vj;
import X.C856600XcF;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.bdturing.livedetect.LiveDetectService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushBannerDisplayDurationSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushDurationSettings;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushAvoidADExperiment;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushAvoidAdWhiteListSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener;
import com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDismissReason;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriorityMapper;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.InnerPushBackOffInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.evade.BannerEvadeChecker;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.InnerPushCommonInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.trigger.InnerPushTriggerManager;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils;
import com.ss.android.ugc.aweme.innerpush.tools.ColdBootHelper;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS71S0010000_46;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class InnerPushHandleCenter implements WindowListener {
    public static int curActivityId;
    public static WeakReference<BannerWindow> curBannerWindow;
    public static BannerWindow curBannerWindowHigh;
    public static BannerWindow curBannerWindowLow;
    public static WeakReference<InnerPushRequest> curInnerPushRequest;
    public static boolean hasInit;
    public static final InnerPushHandleCenter INSTANCE = new InnerPushHandleCenter();
    public static final ConcurrentLinkedQueue<InnerPushRequest> cachePendingQueue = new ConcurrentLinkedQueue<>();
    public static final PriorityBlockingQueue<InnerPushRequest> priorityPendingQueue = new PriorityBlockingQueue<>(10);
    public static boolean isInForeGround = true;
    public static AtomicBoolean isTriggering = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<OnInnerPushStateChangeListener> innerPushListenerList = new CopyOnWriteArrayList<>();
    public static final InnerPushHandleCenter$activityLifecycleCallback$1 activityLifecycleCallback = new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter$activityLifecycleCallback$1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            InnerPushHandleCenter.INSTANCE.hideShowingInnerPush(true, false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            InnerPushRequest pushRequest;
            BannerWindow bannerWindow;
            Intrinsics.checkNotNullParameter(activity, "activity");
            WeakReference<BannerWindow> weakReference = InnerPushHandleCenter.curBannerWindow;
            if (weakReference != null && (bannerWindow = weakReference.get()) != null) {
                pushRequest = bannerWindow.getPushRequest();
            } else {
                pushRequest = null;
            }
            triggerWhileMainActivityResume(activity, pushRequest);
            InnerPushHandleCenter.curActivityId = activity.hashCode();
        }

        private final void triggerWhileMainActivityResume(Activity activity, InnerPushRequest innerPushRequest) {
            InnerPushHandleCenter innerPushHandleCenter = InnerPushHandleCenter.INSTANCE;
            innerPushHandleCenter.hideShowingInnerPush(true, false);
            if (!PageUtil.INSTANCE.isMainActivity(activity)) {
                return;
            }
            innerPushHandleCenter.trigger(1000L);
        }
    };
    public static final Lazy iService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(364));
    public static final Runnable triggerRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter$triggerRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            InnerPushHandleCenter.isTriggering.set(false);
            PriorityBlockingQueue<InnerPushRequest> priorityBlockingQueue = InnerPushHandleCenter.priorityPendingQueue;
            if (priorityBlockingQueue.isEmpty()) {
                InnerPushLog2.i(InnerPushModuleTag.TRIGGER, "check before trigger: pending queue is empty, skip", null);
                return;
            }
            if (!InnerPushHandleCenter.isInForeGround) {
                InnerPushLog2.i(InnerPushModuleTag.TRIGGER, "check before trigger: not is foreground, skip", null);
                return;
            }
            InnerPushRequest innerPushRequestPeek = priorityBlockingQueue.peek();
            InnerPushPerformanceMonitor.INSTANCE.reportTriggerRequestBegin(innerPushRequestPeek);
            InnerPushHandleCenter innerPushHandleCenter = InnerPushHandleCenter.INSTANCE;
            if (innerPushHandleCenter.isAnyMutexViewShowing(innerPushRequestPeek)) {
                long delayRetryTime$default = InnerPushHandleCenter.getDelayRetryTime$default(innerPushHandleCenter, false, innerPushRequestPeek, 1, null);
                InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.TRIGGER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check before trigger: mutex view showing, next check delay ");
                sb.append(delayRetryTime$default);
                InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
                innerPushHandleCenter.trigger(delayRetryTime$default);
                return;
            }
            InnerPushLog2.i(InnerPushModuleTag.TRIGGER, "check before trigger: start trigger", null);
            innerPushHandleCenter.triggerInner();
        }
    };

    /* loaded from: classes42.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[InnerPushDisplayQueryResult.values().length];
            try {
                iArr[InnerPushDisplayQueryResult.QueryResultNext.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.InnerPushHandleCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[InnerPushDisplayQueryResult.QueryResultAbandon.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.man.InnerPushHandleCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[InnerPushDisplayQueryResult.QueryResultYes.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inn.man.InnerPushHandleCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[KickInnerPushPolicy.values().length];
            try {
                iArr2[KickInnerPushPolicy.None.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.inn.man.InnerPushHandleCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[KickInnerPushPolicy.ReplaceOwn.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.inn.man.InnerPushHandleCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[KickInnerPushPolicy.KickLowPriorityPush.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.inn.man.InnerPushHandleCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener
    public void onWindowShow() {
    }

    public final WeakReference<InnerPushRequest> getCurInnerPushRequest() {
        return curInnerPushRequest;
    }

    private final IInnerPushService getIService() {
        return (IInnerPushService) iService$delegate.getValue();
    }

    private final void resetTriggerTask() {
        ThreadUtils.LIZ(triggerRunnable);
        isTriggering.set(false);
    }

    private final void clearQueueByForce() {
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "clear queue by force", null);
        cachePendingQueue.clear();
        priorityPendingQueue.clear();
    }

    public final void init() {
        if (hasInit) {
            return;
        }
        hasInit = true;
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "InnerPushHandleCenter init", null);
        EventBusWrapper.register(this);
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallback);
    }

    public final boolean isInnerPushShowing$innerpush_release() {
        BannerWindow bannerWindow;
        WeakReference<BannerWindow> weakReference = curBannerWindow;
        if (weakReference == null || (bannerWindow = weakReference.get()) == null || !bannerWindow.isShowing()) {
            return false;
        }
        return true;
    }

    public final boolean isWaitingForPopViewManager() {
        if (!InnerPushTriggerManager.INSTANCE.getIsWaitingForPopViewManager() && !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().LJJII()) {
            return false;
        }
        return true;
    }

    public final void removeAllInnerPushByForce() {
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "removeAllInnerPushByForce", null);
        hideShowingInnerPush(true, false);
        clearQueueByForce();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener
    public void onWindowDismiss() {
        trigger(500L);
        CopyOnWriteArrayList<OnInnerPushStateChangeListener> copyOnWriteArrayList = innerPushListenerList;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<OnInnerPushStateChangeListener> it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                OnInnerPushStateChangeListener next = it.next();
                if (next != null) {
                    next.onInnerPushDismiss();
                }
            }
        }
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "InnerPushHandleCenter onWindowDismiss", null);
    }

    public final boolean canCurrentPushShow() {
        InnerPushRequest pushRequest;
        AbsBaseInnerPushHandler pushHandlerOrNull;
        BannerWindow bannerWindow;
        WeakReference<BannerWindow> weakReference = curBannerWindow;
        InnerPushMessage innerPushMessage = null;
        if (weakReference != null && (bannerWindow = weakReference.get()) != null) {
            pushRequest = bannerWindow.getPushRequest();
            if (pushRequest != null) {
                innerPushMessage = pushRequest.getInnerPushMessage();
            }
        } else {
            pushRequest = null;
        }
        if (pushRequest == null) {
            return false;
        }
        if (!InnerPushIssueFixSettings.shouldRecheck()) {
            return true;
        }
        if (innerPushMessage != null && (pushHandlerOrNull = InnerPushManager.INSTANCE.getPushHandlerOrNull(innerPushMessage)) != null) {
            if (!pushHandlerOrNull.shouldShowInnerPush(innerPushMessage).getPass() || !BannerEvadeChecker.INSTANCE.shouldShow(innerPushMessage).getPass()) {
                return false;
            }
            return true;
        }
        if (pushRequest.isEnableToDisplay().invoke().getResult() != InnerPushDisplayQueryResult.QueryResultYes) {
            return false;
        }
        return true;
    }

    public final void triggerInner() throws JSONException {
        Long lValueOf;
        long delayRetryTime;
        Long lValueOf2;
        PriorityBlockingQueue<InnerPushRequest> priorityBlockingQueue = priorityPendingQueue;
        InnerPushRequest innerPushRequestPoll = priorityBlockingQueue.poll();
        if (innerPushRequestPoll != null) {
            InnerPushHandleCenter innerPushHandleCenter = INSTANCE;
            QueryResult queryResultTryTriggerDisplay = innerPushHandleCenter.tryTriggerDisplay(innerPushRequestPoll);
            innerPushRequestPoll.notifyRequestQueried(queryResultTryTriggerDisplay);
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.TRIGGER;
            Pair[] pairArr = new Pair[2];
            TraceLog traceLog = innerPushRequestPoll.getTraceLog();
            Long lValueOf3 = null;
            if (traceLog != null) {
                lValueOf = Long.valueOf(traceLog.LIZ);
            } else {
                lValueOf = null;
            }
            pairArr[0] = TuplesKt.to("opID", lValueOf);
            pairArr[1] = TuplesKt.to("triggerResult", queryResultTryTriggerDisplay.toString());
            InnerPushLog2.i(innerPushModuleTag, "tryTriggerDisplay", MapsKt__MapsKt.mapOf(pairArr));
            if (queryResultTryTriggerDisplay.getResult() == InnerPushDisplayQueryResult.QueryResultNext) {
                ConcurrentLinkedQueue<InnerPushRequest> concurrentLinkedQueue = cachePendingQueue;
                concurrentLinkedQueue.add(innerPushRequestPoll);
                Pair[] pairArr2 = new Pair[3];
                TraceLog traceLog2 = innerPushRequestPoll.getTraceLog();
                if (traceLog2 != null) {
                    lValueOf2 = Long.valueOf(traceLog2.LIZ);
                } else {
                    lValueOf2 = null;
                }
                pairArr2[0] = TuplesKt.to("opID", lValueOf2);
                pairArr2[1] = TuplesKt.to("pendingQueueSize", Integer.valueOf(priorityBlockingQueue.size()));
                pairArr2[2] = TuplesKt.to("cachePendingQueueSize", Integer.valueOf(concurrentLinkedQueue.size()));
                InnerPushLog2.i(innerPushModuleTag, "triggerInner QueryResultNext", MapsKt__MapsKt.mapOf(pairArr2));
                if (priorityBlockingQueue.isEmpty()) {
                    priorityBlockingQueue.addAll(concurrentLinkedQueue);
                    concurrentLinkedQueue.clear();
                }
            } else {
                ConcurrentLinkedQueue<InnerPushRequest> concurrentLinkedQueue2 = cachePendingQueue;
                priorityBlockingQueue.addAll(concurrentLinkedQueue2);
                concurrentLinkedQueue2.clear();
            }
            if (queryResultTryTriggerDisplay.getRetryTime() > 0) {
                delayRetryTime = queryResultTryTriggerDisplay.getRetryTime();
            } else {
                delayRetryTime = innerPushHandleCenter.getDelayRetryTime(innerPushHandleCenter.isReplaceOwn(innerPushRequestPoll), innerPushRequestPoll);
            }
            innerPushHandleCenter.monitor(innerPushRequestPoll, innerPushRequestPoll.getBannerType(), queryResultTryTriggerDisplay);
            Pair[] pairArr3 = new Pair[4];
            TraceLog traceLog3 = innerPushRequestPoll.getTraceLog();
            if (traceLog3 != null) {
                lValueOf3 = Long.valueOf(traceLog3.LIZ);
            }
            pairArr3[0] = TuplesKt.to("opID", lValueOf3);
            pairArr3[1] = TuplesKt.to("pendingQueueSize", Integer.valueOf(priorityBlockingQueue.size()));
            pairArr3[2] = TuplesKt.to("cachePendingQueueSize", Integer.valueOf(cachePendingQueue.size()));
            pairArr3[3] = TuplesKt.to("delayRetryTime", Long.valueOf(delayRetryTime));
            InnerPushLog2.i(innerPushModuleTag, "trigger next", MapsKt__MapsKt.mapOf(pairArr3));
            innerPushHandleCenter.trigger(delayRetryTime);
        }
    }

    public final void setCurInnerPushRequest(WeakReference<InnerPushRequest> weakReference) {
        curInnerPushRequest = weakReference;
    }

    public final boolean isAnyMutexViewShowing(InnerPushRequest innerPushRequest) {
        return InnerPushManagerWrapper.INSTANCE.isAnyMutexViewShowing(innerPushRequest);
    }

    public final void removeAllBannerWithType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        removeDataInQueueByType(type);
    }

    private final void extractTraceLog(InnerPushRequest innerPushRequest) {
        TraceLog traceLog;
        if (innerPushRequest.getTraceLog() == null) {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage == null || (traceLog = innerPushMessage.getTraceLog()) == null) {
                traceLog = new TraceLog(System.currentTimeMillis());
            }
            innerPushRequest.setTraceLog(traceLog);
        }
    }

    private final boolean isReplaceOwn(InnerPushRequest innerPushRequest) {
        InnerPushRequest innerPushRequest2;
        if (isInnerPushShowing$innerpush_release()) {
            WeakReference<InnerPushRequest> weakReference = curInnerPushRequest;
            if (weakReference != null) {
                innerPushRequest2 = weakReference.get();
            } else {
                innerPushRequest2 = null;
            }
            if (innerPushRequest.isTheSameInnerPush(innerPushRequest2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void hideShowingInnerPushById(String id) {
        BannerWindow bannerWindow;
        Intrinsics.checkNotNullParameter(id, "id");
        WeakReference<BannerWindow> weakReference = curBannerWindow;
        if (weakReference != null && (bannerWindow = weakReference.get()) != null && TextUtils.equals(id, bannerWindow.getRequestId())) {
            INSTANCE.hideShowingInnerPush(true, false);
        }
    }

    public final boolean isHighPriorityPush(InnerPushRequest innerPushRequest) {
        String imcGroup;
        InnerPushTemplateInfo templateInfo;
        if (innerPushRequest != null) {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage == null || (templateInfo = innerPushMessage.getTemplateInfo()) == null || (imcGroup = templateInfo.getGroupTag()) == null) {
                imcGroup = innerPushRequest.getImcGroup();
            }
        } else {
            imcGroup = null;
        }
        return Intrinsics.areEqual(imcGroup, "immessage");
    }

    public final void registerOnInnerPushShowListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DEFAULT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerShowListener ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(' ');
        sb.append(listener);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        CopyOnWriteArrayList<OnInnerPushStateChangeListener> copyOnWriteArrayList = innerPushListenerList;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public final void setAppStatus(boolean z) {
        isInForeGround = z;
        if (z) {
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DEFAULT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAppStatus ");
            sb.append(z);
            sb.append(' ');
            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
            trigger(200L);
        }
    }

    public final void trigger(long j) {
        init();
        InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "[startTrigger]", null);
        if (isTriggering.get()) {
            InnerPushLog2.i(InnerPushModuleTag.TRIGGER, "check before trigger: is triggering, skip", null);
        } else {
            isTriggering.set(true);
            ThreadUtils.LIZJ(j, triggerRunnable);
        }
    }

    public final void unregisterOnInnerPushShowListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DEFAULT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterShowListener ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(' ');
        sb.append(listener);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        CopyOnWriteArrayList<OnInnerPushStateChangeListener> copyOnWriteArrayList = innerPushListenerList;
        if (copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    private final boolean checkCommonCondition(InnerPushRequest innerPushRequest) {
        Long lValueOf;
        int iCheckCommonCondition = CommonStatusChecker.INSTANCE.checkCommonCondition();
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DEFAULT;
        Pair[] pairArr = new Pair[2];
        TraceLog traceLog = innerPushRequest.getTraceLog();
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("checkCommonCondition", Integer.valueOf(iCheckCommonCondition));
        InnerPushLog2.i(innerPushModuleTag, "check common condition", MapsKt__MapsKt.mapOf(pairArr));
        if (innerPushRequest.isIgnoreCheckNotLogin()) {
            if (iCheckCommonCondition == -3 || iCheckCommonCondition >= 0) {
                return false;
            }
        } else if (iCheckCommonCondition >= 0) {
            return false;
        }
        return true;
    }

    private final void amendRequest(InnerPushRequest innerPushRequest) {
        String extraStr;
        InnerPushTemplateInfo templateInfo;
        Integer priority;
        InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
        if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null && (priority = templateInfo.getPriority()) != null) {
            innerPushRequest.setInnerPushPriority(InnerPushPriorityMapper.INSTANCE.map(priority.intValue()));
        }
        Double duration = InnerPushBannerDisplayDurationSettings.getDuration(innerPushRequest.getImcGroup(), innerPushRequest.getImcType(), innerPushRequest.getImcTemplateID());
        if (duration != null && duration.doubleValue() > 0.0d) {
            innerPushRequest.getInnerPushWindowConfig().setShowDuration((int) (duration.doubleValue() * 1000));
            return;
        }
        InnerPushMessage innerPushMessage2 = innerPushRequest.getInnerPushMessage();
        if (innerPushMessage2 != null && (extraStr = innerPushMessage2.getExtraStr()) != null) {
            try {
                Double dValueOf = Double.valueOf(new JSONObject(extraStr).optDouble("duration", 0.0d));
                if (dValueOf != null && dValueOf.doubleValue() > 0.0d) {
                    innerPushRequest.getInnerPushWindowConfig().setShowDuration((int) (dValueOf.doubleValue() * 1000));
                    return;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.inn28", "amere", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        Double pushDuration = InnerPushDurationSettings.INSTANCE.getPushDuration(innerPushRequest.getBannerType());
        if (pushDuration != null && pushDuration.doubleValue() > 0.0d) {
            innerPushRequest.getInnerPushWindowConfig().setShowDuration((int) (pushDuration.doubleValue() * 1000));
        }
    }

    private final void removeDataInQueueByType(String str) {
        List list = CollectionsKt___CollectionsKt.toList(cachePendingQueue);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((InnerPushRequest) obj).getBannerType(), str)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DEFAULT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeDataInQueueByType filter size ");
            sb.append(arrayList.size());
            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
            ConcurrentLinkedQueue<InnerPushRequest> concurrentLinkedQueue = cachePendingQueue;
            concurrentLinkedQueue.removeAll(arrayList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeDataInQueueByType cachePendingQueue ");
            sb2.append(concurrentLinkedQueue.size());
            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb2), null);
        }
        List list2 = CollectionsKt___CollectionsKt.toList(priorityPendingQueue);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (Intrinsics.areEqual(((InnerPushRequest) obj2).getBannerType(), str)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.DEFAULT;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("removeDataInQueueByType filterList ");
            sb3.append(arrayList2.size());
            sb3.append(" pendingQueue ");
            PriorityBlockingQueue<InnerPushRequest> priorityBlockingQueue = priorityPendingQueue;
            sb3.append(priorityBlockingQueue.size());
            sb3.append(' ');
            InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb3), null);
            priorityBlockingQueue.removeAll(arrayList2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("removeDataInQueueByType pendingQueue ");
            sb4.append(priorityBlockingQueue.size());
            sb4.append(' ');
            InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb4), null);
        }
    }

    public final void showNewBanner(InnerPushRequest innerPushRequest) {
        Long lValueOf;
        Map<String, Object> mapMapOf;
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
        if (innerPushMessage == null || (mapMapOf = innerPushMessage.getSimplePushInfoMap()) == null) {
            TraceLog traceLog = innerPushRequest.getTraceLog();
            if (traceLog != null) {
                lValueOf = Long.valueOf(traceLog.LIZ);
            } else {
                lValueOf = null;
            }
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf));
        }
        InnerPushLog2.i(innerPushModuleTag, "[showNewBanner]", mapMapOf);
        if (innerPushRequest.isDynamicOptLayer()) {
            BannerWindowFactory.Companion.showNewBannerAsync(innerPushRequest, this, new ALambdaS930S0100000_46(innerPushRequest, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        } else {
            BannerWindowFactory.Companion.showNewBanner(innerPushRequest, this, new ALambdaS930S0100000_46(innerPushRequest, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        }
        CopyOnWriteArrayList<OnInnerPushStateChangeListener> copyOnWriteArrayList = innerPushListenerList;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<OnInnerPushStateChangeListener> it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                OnInnerPushStateChangeListener next = it.next();
                if (next != null) {
                    next.onInnerPushShow();
                }
            }
        }
        getIService().getMessageStateCallback().onChange(innerPushRequest.getInnerPushMessage(), InnerPushMessageStateCallback.State.SHOW);
        InnerPushBackOffInterceptor.INSTANCE.addBannerStatus(innerPushRequest);
    }

    private final QueryResult bannerDisplayQuery(InnerPushRequest innerPushRequest) {
        boolean z;
        Long lValueOf = null;
        if (isAnyMutexViewShowing(innerPushRequest)) {
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog = innerPushRequest.getTraceLog();
            if (traceLog != null) {
                lValueOf = Long.valueOf(traceLog.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag, "check display: other mutex view showing, display next", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "mutex_push");
        }
        if (!isInForeGround) {
            InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog2 = innerPushRequest.getTraceLog();
            if (traceLog2 != null) {
                lValueOf = Long.valueOf(traceLog2.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag2, "check display: not int foreground, display next", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "background");
        }
        C0WBQ.LIZ.getClass();
        if (LiveDetectService.getInstance().detectPageShowing()) {
            InnerPushModuleTag innerPushModuleTag3 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog3 = innerPushRequest.getTraceLog();
            if (traceLog3 != null) {
                lValueOf = Long.valueOf(traceLog3.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag3, "is in verify page, this banner is delayed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "bd_turing");
        }
        PageUtil pageUtil = PageUtil.INSTANCE;
        if (pageUtil.isInFormatPage()) {
            InnerPushModuleTag innerPushModuleTag4 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog4 = innerPushRequest.getTraceLog();
            if (traceLog4 != null) {
                lValueOf = Long.valueOf(traceLog4.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag4, "is in format page, this banner is delayed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "format_page");
        }
        if (pageUtil.isInFormatVoiceChatPage()) {
            InnerPushModuleTag innerPushModuleTag5 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog5 = innerPushRequest.getTraceLog();
            if (traceLog5 != null) {
                lValueOf = Long.valueOf(traceLog5.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag5, "is in format voice chat page, this banner is delayed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "format_voice_chat_page");
        }
        if (pageUtil.isChatThemePage()) {
            InnerPushModuleTag innerPushModuleTag6 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog6 = innerPushRequest.getTraceLog();
            if (traceLog6 != null) {
                lValueOf = Long.valueOf(traceLog6.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag6, "is in chat_theme page, this banner is delayed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "chat_theme_page");
        }
        if (pageUtil.isFilePreviewPage()) {
            InnerPushModuleTag innerPushModuleTag7 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog7 = innerPushRequest.getTraceLog();
            if (traceLog7 != null) {
                lValueOf = Long.valueOf(traceLog7.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag7, "is in file preview page, this banner is delayed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "file_preview_page");
        }
        if (pageUtil.isLegouChatPage()) {
            InnerPushModuleTag innerPushModuleTag8 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog8 = innerPushRequest.getTraceLog();
            if (traceLog8 != null) {
                lValueOf = Long.valueOf(traceLog8.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag8, "is in legou chat page, this banner is delayed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "legou_chat_page");
        }
        if (InnerPushAvoidADExperiment.isOpen() && !InnerPushAvoidAdWhiteListSettings.isInWhiteList(innerPushRequest)) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C21337218Vj value = C03HC.LIZ().LIZ.getValue();
            if (value != null && value.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                InnerPushModuleTag innerPushModuleTag9 = InnerPushModuleTag.TRIGGER;
                TraceLog traceLog9 = innerPushRequest.getTraceLog();
                if (traceLog9 != null) {
                    lValueOf = Long.valueOf(traceLog9.LIZ);
                }
                InnerPushLog2.i(innerPushModuleTag9, "check display: splash ad is showing", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
                QueryResult queryResult = new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "splash_ad_showing");
                queryResult.setRetryTime(300L);
                return queryResult;
            }
            if (InnerPushAvoidADExperiment.isExp2() && !ColdBootHelper.getFirstFrameFinished()) {
                InnerPushModuleTag innerPushModuleTag10 = InnerPushModuleTag.TRIGGER;
                TraceLog traceLog10 = innerPushRequest.getTraceLog();
                if (traceLog10 != null) {
                    lValueOf = Long.valueOf(traceLog10.LIZ);
                }
                InnerPushLog2.i(innerPushModuleTag10, "check display: first frame not finish", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
                QueryResult queryResult2 = new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "first_frame_not_finish");
                queryResult2.setRetryTime(300L);
                return queryResult2;
            }
        }
        if (innerPushRequest.isOverTime()) {
            InnerPushModuleTag innerPushModuleTag11 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog11 = innerPushRequest.getTraceLog();
            if (traceLog11 != null) {
                lValueOf = Long.valueOf(traceLog11.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag11, "check display: time out, display abandon", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "over_time");
        }
        if (innerPushRequest.isOutOfRetryCount()) {
            InnerPushModuleTag innerPushModuleTag12 = InnerPushModuleTag.TRIGGER;
            TraceLog traceLog12 = innerPushRequest.getTraceLog();
            if (traceLog12 != null) {
                lValueOf = Long.valueOf(traceLog12.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag12, "check display: retry time out, display abandon", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "over_count");
        }
        QueryResult queryResultInvoke = innerPushRequest.isEnableToDisplay().invoke();
        InnerPushModuleTag innerPushModuleTag13 = InnerPushModuleTag.TRIGGER;
        Pair[] pairArr = new Pair[2];
        TraceLog traceLog13 = innerPushRequest.getTraceLog();
        if (traceLog13 != null) {
            lValueOf = Long.valueOf(traceLog13.LIZ);
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("result", queryResultInvoke.toString());
        InnerPushLog2.i(innerPushModuleTag13, "check display", MapsKt__MapsKt.mapOf(pairArr));
        return queryResultInvoke;
    }

    private final QueryResult tryTriggerDisplay(InnerPushRequest innerPushRequest) {
        BannerWindow bannerWindow;
        BannerWindow bannerWindow2;
        InnerPushRequest innerPushRequest2;
        Long lValueOf;
        BannerWindow bannerWindow3;
        QueryResult queryResultBannerDisplayQuery = bannerDisplayQuery(innerPushRequest);
        int i = WhenMappings.$EnumSwitchMapping$0[queryResultBannerDisplayQuery.getResult().ordinal()];
        Long lValueOf2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "[displayQuery] query result = QueryResultYes", InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
                    if (!isHighPriorityPush(innerPushRequest) && isWaitingForPopViewManager()) {
                        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.TRIGGER;
                        TraceLog traceLog = innerPushRequest.getTraceLog();
                        if (traceLog != null) {
                            lValueOf2 = Long.valueOf(traceLog.LIZ);
                        }
                        InnerPushLog2.i(innerPushModuleTag, "try trigger: waiting for popview trigger, policy is kick low, trigger next", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "reason_pop_view_manager_block");
                    }
                    if (isInnerPushShowing$innerpush_release()) {
                        int i2 = WhenMappings.$EnumSwitchMapping$1[innerPushRequest.getKickInnerPushPolicy().ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    WeakReference<InnerPushRequest> weakReference = curInnerPushRequest;
                                    if (weakReference != null) {
                                        innerPushRequest2 = weakReference.get();
                                    } else {
                                        innerPushRequest2 = null;
                                    }
                                    if (innerPushRequest.isHigherPriority(innerPushRequest2)) {
                                        InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.TRIGGER;
                                        TraceLog traceLog2 = innerPushRequest.getTraceLog();
                                        if (traceLog2 != null) {
                                            lValueOf = Long.valueOf(traceLog2.LIZ);
                                        } else {
                                            lValueOf = null;
                                        }
                                        InnerPushLog2.i(innerPushModuleTag2, "try trigger: other push showing, policy is kick low , trigger success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
                                        InnerPushPerformanceMonitor.INSTANCE.reportTriggerRequestYes(innerPushRequest, priorityPendingQueue.size() + cachePendingQueue.size(), "kick_low_priority");
                                        WeakReference<BannerWindow> weakReference2 = curBannerWindow;
                                        if (weakReference2 != null && (bannerWindow3 = weakReference2.get()) != null) {
                                            IBannerWindow.DefaultImpls.dismiss$default(bannerWindow3, InnerPushDismissReason.KICKED, false, new ALambdaS879S0100000_48(innerPushRequest, 328), 2, null);
                                        }
                                        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
                                    }
                                    InnerPushModuleTag innerPushModuleTag3 = InnerPushModuleTag.TRIGGER;
                                    TraceLog traceLog3 = innerPushRequest.getTraceLog();
                                    if (traceLog3 != null) {
                                        lValueOf2 = Long.valueOf(traceLog3.LIZ);
                                    }
                                    InnerPushLog2.i(innerPushModuleTag3, "try trigger: other push showing, policy is kick low, trigger next", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                                    return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "other_showing_low_priority");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            if (isReplaceOwn(innerPushRequest)) {
                                InnerPushPerformanceMonitor innerPushPerformanceMonitor = InnerPushPerformanceMonitor.INSTANCE;
                                innerPushPerformanceMonitor.reportTriggerRequestYes(innerPushRequest, priorityPendingQueue.size() + cachePendingQueue.size(), "replace_own");
                                BannerInfo bannerContent = innerPushRequest.getInnerPushWindowConfig().getBannerContent();
                                if (bannerContent != null) {
                                    InnerPushModuleTag innerPushModuleTag4 = InnerPushModuleTag.TRIGGER;
                                    TraceLog traceLog4 = innerPushRequest.getTraceLog();
                                    if (traceLog4 != null) {
                                        lValueOf2 = Long.valueOf(traceLog4.LIZ);
                                    }
                                    InnerPushLog2.i(innerPushModuleTag4, "try trigger: other push showing, policy is replace own, trigger success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                                    innerPushPerformanceMonitor.reportPushShowBegin(innerPushRequest);
                                    WeakReference<BannerWindow> weakReference3 = curBannerWindow;
                                    if (weakReference3 != null && (bannerWindow2 = weakReference3.get()) != null) {
                                        bannerWindow2.setPushRequest(innerPushRequest);
                                    }
                                    WeakReference<BannerWindow> weakReference4 = curBannerWindow;
                                    if (weakReference4 != null && (bannerWindow = weakReference4.get()) != null) {
                                        bannerWindow.show(bannerContent);
                                    }
                                }
                                return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
                            }
                            InnerPushModuleTag innerPushModuleTag5 = InnerPushModuleTag.TRIGGER;
                            TraceLog traceLog5 = innerPushRequest.getTraceLog();
                            if (traceLog5 != null) {
                                lValueOf2 = Long.valueOf(traceLog5.LIZ);
                            }
                            InnerPushLog2.i(innerPushModuleTag5, "try trigger: other push showing, policy is not replace own, trigger next", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "other_showing_own");
                        }
                        InnerPushModuleTag innerPushModuleTag6 = InnerPushModuleTag.TRIGGER;
                        TraceLog traceLog6 = innerPushRequest.getTraceLog();
                        if (traceLog6 != null) {
                            lValueOf2 = Long.valueOf(traceLog6.LIZ);
                        }
                        InnerPushLog2.i(innerPushModuleTag6, "try trigger: other push showing, policy is none, trigger next", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "other_showing_non");
                    }
                    InnerPushModuleTag innerPushModuleTag7 = InnerPushModuleTag.TRIGGER;
                    TraceLog traceLog7 = innerPushRequest.getTraceLog();
                    if (traceLog7 != null) {
                        lValueOf2 = Long.valueOf(traceLog7.LIZ);
                    }
                    InnerPushLog2.i(innerPushModuleTag7, "try trigger: no other push showing, trigger success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                    InnerPushPerformanceMonitor innerPushPerformanceMonitor2 = InnerPushPerformanceMonitor.INSTANCE;
                    innerPushPerformanceMonitor2.reportTriggerRequestYes(innerPushRequest, priorityPendingQueue.size() + cachePendingQueue.size(), LiveAudienceAvatarConfig.DEFAULT);
                    innerPushPerformanceMonitor2.reportPushShowBegin(innerPushRequest);
                    showNewBanner(innerPushRequest);
                    return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
                }
                throw new NoWhenBranchMatchedException();
            }
            InnerPushModuleTag innerPushModuleTag8 = InnerPushModuleTag.MILESTONE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[displayQuery] query result = QueryResultAbandon for: ");
            sb.append(queryResultBannerDisplayQuery);
            InnerPushLog2.i(innerPushModuleTag8, StringBuilderCache.release(sb), InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
            return queryResultBannerDisplayQuery;
        }
        InnerPushModuleTag innerPushModuleTag9 = InnerPushModuleTag.MILESTONE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[displayQuery] query result = QueryResultNext for: ");
        sb2.append(queryResultBannerDisplayQuery);
        InnerPushLog2.i(innerPushModuleTag9, StringBuilderCache.release(sb2), InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
        innerPushRequest.setTryDisplayCount(innerPushRequest.getTryDisplayCount() + 1);
        return queryResultBannerDisplayQuery;
    }

    public final void hideShowingInnerPush(final boolean z, final boolean z2) {
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter.hideShowingInnerPush.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                WeakReference<BannerWindow> weakReference;
                BannerWindow bannerWindow;
                if (InnerPushHandleCenter.INSTANCE.isInnerPushShowing$innerpush_release() && (weakReference = InnerPushHandleCenter.curBannerWindow) != null && (bannerWindow = weakReference.get()) != null) {
                    bannerWindow.dismiss(InnerPushDismissReason.SYSTEM, z, new ALambdaS71S0010000_46(z2, 1));
                }
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void saveCurRequestInfo(InnerPushRequest innerPushRequest, BannerWindow bannerWindow) {
        curInnerPushRequest = new WeakReference<>(innerPushRequest);
        curBannerWindow = new WeakReference<>(bannerWindow);
        if (isHighPriorityPush(innerPushRequest)) {
            curBannerWindowHigh = bannerWindow;
        } else {
            curBannerWindowLow = bannerWindow;
        }
    }

    private final long getDelayRetryTime(boolean z, InnerPushRequest innerPushRequest) {
        if (z) {
            return 300L;
        }
        if (isInnerPushShowing$innerpush_release()) {
            return PageSessionHandleDelay.DEFAULT;
        }
        if (isAnyMutexViewShowing(innerPushRequest)) {
            return 5000L;
        }
        PriorityBlockingQueue<InnerPushRequest> priorityBlockingQueue = priorityPendingQueue;
        if (priorityBlockingQueue.size() >= 10) {
            return 200L;
        }
        if (priorityBlockingQueue.size() >= 5) {
            return 500L;
        }
        if (priorityBlockingQueue.size() >= 2) {
            return 1000L;
        }
        return 2000L;
    }

    private final CheckResult preAddRequestCheck(InnerPushRequest innerPushRequest, IInnerPushHandler iInnerPushHandler) {
        if (checkCommonCondition(innerPushRequest)) {
            clearQueueByForce();
            return new CheckResult(false, "common_status_check");
        }
        CheckResult checkResultIntercept = InnerPushCommonInterceptor.INSTANCE.intercept(innerPushRequest, iInnerPushHandler);
        if (!checkResultIntercept.getPass()) {
            return checkResultIntercept;
        }
        if (InnerPushBackOffInterceptor.INSTANCE.intercept(innerPushRequest)) {
            return new CheckResult(false, "exit_intercept");
        }
        return new CheckResult(true, "");
    }

    public final String addInnerPushRequest(InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        long jCurrentTimeMillis = System.currentTimeMillis();
        init();
        extractTraceLog(innerPushRequest);
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        InnerPushLog2 innerPushLog2 = InnerPushLog2.INSTANCE;
        InnerPushLog2.i(innerPushModuleTag, "[receivedRequest]", innerPushLog2.getPushSimpleInfo(null, innerPushRequest));
        if (InnerPushIssueFixSettings.fixExitInit()) {
            InnerPushBackOffInterceptor.INSTANCE.initBannerQueue(innerPushRequest);
        }
        CheckResult checkResultPreAddRequestCheck = preAddRequestCheck(innerPushRequest, handler);
        if (!checkResultPreAddRequestCheck.getPass()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add request failed for: ");
            sb.append(checkResultPreAddRequestCheck.getReason());
            InnerPushLog2.discard(StringBuilderCache.release(sb), innerPushLog2.getPushSimpleInfo(null, innerPushRequest));
            InnerPushPerformanceMonitor.INSTANCE.reportPushPostRequest(innerPushRequest, jCurrentTimeMillis, checkResultPreAddRequestCheck);
            return "";
        }
        amendRequest(innerPushRequest);
        priorityPendingQueue.add(innerPushRequest);
        InnerPushPerformanceMonitor.INSTANCE.reportPushPostRequest(innerPushRequest, jCurrentTimeMillis, checkResultPreAddRequestCheck);
        trigger(0L);
        return innerPushRequest.getId();
    }

    public final void showCurrentPush(boolean z, String id, final C856600XcF wrapper) {
        BannerWindow bannerWindow;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (z) {
            bannerWindow = curBannerWindowHigh;
        } else {
            bannerWindow = curBannerWindowLow;
        }
        curBannerWindow = new WeakReference<>(bannerWindow);
        if (bannerWindow != null) {
            bannerWindow.setPopViewListener(new WindowListener() { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter$showCurrentPush$1$1
                @Override // com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener
                public void onWindowDismiss() {
                    wrapper.LIZIZ();
                }

                @Override // com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener
                public void onWindowShow() {
                    wrapper.LJ();
                }
            });
            bannerWindow.showNew(id);
        } else {
            wrapper.LIZJ();
        }
        if (z) {
            curBannerWindowHigh = null;
        } else {
            curBannerWindowLow = null;
        }
    }

    private final void monitor(InnerPushRequest innerPushRequest, String str, QueryResult queryResult) throws JSONException {
        int i = WhenMappings.$EnumSwitchMapping$0[queryResult.getResult().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                InnerPushTechMobUtils.INSTANCE.reportInAppPush(str, "queue_success", null, 0.01f);
                return;
            } else {
                InnerPushPerformanceMonitor.INSTANCE.reportTriggerRequestAbandon(innerPushRequest, priorityPendingQueue.size() + cachePendingQueue.size(), queryResult.getReason());
                InnerPushTechMobUtils.INSTANCE.reportInAppPush(str, "queue_abandon", null, 1.0f);
                return;
            }
        }
        int size = priorityPendingQueue.size() + cachePendingQueue.size();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("queue_size", size);
        InnerPushTechMobUtils.INSTANCE.reportInAppPush(str, "queue_blocked", jSONObject, 1.0f);
    }

    public static /* synthetic */ long getDelayRetryTime$default(InnerPushHandleCenter innerPushHandleCenter, boolean z, InnerPushRequest innerPushRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return innerPushHandleCenter.getDelayRetryTime(z, innerPushRequest);
    }
}
