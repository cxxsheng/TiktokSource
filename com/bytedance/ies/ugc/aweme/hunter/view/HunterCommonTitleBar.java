package com.bytedance.ies.ugc.aweme.hunter.view;

import X.C0XNL;
import X.C1EH0;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HunterCommonTitleBar extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final ImageView getBackButton() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final ImageView getCloseButton() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getTitleView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.v.HunterCommonTitleBar", "com_bytedance_ies_ugc_aweme_hunter_view_HunterCommonTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1EH0 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(param.LJIIL, Boolean.TRUE)) {
            setVisibility(8);
        }
        Integer num = param.LJIILIIL;
        if (num != null) {
            setBackgroundColor(num.intValue());
        }
        String str = param.LJIILL;
        if (str != null) {
            getTitleView().setText(str);
        }
        Integer num2 = param.LJIILJJIL;
        if (num2 != null) {
            getTitleView().setTextColor(num2.intValue());
        }
        ImageView backButton = getBackButton();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backButton, new ACListenerS16S0200000_2(backButton, this, 217));
    }

    public final void LIZIZ(C1EH0 c1eh0) {
        String str;
        Integer num;
        Integer num2;
        setVisibility(0);
        if (c1eh0 != null && (num2 = c1eh0.LJIILIIL) != null) {
            setBackgroundColor(num2.intValue());
        }
        TextView titleView = getTitleView();
        if (c1eh0 == null || (str = c1eh0.LJIILL) == null) {
            str = "";
        }
        titleView.setText(str);
        if (c1eh0 != null && (num = c1eh0.LJIILJJIL) != null) {
            getTitleView().setTextColor(num.intValue());
        }
        ImageView backButton = getBackButton();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backButton, new ACListenerS16S0200000_2(backButton, this, 218));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HunterCommonTitleBar(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 156));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 157));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 158));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1620, this, true);
    }
}
