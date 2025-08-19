package com.bytedance.common.ultra.danmaku.view;

import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer;
import com.bytedance.common.ultra.danmaku.layer.IDanmakuLayerFactory;
import com.bytedance.common.ultra.danmaku.layer.LayerParams;
import com.bytedance.common.ultra.danmaku.layer.RLScrollLayer;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.IRenderBridge;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface DanmakuGlobalConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    boolean getCollectFrameData();

    CoroutineContext getComputeCoroutineContext();

    long getDanmakuDisplayAheadTime();

    Function0<Unit> getDriverInitBlock();

    int getDriverThreadPriority();

    boolean getEnableEmptySceneReport();

    Function2<String, Throwable, Unit> getExceptionHandler();

    IDanmakuLayerFactory getLayerFactory();

    List<Integer> getLayerTypes();

    IDanmakuLog getLogger();

    boolean getMaskDebugOpen();

    int getMaxBufferSize();

    long getMaxBufferTime();

    long getMaxKeepOnScreenDuration();

    long getPrepareAheadTime();

    IRenderBridge getRenderBridge();

    Function1<Long, Unit> getScreenDanmakuBlankCallback();

    Function1<Integer, Unit> getScreenDanmakusCountCallback();

    boolean getTimerUseNewObject();

    long getTypesetBatchStepMills();

    int getTypesetType();

    long getUpperIntervalMills();

    boolean getUseDanmakuTime();

    boolean getViewVisibilityFix();

    boolean isDebugMode();

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static DefaultImpl instance = new DefaultImpl();

        public final DefaultImpl getInstance() {
            return instance;
        }

        public final void setInstance(DefaultImpl defaultImpl) {
            Intrinsics.checkNotNullParameter(defaultImpl, "<set-?>");
            instance = defaultImpl;
        }
    }

    public static class DefaultImpl implements DanmakuGlobalConfig {
        public static final int $stable = 8;
        public final boolean collectFrameData;
        public final long danmakuDisplayAheadTime;
        public final boolean isDebugMode;
        public final IDanmakuLog logger;
        public final boolean maskDebugOpen;
        public final int typesetType;
        public final boolean useDanmakuTime;
        public final long prepareAheadTime = 4000;
        public final long maxBufferTime = 1000;
        public final int maxBufferSize = 8;
        public final long maxKeepOnScreenDuration = 8000;
        public final CoroutineContext computeCoroutineContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        public final IDanmakuLayerFactory layerFactory = new IDanmakuLayerFactory() { // from class: com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig$DefaultImpl$layerFactory$1
            @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayerFactory
            public IDanmakuLayer createLayer(LayerParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.getType() == 1001) {
                    return new RLScrollLayer(params.getLayoutWidth(), params.getContext());
                }
                return null;
            }
        };
        public final List<Integer> layerTypes = CollectionsKt__CollectionsJVMKt.listOf(1001);
        public final Function1<Integer, Unit> screenDanmakusCountCallback = new Function1() { // from class: X.0XCa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DanmakuGlobalConfig.DefaultImpl.screenDanmakusCountCallback$lambda$0(((Integer) obj).intValue());
            }
        };
        public final Function1<Long, Unit> screenDanmakuBlankCallback = new Function1() { // from class: X.0XCb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DanmakuGlobalConfig.DefaultImpl.screenDanmakuBlankCallback$lambda$1(((Long) obj).longValue());
            }
        };
        public final IRenderBridge renderBridge = new IRenderBridge.DefaultImpl();
        public final Function2<String, Throwable, Unit> exceptionHandler = new Function2() { // from class: X.0XCc
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DanmakuGlobalConfig.DefaultImpl.exceptionHandler$lambda$4((String) obj, (Throwable) obj2);
            }
        };
        public final long upperIntervalMills = 32;
        public final long typesetBatchStepMills = 16;
        public final Function0<Unit> driverInitBlock = new Function0() { // from class: X.0XCd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        public final int driverThreadPriority = -4;
        public final boolean enableEmptySceneReport = true;
        public final boolean viewVisibilityFix = true;
        public final boolean timerUseNewObject = true;

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean getCollectFrameData() {
            return this.collectFrameData;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public CoroutineContext getComputeCoroutineContext() {
            return this.computeCoroutineContext;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public long getDanmakuDisplayAheadTime() {
            return this.danmakuDisplayAheadTime;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public Function0<Unit> getDriverInitBlock() {
            return this.driverInitBlock;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public int getDriverThreadPriority() {
            return this.driverThreadPriority;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean getEnableEmptySceneReport() {
            return this.enableEmptySceneReport;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public Function2<String, Throwable, Unit> getExceptionHandler() {
            return this.exceptionHandler;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public IDanmakuLayerFactory getLayerFactory() {
            return this.layerFactory;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public List<Integer> getLayerTypes() {
            return this.layerTypes;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public IDanmakuLog getLogger() {
            return this.logger;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean getMaskDebugOpen() {
            return this.maskDebugOpen;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public int getMaxBufferSize() {
            return this.maxBufferSize;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public long getMaxBufferTime() {
            return this.maxBufferTime;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public long getMaxKeepOnScreenDuration() {
            return this.maxKeepOnScreenDuration;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public long getPrepareAheadTime() {
            return this.prepareAheadTime;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public IRenderBridge getRenderBridge() {
            return this.renderBridge;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public Function1<Long, Unit> getScreenDanmakuBlankCallback() {
            return this.screenDanmakuBlankCallback;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public Function1<Integer, Unit> getScreenDanmakusCountCallback() {
            return this.screenDanmakusCountCallback;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean getTimerUseNewObject() {
            return this.timerUseNewObject;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public long getTypesetBatchStepMills() {
            return this.typesetBatchStepMills;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public int getTypesetType() {
            return this.typesetType;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public long getUpperIntervalMills() {
            return this.upperIntervalMills;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean getUseDanmakuTime() {
            return this.useDanmakuTime;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean getViewVisibilityFix() {
            return this.viewVisibilityFix;
        }

        @Override // com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig
        public boolean isDebugMode() {
            return this.isDebugMode;
        }

        public static final Unit screenDanmakuBlankCallback$lambda$1(long j) {
            return Unit.INSTANCE;
        }

        public static final Unit screenDanmakusCountCallback$lambda$0(int i) {
            return Unit.INSTANCE;
        }

        public static final void exceptionHandler$lambda$4$lambda$3(Throwable th) {
            Exception exc;
            if (th instanceof Exception) {
                exc = (Exception) th;
            } else {
                exc = null;
            }
            CrashlyticsWrapper.catchException(exc);
        }

        public static final Unit exceptionHandler$lambda$4(String msg, final Throwable throwable) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                logger.e("danmaku_error", msg, true, throwable);
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XCZ
                @Override // java.lang.Runnable
                public final void run() {
                    DanmakuGlobalConfig.DefaultImpl.exceptionHandler$lambda$4$lambda$3(throwable);
                }
            });
            return Unit.INSTANCE;
        }
    }
}
