package com.bytedance.android.shopping.mall.homepage.card.common;

import X.C0N3B;
import X.C0XNL;
import X.C1442305dy;
import X.C589700Mxp;
import X.InterfaceC589760Mxv;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextView;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import defpackage.v2;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes7.dex */
public final class BottomInfoView extends ConstraintLayout {
    public CommonModel$ModuleDesc a;
    public CommonModel$ModuleDesc b;
    public CommonModel$ModuleDesc c;
    public CommonModel$LayoutStyle d;
    public float e;
    public final SimpleDraweeView f;
    public final TextView g;
    public final Lazy h;
    public final ImageView i;
    public final TextView j;
    public final C0N3B k;
    public final C1442305dy l;

    public static final class Companion {

        public static final class ElementStyle {
            public final CommonModel$ModuleDesc avatarDesc;
            public final CommonModel$LayoutStyle coinIconLayout;
            public final CommonModel$ModuleDesc hotDesc;
            public final CommonModel$CommonColorStyle hotIcon;
            public final CommonModel$ModuleDesc returnRewardDesc;

            public final ElementStyle copy(CommonModel$ModuleDesc commonModel$ModuleDesc, CommonModel$ModuleDesc commonModel$ModuleDesc2, CommonModel$CommonColorStyle commonModel$CommonColorStyle, CommonModel$ModuleDesc commonModel$ModuleDesc3, CommonModel$LayoutStyle commonModel$LayoutStyle) {
                return new ElementStyle(commonModel$ModuleDesc, commonModel$ModuleDesc2, commonModel$CommonColorStyle, commonModel$ModuleDesc3, commonModel$LayoutStyle);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ElementStyle)) {
                    return false;
                }
                ElementStyle elementStyle = (ElementStyle) obj;
                return Intrinsics.areEqual(this.avatarDesc, elementStyle.avatarDesc) && Intrinsics.areEqual(this.hotDesc, elementStyle.hotDesc) && Intrinsics.areEqual(this.hotIcon, elementStyle.hotIcon) && Intrinsics.areEqual(this.returnRewardDesc, elementStyle.returnRewardDesc) && Intrinsics.areEqual(this.coinIconLayout, elementStyle.coinIconLayout);
            }

