package kotlin.jvm.internal;

import android.graphics.Rect;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.base.MiniGamePreloadAB;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime$bindSurfaceView$1$2;
import com.minigame.merge.miniapp.livecast.core.caster.GameEnginePushStreamCaster;
import com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster;
import com.tt.miniapp.livecast.core.MediaProjectorLiveCaster;
import com.tt.miniapp.livecast.core.WindowCaptureCaster;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ALambdaS24S0202000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0202000_11 aLambdaS24S0202000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS24S0202000_11.l1;
        final int i = aLambdaS24S0202000_11.i3;
        final int i2 = aLambdaS24S0202000_11.i2;
        final SurfaceView surfaceView = (SurfaceView) aLambdaS24S0202000_11.l0;
        Chain<Throwable> chainExeInJsc = tMGRuntime.exeInJsc("bindSurfaceView", new JsEngine.ScopeCallback() { // from class: X.0IXv
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                Boolean boolValueOf;
                IAppInfo appInfo;
                BdpAppContext bdpAppContext;
                FeedDirectPlayCardService feedDirectPlayCardService;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mgl--- bindSurfaceView exe start: screenWidth=");
                sb.append(i);
                sb.append(";screenHeight=");
                sb.append(i2);
                BdpLogger.i("TMGRuntime", StringBuilderCache.release(sb));
                if (MiniGamePreloadAB.LIZ() || tMGRuntime.LJFF.getEngineType() == GameEngineType.LYNX_KRYPTON || ((bdpAppContext = tMGRuntime.LJIIIZ) != null && (feedDirectPlayCardService = (FeedDirectPlayCardService) bdpAppContext.getService(FeedDirectPlayCardService.class)) != null && feedDirectPlayCardService.launchFromFeedDirectPlay())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MiniGamePreloadAB.preloadEnable:");
                    sb2.append(MiniGamePreloadAB.LIZ());
                    BdpLogger.i("TMGRuntime", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("gameEngine.getEngineType():");
                    sb3.append(tMGRuntime.LJFF.getEngineType());
                    BdpLogger.i("TMGRuntime", StringBuilderCache.release(sb3));
                    Object[] objArr = new Object[1];
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("tech_type: ");
                    BdpAppContext bdpAppContext2 = tMGRuntime.LJIIIZ;
                    if (bdpAppContext2 != null && (appInfo = bdpAppContext2.getAppInfo()) != null) {
                        boolValueOf = Boolean.valueOf(appInfo.isSCGame());
                    } else {
                        boolValueOf = null;
                    }
                    sb4.append(boolValueOf);
                    objArr[0] = StringBuilderCache.release(sb4);
                    BdpLogger.i("TMGRuntime", objArr);
                    tMGRuntime.LJIIL = Integer.valueOf(i);
                    tMGRuntime.LJIILIIL = Integer.valueOf(i2);
                    tMGRuntime.LJFF.addViewWithSize(surfaceView, i, i2);
                } else {
                    tMGRuntime.LJFF.addView(surfaceView);
                }
                BdpLogger.i("TMGRuntime", "mgl--- bindSurfaceView exe end");
            }
        });
        final TMGRuntime$bindSurfaceView$1$2 tMGRuntime$bindSurfaceView$1$2 = (TMGRuntime$bindSurfaceView$1$2) new Function2<Flow, Throwable, Throwable>() { // from class: com.minigame.merge.miniapp.jsbridge.TMGRuntime$bindSurfaceView$1$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        };
        return chainExeInJsc.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = tMGRuntime$bindSurfaceView$1$2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0202000_11 aLambdaS24S0202000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        GameEnginePushStreamCaster gameEnginePushStreamCaster = (GameEnginePushStreamCaster) aLambdaS24S0202000_11.l1;
        synchronized (gameEnginePushStreamCaster.LIZLLL) {
            if (gameEnginePushStreamCaster.LJ) {
                throw new CancelEvent("Canceled");
            }
        }
        BdpLogger.i("live_cast_importance_key", "GameEnginePushStreamCaster call frameReader start");
        GameEnginePushStreamCaster gameEnginePushStreamCaster2 = (GameEnginePushStreamCaster) aLambdaS24S0202000_11.l1;
        return gameEnginePushStreamCaster2.LIZJ.LIZIZ(aLambdaS24S0202000_11.i3, aLambdaS24S0202000_11.i2, gameEnginePushStreamCaster2.LIZIZ, (Rect) aLambdaS24S0202000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0202000_11 aLambdaS24S0202000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        WindowCaptureCaster windowCaptureCaster = (WindowCaptureCaster) aLambdaS24S0202000_11.l1;
        synchronized (windowCaptureCaster.LIZLLL) {
            if (windowCaptureCaster.LJ) {
                throw new CancelEvent("Canceled");
            }
        }
        BdpLogger.i("live_cast_importance_key", "WindowCaptureCaster call frameReader start");
        WindowCaptureCaster windowCaptureCaster2 = (WindowCaptureCaster) aLambdaS24S0202000_11.l1;
        return windowCaptureCaster2.LIZJ.LIZIZ(aLambdaS24S0202000_11.i3, aLambdaS24S0202000_11.i2, windowCaptureCaster2.LIZIZ, (Rect) aLambdaS24S0202000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0202000_11 aLambdaS24S0202000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Object mLock = ((MediaProjectorLiveCaster) aLambdaS24S0202000_11.l1).getMLock();
        MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS24S0202000_11.l1;
        synchronized (mLock) {
            if (mediaProjectorLiveCaster.isLiveCasting()) {
                throw new CancelEvent("Canceled");
            }
        }
        BdpLogger.i("live_cast_importance_key", "MediaProjectorLiveCaster call frameReader start");
        return ((MediaProjectorLiveCaster) aLambdaS24S0202000_11.l1).getFrameReader().start(1, aLambdaS24S0202000_11.i3, aLambdaS24S0202000_11.i2, ((MediaProjectorLiveCaster) aLambdaS24S0202000_11.l1).getPixelFormat(), (Rect) aLambdaS24S0202000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS24S0202000_11 aLambdaS24S0202000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Object mLock = ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1).getMLock();
        com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster = (com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1;
        synchronized (mLock) {
            if (windowCaptureCaster.isLiveCasting()) {
                throw new CancelEvent("Canceled");
            }
        }
        BdpLogger.i("live_cast_importance_key", "WindowCaptureCaster call frameReader start");
        return ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1).getFrameReader().start(2, aLambdaS24S0202000_11.i3, aLambdaS24S0202000_11.i2, ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1).getPixelFormat(), (Rect) aLambdaS24S0202000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS24S0202000_11 aLambdaS24S0202000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Surface surface = (Surface) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (surface != null) {
            Object mLock = ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1).getMLock();
            com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster = (com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1;
            synchronized (mLock) {
                if (windowCaptureCaster.mHandler == null) {
                    Looper looper = windowCaptureCaster.getMHandlerThread().getLooper();
                    Intrinsics.checkNotNullExpressionValue(looper, "mHandlerThread.looper");
                    WindowCaptureCaster.CaptureHandler captureHandler = new WindowCaptureCaster.CaptureHandler(windowCaptureCaster, looper);
                    QmiHandler.setName2(captureHandler, "WindowCaptureCaster$startLiveCast$3_invoke_mHandler");
                    windowCaptureCaster.mHandler = captureHandler;
                }
                if (windowCaptureCaster.mImageWriter == null) {
                    windowCaptureCaster.mImageWriter = windowCaptureCaster.createImageWriter(surface);
                }
                windowCaptureCaster.setLiveCasting(true);
            }
            WindowCaptureCaster.CaptureHandler captureHandler2 = ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS24S0202000_11.l1).mHandler;
            if (captureHandler2 != null) {
                captureHandler2.sendCaptureMessage((Rect) aLambdaS24S0202000_11.l0, aLambdaS24S0202000_11.i3, aLambdaS24S0202000_11.i2, 0L);
                return null;
            }
            return null;
        }
        throw new IllegalStateException("bind FrameReader surface error");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0202000_11(com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster windowCaptureCaster, int i, int i2, Rect rect, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = windowCaptureCaster;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0202000_11(com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster, Rect rect, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = windowCaptureCaster;
        this.l0 = rect;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0202000_11(MediaProjectorLiveCaster mediaProjectorLiveCaster, int i, int i2, Rect rect, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = mediaProjectorLiveCaster;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0202000_11(com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster, int i, int i2, Rect rect, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = windowCaptureCaster;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0202000_11(TMGRuntime tMGRuntime, int i, int i2, SurfaceView surfaceView, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = tMGRuntime;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0202000_11(GameEnginePushStreamCaster gameEnginePushStreamCaster, int i, int i2, Rect rect, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = gameEnginePushStreamCaster;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = rect;
    }
}
