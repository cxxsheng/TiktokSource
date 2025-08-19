package com.ss.android.ugc.aweme.pinch.ui;

import X.C0XNL;
import X.C1658270t94;
import X.C1669160tQd;
import X.C1671290tU4;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoBottomBarSettings;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PinchPIPView extends AppCompatImageView {
    public boolean a;
    public boolean b;

    public PinchPIPView() {
        throw null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void onResume() {
        if (this.b) {
            if (C1669160tQd.LIZIZ()) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放已开启");
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放开启失败");
            }
            this.b = false;
        }
    }

    public final void LIZJ(C1658270t94 c1658270t94) {
        Aweme aweme;
        if (c1658270t94 != null) {
            aweme = c1658270t94.LJII;
        } else {
            aweme = null;
        }
        if (C1671290tU4.LJIIIIZZ(aweme)) {
            if (PinchVideoBottomBarSettings.LIZ()) {
                setImageResource(R.drawable.__res_0x7f082e81);
            } else {
                setImageResource(R.drawable.__res_0x7f082e7e);
            }
            this.a = true;
        } else {
            setImageResource(R.drawable.__res_0x7f082e80);
            this.a = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS37S0200000_24(c1658270t94, this, 82));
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.PinchPIPView", "com_ss_android_ugc_aweme_pinch_ui_PinchPIPView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchPIPView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