            public int hashCode() {
                CommonModel$ModuleDesc commonModel$ModuleDesc = this.avatarDesc;
                int iHashCode = (commonModel$ModuleDesc == null ? 0 : commonModel$ModuleDesc.hashCode()) * 31;
                CommonModel$ModuleDesc commonModel$ModuleDesc2 = this.hotDesc;
                int iHashCode2 = (iHashCode + (commonModel$ModuleDesc2 == null ? 0 : commonModel$ModuleDesc2.hashCode())) * 31;
                CommonModel$CommonColorStyle commonModel$CommonColorStyle = this.hotIcon;
                int iHashCode3 = (iHashCode2 + (commonModel$CommonColorStyle == null ? 0 : commonModel$CommonColorStyle.hashCode())) * 31;
                CommonModel$ModuleDesc commonModel$ModuleDesc3 = this.returnRewardDesc;
                int iHashCode4 = (iHashCode3 + (commonModel$ModuleDesc3 == null ? 0 : commonModel$ModuleDesc3.hashCode())) * 31;
                CommonModel$LayoutStyle commonModel$LayoutStyle = this.coinIconLayout;
                return iHashCode4 + (commonModel$LayoutStyle != null ? commonModel$LayoutStyle.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ElementStyle(avatarDesc=");
                sb.append(this.avatarDesc);
                sb.append(", hotDesc=");
                sb.append(this.hotDesc);
                sb.append(", hotIcon=");
                sb.append(this.hotIcon);
                sb.append(", returnRewardDesc=");
                sb.append(this.returnRewardDesc);
                sb.append(", coinIconLayout=");
                sb.append(this.coinIconLayout);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final CommonModel$ModuleDesc getAvatarDesc() {
                return this.avatarDesc;
            }

            public final CommonModel$LayoutStyle getCoinIconLayout() {
                return this.coinIconLayout;
            }

            public final CommonModel$ModuleDesc getHotDesc() {
                return this.hotDesc;
            }

            public final CommonModel$CommonColorStyle getHotIcon() {
                return this.hotIcon;
            }

            public final CommonModel$ModuleDesc getReturnRewardDesc() {
                return this.returnRewardDesc;
            }

            public ElementStyle() {
                this(null, null, null, null, null);
            }

            public ElementStyle(CommonModel$ModuleDesc commonModel$ModuleDesc, CommonModel$ModuleDesc commonModel$ModuleDesc2, CommonModel$CommonColorStyle commonModel$CommonColorStyle, CommonModel$ModuleDesc commonModel$ModuleDesc3, CommonModel$LayoutStyle commonModel$LayoutStyle) {
                this.avatarDesc = commonModel$ModuleDesc;
                this.hotDesc = commonModel$ModuleDesc2;
                this.hotIcon = commonModel$CommonColorStyle;
                this.returnRewardDesc = commonModel$ModuleDesc3;
                this.coinIconLayout = commonModel$LayoutStyle;
            }
        }

        public static final class Experiment {
            public final int coinLabelStyle;
            public final boolean enableDarkModel;
            public final boolean enlargeCover;
            public final boolean showPeopleNewIcon;

            private Object[] getObjects() {
                return new Object[]{Boolean.valueOf(this.enlargeCover), Boolean.valueOf(this.enableDarkModel), Integer.valueOf(this.coinLabelStyle), Boolean.valueOf(this.showPeopleNewIcon)};
            }

            public final Experiment copy(boolean z, boolean z2, int i, boolean z3) {
                return new Experiment(z, z2, i, z3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Experiment) {
                    return CheckNpe.checkEqual(((Experiment) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            public String toString() {
                return CheckNpe.toStringFormat("BottomInfoView$Companion$Experiment:%s,%s,%s,%s", getObjects());
            }

            public final int getCoinLabelStyle() {
                return this.coinLabelStyle;
            }

            public final boolean getEnableDarkModel() {
                return this.enableDarkModel;
            }

            public final boolean getEnlargeCover() {
                return this.enlargeCover;
            }

            public final boolean getShowPeopleNewIcon() {
                return this.showPeopleNewIcon;
            }

            public Experiment() {
                this(false, false, 0, false);
            }

            public Experiment(boolean z, boolean z2, int i, boolean z3) {
                this.enlargeCover = z;
                this.enableDarkModel = z2;
                this.coinLabelStyle = i;
                this.showPeopleNewIcon = z3;
            }
        }
    }

    private final TextView getRecReasonView() {
        return (TextView) this.h.getValue();
    }

    public final void E1() {
        Lazy lazy = BigFontAdapter.LIZ;
        BigFontAdapter.LJ(this.f, 6);
        BigFontAdapter.LIZLLL(this.g);
        BigFontAdapter.LJ(this.i, 6);
        BigFontAdapter.LIZLLL(this.j);
        C0N3B c0n3b = this.k;
        c0n3b.getClass();
        BigFontAdapter.LIZLLL(c0n3b.c);
    }

    public final void setContainerColor(String themeColor) {
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        this.k.setRewardLayoutBackground(themeColor);
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.bot25", "com_bytedance_android_shopping_mall_homepage_card_common_BottomInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Pair D1(String str) {
        Intrinsics.checkNotNullExpressionValue(str.substring(1, 3), "substring(...)");
        String strSubstring = str.substring(3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        CharsKt.checkRadix(16);
        float f = Integer.parseInt(r1, 16) / 255.0f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(strSubstring);
        return new Pair(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb))), Float.valueOf(f));
    }

    private final void setHotIconViewColorAndAlpha(String str) {
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
            try {
                if (str.length() == 9) {
                    Pair pairD1 = D1(str);
                    this.i.setColorFilter(((Number) pairD1.getFirst()).intValue());
                    this.i.setAlpha(((Number) pairD1.getSecond()).floatValue());
                } else {
                    this.i.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    this.i.setAlpha(1.0f);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.bot25", "sehoticvcolandalp", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    public final void setViewScaleSize(float f) {
        CommonModel$LayoutStyle layoutStyle;
        int iIntValue;
        CommonModel$LayoutStyle layoutStyle2;
        int iIntValue2;
        CommonModel$LayoutStyle layoutStyle3;
        float fDoubleValue;
        CommonModel$LayoutStyle layoutStyle4;
        Double radius;
        CommonModel$CusTextStyle textStyle;
        Integer fontSize;
        CommonModel$CusTextStyle textStyle2;
        Integer fontSize2;
        this.e = f;
        SimpleDraweeView simpleDraweeView = this.f;
        CommonModel$ModuleDesc commonModel$ModuleDesc = this.a;
        if (commonModel$ModuleDesc != null) {
            layoutStyle = commonModel$ModuleDesc.getLayoutStyle();
        } else {
            layoutStyle = null;
        }
        ToolsKt.LJJI(simpleDraweeView, f, layoutStyle, Integer.valueOf(C589700Mxp.LIZLLL(16)), Integer.valueOf(C589700Mxp.LIZLLL(16)), null, null, Integer.valueOf(C589700Mxp.LIZLLL(4)), null, false, null, 944);
        TextView textView = this.g;
        CommonModel$ModuleDesc commonModel$ModuleDesc2 = this.a;
        if (commonModel$ModuleDesc2 != null && (textStyle2 = commonModel$ModuleDesc2.getTextStyle()) != null && (fontSize2 = textStyle2.getFontSize()) != null) {
            iIntValue = fontSize2.intValue();
        } else {
            iIntValue = 12;
        }
        textView.setTextSize(1, iIntValue * f);
        ImageView imageView = this.i;
        CommonModel$ModuleDesc commonModel$ModuleDesc3 = this.b;
        if (commonModel$ModuleDesc3 != null) {
            layoutStyle2 = commonModel$ModuleDesc3.getLayoutStyle();
        } else {
            layoutStyle2 = null;
        }
        ToolsKt.LJJI(imageView, f, layoutStyle2, Integer.valueOf(C589700Mxp.LIZLLL(12)), Integer.valueOf(C589700Mxp.LIZLLL(12)), Integer.valueOf(C589700Mxp.LIZLLL(4)), null, Integer.valueOf(C589700Mxp.LIZLLL(3)), null, false, null, 928);
        TextView textView2 = this.j;
        CommonModel$ModuleDesc commonModel$ModuleDesc4 = this.b;
        if (commonModel$ModuleDesc4 != null && (textStyle = commonModel$ModuleDesc4.getTextStyle()) != null && (fontSize = textStyle.getFontSize()) != null) {
            iIntValue2 = fontSize.intValue();
        } else {
            iIntValue2 = 11;
        }
        textView2.setTextSize(1, iIntValue2 * f);
        C0N3B c0n3b = this.k;
        CommonModel$ModuleDesc commonModel$ModuleDesc5 = this.c;
        if (commonModel$ModuleDesc5 != null) {
            layoutStyle3 = commonModel$ModuleDesc5.getLayoutStyle();
        } else {
            layoutStyle3 = null;
        }
        ToolsKt.LJJI(c0n3b, f, layoutStyle3, null, Integer.valueOf(C589700Mxp.LIZLLL(26)), null, Integer.valueOf(C589700Mxp.LIZLLL(8)), null, null, false, null, 980);
        CommonModel$ModuleDesc commonModel$ModuleDesc6 = this.c;
        if (commonModel$ModuleDesc6 != null && (layoutStyle4 = commonModel$ModuleDesc6.getLayoutStyle()) != null && (radius = layoutStyle4.getRadius()) != null) {
            fDoubleValue = (float) radius.doubleValue();
        } else {
            fDoubleValue = 4.0f;
        }
        this.k.setRadius(C589700Mxp.LIZLLL(Float.valueOf(fDoubleValue)) * f);
        this.k.setViewScale(f);
    }

    public BottomInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 1.0f;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        simpleDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView.<init>()");
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(5.0f);
        roundingParamsFromCornersRadius.setRoundAsCircle(true);
        simpleDraweeView.getHierarchy().setRoundingParams(roundingParamsFromCornersRadius);
        simpleDraweeView.getHierarchy().setOverlayImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#05000000")));
        this.f = simpleDraweeView;
        TextView textView = new TextView(getContext());
        textView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView.<init>()");
        ToolsKt.LIZIZ(textView);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setTextSize(1, 12.0f);
        textView.setGravity(8388611);
        this.g = textView;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 275));
        ImageView imageView = new ImageView(getContext());
        imageView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView.<init>()");
        imageView.setImageResource(R.drawable.__res_0x7f085af1);
        this.i = imageView;
        TextView textView2 = new TextView(getContext());
        textView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textView2, "com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView.<init>()");
        textView2.setTextSize(1, 11.0f);
        this.j = textView2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0N3B c0n3b = new C0N3B(context2, null);
        c0n3b.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c0n3b, "com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView.<init>()");
        c0n3b.setRadius(UIUtils.dip2Px(c0n3b.getContext(), 4.0f));
        this.k = c0n3b;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C1442305dy c1442305dy = new C1442305dy(context3);
        c1442305dy.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c1442305dy, "com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView.<init>()");
        c1442305dy.setVisibility(8);
        this.l = c1442305dy;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, C589700Mxp.LIZLLL(26));
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C589700Mxp.LIZLLL(8);
        layoutParams.topToBottom = simpleDraweeView.getId();
        addView(c0n3b, layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(C589700Mxp.LIZLLL(16), C589700Mxp.LIZLLL(16));
        layoutParams2.leftToLeft = 0;
        layoutParams2.topToTop = 0;
        layoutParams2.rightToLeft = textView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = C589700Mxp.LIZLLL(4);
        addView(simpleDraweeView, layoutParams2);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams3.topToTop = simpleDraweeView.getId();
        layoutParams3.bottomToBottom = simpleDraweeView.getId();
        layoutParams3.rightToRight = 0;
        addView(textView2, layoutParams3);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(C589700Mxp.LIZLLL(12), C589700Mxp.LIZLLL(12));
        layoutParams4.topToTop = simpleDraweeView.getId();
        layoutParams4.bottomToBottom = simpleDraweeView.getId();
        layoutParams4.rightToLeft = textView2.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = C589700Mxp.LIZLLL(3);
        layoutParams4.leftToRight = c1442305dy.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = C589700Mxp.LIZLLL(4);
        addView(imageView, layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams5.topToTop = simpleDraweeView.getId();
        layoutParams5.bottomToBottom = simpleDraweeView.getId();
        layoutParams5.rightToLeft = imageView.getId();
        layoutParams5.leftToRight = textView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = C589700Mxp.LIZLLL(4);
        addView(c1442305dy, layoutParams5);
        ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams6.leftToRight = simpleDraweeView.getId();
        layoutParams6.topToTop = simpleDraweeView.getId();
        layoutParams6.bottomToBottom = simpleDraweeView.getId();
        layoutParams6.rightToLeft = c1442305dy.getId();
        addView(textView, layoutParams6);
        TextView recReasonView = getRecReasonView();
        ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams7.topToTop = simpleDraweeView.getId();
        layoutParams7.bottomToBottom = simpleDraweeView.getId();
        layoutParams7.rightToRight = 0;
        addView(recReasonView, layoutParams7);
    }

    public final void H1(CommonModel$Product product, CommonModel$User user, LiveCardModel.Live live, boolean z, Companion.Experiment experiment, Companion.ElementStyle elementStyle) {
        Integer intOrNull;
        String strRelease;
        boolean z2;
        String recReason;
        RoundingParams roundingParams;
        RoundingParams roundingParams2;
        String recReason2;
        String colorLight;
        CommonModel$CusTextStyle textStyle;
        String color;
        CommonModel$CusTextStyle textStyle2;
        String color2;
        InterfaceC589760Mxv iHybridHostAppInfo;
        CommonModel$CusTextStyle textStyle3;
        String color3;
        int iIntValue;
        String str;
        Integer fontWeight;
        String hotNum;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        Intrinsics.checkNotNullParameter(elementStyle, "elementStyle");
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIIIZZ()) {
            this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#333333"));
            setHotIconViewColorAndAlpha("#73161823");
            this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73161823"));
        } else {
            this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3E3E3E"));
            setHotIconViewColorAndAlpha("#57161823");
            this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        }
        this.a = elementStyle.getAvatarDesc();
        this.b = elementStyle.getHotDesc();
        this.c = elementStyle.getReturnRewardDesc();
        this.d = elementStyle.getCoinIconLayout();
        this.f.setImageURI(user.getAvatar());
        this.g.setText(user.getNickname());
        String returnRewardIcon = null;
        if (live != null && (hotNum = live.getHotNum()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(hotNum);
        } else {
            intOrNull = null;
        }
        boolean z3 = true;
        if (intOrNull != null && intOrNull.intValue() != 0) {
            if (intOrNull.intValue() < 10000) {
                strRelease = intOrNull.toString();
            } else {
                DecimalFormat decimalFormat = new DecimalFormat();
                decimalFormat.setMaximumFractionDigits(1);
                decimalFormat.setGroupingSize(0);
                decimalFormat.setRoundingMode(RoundingMode.FLOOR);
                String strSubstring = decimalFormat.format(intOrNull.intValue() / 10000.0d);
                Intrinsics.checkNotNull(strSubstring);
                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, ".0", false, 2, null)) {
                    Intrinsics.checkNotNull(strSubstring);
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append((char) 19975);
                strRelease = StringBuilderCache.release(sb);
            }
        } else {
            strRelease = "";
        }
        if (strRelease.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.i.setVisibility(8);
            this.j.setVisibility(8);
        } else {
            this.i.setVisibility(0);
            this.j.setVisibility(0);
            this.j.setText(strRelease);
        }
        if (product.isReturnRewardContainerVisible$mall_release()) {
            this.k.setVisibility(0);
            C0N3B c0n3b = this.k;
            String rewardDes = product.getRewardText$mall_release();
            CommonModel$ModuleDesc commonModel$ModuleDesc = this.c;
            if (commonModel$ModuleDesc != null) {
                textStyle3 = commonModel$ModuleDesc.getTextStyle();
            } else {
                textStyle3 = null;
            }
            CommonModel$LayoutStyle commonModel$LayoutStyle = this.d;
            CommonData.MarketingData marketingData = product.getMarketingData();
            if (marketingData != null) {
                returnRewardIcon = marketingData.getReturnRewardIcon();
            }
            int coinLabelStyle = experiment.getCoinLabelStyle();
            c0n3b.getClass();
            Intrinsics.checkNotNullParameter(rewardDes, "rewardDes");
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(returnRewardIcon)) {
                C589700Mxp.LJIILJJIL(c0n3b.e);
                c0n3b.e.setImageURI(returnRewardIcon);
            } else {
                C589700Mxp.LJFF(c0n3b.e);
            }
            ProductTextView productTextView = c0n3b.c;
            if (textStyle3 == null || (color3 = textStyle3.getColor()) == null) {
                color3 = "#FFFFFFFF";
            }
            if (textStyle3 != null && (fontWeight = textStyle3.getFontWeight()) != null) {
                iIntValue = fontWeight.intValue();
            } else {
                iIntValue = 400;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (coinLabelStyle > 0) {
                str = "DouyinNumberABC-Medium";
            } else {
                str = null;
            }
            productTextView.LJIJJLI(new ProductTextWithImage.Companion.TextBaseUIParams(rewardDes, new ProductStyle(null, null, color3, null, numValueOf, null, str, null, null, null, null, null, null, null, null, null, 1, null, null, null, null)));
            if (textStyle3 != null) {
                try {
                    String backgroundColor = textStyle3.getBackgroundColor();
                    if (backgroundColor != null) {
                        if (loaderUtils.isNotNullOrEmpty(textStyle3.getBackgroundColorTo())) {
                            ECRoundedLinearLayout eCRoundedLinearLayout = c0n3b.d;
                            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textStyle3.getBackgroundColorTo())});
                            Intrinsics.checkNotNullParameter(eCRoundedLinearLayout, "<this>");
                            eCRoundedLinearLayout.setBackground(gradientDrawable);
                        } else {
                            c0n3b.d.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ret3", "bindReturnRewardInfo", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
            c0n3b.g = textStyle3;
            c0n3b.h = commonModel$LayoutStyle;
            c0n3b.setViewScale(c0n3b.f);
        } else {
            this.k.setVisibility(8);
        }
        if (z) {
            this.l.setVisibility(0);
        } else {
            this.l.setVisibility(8);
            if (live == null) {
                ToolsKt.LJJI(this.g, 0.0f, null, null, null, null, null, 0, null, false, null, 959);
            }
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService == null || (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) == null || !iHybridHostAppInfo.isNightMode()) {
            z3 = false;
        }
        CommonModel$ModuleDesc avatarDesc = elementStyle.getAvatarDesc();
        if (avatarDesc != null && (textStyle2 = avatarDesc.getTextStyle()) != null) {
            if (experiment.getEnableDarkModel() && z3) {
                color2 = textStyle2.getColorDark();
            } else {
                color2 = textStyle2.getColor();
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(color2)) {
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color2));
            }
        }
        CommonModel$ModuleDesc hotDesc = elementStyle.getHotDesc();
        if (hotDesc != null && (textStyle = hotDesc.getTextStyle()) != null) {
            if (experiment.getEnableDarkModel() && z3) {
                color = textStyle.getColorDark();
            } else {
                color = textStyle.getColor();
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(color)) {
                this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            }
        }
        CommonModel$CommonColorStyle hotIcon = elementStyle.getHotIcon();
        if (hotIcon != null) {
            if (experiment.getEnableDarkModel() && z3) {
                colorLight = hotIcon.getColorDark();
            } else {
                colorLight = hotIcon.getColorLight();
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(colorLight)) {
                setHotIconViewColorAndAlpha(colorLight);
            }
        }
        if (experiment.getShowPeopleNewIcon()) {
            this.i.setImageResource(R.drawable.__res_0x7f085af2);
        }
        LoaderUtils loaderUtils2 = LoaderUtils.INSTANCE;
        if (live != null) {
            recReason = live.getRecReason();
        } else {
            recReason = null;
        }
        if (loaderUtils2.isNotNullOrEmpty(recReason)) {
            this.i.setVisibility(8);
            this.j.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = getRecReasonView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams2.leftToRight = this.g.getId();
            layoutParams4.rightToLeft = getRecReasonView().getId();
            if (experiment.getEnlargeCover()) {
                getRecReasonView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = C589700Mxp.LIZLLL(4);
            } else {
                getRecReasonView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A17254"));
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = C589700Mxp.LIZLLL(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams4);
            TextView recReasonView = getRecReasonView();
            if (live != null) {
                recReason2 = live.getRecReason();
            } else {
                recReason2 = null;
            }
            recReasonView.setText(recReason2);
            getRecReasonView().setVisibility(0);
        } else {
            ViewGroup.LayoutParams layoutParams5 = this.g.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            layoutParams6.rightToLeft = this.l.getId();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams6);
            getRecReasonView().setVisibility(8);
        }
        ToolsKt.LJJI(this.f, 0.0f, null, null, null, null, 0, null, null, false, null, 991);
        if (experiment.getEnlargeCover()) {
            GenericDraweeHierarchy hierarchy = this.f.getHierarchy();
            if (hierarchy != null && (roundingParams2 = hierarchy.getRoundingParams()) != null) {
                roundingParams2.setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"), 2.0f);
            }
        } else {
            GenericDraweeHierarchy hierarchy2 = this.f.getHierarchy();
            if (hierarchy2 != null && (roundingParams = hierarchy2.getRoundingParams()) != null) {
                roundingParams.setBorder(0, 0.0f);
            }
        }
        setViewScaleSize(this.e);
    }
}
