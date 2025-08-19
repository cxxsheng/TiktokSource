package com.ss.android.ugc.aweme.video.experiment;

import X.AbstractC392501Xs;
import X.AbstractC392601Xt;
import X.C1GMK;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS139S1000000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PlayerJatoHelper {
    public static boolean inited;
    public static boolean keepingBuffers;
    public static final PlayerJatoHelper INSTANCE = new PlayerJatoHelper();
    public static long lastBoostTime = -1;

    private final boolean isInOffset(float f) {
        return 0.001f <= f && f <= 0.999f;
    }

    @JvmStatic
    public static final void onAppStart() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(410));
    }

    @JvmStatic
    public static final void onMainActivityStart() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(411));
    }

    @JvmStatic
    public static final void onPlay() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(412));
    }

    @JvmStatic
    public static final void onPreRender() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(413));
    }

    @JvmStatic
    public static final void onReceiverReceive() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(414));
    }

    @JvmStatic
    public static final void onStartActivity() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(415));
    }

    @JvmStatic
    public static final void onStartService() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(416));
    }

    @JvmStatic
    public static final void onViewPagerScroll() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(418));
    }

    @JvmStatic
    public static final void onViewScroll() {
        PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(419));
    }

    private final void keepBuffers() {
        if (((Boolean) PlayerJatoBufferBarrierExp.LIZ.getValue()).booleanValue()) {
            keepingBuffers = true;
            init();
            PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(409));
        }
    }

    @JvmStatic
    public static final void onTTMPlayerLoaded() {
        if (new AbstractC392501Xs() { // from class: X.01GE
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "player_jato_gl_promote_ui";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Boolean abValue() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_jato_gl_promote_ui", 31744, false));
            }
        }.getValue().booleanValue()) {
            INSTANCE.init();
            PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(417));
        }
    }

    private final void releaseBuffers() {
        if (((Boolean) PlayerJatoBufferBarrierExp.LIZ.getValue()).booleanValue()) {
            keepingBuffers = false;
            init();
            PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(421));
        }
    }

    private final void init() {
        if (inited) {
            return;
        }
        inited = true;
        if (!Jato.isInited()) {
            Jato.init(AppContextManager.INSTANCE.getApplicationContext(), false, new JatoListener() { // from class: X.1Hng
                @Override // com.bytedance.common.jato.JatoListener
                public final void onDebugInfo(String str) {
                }

                @Override // com.bytedance.common.jato.JatoListener
                public final void onErrorInfo(String str, Throwable th) {
                }
            }, ThreadPoolHelper.getIOExecutor());
        }
    }

    @JvmStatic
    public static final void optQueueBuffer() {
        Lazy lazy = PlayerJatoQueueBufferExp.LIZ;
        if (((Boolean) PlayerJatoQueueBufferExp.LIZ.getValue()).booleanValue()) {
            INSTANCE.init();
            PlayerJatoExpKt.LIZIZ(AFLambdaS350S0000000_52.get$arr$(420));
        }
    }

    @JvmStatic
    public static final void onRecyclerViewSetAdapter(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        PlayerJatoExpKt.LIZIZ(new ALambdaS139S1000000_52(info, 0));
    }

    @JvmStatic
    public static final void onViewPagerSetAdapter(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        PlayerJatoExpKt.LIZIZ(new ALambdaS139S1000000_52(info, 1));
    }

    public final void onJatoBoostConfig(C1GMK c1gmk) {
        if (c1gmk != null) {
            PlayerJatoHelper playerJatoHelper = INSTANCE;
            playerJatoHelper.init();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - lastBoostTime <= new AbstractC392601Xt() { // from class: X.01Bb
                @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                public final String kevaKey() {
                    return "player_jato_exec_min_internal";
                }

                @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                public final Integer abValue() {
                    return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_jato_exec_min_internal", 31744, -1));
                }
            }.getValue().intValue()) {
                return;
            }
            lastBoostTime = jElapsedRealtime;
            if (c1gmk.LIZIZ() > 0) {
                playerJatoHelper.maybeAsync(c1gmk.LIZ(), new ALambdaS883S0100000_52(c1gmk, 193));
            }
            if (c1gmk.LJFF() > 0) {
                playerJatoHelper.maybeAsync(c1gmk.LJ(), new ALambdaS883S0100000_52(c1gmk, 194));
            }
            if (c1gmk.LIZLLL() > 0) {
                playerJatoHelper.maybeAsync(c1gmk.LIZJ(), new ALambdaS883S0100000_52(c1gmk, 195));
            }
        }
    }

    private final void maybeAsync(boolean z, final Function0<Unit> function0) {
        if (z && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadUtil.LIZLLL(new Runnable(function0) { // from class: X.0wGk
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    @JvmStatic
    public static final void onScroll(int i, float f) {
        PlayerJatoHelper playerJatoHelper = INSTANCE;
        if (playerJatoHelper.isInOffset(f) && !keepingBuffers) {
            playerJatoHelper.keepBuffers();
        }
        if (!playerJatoHelper.isInOffset(f) && keepingBuffers) {
            playerJatoHelper.releaseBuffers();
        }
    }
}
