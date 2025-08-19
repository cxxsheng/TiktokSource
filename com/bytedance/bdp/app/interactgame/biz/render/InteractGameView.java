package com.bytedance.bdp.app.interactgame.biz.render;

import X.C0XNL;
import X.InterfaceC484320IsF;
import X.InterfaceC484350IsI;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerformanceService;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.interactgame.util.InteractBlankDetector;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.container.IBdpAppView;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.canvas.SonicView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractGameView extends FrameLayout implements IBdpAppView {
    public final BdpAppContext a;
    public boolean b;
    public final SonicView c;
    public final FrameLayout d;
    public InterfaceC484320IsF e;
    public final AbsentValue<Throwable> f;
    public long g;
    public KeyboardDialog h;

    @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
    public final boolean onBackPress() {
        return false;
    }

    public final KeyboardDialog getKeyboardDialog() {
        KeyboardDialog keyboardDialog = this.h;
        if (keyboardDialog != null) {
            return keyboardDialog;
        }
        KeyboardDialog keyboardDialog2 = new KeyboardDialog(this.a);
        this.h = keyboardDialog2;
        keyboardDialog2.LJFF = new InterfaceC484350IsI() { // from class: X.0IsG
            @Override // X.InterfaceC484350IsI
            public final void LIZ() {
            }
        };
        return keyboardDialog2;
    }

    public final Chain<String> getSonicViewId() {
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 61)).map(new ALambdaS948S0100000_11(this, 62));
    }

    public final long getStayDuration() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.g;
        if (1 <= j && j < jElapsedRealtime) {
            return jElapsedRealtime - j;
        }
        return 0L;
    }

    public final String getSonicViewIdOrNull() {
        if (this.f.getValue() != null) {
            return this.c.getId();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sonic view not created yet id:");
        sb.append(this.c.getId());
        BdpLogger.e("InteractGameView", StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
    public final void onPause() {
        BdpLogger.i("InteractGameView", "onPause");
        InteractBlankDetector.LIZIZ(this.a, this, getStayDuration());
        KeyboardDialog keyboardDialog = this.h;
        if (keyboardDialog != null) {
            keyboardDialog.LIZ(null);
        }
        ((InteractPerformanceService) this.a.getService(InteractPerformanceService.class)).cancelReportPerformance();
        ((SonicRenderService) this.a.getService(SonicRenderService.class)).dispatchSonicPause();
        ((GameJsCoreService) this.a.getService(GameJsCoreService.class)).sendAppEnterBackground();
        this.a.dispatchLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
    public final void onResume() {
        BdpLogger.i("InteractGameView", "onResume");
        KeyboardDialog keyboardDialog = this.h;
        if (keyboardDialog != null) {
            keyboardDialog.LIZ(null);
        }
        ((SonicRenderService) this.a.getService(SonicRenderService.class)).dispatchSonicResume();
        ((InteractPerformanceService) this.a.getService(InteractPerformanceService.class)).startReportPerformance();
        ((GameJsCoreService) this.a.getService(GameJsCoreService.class)).sendAppEnterForeground();
        this.a.dispatchLifecycleEvent(Lifecycle.Event.ON_RESUME);
        this.g = SystemClock.elapsedRealtime();
    }

    public final void setCastPreferredFPS(int i) {
        this.c.setCastScreenPreferredFramePerSecond(i);
    }

    public final void setFirstPaintListener(InterfaceC484320IsF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ren.InteractGameView", "com_bytedance_bdp_app_interactgame_biz_render_InteractGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractGameView(InteractGameContext appContext, boolean z) {
        super(appContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = appContext;
        this.b = true;
        this.d = new FrameLayout(getContext());
        this.f = new AbsentValue<>();
        SonicRenderService sonicRenderService = (SonicRenderService) appContext.getService(SonicRenderService.class);
        SonicView sonicViewCreateSonicView = sonicRenderService.createSonicView(z);
        this.c = sonicViewCreateSonicView;
        Chain<Throwable> chainRegisterSonicView = sonicRenderService.registerSonicView(sonicViewCreateSonicView);
        chainRegisterSonicView.trace("register sonicView ready");
        chainRegisterSonicView.map(new ALambdaS948S0100000_11(this, 60)).start();
        sonicViewCreateSonicView.setPaintListener(new Runnable() { // from class: X.0IsE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InteractGameView interactGameView = this.a;
                if (interactGameView.b) {
                    interactGameView.getClass();
                    BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS842S0100000_11(interactGameView, 14));
                    this.a.b = false;
                }
            }
        });
        addView(sonicViewCreateSonicView.getView(), new FrameLayout.LayoutParams(-1, -1));
        if (DebugUtil.debug() || DebugUtil.isLocalTest()) {
            TextView textView = new TextView(appContext.getApplicationContext());
            textView.setText("SonicView");
            textView.setTextColor(-65536);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, DensityUtil.dip2px(appContext.getApplicationContext(), 50.0f));
            layoutParams.gravity = 85;
            addView(textView, layoutParams);
        }
    }
}
