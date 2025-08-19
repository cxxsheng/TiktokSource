package com.ss.android.ugc.aweme.live.init;

import X.C19826212av;
import X.C1EWD;
import X.C1G91;
import X.C20297414Nl;
import X.C20459014un;
import X.C2257221DGj;
import X.C2320561Flj;
import X.C2329561G0p;
import X.C2331681G8t;
import X.C908170ZdE;
import X.C917670ZsY;
import X.C937420aOP;
import X.C978530bSi;
import android.util.Log;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.live.LiveMiddleLayerInit;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.proxy.service.LiveSDKService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveHostInitExecutor {
    public static volatile boolean afterInited;
    public static volatile boolean beforInited;
    public static BehaviorSubject<Boolean> initObservable;
    public static volatile boolean isLogedFast;
    public static volatile boolean isPreInited;
    public static AtomicBoolean markEnded;
    public static AtomicBoolean markStarted;
    public static final LiveHostInitExecutor INSTANCE = new LiveHostInitExecutor();
    public static final String LOG_TAG = "LiveInitExecutor_";
    public static Object berforInitLock = new Object();
    public static final AtomicInteger isCompleteInited = new AtomicInteger(0);
    public static Object afterInitLock = new Object();

    public final BehaviorSubject<Boolean> getInitObservable() {
        return initObservable;
    }

    public final boolean isLogedFast() {
        return isLogedFast;
    }

    public final boolean isLiveInited() {
        if (isCompleteInited.get() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isLiveIniting() {
        if (isCompleteInited.get() == 1) {
            return true;
        }
        return false;
    }

    public final void setLiveInitAction() {
        LiveInitExecutorProxy.INSTANCE.setLiveInitAction(AFLambdaS380S0000000_22.get$arr$(234));
    }

    private final void markEnd() {
        if (!markEnded.compareAndSet(false, true)) {
            return;
        }
        LiveInitAssistant.INSTANCE.markTimeEnd("init_duration");
    }

    static {
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        initObservable = behaviorSubjectCreate;
        markStarted = new AtomicBoolean(false);
        markEnded = new AtomicBoolean(false);
    }

    private final void doBeforLiveInit() {
        if (!beforInited) {
            synchronized (berforInitLock) {
                if (beforInited) {
                    return;
                }
                C2320561Flj.LIZ();
                LiveInitExecutorProxy.INSTANCE.setHostService(C2331681G8t.LIZ());
                C2331681G8t.LIZJ();
                LiveMiddleLayerInit.LIZ();
                C2331681G8t.LIZIZ();
                beforInited = true;
            }
        }
    }

    public final boolean preInitLive() {
        if (isPreInited) {
            return true;
        }
        if (!C2329561G0p.LIZ.LIZJ()) {
            C1EWD.LIZJ(6, LOG_TAG, "preInitLive checkPlugin fail");
            return false;
        }
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("pre_init_duration");
        doBeforLiveInit();
        LiveInitExecutorProxy.INSTANCE.doPreInit();
        ((ILiveFeedOuterService) C937420aOP.LIZIZ(ILiveFeedOuterService.class)).init();
        liveInitAssistant.markTimeEnd("pre_init_duration");
        isPreInited = true;
        return true;
    }

    private final void doAfterLiveInit() {
        if (!afterInited) {
            synchronized (afterInitLock) {
                if (afterInited) {
                    return;
                }
                ((C1G91) C937420aOP.LIZIZ(C1G91.class)).LJLI();
                C20297414Nl.LIZ.getClass();
                C20297414Nl.LIZ();
                IndependentTaskManager.LIZ();
                C2257221DGj.LIZ();
                C1EWD.LIZJ(4, LOG_TAG, "live init succeed");
                C2331681G8t.LJ();
                C2331681G8t.LIZLLL();
                afterInited = true;
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(459);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aFLambdaS339S0000000_41);
            }
        }
    }

    public final void setLogedFast(boolean z) {
        isLogedFast = z;
    }

    public final void setInitObservable(BehaviorSubject<Boolean> behaviorSubject) {
        Intrinsics.checkNotNullParameter(behaviorSubject, "<set-?>");
        initObservable = behaviorSubject;
    }

    public final void doInitSpecificUnits(List<? extends LiveInitUnitKey> liveUnitKeyList) {
        Intrinsics.checkNotNullParameter(liveUnitKeyList, "liveUnitKeyList");
        doBeforLiveInit();
        LiveInitExecutorProxy.INSTANCE.doInitSpecificUnits(liveUnitKeyList);
    }

    private final void completeInitLive(C917670ZsY c917670ZsY) {
        AtomicInteger atomicInteger = isCompleteInited;
        if (atomicInteger.get() == 2) {
            C1EWD.LIZJ(4, LOG_TAG, "initLiveService has already called");
            return;
        }
        atomicInteger.compareAndSet(0, 1);
        markStart(c917670ZsY);
        doBeforLiveInit();
        C2257221DGj.LIZIZ();
        LiveInitExecutorProxy.INSTANCE.doCompleteInit();
        doAfterLiveInit();
        atomicInteger.set(2);
        LiveSDKService.Companion.getClass();
        LiveSDKService.isLiveInitSuccess = true;
        markEnd();
    }

    private final void markStart(C917670ZsY c917670ZsY) {
        String str;
        if (!markStarted.compareAndSet(false, true)) {
            return;
        }
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.getClass();
        ServiceManager.LIZJ = (C20459014un) LiveInitAssistant.LJIILL.getValue();
        if (isPreInited) {
            str = "true";
        } else {
            str = "false";
        }
        liveInitAssistant.markInfo("has_pre_init", str);
        String name = ThreadMethodProxy.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        liveInitAssistant.markInfo("init_thread", name);
        liveInitAssistant.markInfo("init_trigger_from", c917670ZsY.LIZIZ);
        liveInitAssistant.markTimeStart("init_duration");
    }

    public final boolean initCompleteLive(C917670ZsY initInfo) {
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        if (isCompleteInited.get() == 2) {
            if (!isLogedFast) {
                isLogedFast = true;
                C1EWD.LIZJ(4, LOG_TAG, "call_return_fast");
            }
            return true;
        }
        String str = LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCompleteLive   thread = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1EWD.LIZJ(4, str, StringBuilderCache.release(sb));
        if (!C2331681G8t.LIZIZ) {
            LiveMiddleLayerInit.LIZ();
            LivePlayer.playerService().inject(new C908170ZdE(), false);
            C2331681G8t.LIZIZ = true;
        }
        if (!C2329561G0p.LIZ.LIZJ()) {
            C1EWD.LIZJ(6, str, "InitPlugin fail");
            return false;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!ToolUtils.isMainProcess(appContextManager.getApplicationContext())) {
            String curProcessName = ToolUtils.getCurProcessName(appContextManager.getApplicationContext());
            HashMap map = new HashMap();
            map.put("curr_process_name", curProcessName);
            map.put("error_msg", Log.getStackTraceString(new Throwable("")));
            C19826212av.LIZ.LIZLLL(map);
            C1EWD.LIZJ(6, str, "isMainProcess fail");
            return false;
        }
        completeInitLive(initInfo);
        C1EWD.LIZJ(4, str, "init_success");
        return true;
    }
}
