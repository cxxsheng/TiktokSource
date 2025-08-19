package com.ss.android.ugc.aweme.live.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.TransmitDelegateUtil;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ClickOptimizeLongPressLayout extends LongPressLayout {
    public static final Lazy<Class<?>> B = FeedDescExternalKt.LIZLLL((ClickOptimizeLongPressLayout$Companion$performClickClass$2) new Function0<Class<?>>() { // from class: com.ss.android.ugc.aweme.live.ui.ClickOptimizeLongPressLayout$Companion$performClickClass$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Class<?> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$PerformClick");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ui.ClickOptimizeLongPressLayout$Companion$performClickClass$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Class) objCreateFailure;
        }
    });
    public long A;

    public final long getLastClickPostTime() {
        return this.A;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        this.A = 0L;
        return zPerformClick;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LongPressLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zPush = SceneContextTracker.push(this, "onTouchEvent", "view");
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ui.ClickOptimizeLongPressLayout", "com_ss_android_ugc_aweme_live_ui_ClickOptimizeLongPressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean post(Runnable runnable) {
        if (runnable != null && Intrinsics.areEqual(runnable.getClass(), B.getValue())) {
            this.A = System.currentTimeMillis();
        }
        Runnable delegateAndReturn = runnable;
        delegateAndReturn = runnable;
        if (new SSettingKey<Boolean>() { // from class: X.0Or3
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (runnable != null) {
                if (Intrinsics.areEqual(runnable.getClass(), B.getValue())) {
                    return false;
                }
                delegateAndReturn = TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable));
            }
        } else if (runnable != null) {
            delegateAndReturn = TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable));
        }
        return super.post(delegateAndReturn);
    }

    public ClickOptimizeLongPressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
