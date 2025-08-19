package com.ss.android.ugc.aweme.goldbooster.taskpage.bullet;

import X.C0XNL;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TaskPageLoadView extends DmtStatusView implements ILoadingView {
    public Runnable showTask;
    public final int timeoutMs;

    public boolean com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageLoadView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public View getView() {
        return this;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageLoadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final int getTimeoutMs() {
        return this.timeoutMs;
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public void hide() {
        reset();
        Handler handler = getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.showTask);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public void show() {
        showLoading();
        Handler handler = getHandler();
        if (handler != null) {
            handler.postDelayed(this.showTask, this.timeoutMs);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskPageLoadView(Context context, int i) {
        this(context, i, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageLoadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TaskPageLoadView taskPageLoadView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(taskPageLoadView.com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageLoadView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, taskPageLoadView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.bul.TaskPageLoadView", "com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageLoadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskPageLoadView(Context context, int i, AttributeSet attributeSet) {
        this(context, i, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageLoadView(Context context, int i, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.timeoutMs = i;
        this.showTask = new Runnable() { // from class: X.05O8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.showLoading();
            }
        };
        setBuilder(DmtStatusView.Builder.createDefaultBuilder(context));
    }
}
