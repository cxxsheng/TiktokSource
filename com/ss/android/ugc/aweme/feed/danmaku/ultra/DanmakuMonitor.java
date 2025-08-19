package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C206100k4;
import X.C848640XAt;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.IRenderBridge;
import com.bytedance.common.ultra.danmaku.render.mask.MaskRenderBridge;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.EnsureKt;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALogRealProvider;
import com.bytedance.common.ultra.danmaku.util.IEnsureInstance;
import com.bytedance.common.ultra.danmaku.util.IEventTracker;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuALogAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuConfMaxBufferSizeAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuConfMaxBufferTimeAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuDriverThreadPriorityAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuFrameDataAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskV2AB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuTimerAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuTimerUseNewObject;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuTypesetTypeAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUltraTypesetBatchIntervalAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUltraUpperIntervalAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUltraVisibilityFix;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class DanmakuMonitor {
    public static final DanmakuMonitor LIZ = new DanmakuMonitor();
    public static final MutableStateFlow<Integer> LIZIZ = StateFlowKt.MutableStateFlow(0);
    public static final MutableStateFlow<Boolean> LIZJ = StateFlowKt.MutableStateFlow(Boolean.TRUE);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(321));

    static {
        DanmakuGlobalConfig.DefaultImpl defaultImpl = new DanmakuGlobalConfig.DefaultImpl() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuMonitor.1
            public final long LIZ = ((Number) DanmakuConfMaxBufferTimeAB.LIZ.getValue()).longValue();
            public final int LIZIZ = ((Number) DanmakuConfMaxBufferSizeAB.LIZ.getValue()).intValue();
            public final ExecutorCoroutineDispatcher LIZJ;
            public final Function1<Long, Unit> LIZLLL;
            public final Function1<Integer, Unit> LJ;
            public final C848640XAt LJFF;
            public final Function2<String, Throwable, Unit> LJI;
            public final long LJII;
            public final long LJIIIIZZ;
            public final Function0<Unit> LJIIIZ;
            public final int LJIIJ;
            public final boolean LJIIJJI;
            public final boolean LJIIL;
            public final int LJIILIIL;
            public final boolean LJIILJJIL;
            public final boolean LJIILL;
            public final boolean LJIILLIIL;
            public final IRenderBridge.DefaultImpl LJIIZILJ;
            public final boolean LJIJ;
            public final long LJIJI;

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean isDebugMode() {
                return false;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean getCollectFrameData() {
                return this.LJIIJJI;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final CoroutineContext getComputeCoroutineContext() {
                return this.LIZJ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final long getDanmakuDisplayAheadTime() {
                return this.LJIJI;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final Function0<Unit> getDriverInitBlock() {
                return this.LJIIIZ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final int getDriverThreadPriority() {
                return this.LJIIJ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean getEnableEmptySceneReport() {
                return this.LJIIL;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final Function2<String, Throwable, Unit> getExceptionHandler() {
                return this.LJI;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final IDanmakuLog getLogger() {
                return this.LJFF;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean getMaskDebugOpen() {
                return this.LJIJ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final int getMaxBufferSize() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final long getMaxBufferTime() {
                return this.LIZ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final IRenderBridge getRenderBridge() {
                return this.LJIIZILJ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final Function1<Long, Unit> getScreenDanmakuBlankCallback() {
                return this.LIZLLL;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final Function1<Integer, Unit> getScreenDanmakusCountCallback() {
                return this.LJ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean getTimerUseNewObject() {
                return this.LJIILL;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final long getTypesetBatchStepMills() {
                return this.LJIIIIZZ;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final int getTypesetType() {
                return this.LJIILIIL;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final long getUpperIntervalMills() {
                return this.LJII;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean getUseDanmakuTime() {
                return this.LJIILJJIL;
            }

            @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig.DefaultImpl, com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
            public final boolean getViewVisibilityFix() {
                return this.LJIILLIIL;
            }

            {
                C848640XAt c848640XAt;
                IRenderBridge.DefaultImpl defaultImpl2;
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
                this.LIZJ = ExecutorsKt.from(defaultExecutor);
                DanmakuMonitor danmakuMonitor = DanmakuMonitor.LIZ;
                this.LIZLLL = new DanmakuMonitor$1$screenDanmakuBlankCallback$1(danmakuMonitor);
                this.LJ = new DanmakuMonitor$1$screenDanmakusCountCallback$1(danmakuMonitor);
                int iIntValue = ((Number) DanmakuALogAB.LIZ.getValue()).intValue();
                if (2 <= iIntValue && iIntValue < 8) {
                    c848640XAt = C848640XAt.LIZ;
                } else {
                    c848640XAt = null;
                }
                this.LJFF = c848640XAt;
                this.LJI = AFLambdaS433S0000000_20.get$arr$(13);
                this.LJII = ((Number) DanmakuUltraUpperIntervalAB.LIZ.getValue()).longValue();
                this.LJIIIIZZ = ((Number) DanmakuUltraTypesetBatchIntervalAB.LIZ.getValue()).longValue();
                this.LJIIIZ = AFLambdaS318S0000000_20.get$arr$(320);
                this.LJIIJ = ((Number) DanmakuDriverThreadPriorityAb.LIZ.getValue()).intValue();
                this.LJIIJJI = ((Boolean) DanmakuFrameDataAb.LIZ.getValue()).booleanValue();
                this.LJIIL = ABManager.getInstance().getBooleanValue(true, "enable_danmaku_empty_scene_monitor", 31744, false);
                this.LJIILIIL = ((Number) DanmakuTypesetTypeAb.LIZ.getValue()).intValue();
                this.LJIILJJIL = ((Boolean) DanmakuTimerAb.LIZ.getValue()).booleanValue();
                this.LJIILL = ((Boolean) DanmakuTimerUseNewObject.LIZ.getValue()).booleanValue();
                this.LJIILLIIL = ((Boolean) DanmakuUltraVisibilityFix.LIZ.getValue()).booleanValue();
                if (DanmakuMaskV2AB.LIZ()) {
                    defaultImpl2 = new MaskRenderBridge();
                } else {
                    defaultImpl2 = new IRenderBridge.DefaultImpl();
                }
                this.LJIIZILJ = defaultImpl2;
                Object service = ServiceManager.get().getService(IDanmakuTestService.class);
                Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
                this.LJIJ = ((IDanmakuTestService) service).isMaskDebugOpen();
                this.LJIJI = C206100k4.LIZ;
            }
        };
        EnsureKt.setEnsureInstance(new IEnsureInstance() { // from class: X.0XAv
            @Override // com.bytedance.common.ultra.danmaku.util.IEnsureInstance
            public final void ensureNotReachHere(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                EnsureManager.ensureNotReachHere(e);
            }

            @Override // com.bytedance.common.ultra.danmaku.util.IEnsureInstance
            public final void ensureNotReachHere(Throwable e, String msg) {
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(msg, "msg");
                EnsureManager.ensureNotReachHere(e, msg);
            }
        });
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        danmakuLogInstanceHolder.init(new IDanmakuALogRealProvider() { // from class: X.0Fbl
            @Override // com.bytedance.common.ultra.danmaku.util.IDanmakuALogRealProvider
            public final void log(int i, String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(6, tag, msg);
                if (th != null) {
                    CrashlyticsWrapper.logException(th);
                }
            }
        });
        danmakuLogInstanceHolder.setLevel(((Number) DanmakuALogAB.LIZ.getValue()).intValue());
        IEventTracker.Companion.initTracker(new IEventTracker() { // from class: X.0XAu
            @Override // com.bytedance.common.ultra.danmaku.util.IEventTracker
            public final void report(String event, JSONObject arguments) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(event, arguments, "com.ss.android.ugc.aweme.feed.danmaku.ultra.util.TeaTrackerInstance", "com.ss.android.ugc.aweme.feed.danmaku.ultra.util.TeaTrackerInstance", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        });
        DanmakuGlobalConfig.Companion.setInstance(defaultImpl);
    }
}
