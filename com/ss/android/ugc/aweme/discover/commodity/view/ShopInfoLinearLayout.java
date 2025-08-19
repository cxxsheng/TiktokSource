package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class ShopInfoLinearLayout extends LinearLayout {
    public TextView a;
    public TextView b;
    public TextView c;
    public LinearLayout d;
    public Integer e;

    public final Integer getUiStyle() {
        return this.e;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hrt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hrq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    public final void setUiStyle(Integer num) {
        this.e = num;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.ShopInfoLinearLayout", "com_ss_android_ugc_aweme_discover_commodity_view_ShopInfoLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopInfoLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int measuredWidth;
        Integer num;
        Integer num2;
        TextView textView = this.a;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtTag");
            textView = null;
        }
        boolean z2 = true;
        if (textView.getVisibility() != 8) {
            z = true;
        } else {
            z = false;
        }
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
            textView3 = null;
        }
        textView3.measure(0, 0);
        TextView textView4 = this.b;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
            textView4 = null;
        }
        int measuredWidth2 = textView4.getMeasuredWidth();
        super.onMeasure(i, i2);
        if (z || ((num2 = this.e) != null && num2.intValue() == 1)) {
            TextView textView5 = this.b;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                textView5 = null;
            }
            int measuredWidth3 = textView5.getMeasuredWidth();
            if (measuredWidth3 < measuredWidth2) {
                TextView textView6 = this.c;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtEnterShop");
                    textView6 = null;
                }
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(textView6.getMeasuredWidth() + measuredWidth3, measuredWidth2);
                float[] fArr = {0.0f};
                TextView textView7 = this.b;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                    textView7 = null;
                }
                TextPaint paint = textView7.getPaint();
                TextView textView8 = this.b;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                    textView8 = null;
                }
                CharSequence text = textView8.getText();
                TextView textView9 = this.b;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                    textView9 = null;
                }
                paint.breakText(text, 0, textView9.getText().length(), true, iCoerceAtMost, fArr);
                if (((int) fArr[0]) < measuredWidth2 && (num = this.e) != null && num.intValue() == 1) {
                    TextView textView10 = this.c;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtEnterShop");
                        textView10 = null;
                    }
                    int measuredWidth4 = textView10.getMeasuredWidth() + measuredWidth3;
                    TextView textView11 = this.a;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtTag");
                        textView11 = null;
                    }
                    int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(measuredWidth4 + textView11.getMeasuredWidth(), measuredWidth2);
                    TextView textView12 = this.b;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                        textView12 = null;
                    }
                    TextPaint paint2 = textView12.getPaint();
                    TextView textView13 = this.b;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                        textView13 = null;
                    }
                    CharSequence text2 = textView13.getText();
                    TextView textView14 = this.b;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                        textView14 = null;
                    }
                    paint2.breakText(text2, 0, textView14.getText().length(), true, iCoerceAtMost2, fArr);
                } else {
                    z2 = false;
                }
                int i3 = (int) fArr[0];
                TextView textView15 = this.b;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                    textView15 = null;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                TextView textView16 = this.b;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtShopName");
                    textView16 = null;
                }
                textView15.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(textView16.getMeasuredHeight(), 1073741824));
                if (z2) {
                    TextView textView17 = this.c;
                    if (textView17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtEnterShop");
                        textView17 = null;
                    }
                    measuredWidth3 += textView17.getMeasuredWidth();
                    TextView textView18 = this.a;
                    if (textView18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtTag");
                        textView18 = null;
                    }
                    measuredWidth = textView18.getMeasuredWidth();
                } else {
                    TextView textView19 = this.c;
                    if (textView19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtEnterShop");
                        textView19 = null;
                    }
                    measuredWidth = textView19.getMeasuredWidth();
                }
                setMeasuredDimension(getMeasuredWidth() - ((measuredWidth3 + measuredWidth) - i3), getMeasuredHeight());
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                TextView textView20 = this.c;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtEnterShop");
                    textView20 = null;
                }
                textView20.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                LinearLayout linearLayout = this.d;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterShopLayout");
                    linearLayout = null;
                }
                linearLayout.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                LinearLayout linearLayout2 = this.d;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterShopLayout");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
                if (z2) {
                    TextView textView21 = this.a;
                    if (textView21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtTag");
                    } else {
                        textView2 = textView21;
                    }
                    textView2.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                }
            }
        }
    }
}
