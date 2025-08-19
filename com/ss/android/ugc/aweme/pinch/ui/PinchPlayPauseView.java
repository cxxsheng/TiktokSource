package com.ss.android.ugc.aweme.pinch.ui;

import X.C0XNL;
import X.C1008903qG;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS0S0210000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PinchPlayPauseView extends AppCompatImageView {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public int b;
    public int c;
    public int d;

    public final boolean getMIsPlaying() {
        return this.a;
    }

    public final int getNewPauseIcon() {
        return this.d;
    }

    public final int getPauseIcon() {
        return this.c;
    }

    public final int getPlayIcon() {
        return this.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LJ() {
        setImageResource(this.d);
        setAccessibilityContentDescription(true);
    }

    public final void LJIIIIZZ() {
        setImageResource(this.c);
        setAccessibilityContentDescription(true);
    }

    public final void setMIsPlaying(boolean z) {
        this.a = z;
    }

    public final void setNewPauseIcon(int i) {
        this.d = i;
    }

    public final void setPauseIcon(int i) {
        this.c = i;
    }

    public final void setPlayIcon(int i) {
        this.b = i;
    }

    public final void LJIIJ(int i) {
        C1008903qG.LIZ(this, this.b, Integer.valueOf(i));
        setAccessibilityContentDescription(false);
    }

    private final void setAccessibilityContentDescription(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = R.string.__res_0x7f112cc6;
        } else {
            i = R.string.__res_0x7f112cca;
        }
        setContentDescription(context.getString(i));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pin.ui.PinchPlayPauseView", "com_ss_android_ugc_aweme_pinch_ui_PinchPlayPauseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinchPlayPauseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(WeakHandler handler, boolean z) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS0S0210000_2(this, z, handler, 16));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        if (PinchLargeFontExperiment.LIZ()) {
            int i = PinchLargeFontExperiment.LIZJ;
            setPadding(i, i, i, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchPlayPauseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = R.drawable.__res_0x7f082e2a;
        this.c = R.drawable.__res_0x7f081e55;
        this.d = R.drawable.__res_0x7f081e56;
    }
}
