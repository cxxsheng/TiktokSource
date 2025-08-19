package com.bytedance.bdp.app.interactgame.biz.render.sonic;

import X.C0JSR;
import android.app.Application;
import android.graphics.Bitmap;
import android.view.TextureView;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.bytedance.sonic.audio.SonicAudioService;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.io.SonicLoaderService;
import com.bytedance.sonic.base.service.settings.SonicSettingsService;
import com.bytedance.sonic.base.service.ui.SonicFrameService;
import com.bytedance.sonic.base.service.ui.SonicLooperFrameService;
import com.bytedance.sonic.canvas.SonicCanvasService;
import com.bytedance.sonic.canvas.SonicView;
import com.bytedance.sonic.canvas.video.SonicPlayerImpl;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import com.bytedance.sonic.vm_worker.SonicVMWorkerService;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.component.SonicAudioLoaderServiceImpl;
import com.tt.miniapp.component.SonicLoaderServiceImpl;
import com.tt.miniapp.component.SonicSettingsServiceImpl;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS13S1102000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SonicRenderServiceImpl extends SonicRenderService {
    public static final C0JSR Companion = new Object() { // from class: X.0JSR
    };
    public final Object a;
    public final long b;
    public Boolean c;
    public Boolean d;
    public final SonicCanvasService mCanvasService;
    public SonicApp mSonicApp;
    public boolean mSonicAppDestroyed;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        destroySonicApp().start();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public void closePerformanceMonitor() {
        if (this.mSonicAppDestroyed) {
            BdpLogger.i("SonicRenderServiceImpl", "SonicApp has been destroyed");
        }
        this.mCanvasService.closeMonitor();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public void dispatchSonicPause() {
        if (getAppContext().isDestroyed()) {
            return;
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc(new JsEngine.ScopeCallback() { // from class: X.0JSP
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                this.LIZ.mSonicApp.pause();
            }
        });
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public void dispatchSonicResume() {
        if (getAppContext().isDestroyed()) {
            return;
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc(new JsEngine.ScopeCallback() { // from class: X.0JSQ
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                this.LIZ.mSonicApp.resume();
            }
        });
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public String getPerformanceMonitorData() {
        if (this.mSonicAppDestroyed) {
            BdpLogger.i("SonicRenderServiceImpl", "SonicApp has been destroyed");
        }
        return this.mCanvasService.getMonitorData();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public void openPerformanceMonitor() {
        if (this.mSonicAppDestroyed) {
            BdpLogger.i("SonicRenderServiceImpl", "SonicApp has been destroyed");
        }
        this.mCanvasService.openMonitor();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public Chain<Throwable> destroySonicApp() {
        Chain<Throwable> chainExeInJsc = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).exeInJsc("destroySonicApp", new JsEngine.ScopeCallback() { // from class: X.0JSO
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                SonicRenderServiceImpl sonicRenderServiceImpl = this.LIZ;
                if (sonicRenderServiceImpl.mSonicAppDestroyed) {
                    return;
                }
                sonicRenderServiceImpl.mSonicApp.destroy();
                this.LIZ.mSonicAppDestroyed = true;
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(8);
        return chainExeInJsc.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hns
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public void bootstrap(long j) {
        this.mSonicApp.bootstrap(j, getAppContext().getApplicationContext());
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public SonicView createSonicView(boolean z) {
        TextureView textureView = new TextureView(getAppContext().getApplicationContext());
        textureView.setOpaque(false);
        SonicView.Companion.getClass();
        return SonicView.Companion.LIZ(textureView, z);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public Chain<Throwable> registerSonicView(final SonicView sonicView) {
        Intrinsics.checkNotNullParameter(sonicView, "sonicView");
        BdpLogger.i("SonicRenderServiceImpl", "registerSonicView to engine");
        return ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).exeInJsc("registerSonicView to engine", new JsEngine.ScopeCallback() { // from class: X.0JSN
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                this.LIZ.mCanvasService.addView(sonicView);
                BdpLogger.i("SonicRenderServiceImpl", "registerSonicView finish");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SonicRenderServiceImpl(InteractGameContext appContext) {
        boolean zBooleanValue;
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mSonicApp = new SonicApp();
        SonicCanvasService sonicCanvasService = new SonicCanvasService();
        this.mCanvasService = sonicCanvasService;
        this.a = new Object();
        this.b = 5000L;
        this.mSonicApp.registerService(SonicLoaderService.class, new SonicLoaderServiceImpl(appContext));
        this.mSonicApp.registerService(SonicFrameService.class, new SonicLooperFrameService());
        this.mSonicApp.registerService(SonicCanvasService.class, sonicCanvasService);
        this.mSonicApp.registerService(SonicPlayerService.class, new SonicPlayerService() { // from class: X.0wcx
            @Override // com.bytedance.sonic.canvas.video.SonicPlayerService
            public final SonicPlayerService.SonicPlayer createPlayer() {
                return new SonicPlayerImpl();
            }
        });
        this.mSonicApp.registerService(SonicVMWorkerService.class, new SonicVMWorkerService());
        this.mSonicApp.registerService(SonicAudioService.class, new SonicAudioService());
        this.mSonicApp.registerService(SonicAudioLoaderService.class, new SonicAudioLoaderServiceImpl(appContext));
        Boolean bool = this.d;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (SettingsDAO.getInt(getAppContext().getApplicationContext(), 1, Settings.BDP_SONIC_CONFIG, Settings.BdpSonicConfig.ENABLE_SETTINGS_SERVICE) == 1) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            this.d = Boolean.valueOf(zBooleanValue);
        }
        if (zBooleanValue) {
            this.mSonicApp.registerService(SonicSettingsService.class, new SonicSettingsServiceImpl(appContext));
        }
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public Chain<String> getSonicPerfData(long j) {
        boolean z;
        if (getAppContext().isDestroyed()) {
            BdpLogger.i("SonicRenderServiceImpl", "app context is destroyed");
            return Chain.Companion.simple("");
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (this.c == null) {
            JSONObject jSONObject = SettingsDAO.getJSONObject(hostApplication, Settings.BDP_MONITOR_CONFIG);
            if (jSONObject != null && jSONObject.optInt("enable_sonic_monitor", 1) == 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = Boolean.valueOf(!z);
        }
        Boolean bool = this.c;
        if (bool != null && !bool.booleanValue()) {
            BdpLogger.i("SonicRenderServiceImpl", "disable sonic performance collect");
            return Chain.Companion.simple("");
        }
        long jMin = Math.min(Math.max(j, 0L), this.b);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(this.a);
        Chain<N> chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 63));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.delayed(jMin, TimeUnit.MILLISECONDS);
        builder.lifecycleOnlyDestroy(getAppContext());
        chainJoin.postOnTask(builder);
        Chain chainJoin2 = chainJoin.join(new ALambdaS948S0100000_11(this, 64));
        chainJoin2.unlock(this.a);
        return chainJoin2.certain(AFLambdaS473S0000000_11.get$arr$(0));
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService
    public Chain<Bitmap> getSonicViewSnapShot(String viewId, int i, int i2) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Chain<N> chainJoin = Chain.Companion.create().join(new ALambdaS13S1102000_11(this, i, i2, viewId, 0));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(9);
        return chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hnt
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }
}
