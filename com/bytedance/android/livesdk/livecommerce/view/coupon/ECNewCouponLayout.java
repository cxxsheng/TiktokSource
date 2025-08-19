package com.bytedance.android.livesdk.livecommerce.view.coupon;

import X.AbstractC562230Luc;
import X.C08NX;
import X.C08NY;
import X.C0OV3;
import X.C0XNL;
import X.C20596715bu;
import X.C560440Lrj;
import X.C562240Lud;
import X.InterfaceC560430Lri;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ECNewCouponLayout extends AbstractC562230Luc {
    public Map<Integer, View> b;
    public final C08NX c;
    public InterfaceC560430Lri d;

    public final void setCouponHandler(InterfaceC560430Lri handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.d = handler;
    }

    @Override // X.AbstractC562230Luc
    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC562230Luc, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.cou.ECNewCouponLayout", "com_bytedance_android_livesdk_livecommerce_view_coupon_ECNewCouponLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC562230Luc
    public final void LIZIZ(final C562240Lud ecuiCoupon) {
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(ecuiCoupon, "ecuiCoupon");
        super.LIZIZ(ecuiCoupon);
        ViewGroup viewGroup = (ViewGroup) LIZ(R.id.gx__res_0x7f0a30cb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        viewGroup.addView(this.c, new FrameLayout.LayoutParams(-1, -1));
        LIZ(R.id.g1p).setAlpha(1.0f);
        C20596715bu c20596715bu = C560440Lrj.LIZ;
        if (ecuiCoupon.LJIIL == 1) {
            this.c.LIZ(getContext().getString(R.string.__res_0x7f1127a5), true);
            SharedPreferences sharedPreferencesLIZIZ = C0OV3.LIZIZ(getContext());
            if (sharedPreferencesLIZIZ == null || TextUtils.isEmpty("ec_coupon_end_guide") || !sharedPreferencesLIZIZ.getBoolean("ec_coupon_end_guide", false)) {
                InterfaceC560430Lri interfaceC560430Lri = this.d;
                if (interfaceC560430Lri != null) {
                    interfaceC560430Lri.Gf(this.c);
                }
                SharedPreferences sharedPreferencesLIZIZ2 = C0OV3.LIZIZ(getContext());
                if (sharedPreferencesLIZIZ2 != null && !TextUtils.isEmpty("ec_coupon_end_guide") && (editorEdit = sharedPreferencesLIZIZ2.edit()) != null) {
                    editorEdit.putBoolean("ec_coupon_end_guide", true);
                    editorEdit.apply();
                }
            }
        } else {
            this.c.setVisibility(0);
            if (ecuiCoupon.LJIIJJI) {
                if (ecuiCoupon.LJIIIZ <= 0) {
                    C08NX c08nx = this.c;
                    c08nx.g = false;
                    c08nx.b.setBackground(null);
                    c08nx.b.setTextColor(c08nx.d);
                    c08nx.b.setText(R.string.__res_0x7f112884);
                    c08nx.b.setTypeface(Typeface.DEFAULT_BOLD);
                    LIZ(R.id.g1p).setAlpha(0.6f);
                } else {
                    this.c.LIZ(getContext().getString(R.string.__res_0x7f11279f), c20596715bu.LJ);
                }
            } else {
                C08NX c08nx2 = this.c;
                c08nx2.g = false;
                c08nx2.b.setBackground(null);
                c08nx2.b.setTextColor(c08nx2.c);
                c08nx2.b.setText(R.string.__res_0x7f1127f4);
                c08nx2.b.setTypeface(Typeface.DEFAULT_BOLD);
                LIZ(R.id.g1p).setAlpha(0.6f);
            }
        }
        this.c.setDistributeCouponButtonAlpha(1.0f);
        if (!ecuiCoupon.LJIIJJI || ecuiCoupon.LJIIIZ == 0) {
            this.c.setDistributeCouponButtonAlpha(0.5f);
        }
        this.c.setDistributeClickListener(new C08NY() { // from class: X.0Lrh
            @Override // X.C08NY
            public final void onClick() {
                InterfaceC560430Lri interfaceC560430Lri2 = this.LIZ.d;
                if (interfaceC560430Lri2 != null) {
                    interfaceC560430Lri2.O9(ecuiCoupon);
                }
                C560440Lrj.LIZ.LIZLLL = ecuiCoupon;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECNewCouponLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        this.c = new C08NX(context);
    }
}
