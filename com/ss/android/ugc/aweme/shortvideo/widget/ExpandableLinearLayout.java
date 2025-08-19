package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0XNL;
import X.InterfaceC759470Tjy;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ExpandableLinearLayout extends LinearLayout implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public ValueAnimator g;
    public final ArgbEvaluator h;
    public InterfaceC759470Tjy i;
    public final int j;
    public boolean k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getBackgroundColor() {
        return this.j;
    }

    public final InterfaceC759470Tjy getExpandListener() {
        return this.i;
    }

    public final int getFinalHeight() {
        return this.f;
    }

    public final int getFinalWidth() {
        return this.e;
    }

    public final int getInitHeight() {
        return this.b;
    }

    public final int getScaleHeight() {
        return Math.abs(this.f - this.b);
    }

    public final void setExpandListener(InterfaceC759470Tjy interfaceC759470Tjy) {
        this.i = interfaceC759470Tjy;
    }

    public final void setFinalHeight(int i) {
        this.f = i;
    }

    public final void setFinalWidth(int i) {
        this.e = i;
    }

    public final void setInitHeight(int i) {
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.ExpandableLinearLayout", "com_ss_android_ugc_aweme_shortvideo_widget_ExpandableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        PointF pointF;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object objEvaluate = this.h.evaluate(animation.getAnimatedFraction(), 0, Integer.valueOf(this.j));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objEvaluate).intValue();
        InterfaceC759470Tjy interfaceC759470Tjy = this.i;
        if (interfaceC759470Tjy != null) {
            interfaceC759470Tjy.LIZIZ(iIntValue);
        }
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof PointF) && (pointF = (PointF) animatedValue) != null) {
            this.c = (int) pointF.x;
            this.d = (int) pointF.y;
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.c != -1 && this.d != -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.c, View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(this.d, View.MeasureSpec.getMode(i2)));
            return;
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExpandableLinearLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.h = new ArgbEvaluator();
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061bd2);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Tjt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ExpandableLinearLayout expandableLinearLayout = this.a;
                expandableLinearLayout.a = expandableLinearLayout.getMeasuredWidth();
                ExpandableLinearLayout expandableLinearLayout2 = this.a;
                expandableLinearLayout2.setInitHeight(expandableLinearLayout2.getMeasuredHeight());
            }
        });
        if (!PublishVideoTitleExperiment.INSTANCE.isOpen()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04i8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1213304i8.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1213304i8 viewOnClickListenerC1213304i8, View view) {
                    String simpleName;
                    viewOnClickListenerC1213304i8.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1213304i8.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.ExpandableLinearLayout$2", "com_ss_android_ugc_aweme_shortvideo_widget_ExpandableLinearLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
