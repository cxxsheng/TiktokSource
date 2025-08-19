package com.bytedance.android.shopping.anchorv4.productlist.widget;

import X.C04FT;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductItemView extends C04FT {
    public static final int h = C357840Dtj.LIZ(64);
    public PriceView g;

    public final PriceView getTvPrice() {
        return this.g;
    }

    public final void setIsSelected(boolean z) {
        setEnableBorder(z);
        setHighlight(z);
    }

    public final void setTvPrice(PriceView priceView) {
        Intrinsics.checkNotNullParameter(priceView, "<set-?>");
        this.g = priceView;
    }

    @Override // X.C04FT, com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.w.ProductItemView", "com_bytedance_android_shopping_anchorv4_productlist_widget_ProductItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductItemView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        PriceView priceView = new PriceView(context, null, 0, 0);
        this.g = priceView;
        priceView.updatePrice(AFLambdaS353S0000000_1.get$arr$(20));
        priceView.setGravity(17);
        priceView.setMaxLines(1);
        priceView.setEllipsize(TextUtils.TruncateAt.END);
        priceView.setTextColor(-50350);
        priceView.setTypeface(priceView.getTypeface(), 1);
        priceView.setPadding(C357840Dtj.LIZ(3), 0, C357840Dtj.LIZ(3), 0);
        int i = h;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, C357840Dtj.LIZ(20));
        layoutParams.topMargin = i;
        addView(priceView, layoutParams);
    }
}
