package com.tt.miniapp.debug.remote;

import X.C0XNL;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.view.DraggableLinearLayout;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS12S0111000_35;
import kotlin.jvm.internal.ALambdaS146S0110000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RemoteDebugStatusView extends DraggableLinearLayout implements RemoteDebugManager.Listener {
    public final BdpAppContext mAppContext;
    public final Lazy mRemoteDebugManager$delegate;
    public final Button mRetryButton;
    public final View mRoundView;
    public final TextView mTipTextView;

    public boolean com_tt_miniapp_debug_remote_RemoteDebugStatusView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.view.DraggableLinearLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_debug_remote_RemoteDebugStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final RemoteDebugManager getMRemoteDebugManager() {
        return (RemoteDebugManager) this.mRemoteDebugManager$delegate.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMRemoteDebugManager().register(this);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager.Listener
    public void onConnectSuccess() {
        BdpPool.postMain(new ALambdaS866S0100000_35(this, 413));
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager.Listener
    public void onConnecting() {
        BdpPool.postMain(new ALambdaS866S0100000_35(this, 414));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMRemoteDebugManager().unRegister(this);
    }

    public final void setConnecting() {
        View view = this.mRoundView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-65536);
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(px(Float.valueOf(6.0f)));
        view.setBackground(gradientDrawable);
        this.mTipTextView.setText(getResources().getString(R.string.__res_0x7f115a7e));
    }

    private final int px(Number number) {
        return (int) UIUtils.dip2Px(getContext(), number.floatValue());
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager.Listener
    public void onConnectFailed(boolean z) {
        BdpPool.postMain(new ALambdaS146S0110000_35(this, z, 4));
    }

    public final void setDisconnected(boolean z) {
        int i;
        View view = this.mRoundView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-65536);
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(px(Float.valueOf(6.0f)));
        view.setBackground(gradientDrawable);
        this.mTipTextView.setText(getResources().getString(R.string.__res_0x7f115a7f));
        Button button = this.mRetryButton;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        button.setVisibility(i);
    }

    public final void setConnectRetry(int i) throws Resources.NotFoundException {
        View view = this.mRoundView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-65536);
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(px(Float.valueOf(6.0f)));
        view.setBackground(gradientDrawable);
        TextView textView = this.mTipTextView;
        String string = getResources().getString(R.string.__res_0x7f115a80);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…emote_debug_status_retry)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteDebugStatusView(BdpAppContext mAppContext) throws Resources.NotFoundException {
        super(mAppContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        this.mRemoteDebugManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 412));
        View view = new View(getContext(), null, 0);
        this.mRoundView = view;
        TextView textView = new TextView(getContext());
        Number numberValueOf = Float.valueOf(10.0f);
        textView.setPadding(px(numberValueOf), 0, px(Float.valueOf(15.0f)), 0);
        textView.setTextColor(-1);
        this.mTipTextView = textView;
        Button button = new Button(getContext(), null, 0);
        button.setTextSize(13.0f);
        button.setVisibility(8);
        button.setTextColor(-1);
        button.setText(R.string.__res_0x7f115a7b);
        Number numberValueOf2 = Float.valueOf(8.0f);
        button.setPadding(px(numberValueOf2), px(Float.valueOf(2.0f)), px(numberValueOf2), px(Float.valueOf(3.0f)));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1BAD11"));
        gradientDrawable.setCornerRadius(px(Float.valueOf(5.0f)));
        button.setBackground(gradientDrawable);
        this.mRetryButton = button;
        setOrientation(0);
        setGravity(16);
        setMinimumWidth(px(Float.valueOf(140.0f)));
        setMinimumHeight(px(Float.valueOf(43.0f)));
        int iPx = px(numberValueOf);
        setPadding(iPx, iPx, iPx, iPx);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000"));
        gradientDrawable2.setCornerRadius(px(numberValueOf));
        setBackground(gradientDrawable2);
        addView(view, px(5), px(5));
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
        addView(button, new LinearLayout.LayoutParams(-2, -2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStatusView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_debug_remote_RemoteDebugStatusView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_tt_miniapp_debug_remote_RemoteDebugStatusView$2__onClick$___twin___(View view2) {
                RemoteDebugStatusView.this.getMRemoteDebugManager().retryConnectSocket();
                RemoteDebugStatusView.this.mRetryButton.setVisibility(8);
            }

            public static void com_tt_miniapp_debug_remote_RemoteDebugStatusView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_debug_remote_RemoteDebugStatusView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                    com_tt_miniapp_debug_remote_RemoteDebugStatusView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                }
            }

            public static void com_tt_miniapp_debug_remote_RemoteDebugStatusView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_debug_remote_RemoteDebugStatusView$2__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugStatusView$2", "com_tt_miniapp_debug_remote_RemoteDebugStatusView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (getMRemoteDebugManager().isConnected()) {
            setConnected(getMRemoteDebugManager().getServerType(), getMRemoteDebugManager().getMIsPerformanceTest());
        } else {
            setDisconnected(false);
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager.Listener
    public void onRetryConnect(boolean z, int i) {
        BdpPool.postMain(new ALambdaS12S0111000_35(z, this, i, 1));
    }

    public static boolean com_tt_miniapp_debug_remote_RemoteDebugStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RemoteDebugStatusView remoteDebugStatusView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(remoteDebugStatusView.com_tt_miniapp_debug_remote_RemoteDebugStatusView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, remoteDebugStatusView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugStatusView", "com_tt_miniapp_debug_remote_RemoteDebugStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setConnected(String str, boolean z) throws Resources.NotFoundException {
        View view = this.mRoundView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16711936);
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(px(Float.valueOf(6.0f)));
        view.setBackground(gradientDrawable);
        if (z) {
            this.mTipTextView.setText(getResources().getString(R.string.__res_0x7f115a78));
            return;
        }
        TextView textView = this.mTipTextView;
        String string = getResources().getString(R.string.__res_0x7f115a7d);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…e_debug_status_connected)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
    }
}
