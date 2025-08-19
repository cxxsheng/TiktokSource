package com.bytedance.android.shopping.mall.homepage.card.product;

import X.C0N45;
import X.C0XNL;
import X.C850750XIw;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ProductTextView extends C850750XIw {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJJ(ProductStyle uiParams) {
        Intrinsics.checkNotNullParameter(uiParams, "uiParams");
        C0N45.LJII(this, uiParams);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0N45.LJI(layoutParams, uiParams, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    public final void LJIJJLI(ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams) {
        String content;
        if (textBaseUIParams != null && (content = textBaseUIParams.getContent()) != null && content.length() != 0) {
            setVisibility(0);
            setText(textBaseUIParams.getContent());
            ProductStyle style = textBaseUIParams.getStyle();
            if (style != null) {
                LJIL(style);
                LJIJJ(style);
                return;
            }
            return;
        }
        setVisibility(8);
    }

    @Override // X.C850750XIw, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.pro14.ProductTextView", "com_bytedance_android_shopping_mall_homepage_card_product_ProductTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012f A[PHI: r3
      0x012f: PHI (r3v6 android.graphics.Typeface) = (r3v5 android.graphics.Typeface), (r3v9 android.graphics.Typeface) binds: [B:51:0x012d, B:45:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle r14) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.product.ProductTextView.LJIL(com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
