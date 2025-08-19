package com.bytedance.android.shopping.mall.homepage.card.common;

import O.O;
import X.C0N3E;
import X.C0XNL;
import X.C1442305dy;
import X.C585190MqY;
import X.C589700Mxp;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductView extends ConstraintLayout {
    public String a;
    public String b;
    public final SimpleDraweeView c;
    public final View d;
    public final TextView e;
    public final C0N3E f;
    public final TextView g;
    public final ECRoundedLinearLayout h;
    public final C1442305dy i;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.pro155", "com_bytedance_android_shopping_mall_homepage_card_common_ProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setThemeColor(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        this.f.setColorRedValue(colorString);
        try {
            this.h.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.pro155", "sethecol", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("an error occurs when parsing color ", colorString));
        }
    }

    public final void E1(String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        this.b = bizTag;
        this.a = sceneTag;
    }

    public ProductView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "";
        this.b = "";
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        ToolsKt.LIZIZ(simpleDraweeView);
        simpleDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.shopping.mall.homepage.card.common.ProductView.<init>()");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(simpleDraweeView.getContext(), 4.0f));
        gradientDrawable.setStroke((int) UIUtils.dip2Px(simpleDraweeView.getContext(), 0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F1F1F1"));
        simpleDraweeView.setBackground(gradientDrawable);
        ((GenericDraweeHierarchy) simpleDraweeView.getHierarchy()).setRoundingParams(RoundingParams.fromCornersRadius(UIUtils.dip2Px(simpleDraweeView.getContext(), 4.0f)));
        this.c = simpleDraweeView;
        View view = new View(getContext());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A000000"));
        view.setBackground(gradientDrawable2);
        this.d = view;
        TextView textView = new TextView(getContext());
        textView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.shopping.mall.homepage.card.common.ProductView.<init>()");
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        ToolsKt.LIZIZ(textView);
        textView.setMaxLines(1);
        textView.setIncludeFontPadding(false);
        textView.setTextSize(1, 14.0f);
        this.e = textView;
        C0N3E c0n3e = new C0N3E(getContext());
        c0n3e.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c0n3e, "com.bytedance.android.shopping.mall.homepage.card.common.ProductView.<init>()");
        this.f = c0n3e;
        TextView textView2 = new TextView(getContext());
        textView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textView2, "com.bytedance.android.shopping.mall.homepage.card.common.ProductView.<init>()");
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        ToolsKt.LIZIZ(textView2);
        textView2.setMaxLines(1);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 13.0f);
        this.g = textView2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECRoundedLinearLayout eCRoundedLinearLayout = new ECRoundedLinearLayout(context2, null, 6, 0);
        eCRoundedLinearLayout.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCRoundedLinearLayout, "com.bytedance.android.shopping.mall.homepage.card.common.ProductView.<init>()");
        eCRoundedLinearLayout.setRadius(UIUtils.dip2Px(eCRoundedLinearLayout.getContext(), 4.0f));
        eCRoundedLinearLayout.setGravity(17);
        eCRoundedLinearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        this.h = eCRoundedLinearLayout;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C1442305dy c1442305dy = new C1442305dy(context3);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        float f = 4;
        gradientDrawable3.setCornerRadii(new float[]{0.0f, 0.0f, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())});
        gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        c1442305dy.setBackground(gradientDrawable3);
        c1442305dy.setVisibility(8);
        this.i = c1442305dy;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 48.0f), (int) UIUtils.dip2Px(getContext(), 48.0f));
        layoutParams.topToTop = 0;
        layoutParams.leftToLeft = 0;
        layoutParams.setMargins(C589700Mxp.LIZLLL(10), 0, 0, 0);
        addView(simpleDraweeView, layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, 0);
        layoutParams2.topToTop = simpleDraweeView.getId();
        layoutParams2.leftToLeft = simpleDraweeView.getId();
        layoutParams2.rightToRight = simpleDraweeView.getId();
        layoutParams2.bottomToBottom = simpleDraweeView.getId();
        addView(view, layoutParams2);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams3.setMargins(C589700Mxp.LIZLLL(8), C589700Mxp.LIZLLL(3), C589700Mxp.LIZLLL(7), 0);
        layoutParams3.leftToRight = simpleDraweeView.getId();
        layoutParams3.rightToRight = 0;
        layoutParams3.topToTop = simpleDraweeView.getId();
        addView(textView, layoutParams3);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams4.setMargins(C589700Mxp.LIZLLL(8), 0, C589700Mxp.LIZLLL(7), C589700Mxp.LIZLLL(1));
        layoutParams4.leftToRight = simpleDraweeView.getId();
        layoutParams4.rightToRight = 0;
        layoutParams4.bottomToBottom = simpleDraweeView.getId();
        addView(c0n3e, layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, (int) UIUtils.dip2Px(getContext(), 26.0f));
        layoutParams5.leftToLeft = 0;
        layoutParams5.rightToRight = 0;
        layoutParams5.setMargins(C589700Mxp.LIZLLL(10), C589700Mxp.LIZLLL(8), C589700Mxp.LIZLLL(10), 0);
        layoutParams5.topToBottom = simpleDraweeView.getId();
        addView(eCRoundedLinearLayout, layoutParams5);
        ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams6.leftToLeft = simpleDraweeView.getId();
        layoutParams6.bottomToBottom = simpleDraweeView.getId();
        addView(c1442305dy, layoutParams6);
        setPadding(0, C589700Mxp.LIZLLL(8), 0, C589700Mxp.LIZLLL(8));
    }

    public final void D1(CommonModel$Product product, boolean z, boolean z2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        ViewGroup.MarginLayoutParams marginLayoutParams7;
        ViewGroup.MarginLayoutParams marginLayoutParams8;
        Intrinsics.checkNotNullParameter(product, "product");
        if (!C585190MqY.LIZIZ(this.c, product.getCover(), this.b, this.a)) {
            this.c.setImageURI(product.getCover());
        }
        this.e.setText(product.getTitle());
        ToolsKt.LJIL(this, product.getAccessibilityLabel());
        if (product.isReturnRewardContainerVisible$mall_release()) {
            this.h.setVisibility(0);
            this.g.setText(product.getRewardText$mall_release());
        } else {
            this.h.setVisibility(8);
        }
        if (z) {
            setPadding(0, (int) UIUtils.dip2Px(getContext(), 6.0f), 0, (int) UIUtils.dip2Px(getContext(), 6.0f));
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams5 = null;
            }
            if (marginLayoutParams5 != null) {
                marginLayoutParams5.setMargins(C589700Mxp.LIZLLL(6), 0, 0, 0);
                marginLayoutParams5.width = C589700Mxp.LIZLLL(58);
                marginLayoutParams5.height = C589700Mxp.LIZLLL(58);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, marginLayoutParams5);
            }
            ViewGroup.LayoutParams layoutParams2 = this.e.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams8.topMargin = C589700Mxp.LIZLLL(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, marginLayoutParams8);
            }
            ViewGroup.LayoutParams layoutParams3 = this.f.getLayoutParams();
            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams7.bottomMargin = C589700Mxp.LIZLLL(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, marginLayoutParams7);
            }
            this.d.setVisibility(0);
            ViewGroup.LayoutParams layoutParams4 = this.h.getLayoutParams();
            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams6.setMargins(C589700Mxp.LIZLLL(6), C589700Mxp.LIZLLL(6), C589700Mxp.LIZLLL(6), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams6);
            }
        } else {
            setPadding(0, (int) UIUtils.dip2Px(getContext(), 8.0f), 0, (int) UIUtils.dip2Px(getContext(), 8.0f));
            ViewGroup.LayoutParams layoutParams5 = this.c.getLayoutParams();
            if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(C589700Mxp.LIZLLL(10), 0, 0, 0);
                marginLayoutParams.width = C589700Mxp.LIZLLL(48);
                marginLayoutParams.height = C589700Mxp.LIZLLL(48);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, marginLayoutParams);
            }
            ViewGroup.LayoutParams layoutParams6 = this.e.getLayoutParams();
            if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                marginLayoutParams4.topMargin = C589700Mxp.LIZLLL(3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, marginLayoutParams4);
            }
            ViewGroup.LayoutParams layoutParams7 = this.f.getLayoutParams();
            if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                marginLayoutParams3.bottomMargin = C589700Mxp.LIZLLL(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, marginLayoutParams3);
            }
            this.d.setVisibility(8);
            ViewGroup.LayoutParams layoutParams8 = this.h.getLayoutParams();
            if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams8) != null) {
                marginLayoutParams2.setMargins(C589700Mxp.LIZLLL(10), C589700Mxp.LIZLLL(8), C589700Mxp.LIZLLL(10), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams2);
            }
        }
        C0N3E c0n3e = this.f;
        CommonModel$Price price = product.getPrice();
        c0n3e.getClass();
        Intrinsics.checkNotNullParameter(price, "price");
        c0n3e.b.setText(price.getKind());
        TextView textView = c0n3e.c;
        StringBuilder sb = StringBuilderCache.get();
        String strRelease = "";
        sb.append("");
        sb.append(price.getIntegers());
        textView.setText(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(price.getDecimals())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(price.getDecimals());
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!TextUtils.isEmpty(price.getUnit())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(price.getUnit());
            strRelease = StringBuilderCache.release(sb3);
        }
        if (strRelease.length() == 0) {
            c0n3e.d.setVisibility(8);
        } else {
            c0n3e.d.setVisibility(0);
            c0n3e.d.setText(strRelease);
        }
        if (TextUtils.isEmpty(price.getAbove())) {
            c0n3e.e.setVisibility(8);
        } else {
            c0n3e.e.setVisibility(0);
            c0n3e.e.setText(price.getAbove());
        }
        if (TextUtils.isEmpty(price.getLabel())) {
            c0n3e.f.setVisibility(8);
        } else {
            c0n3e.f.setVisibility(0);
            c0n3e.f.setText(price.getLabel());
        }
        if (z) {
            c0n3e.b.setTypeface(Typeface.DEFAULT_BOLD);
            c0n3e.c.setTypeface(Typeface.DEFAULT_BOLD);
            c0n3e.d.setTypeface(Typeface.DEFAULT_BOLD);
            c0n3e.e.setTypeface(Typeface.DEFAULT_BOLD);
            c0n3e.f.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            c0n3e.b.setTypeface(Typeface.DEFAULT);
            c0n3e.c.setTypeface(Typeface.DEFAULT);
            c0n3e.d.setTypeface(Typeface.DEFAULT);
            c0n3e.e.setTypeface(Typeface.DEFAULT);
            c0n3e.f.setTypeface(Typeface.DEFAULT);
        }
        if (z2) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
    }
}
