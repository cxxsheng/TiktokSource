package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LAPlayListPlayModeView extends FrameLayout {
    public DuxTextView a;
    public DuxImageView b;
    public View c;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.LAPlayListPlayModeView", "com_ss_android_ugc_aweme_listen_v2_widget_LAPlayListPlayModeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LAPlayListPlayModeView(Context context, AttributeSet attributeSet) {
        DuxTextView duxTextView;
        DuxImageView duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d21c1, this);
        if (viewInflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2wr_res_0x7f0abba0);
        } else {
            duxTextView = null;
        }
        this.a = duxTextView;
        if (viewInflate != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nbe);
        } else {
            duxImageView = null;
        }
        this.b = duxImageView;
        if (viewInflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p_s_res_0x7f0a6c50);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            ListenAwemeCommonExtKt.LJI(duxTextView2, null, null);
        }
        DuxImageView duxImageView2 = this.b;
        if (duxImageView2 != null) {
            ListenAwemeCommonExtKt.LJ(duxImageView2, null, null, null);
        }
    }
}
