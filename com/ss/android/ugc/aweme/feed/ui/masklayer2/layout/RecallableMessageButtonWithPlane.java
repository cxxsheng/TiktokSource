package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.C0XNL;
import Y.ACListenerS61S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS5S0203000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RecallableMessageButtonWithPlane extends AbsRecallableMessageButton {
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f10116m;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton
    public int getLayoutId() {
        return R.layout.__res_0x7f0d09a2;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton
    public void setStateDirectly(int i) {
    }

    public final void LIZJ(View view) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS61S0100000_24(this, 84));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS630S0100000_24(this, 16));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.RecallableMessageButtonWithPlane", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_RecallableMessageButtonWithPlane_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                TextView textView = this.f10116m;
                if (textView != null) {
                    AbsRecallableMessageButton.LIZ(0.0f, textView, new ALambdaS5S0203000_24(textView, R.drawable.__res_0x7f081300, R.string.__res_0x7f117380, R.color.__res_0x7f060156, this, 1));
                }
                setMMessageButtonCurrentState(1);
                LIZJ(this.f10116m);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
                return;
            }
            TextView textView2 = this.f10116m;
            if (textView2 != null) {
                AbsRecallableMessageButton.LIZ(0.0f, textView2, new ALambdaS5S0203000_24(textView2, R.drawable.__res_0x7f081300, R.string.__res_0x7f117380, R.color.__res_0x7f060156, this, 1));
            }
            setMMessageButtonCurrentState(1);
            LIZJ(this.f10116m);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
            return;
        }
        View view = this.l;
        if (view != null) {
            AbsRecallableMessageButton.LIZ(1.0f, view, new ALambdaS855S0100000_24(this, 562));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallableMessageButtonWithPlane(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, getLayoutId(), this);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k_7_res_0x7f0a4cd8);
        this.f10116m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k47);
        LIZJ(this);
    }
}
