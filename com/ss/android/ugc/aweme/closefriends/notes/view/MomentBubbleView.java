package com.ss.android.ugc.aweme.closefriends.notes.view;

import X.C0XNL;
import X.InterfaceC2207908eA;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MomentBubbleView extends FrameLayout implements InterfaceC2207908eA {
    public final View a;

    @Override // android.view.View
    public final void onFinishInflate() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        super.onFinishInflate();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ti_res_0x7f0ab4d3);
        if (textView != null) {
            textView.setText("有更新");
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9662FF");
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    @Override // X.InterfaceC2207908eA
    public final void LIZIZ(float f) {
        setAlpha(f);
        setScaleX(f);
        setScaleY(f);
    }

    @Override // X.InterfaceC2207908eA
    public final void LIZJ(boolean z) {
        float f;
        float f2;
        setVisibility(0);
        float f3 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        setAlpha(f);
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        setScaleX(f2);
        if (!z) {
            f3 = 1.0f;
        }
        setScaleY(f3);
    }

    @Override // X.InterfaceC2207908eA
    public final void LIZ(boolean z) {
        float f;
        float f2;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        setAlpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        setScaleX(f2);
        if (!z) {
            f3 = 0.0f;
        }
        setScaleY(f3);
        if (!z) {
            setVisibility(8);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.not8.v.MomentBubbleView", "com_ss_android_ugc_aweme_closefriends_notes_view_MomentBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentBubbleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1089, this);
        try {
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mol);
            if (duxImageView != null) {
                duxImageView.setBackgroundResource(R.drawable.__res_0x7f081dc9);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.not8.v.MomentBubbleView", "initBubbleArrowBackground", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }
}
