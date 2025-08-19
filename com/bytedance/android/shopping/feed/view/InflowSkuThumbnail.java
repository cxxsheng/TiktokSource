package com.bytedance.android.shopping.feed.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class InflowSkuThumbnail extends FrameLayout {
    public SpecDetail a;
    public final ECDraweeView b;
    public final String c;
    public final String d;
    public final String e;
    public final Drawable f;
    public final Lazy g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InflowSkuThumbnail(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ECDraweeView getImageView() {
        return this.b;
    }

    public final SpecDetail getSpecDetail() {
        return this.a;
    }

    private final View getMaskView() {
        return (View) this.g.getValue();
    }

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        View view = this.b;
        float f = 42;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 17;
        addView(view, layoutParams);
        LIZIZ(this.b, this.c, 1);
        View maskView = getMaskView();
        float f2 = 44;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.gravity = 17;
        addView(maskView, layoutParams2);
        getMaskView().setVisibility(4);
    }

    public final void setSpecDetail(SpecDetail specDetail) {
        this.a = specDetail;
    }

    public final void LIZJ(boolean z) {
        if (z) {
            LIZIZ(this.b, this.d, 2);
            ExtensionsKt.visible(getMaskView());
        } else {
            LIZIZ(this.b, this.c, 1);
            getMaskView().setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowSkuThumbnail", "com_bytedance_android_shopping_feed_view_InflowSkuThumbnail_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InflowSkuThumbnail(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        eCDraweeView.setCornerRadius(eCDraweeView.getDp(8));
        this.b = eCDraweeView;
        this.c = "#05161823";
        this.d = "#ffffff";
        this.e = "#161823";
        this.f = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 357));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(context, this, 105));
    }

    public static void LIZIZ(ECDraweeView eCDraweeView, String str, int i) {
        Object objCreateFailure;
        int iIntValue;
        Intrinsics.checkNotNullParameter(eCDraweeView, "<this>");
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(eCDraweeView.getDp(8));
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ext5.col65", "asint3col", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        roundingParams.setBorder(iIntValue, eCDraweeView.getDp(Integer.valueOf(i)));
        eCDraweeView.getHierarchy().setRoundingParams(roundingParams);
    }
}
