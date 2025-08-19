package com.bytedance.ott.sourceui.api.plugin.view;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class CastSourcePluginLoadingView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public final View contentView;
    public final ICastSourceUIDepend depend;
    public final View errorStatusView;
    public ObjectAnimator loadingAnimator;
    public final View loadingStatusIv;
    public final View loadingStatusView;
    public boolean logPageShow;
    public Function0<Unit> onBackClick;
    public Function0<Unit> onRetryClick;
    public final Runnable retryRunnable;
    public final View retryTv;

    public static final class Companion {
    }

    public boolean com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Function0<Unit> getOnBackClick() {
        return this.onBackClick;
    }

    public final Function0<Unit> getOnRetryClick() {
        return this.onRetryClick;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.loadingAnimator.cancel();
        TimonTransmit.android_view_View_removeCallbacks(this, this.retryRunnable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        if (!this.logPageShow) {
            this.logPageShow = true;
            CastSourceUIApiAppLogEvent.INSTANCE.sendPluginPageShow(this.depend, false);
        }
    }

    public final void setOnBackClick(Function0<Unit> function0) {
        this.onBackClick = function0;
    }

    public final void setOnRetryClick(Function0<Unit> function0) {
        this.onRetryClick = function0;
    }

    public CastSourcePluginLoadingView(Context context) {
        this(context, null, 0, null);
    }

    public final void updateViewStatus(int i) {
        if (i != 1) {
            if (i == 2) {
                this.loadingStatusView.setVisibility(8);
                this.errorStatusView.setVisibility(0);
                if (this.loadingAnimator.isRunning()) {
                    this.loadingAnimator.cancel();
                    return;
                }
                return;
            }
            return;
        }
        this.loadingStatusView.setVisibility(0);
        this.errorStatusView.setVisibility(8);
        if (this.loadingAnimator.isRunning()) {
            return;
        }
        this.loadingAnimator.start();
    }

    public CastSourcePluginLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
    }

    public static boolean com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CastSourcePluginLoadingView castSourcePluginLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(castSourcePluginLoadingView.com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, castSourcePluginLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.CastSourcePluginLoadingView", "com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
    }

    public CastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i, ICastSourceUIDepend iCastSourceUIDepend) throws Throwable {
        super(context, attributeSet, i);
        this.depend = iCastSourceUIDepend;
        this.onBackClick = AFLambdaS346S0000000_48.get$arr$(25);
        this.onRetryClick = AFLambdaS346S0000000_48.get$arr$(26);
        this.retryRunnable = new Runnable() { // from class: com.bytedance.ott.sourceui.api.plugin.view.CastSourcePluginLoadingView$retryRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.getOnRetryClick().invoke();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3584, this, true);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "LayoutInflater.from(cont…ugin_loading, this, true)");
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mf2);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "contentView.findViewById(R.id.loading_status_view)");
        this.loadingStatusView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pyr);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "contentView.findViewById(R.id.loading_status_iv)");
        this.loadingStatusIv = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hv0);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "contentView.findViewById(R.id.error_status_view)");
        this.errorStatusView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v6x);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "contentView.findViewById(R.id.retry_tv)");
        this.retryTv = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.loadingAnimator = objectAnimatorOfFloat;
        updateViewStatus(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: com.bytedance.ott.sourceui.api.plugin.view.CastSourcePluginLoadingView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2__onClick$___twin___(View view) {
                CastSourcePluginLoadingView.this.updateViewStatus(1);
                CastSourcePluginLoadingView castSourcePluginLoadingView = CastSourcePluginLoadingView.this;
                TimonTransmit.android_view_View_postDelayed(castSourcePluginLoadingView, castSourcePluginLoadingView.retryRunnable, 1000L);
            }

            public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.CastSourcePluginLoadingView$2", "com_bytedance_ott_sourceui_api_plugin_view_CastSourcePluginLoadingView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
