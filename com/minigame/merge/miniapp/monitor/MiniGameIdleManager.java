package com.minigame.merge.miniapp.monitor;

import X.C486620Ivx;
import X.C493370JGi;
import X.RunnableC493330JGe;
import X.RunnableC493340JGf;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.base.utils.MemoryUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.monitor.MiniGameIdleManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameIdleManager extends ContextService<BdpAppContext> {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final RunnableC493340JGf e;
    public final RunnableC493330JGe f;
    public boolean isIdle;

    public enum GameIdleType {
        IdleTypeCold,
        IdleTypeWarm,
        IdleTypePreBoot
    }

    public final boolean getGameIdleCVOpen() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final JsRuntimeService getJscService() {
        return (JsRuntimeService) this.b.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        ((C486620Ivx) this.a.getValue()).LJFF((C493370JGi) this.d.getValue());
    }

    public final void startGameIdleService() {
        ((C486620Ivx) this.a.getValue()).LIZIZ((C493370JGi) this.d.getValue());
    }

    public final void turnOffIdle(GameIdleType gameIdleType) {
        if (getAppContext().getAppInfo().getType() != 2) {
            return;
        }
        BdpPool.cancelRunnable(this.f);
        if (getGameIdleCVOpen()) {
            BdpLogger.d("MiniGameIdleManager", "call turnOff idle");
            BdpPool.cancelRunnable(this.e);
            getJscService().postOnJsc("resize canvas texture size", new JsEngine.ScopeCallback() { // from class: X.0JGh
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    MiniGameIdleManager miniGameIdleManager = this.LIZ;
                    if (miniGameIdleManager.isIdle) {
                        miniGameIdleManager.isIdle = false;
                        jsScopedContext.eval("canvas.width = canvas.pre_width;canvas.height = canvas.pre_height;", (String) null);
                    }
                }
            });
        }
    }

    public final void turnOnIdle(GameIdleType gameIdleType) {
        long j;
        if (getAppContext().getAppInfo().getType() != 2) {
            return;
        }
        if (getGameIdleCVOpen()) {
            BdpLogger.d("MiniGameIdleManager", "call turnOn idle");
            BdpPool.postLogic(1500L, this.e);
        }
        if (getGameIdleCVOpen()) {
            j = 6500;
        } else {
            j = 5000;
        }
        BdpPool.postLogic(j, this.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0JGf] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0JGe] */
    public MiniGameIdleManager(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 432));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 433));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(348));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 431));
        this.e = new Runnable() { // from class: X.0JGf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JsRuntimeService jscService = this.a.getJscService();
                final MiniGameIdleManager miniGameIdleManager = this.a;
                jscService.postOnJsc("reduce canvas texture size", new JsEngine.ScopeCallback() { // from class: X.0JGg
                    @Override // com.he.jsbinding.JsEngine.ScopeCallback
                    public final void run(JsScopedContext jsScopedContext) {
                        MiniGameIdleManager miniGameIdleManager2 = miniGameIdleManager;
                        if (!miniGameIdleManager2.isIdle) {
                            miniGameIdleManager2.isIdle = true;
                            jsScopedContext.eval("canvas.pre_width = canvas.width;canvas.pre_height = canvas.height;canvas.width = 1;canvas.height = 1;canvas.toDataURL();", (String) null);
                        }
                    }
                });
            }
        };
        this.f = new Runnable() { // from class: X.0JGe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                BdpAppContext bdpAppContext = appContext;
                MiniGameIdleManager miniGameIdleManager = this;
                try {
                    PerformanceEntity.MemoryInfo memoryInfo = MemoryUtil.getMemoryInfo(bdpAppContext.getApplicationContext());
                    if (memoryInfo == null) {
                        memoryInfo = new PerformanceEntity.MemoryInfo();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("memory_rate", Float.valueOf(memoryInfo.memoryUsedRate() * 100));
                    jSONObject.put("java_memory", memoryInfo.javaHeapUsedSize);
                    jSONObject.put("total_pss", memoryInfo.totalPss);
                    jSONObject.put("dalvik_pss", memoryInfo.dalvikPss);
                    jSONObject.put("native_pss", memoryInfo.nativePss);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("idle_type", MiniGameIdleManager.GameIdleType.IdleTypeWarm.ordinal());
                    if (miniGameIdleManager.getGameIdleCVOpen()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put("idle_cv_open", i);
                    IAppInfo appInfo = bdpAppContext.getAppInfo();
                    BdpAppMonitor.event(appInfo.getSchemeInfo(), appInfo.getMetaInfo(), "mp_post_game_monitor", jSONObject2, jSONObject, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.mon.MiniGameIdleManager$reportPerformanceTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }
}
