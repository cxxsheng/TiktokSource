package com.ss.android.ugc.aweme.search.components.filter;

import X.C0XNL;
import X.C1285280jRT;
import X.C1285320jRX;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class FilterBoard extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public final Lazy a;
    public final Lazy b;
    public final View c;
    public final float d;
    public final float e;
    public Function0<Unit> f;
    public View.OnClickListener g;
    public String h;
    public boolean i;
    public int j;
    public boolean k;

    public boolean LIZIZ() {
        return this.k;
    }

    public final View getClickHideView() {
        return this.c;
    }

    public final String getContentType() {
        return this.h;
    }

    public final Function0<Unit> getOnClickHideListener() {
        return this.f;
    }

    public final View.OnClickListener getOnHideListener() {
        return this.g;
    }

    public final int getTheme() {
        return this.j;
    }

    public final ViewGroup getContentLayout() {
        return (ViewGroup) this.a.getValue();
    }

    public final View getMaskView() {
        return (View) this.b.getValue();
    }

    public final void setFromCommodity(boolean z) {
        this.i = z;
    }

    public void setFromPhoto(boolean z) {
        this.k = z;
    }

    public final void setOnClickHideListener(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setOnHideListener(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    public final void setTheme(int i) {
        this.j = i;
    }

    public final void setContentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.FilterBoard", "com_ss_android_ugc_aweme_search_components_filter_FilterBoard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        if (this.i && getContentLayout().getChildCount() > 0 && !z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(getContentLayout(), 0).getHeight());
            valueAnimatorOfFloat.setInterpolator(new SpringInterpolator(this.e));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 155));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08GM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a.getContentLayout());
                    this.a.setVisibility(8);
                    View.OnClickListener onHideListener = this.a.getOnHideListener();
                    if (onHideListener != null) {
                        onHideListener.onClick(this.a);
                    }
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.start();
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getContentLayout());
        setVisibility(8);
        View.OnClickListener onClickListener = this.g;
        if (onClickListener == null) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void LIZJ(View contentView) {
        int i;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        if (indexOfChild(getContentLayout()) == -1) {
            addView(getMaskView());
            addView(getContentLayout());
        }
        if (this.i) {
            Context context = getContext();
            if (this.j != 1 && !LIZIZ()) {
                i = R.drawable.__res_0x7f081f3e;
            } else {
                i = R.drawable.__res_0x7f081f3f;
            }
            contentView.setBackground(AppCompatResources.getDrawable(context, i));
        }
        ViewGroup contentLayout = getContentLayout();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(contentLayout);
        contentLayout.addView(contentView);
        contentLayout.addView(this.c);
    }

    public void LIZLLL(float f) {
        setVisibility(0);
        setTranslationY(f);
        if (this.i && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            getMaskView().setVisibility(8);
            float f2 = -f;
            getContentLayout().setTranslationY(f2);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new SpringInterpolator(this.d));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(this, valueAnimatorOfFloat, 24));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08GL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getMaskView().setVisibility(8);
                }
            });
            valueAnimatorOfFloat.setDuration(340L);
            valueAnimatorOfFloat.start();
            return;
        }
        if (this.i) {
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("FileName", "FilterBoard"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com7.fi.FilterBoard", "reportAnimationNotInMainThread", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
            c1285320jRXLIZ.LIZ = "ec_search_animation_not_in_main_thread";
            c1285320jRXLIZ.LIZJ = jSONObject;
            ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
        }
        setBackgroundColor(Color.argb(128, 0, 0, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterBoard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04jn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1223604jn.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1223604jn viewOnClickListenerC1223604jn, View view) {
                String simpleName;
                viewOnClickListenerC1223604jn.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1223604jn.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.FilterBoard$init$1", "com_ss_android_ugc_aweme_search_components_filter_FilterBoard$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 640));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(context, this, 93));
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, -1, 1.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3690));
        this.c = view;
        this.d = 1.366f;
        this.e = 2.366f;
        this.h = "default";
    }
}
