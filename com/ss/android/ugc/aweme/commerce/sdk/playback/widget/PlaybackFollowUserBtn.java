package com.ss.android.ugc.aweme.commerce.sdk.playback.widget;

import X.C047S;
import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.playback.IExplainPlaybackLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PlaybackFollowUserBtn extends FrameLayout implements InterfaceC1382030lxW {
    public Map<Integer, View> a;
    public boolean b;
    public Function0<Unit> c;
    public IExplainPlaybackLogger d;
    public final FrameLayout e;
    public final TextView f;

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return (LifecycleOwner) context;
    }

    public final void LIZIZ() {
        LIZ(R.id.egl).setVisibility(8);
        ((ImageView) LIZ(R.id.egn)).setVisibility(8);
        LIZ(R.id.egm).setVisibility(0);
    }

    public final void LIZJ() {
        if (this.b) {
            setVisibility(8);
            Function0<Unit> function0 = this.c;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        LIZ(R.id.egm).setVisibility(8);
        LIZ(R.id.egl).setVisibility(8);
        ((ImageView) LIZ(R.id.egn)).setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.08ir
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(8);
                Function0<Unit> function02 = this.a.c;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }, 1000L);
    }

    public final void setHideFollowBtnCallback(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setExplainPlaybackLogger(IExplainPlaybackLogger explainPlaybackLogger) {
        Intrinsics.checkNotNullParameter(explainPlaybackLogger, "explainPlaybackLogger");
        this.d = explainPlaybackLogger;
    }

    @Override // android.view.View, X.InterfaceC1382030lxW
    public void setOnClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.egl), onClickListener);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pla14.w.PlaybackFollowUserBtn", "com_ss_android_ugc_aweme_commerce_sdk_playback_widget_PlaybackFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLittleFollowUserBtn(boolean z) {
        if (!z) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = C047S.LIZ(18);
            layoutParams.width = C047S.LIZ(34);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        }
        this.f.setTextSize(2, 11.0f);
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 4) {
                    LIZIZ();
                    return;
                }
                return;
            }
            LIZJ();
            return;
        }
        this.b = false;
        setVisibility(0);
        LIZ(R.id.egl).setVisibility(0);
        ((ImageView) LIZ(R.id.egn)).setVisibility(8);
        LIZ(R.id.egm).setVisibility(8);
        IExplainPlaybackLogger iExplainPlaybackLogger = this.d;
        if (iExplainPlaybackLogger == null) {
            return;
        }
        iExplainPlaybackLogger.postReplayFollowEventShow();
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
        setFollowStatus(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackFollowUserBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d079c, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ee8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.egl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
