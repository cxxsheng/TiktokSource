package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C1881240ywh;
import X.C1881280ywl;
import X.C19766412Ff;
import X.InterfaceC1881260ywj;
import X.RunnableC1898020zNl;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class XPlayerInitMaskView extends RelativeLayout implements InterfaceC1881260ywj {
    public Map<Integer, View> a;
    public final TransmitHandler b;
    public final RunnableC1898020zNl c;

    public final void LIZIZ() {
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff != null) {
            TextView textView = (TextView) LIZ(R.id._5cw_res_0x7f0acb6e);
            if (textView != null) {
                textView.setText(c19766412Ff.LJI);
            }
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) LIZ(R.id._3h_res_0x7f0a04f0);
            if (simpleDraweeView != null) {
                simpleDraweeView.setImageURI(c19766412Ff.LJIIIIZZ);
            }
            LIZ(R.id._3e_res_0x7f0a04ed).setVisibility(0);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.XPlayerInitMaskView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_XPlayerInitMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) {
        Integer numValueOf;
        if (playerEvent != null && (numValueOf = Integer.valueOf(playerEvent.LIZ)) != null) {
            if (numValueOf.intValue() == 8 || numValueOf.intValue() == 286261249 || numValueOf.intValue() == 286261250) {
                C1881240ywh.LIZ.LIZIZ(this);
                setVisibility(8);
                QmiHandler.removeCallbacks2(this.b, this.c);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0zNl] */
    public XPlayerInitMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01d7, this);
        C1881240ywh.LIZ.LIZ(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XPlayerInitMaskView_<init>_mHandler");
        this.b = transmitHandler;
        this.c = new Runnable() { // from class: X.0zNl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.animate().rotation(90.0f).setDuration(300L).start();
                this.a.LIZ(R.id._1kj_res_0x7f0ab368).setVisibility(8);
                this.a.LIZ(R.id.ljd).setVisibility(8);
            }
        };
    }
}
