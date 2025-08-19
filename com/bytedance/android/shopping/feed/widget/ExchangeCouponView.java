package com.bytedance.android.shopping.feed.widget;

import X.C0XNL;
import X.InterfaceC340650DGy;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.Description;
import com.bytedance.android.ec.model.response.anchorv3.ExchangeCoupons;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class ExchangeCouponView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public ExchangeCoupons f;
    public InterfaceC340650DGy g;

    private final TextView getCouponButton() {
        return (TextView) this.e.getValue();
    }

    private final TextView getCouponDesc() {
        return (TextView) this.c.getValue();
    }

    private final TextView getCouponDescPrice() {
        return (TextView) this.d.getValue();
    }

    private final SimpleDraweeView getCouponIcon() {
        return (SimpleDraweeView) this.b.getValue();
    }

    private final LinearLayout getExchangeCouponContainer() {
        return (LinearLayout) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC340650DGy interfaceC340650DGy = this.g;
        if (interfaceC340650DGy != null) {
            interfaceC340650DGy.LIZ();
        }
    }

    public final int[] getColors() {
        List<String> backgroundColor;
        ArrayList arrayList = new ArrayList();
        ExchangeCoupons exchangeCoupons = this.f;
        if (exchangeCoupons != null && (backgroundColor = exchangeCoupons.getBackgroundColor()) != null) {
            for (String str : backgroundColor) {
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(str);
                if (numLIZIZ != null) {
                    arrayList.add(Integer.valueOf(numLIZIZ.intValue()));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ExchangeCouponView", "com_bytedance_android_shopping_feed_widget_ExchangeCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExchangeCouponView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0d23, this);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 581));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 580));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 578));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 579));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 577));
    }

    public final void LIZ(ExchangeCoupons exchangeCoupons, InterfaceC340650DGy interfaceC340650DGy) {
        String text;
        String text2;
        Description button;
        String color;
        Description button2;
        String text3;
        Description subDescription;
        String color2;
        Description subDescription2;
        Description mainMainDescription;
        String color3;
        Description mainMainDescription2;
        ECUrlModel icon;
        Intrinsics.checkNotNullParameter(exchangeCoupons, "exchangeCoupons");
        this.f = exchangeCoupons;
        this.g = interfaceC340650DGy;
        getExchangeCouponContainer().setBackground(DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 370)));
        ExchangeCoupons exchangeCoupons2 = this.f;
        if (exchangeCoupons2 != null && (icon = exchangeCoupons2.getIcon()) != null) {
            if (icon.getHeight() != 0) {
                getCouponIcon().getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (int) (((icon.getWidth() * 1.0f) / icon.getHeight()) * 12), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ECFrescoHelper.bindImage(getCouponIcon(), icon);
        }
        TextView couponDesc = getCouponDesc();
        ExchangeCoupons exchangeCoupons3 = this.f;
        String str = "";
        if (exchangeCoupons3 == null || (mainMainDescription2 = exchangeCoupons3.getMainMainDescription()) == null || (text = mainMainDescription2.getText()) == null) {
            text = "";
        }
        couponDesc.setText(text);
        ExchangeCoupons exchangeCoupons4 = this.f;
        if (exchangeCoupons4 != null && (mainMainDescription = exchangeCoupons4.getMainMainDescription()) != null && (color3 = mainMainDescription.getColor()) != null) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(color3);
            if (numLIZIZ != null) {
                getCouponDesc().setTextColor(numLIZIZ.intValue());
            }
        }
        TextView couponDescPrice = getCouponDescPrice();
        ExchangeCoupons exchangeCoupons5 = this.f;
        if (exchangeCoupons5 == null || (subDescription2 = exchangeCoupons5.getSubDescription()) == null || (text2 = subDescription2.getText()) == null) {
            text2 = "";
        }
        couponDescPrice.setText(text2);
        ExchangeCoupons exchangeCoupons6 = this.f;
        if (exchangeCoupons6 != null && (subDescription = exchangeCoupons6.getSubDescription()) != null && (color2 = subDescription.getColor()) != null) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ2 = ECColorUtils.LIZIZ(color2);
            if (numLIZIZ2 != null) {
                getCouponDescPrice().setTextColor(numLIZIZ2.intValue());
            }
        }
        TextView couponButton = getCouponButton();
        ExchangeCoupons exchangeCoupons7 = this.f;
        if (exchangeCoupons7 != null && (button2 = exchangeCoupons7.getButton()) != null && (text3 = button2.getText()) != null) {
            str = text3;
        }
        couponButton.setText(str);
        ExchangeCoupons exchangeCoupons8 = this.f;
        if (exchangeCoupons8 != null && (button = exchangeCoupons8.getButton()) != null && (color = button.getColor()) != null) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ3 = ECColorUtils.LIZIZ(color);
            if (numLIZIZ3 != null) {
                getCouponButton().setTextColor(numLIZIZ3.intValue());
            }
        }
    }
}
