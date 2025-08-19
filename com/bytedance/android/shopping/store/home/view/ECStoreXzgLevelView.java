package com.bytedance.android.shopping.store.home.view;

import X.C048J;
import X.C0DU9;
import X.C0NV7;
import X.C0XNL;
import X.C357840Dtj;
import X.C600780Nab;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.view.ECStoreXzgLevelView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECStoreXzgLevelView extends LinearLayout {
    public final ECDraweeView a;
    public final ECDraweeView b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final TextView e;
    public C600780Nab f;
    public float g;
    public int h;
    public int i;
    public final int j;
    public boolean k;
    public boolean l;

    public final float getCollapse() {
        return this.g;
    }

    public final void setNoLevelViewColor(int i) {
        this.e.setTextColor(i);
    }

    public final void setCollapse(float f) {
        if (this.g != f) {
            this.g = f;
            LIZ(false);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreXzgLevelView", "com_bytedance_android_shopping_store_home_view_ECStoreXzgLevelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStyle(boolean z) {
        if (z) {
            this.e.setTextColor(-1);
            return;
        }
        TextView textView = this.e;
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(companion.getColor(context, R.color.__res_0x7f060854));
    }

    public final void LIZ(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        Integer numLJFF;
        String strLIZIZ;
        if (z) {
            setCollapse(1.0f);
        }
        C600780Nab c600780Nab = this.f;
        String strLIZLLL = null;
        if (c600780Nab != null && c600780Nab.LIZIZ() != null) {
            C600780Nab c600780Nab2 = this.f;
            if (c600780Nab2 != null) {
                strLIZIZ = c600780Nab2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        C600780Nab c600780Nab3 = this.f;
        if (c600780Nab3 != null && c600780Nab3.LIZLLL() != null) {
            C600780Nab c600780Nab4 = this.f;
            if (c600780Nab4 != null) {
                strLIZLLL = c600780Nab4.LIZLLL();
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZLLL);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -15329245;
        }
        this.e.setTextColor(ColorUtils.blendARGB(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, this.g));
        float f = 1;
        this.b.setAlpha(f - this.g);
        this.a.setAlpha(1.0f);
        C600780Nab c600780Nab5 = this.f;
        if (c600780Nab5 != null && (numLJFF = c600780Nab5.LJFF()) != null && numLJFF.intValue() != 0) {
            this.c.setAlpha(f - this.g);
            this.d.setAlpha(this.g);
        } else {
            this.c.setAlpha(1.0f);
            this.d.setAlpha(0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreXzgLevelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        textView.setText(ResourceHelper.Companion.getString(context, R.string.__res_0x7f112967, new Object[0]));
        C048J.LIZJ(textView, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        textView.setGravity(16);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, C0NV7.LIZ(14));
        marginLayoutParams.setMargins(C357840Dtj.LIZIZ(3), 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        textView.setIncludeFontPadding(false);
        C0DU9.LJI(11, textView);
        this.e = textView;
        LinearLayout.inflate(context, R.layout.__res_0x7f0d0ed4, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5ez_res_0x7f0acbc1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5ey_res_0x7f0acbc0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h20);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        setGravity(16);
        this.h = C357840Dtj.LIZIZ(28);
        this.i = C357840Dtj.LIZIZ(58);
        C0NV7.LIZ(16);
        this.j = C0NV7.LIZ(20);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Point pointScreenSize = ECUIExtensionsKt.screenSize(context);
        if (pointScreenSize != null) {
            int i5 = pointScreenSize.x;
            Rect rect = new Rect();
            this.b.getGlobalVisibleRect(rect);
            if (rect.right + ((this.j + C357840Dtj.LIZIZ(1)) * 5) > i5 - (this.h + this.i)) {
                Math.floor((((r5 - rect.right) / 5) - C357840Dtj.LIZIZ(1)) * 0.8d);
                if (!this.k && !this.l) {
                    this.k = true;
                    this.c.setVisibility(4);
                    this.d.setVisibility(4);
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0NaS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Integer numLJFF;
                            ECStoreXzgLevelView eCStoreXzgLevelView = this.a;
                            C600780Nab c600780Nab = eCStoreXzgLevelView.f;
                            if (c600780Nab != null && (numLJFF = c600780Nab.LJFF()) != null) {
                                numLJFF.intValue();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCStoreXzgLevelView.c);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCStoreXzgLevelView.d);
                            this.a.c.setVisibility(0);
                            this.a.d.setVisibility(0);
                            this.a.requestLayout();
                        }
                    });
                }
            }
        }
    }
}
