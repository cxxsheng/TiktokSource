package com.ss.android.ugc.aweme.closefriends.blur;

import X.C0XNL;
import X.C10835045m;
import X.C1401360mSh;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GaussianBlurView extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public C1401360mSh a;
    public int b;
    public SmartImageView c;
    public ViewGroup d;
    public SmartAvatarImageView e;
    public View f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtTextView i;
    public FrameLayout j;
    public DmtTextView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f8911m;

    public final ViewGroup getMaskActionContainerView() {
        return this.d;
    }

    public final SmartImageView getMaskBgView() {
        return this.c;
    }

    public final void setMaskBgView(SmartImageView smartImageView) {
        this.c = smartImageView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.blu2.GaussianBlurView", "com_ss_android_ugc_aweme_closefriends_blur_GaussianBlurView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GaussianBlurView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1006, this, true);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjn);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjh);
        this.e = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjl);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjq);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjs);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjr);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qj4);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x7l);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4e);
        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x7o);
        this.f8911m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3np_res_0x7f0ac084);
        FrameLayout frameLayout = this.j;
        if (frameLayout != null) {
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1557);
            if (frameLayout.getVisibility() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, aCListenerS40S0100000_2);
            }
        }
        DmtTextView dmtTextView = this.f8911m;
        if (dmtTextView != null) {
            ACListenerS40S0100000_2 aCListenerS40S0100000_22 = new ACListenerS40S0100000_2(this, 1558);
            if (dmtTextView.getVisibility() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, aCListenerS40S0100000_22);
            }
        }
        SmartImageView smartImageView = this.c;
        if (smartImageView != null && smartImageView.getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, null);
        }
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            ACListenerS40S0100000_2 aCListenerS40S0100000_23 = new ACListenerS40S0100000_2(this, 1559);
            if (duxTextView.getVisibility() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, aCListenerS40S0100000_23);
            }
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setClipToOutline(true);
        setOutlineProvider(new C10835045m(this.b, getMeasuredWidth(), getMeasuredHeight()));
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setText(getContext().getString(i));
        }
        DmtTextView dmtTextView2 = this.k;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), i2));
        }
        FrameLayout frameLayout = this.j;
        if (frameLayout != null) {
            frameLayout.setBackground(getContext().getDrawable(i3));
        }
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(getContext().getString(i4));
        }
    }
}
