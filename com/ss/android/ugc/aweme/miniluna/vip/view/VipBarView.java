package com.ss.android.ugc.aweme.miniluna.vip.view;

import X.C08K2;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VipBarView extends FrameLayout implements C08K2 {
    public boolean a;
    public String b;
    public int c;
    public Function0<Unit> d;

    public final Function0<Unit> getOnShowListener() {
        return this.d;
    }

    @Override // android.view.View
    public final String getTag() {
        return this.b;
    }

    public final void setOnShowListener(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setTag(String str) {
        this.b = str;
    }

    public final void LIZIZ(boolean z) {
        int i;
        Function0<Unit> function0;
        if (z) {
            this.a = true;
            i = 8;
        } else {
            this.a = false;
            if (this.c == 0 && (function0 = this.d) != null) {
                function0.invoke();
            }
            i = this.c;
        }
        setVisibility(i);
    }

    @Override // X.C08K2
    public final void LIZ(boolean z) {
        int i;
        Function0<Unit> function0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c = i;
        if (!this.a) {
            int visibility = getVisibility();
            int i2 = this.c;
            if (visibility != i2) {
                setVisibility(i2);
                if (this.c == 0 && (function0 = this.d) != null) {
                    function0.invoke();
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.vip.v.VipBarView", "com_ss_android_ugc_aweme_miniluna_vip_view_VipBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipBarView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2466, this, true);
    }
}
