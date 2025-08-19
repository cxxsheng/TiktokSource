package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C12EX;
import X.C1881240ywh;
import X.C1881280ywl;
import X.C19766412Ff;
import X.InterfaceC1881260ywj;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AdXPlayerNetErrorView extends LinearLayout implements InterfaceC1881260ywj {
    public Map<Integer, View> a;
    public boolean b;

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) {
        Integer numValueOf;
        if (playerEvent != null && (numValueOf = Integer.valueOf(playerEvent.LIZ)) != null && numValueOf.intValue() == 8) {
            this.b = true;
            C1881240ywh.LIZ.LIZIZ(this);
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

    public final void LIZIZ(Runnable runnable) {
        View viewLIZ = LIZ(R.id.r3r);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS16S0200000_2(this, runnable, 302));
        }
        View viewLIZ2 = LIZ(R.id.r3q);
        if (viewLIZ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS74S0100000_37(this, 13));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerNetErrorView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerNetErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerNetErrorView(Context context, AttributeSet attributeSet) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff != null && c19766412Ff.LIZIZ) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01dc, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01dd, this);
        }
        C1881240ywh.LIZ.LIZ(this);
        int iLJII = C12EX.LJII(context);
        View viewLIZ = LIZ(R.id.r3r);
        ViewGroup.LayoutParams layoutParams = viewLIZ != null ? viewLIZ.getLayoutParams() : null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + iLJII, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        View viewLIZ2 = LIZ(R.id.r3r);
        if (viewLIZ2 != null) {
            viewLIZ2.requestLayout();
        }
    }
}
