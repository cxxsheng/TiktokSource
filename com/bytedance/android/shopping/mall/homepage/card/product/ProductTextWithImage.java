package com.bytedance.android.shopping.mall.homepage.card.product;

import X.C0N3H;
import X.C0N45;
import X.C0XNL;
import X.C2190308bK;
import X.InterfaceC591390N1i;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductTextWithImage extends ProductTextView {
    public static final /* synthetic */ int l = 0;
    public Bitmap h;
    public Bitmap i;
    public boolean j;
    public boolean k;

    public static final class Companion {

        public static final class TagUIParams {

            @SerializedName("client_style")
            public final ProductStyle style;

            @SerializedName("url")
            public final String url;

            public final TagUIParams copy(String str, ProductStyle productStyle) {
                return new TagUIParams(str, productStyle);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TagUIParams)) {
                    return false;
                }
                TagUIParams tagUIParams = (TagUIParams) obj;
                return Intrinsics.areEqual(this.url, tagUIParams.url) && Intrinsics.areEqual(this.style, tagUIParams.style);
            }

            public int hashCode() {
                String str = this.url;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                ProductStyle productStyle = this.style;
                return iHashCode + (productStyle != null ? productStyle.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TagUIParams(url=");
                sb.append(this.url);
                sb.append(", style=");
                sb.append(this.style);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final ProductStyle getStyle() {
                return this.style;
            }

            public final String getUrl() {
                return this.url;
            }

            public TagUIParams() {
                this(null, null);
            }

            public TagUIParams(String str, ProductStyle productStyle) {
                this.url = str;
                this.style = productStyle;
            }
        }

        public static final class TextBaseUIParams {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final String content;

            @SerializedName("client_style")
            public final ProductStyle style;

            public final TextBaseUIParams copy(String str, ProductStyle productStyle) {
                return new TextBaseUIParams(str, productStyle);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TextBaseUIParams)) {
                    return false;
                }
                TextBaseUIParams textBaseUIParams = (TextBaseUIParams) obj;
                return Intrinsics.areEqual(this.content, textBaseUIParams.content) && Intrinsics.areEqual(this.style, textBaseUIParams.style);
            }

            public int hashCode() {
                String str = this.content;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                ProductStyle productStyle = this.style;
                return iHashCode + (productStyle != null ? productStyle.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TextBaseUIParams(content=");
                sb.append(this.content);
                sb.append(", style=");
                sb.append(this.style);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getContent() {
                return this.content;
            }

            public final ProductStyle getStyle() {
                return this.style;
            }

            public TextBaseUIParams() {
                this(null, null);
            }

            public TextBaseUIParams(String str, ProductStyle productStyle) {
                this.content = str;
                this.style = productStyle;
            }
        }

        public static final class TextWithIconConfig {
            public final Context context;
            public final InterfaceC591390N1i imageLoad;
            public final UIConfig uiParams;

            private Object[] getObjects() {
                return new Object[]{this.context, this.uiParams, this.imageLoad};
            }

            public final TextWithIconConfig copy(Context context, UIConfig uiParams, InterfaceC591390N1i imageLoad) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uiParams, "uiParams");
                Intrinsics.checkNotNullParameter(imageLoad, "imageLoad");
                return new TextWithIconConfig(context, uiParams, imageLoad);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof TextWithIconConfig) {
                    return CheckNpe.checkEqual(((TextWithIconConfig) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            public String toString() {
                return CheckNpe.toStringFormat("ProductTextWithImage$Companion$TextWithIconConfig:%s,%s,%s", getObjects());
            }

            public final Context getContext() {
                return this.context;
            }

            public final InterfaceC591390N1i getImageLoad() {
                return this.imageLoad;
            }

            public final UIConfig getUiParams() {
                return this.uiParams;
            }

            public TextWithIconConfig(Context context, UIConfig uiParams, InterfaceC591390N1i imageLoad) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uiParams, "uiParams");
                Intrinsics.checkNotNullParameter(imageLoad, "imageLoad");
                this.context = context;
                this.uiParams = uiParams;
                this.imageLoad = imageLoad;
            }
        }

        public static class UIConfig implements Serializable {

            @SerializedName("style")
            public final ProductStyle componentStyle;

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final TextBaseUIParams content;

            @SerializedName("icon_left")
            public final TagUIParams iconLeft;

            @SerializedName("icon_right")
            public final TagUIParams iconRight;

            public final ProductStyle getComponentStyle() {
                return this.componentStyle;
            }

            public final TextBaseUIParams getContent() {
                return this.content;
            }

            public final TagUIParams getIconLeft() {
                return this.iconLeft;
            }

            public final TagUIParams getIconRight() {
                return this.iconRight;
            }

            public UIConfig() {
                this(null, null, null, null);
            }

            public UIConfig(TextBaseUIParams textBaseUIParams, TagUIParams tagUIParams, TagUIParams tagUIParams2, ProductStyle productStyle) {
                this.content = textBaseUIParams;
                this.iconLeft = tagUIParams;
                this.iconRight = tagUIParams2;
                this.componentStyle = productStyle;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductTextWithImage(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.product.ProductTextView, X.C850750XIw, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.pro14.ProductTextWithImage", "com_bytedance_android_shopping_mall_homepage_card_product_ProductTextWithImage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJI(Companion.TextWithIconConfig textWithIconConfig) {
        String content;
        ProductStyle style;
        ProductStyle style2;
        ProductStyle style3;
        Float marginLeft;
        ProductStyle style4;
        CharSequence content2;
        if (this.k && this.j) {
            if (this.h == null && this.i == null) {
                Companion.TextBaseUIParams content3 = textWithIconConfig.getUiParams().getContent();
                if (content3 != null && (content2 = content3.getContent()) != null) {
                    setText(content2);
                }
                Companion.UIConfig uiParams = textWithIconConfig.getUiParams();
                Companion.TextBaseUIParams content4 = uiParams.getContent();
                if (content4 != null && (style4 = content4.getStyle()) != null) {
                    LJIL(style4);
                }
                ProductStyle componentStyle = uiParams.getComponentStyle();
                if (componentStyle != null) {
                    LJIJJ(componentStyle);
                    return;
                }
                return;
            }
            Companion.TextBaseUIParams content5 = textWithIconConfig.getUiParams().getContent();
            if (content5 != null && (content = content5.getContent()) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
                if (this.h != null) {
                    spannableStringBuilder.insert(0, (CharSequence) " ");
                }
                if (this.i != null) {
                    spannableStringBuilder.insert(spannableStringBuilder.length(), (CharSequence) " ");
                }
                Bitmap bitmap = this.h;
                Float marginRight = null;
                if (bitmap != null) {
                    ArrayList arrayList = new ArrayList();
                    Companion.TagUIParams iconLeft = textWithIconConfig.getUiParams().getIconLeft();
                    if (iconLeft != null && (style3 = iconLeft.getStyle()) != null) {
                        ConcurrentHashMap<String, C0N3H> concurrentHashMap = C0N45.LIZ;
                        Float marginLeft2 = style3.getMarginLeft();
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        arrayList.add(Integer.valueOf(C0N45.LIZIZ(context, marginLeft2)));
                        Float marginTop = style3.getMarginTop();
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        arrayList.add(Integer.valueOf(C0N45.LIZIZ(context2, marginTop)));
                        Float marginRight2 = style3.getMarginRight();
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        int iLIZIZ = C0N45.LIZIZ(context3, marginRight2);
                        ProductStyle style5 = textWithIconConfig.getUiParams().getContent().getStyle();
                        if (style5 != null) {
                            marginLeft = style5.getMarginLeft();
                        } else {
                            marginLeft = null;
                        }
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        arrayList.add(Integer.valueOf(iLIZIZ + C0N45.LIZIZ(context4, marginLeft)));
                        Float marginBottom = style3.getMarginBottom();
                        Context context5 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        arrayList.add(Integer.valueOf(C0N45.LIZIZ(context5, marginBottom)));
                    }
                    Context context6 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    final C2190308bK c2190308bK = new C2190308bK(context6, bitmap, arrayList);
                    spannableStringBuilder.setSpan(new ImageSpan(c2190308bK) { // from class: X.08bJ
                        public static final /* synthetic */ int b = 0;
                        public final C2190308bK a;

                        {
                            super(c2190308bK.LIZ, c2190308bK.LIZIZ, 2);
                            this.a = c2190308bK;
                        }

                        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                            int size;
                            Integer num;
                            int iIntValue;
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            Drawable drawable = getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                            Rect bounds = drawable.getBounds();
                            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                            int iIntValue2 = 0;
                            Integer num2 = 0;
                            if (fontMetricsInt != null) {
                                int i3 = -bounds.bottom;
                                fontMetricsInt.ascent = i3;
                                fontMetricsInt.descent = 0;
                                fontMetricsInt.top = i3;
                                fontMetricsInt.bottom = 0;
                            }
                            List<Integer> list = this.a.LIZJ;
                            if (list != null) {
                                size = list.size();
                            } else {
                                size = 0;
                            }
                            if (size > 0) {
                                List<Integer> list2 = this.a.LIZJ;
                                if (list2 != null) {
                                    num = list2.get(0);
                                } else {
                                    num = null;
                                }
                            } else {
                                num = num2;
                            }
                            List<Integer> list3 = this.a.LIZJ;
                            if (list3 != null && list3.size() > 2) {
                                List<Integer> list4 = this.a.LIZJ;
                                num2 = list4 != null ? list4.get(2) : null;
                            }
                            int i4 = bounds.right;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            int i5 = i4 + iIntValue;
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            }
                            return i5 + iIntValue2;
                        }

                        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                            Integer num;
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            Drawable drawable = getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                            canvas.save();
                            int i6 = i5 - drawable.getBounds().bottom;
                            int i7 = ((ImageSpan) this).mVerticalAlignment;
                            if (i7 == 1) {
                                i6 -= paint.getFontMetricsInt().descent;
                            } else if (i7 == 2) {
                                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                                i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
                            }
                            List<Integer> list = this.a.LIZJ;
                            int iIntValue = 0;
                            if (list != null && list.size() > 0) {
                                List<Integer> list2 = this.a.LIZJ;
                                if (list2 != null) {
                                    num = list2.get(0);
                                }
                                canvas.translate(f + iIntValue, i6);
                                drawable.draw(canvas);
                                canvas.restore();
                            }
                            num = 0;
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            canvas.translate(f + iIntValue, i6);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }, 0, 1, 33);
                }
                Bitmap bitmap2 = this.i;
                if (bitmap2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Companion.TagUIParams iconRight = textWithIconConfig.getUiParams().getIconRight();
                    if (iconRight != null && (style2 = iconRight.getStyle()) != null) {
                        ConcurrentHashMap<String, C0N3H> concurrentHashMap2 = C0N45.LIZ;
                        Float marginLeft3 = style2.getMarginLeft();
                        Context context7 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        int iLIZIZ2 = C0N45.LIZIZ(context7, marginLeft3);
                        ProductStyle style6 = textWithIconConfig.getUiParams().getContent().getStyle();
                        if (style6 != null) {
                            marginRight = style6.getMarginRight();
                        }
                        Context context8 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                        arrayList2.add(Integer.valueOf(iLIZIZ2 + C0N45.LIZIZ(context8, marginRight)));
                        Float marginTop2 = style2.getMarginTop();
                        Context context9 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                        arrayList2.add(Integer.valueOf(C0N45.LIZIZ(context9, marginTop2)));
                        Float marginRight3 = style2.getMarginRight();
                        Context context10 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                        arrayList2.add(Integer.valueOf(C0N45.LIZIZ(context10, marginRight3)));
                        Float marginBottom2 = style2.getMarginBottom();
                        Context context11 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                        arrayList2.add(Integer.valueOf(C0N45.LIZIZ(context11, marginBottom2)));
                    }
                    Context context12 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                    final C2190308bK c2190308bK2 = new C2190308bK(context12, bitmap2, arrayList2);
                    spannableStringBuilder.setSpan(new ImageSpan(c2190308bK2) { // from class: X.08bJ
                        public static final /* synthetic */ int b = 0;
                        public final C2190308bK a;

                        {
                            super(c2190308bK2.LIZ, c2190308bK2.LIZIZ, 2);
                            this.a = c2190308bK2;
                        }

                        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                            int size;
                            Integer num;
                            int iIntValue;
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            Drawable drawable = getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                            Rect bounds = drawable.getBounds();
                            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                            int iIntValue2 = 0;
                            Integer num2 = 0;
                            if (fontMetricsInt != null) {
                                int i3 = -bounds.bottom;
                                fontMetricsInt.ascent = i3;
                                fontMetricsInt.descent = 0;
                                fontMetricsInt.top = i3;
                                fontMetricsInt.bottom = 0;
                            }
                            List<Integer> list = this.a.LIZJ;
                            if (list != null) {
                                size = list.size();
                            } else {
                                size = 0;
                            }
                            if (size > 0) {
                                List<Integer> list2 = this.a.LIZJ;
                                if (list2 != null) {
                                    num = list2.get(0);
                                } else {
                                    num = null;
                                }
                            } else {
                                num = num2;
                            }
                            List<Integer> list3 = this.a.LIZJ;
                            if (list3 != null && list3.size() > 2) {
                                List<Integer> list4 = this.a.LIZJ;
                                num2 = list4 != null ? list4.get(2) : null;
                            }
                            int i4 = bounds.right;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            int i5 = i4 + iIntValue;
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            }
                            return i5 + iIntValue2;
                        }

                        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                            Integer num;
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            Drawable drawable = getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                            canvas.save();
                            int i6 = i5 - drawable.getBounds().bottom;
                            int i7 = ((ImageSpan) this).mVerticalAlignment;
                            if (i7 == 1) {
                                i6 -= paint.getFontMetricsInt().descent;
                            } else if (i7 == 2) {
                                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                                i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
                            }
                            List<Integer> list = this.a.LIZJ;
                            int iIntValue = 0;
                            if (list != null && list.size() > 0) {
                                List<Integer> list2 = this.a.LIZJ;
                                if (list2 != null) {
                                    num = list2.get(0);
                                }
                                canvas.translate(f + iIntValue, i6);
                                drawable.draw(canvas);
                                canvas.restore();
                            }
                            num = 0;
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            canvas.translate(f + iIntValue, i6);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                setText(spannableStringBuilder);
                Companion.UIConfig uiParams2 = textWithIconConfig.getUiParams();
                Companion.TextBaseUIParams content6 = uiParams2.getContent();
                if (content6 != null && (style = content6.getStyle()) != null) {
                    LJIL(style);
                }
                ProductStyle componentStyle2 = uiParams2.getComponentStyle();
                if (componentStyle2 != null) {
                    LJIJJ(componentStyle2);
                }
            }
        }
    }

    public final void LJJIFFI(Companion.TextWithIconConfig config) {
        ProductStyle style;
        String content;
        String url;
        String url2;
        String url3;
        String url4;
        String url5;
        String url6;
        Intrinsics.checkNotNullParameter(config, "config");
        if ((config.getUiParams().getIconLeft() == null || (url6 = config.getUiParams().getIconLeft().getUrl()) == null || url6.length() == 0) && (config.getUiParams().getIconRight() == null || (url = config.getUiParams().getIconRight().getUrl()) == null || url.length() == 0)) {
            Companion.TextBaseUIParams content2 = config.getUiParams().getContent();
            if (content2 != null && (content = content2.getContent()) != null) {
                setText(content);
            }
            Companion.UIConfig uiParams = config.getUiParams();
            Companion.TextBaseUIParams content3 = uiParams.getContent();
            if (content3 != null && (style = content3.getStyle()) != null) {
                LJIL(style);
            }
            ProductStyle componentStyle = uiParams.getComponentStyle();
            if (componentStyle != null) {
                LJIJJ(componentStyle);
                return;
            }
            return;
        }
        this.j = false;
        this.k = false;
        if (config.getUiParams().getIconRight() == null || (url5 = config.getUiParams().getIconRight().getUrl()) == null || url5.length() == 0) {
            this.j = true;
        }
        if (config.getUiParams().getIconLeft() == null || (url4 = config.getUiParams().getIconLeft().getUrl()) == null || url4.length() == 0) {
            this.k = true;
        }
        ConcurrentHashMap<String, C0N3H> concurrentHashMap = C0N45.LIZ;
        Pair pair = TuplesKt.to("ec_na_mall", "ec_na_mall_product");
        Companion.TagUIParams iconLeft = config.getUiParams().getIconLeft();
        if (iconLeft != null && (url3 = iconLeft.getUrl()) != null) {
            config.getImageLoad().LIZ(url3, (String) pair.getFirst(), (String) pair.getSecond(), new ALambdaS237S0300000_14(this, iconLeft, config, 33));
        }
        Companion.TagUIParams iconRight = config.getUiParams().getIconRight();
        if (iconRight == null || (url2 = iconRight.getUrl()) == null) {
            return;
        }
        config.getImageLoad().LIZ(url2, (String) pair.getFirst(), (String) pair.getSecond(), new ALambdaS237S0300000_14(this, iconRight, config, 34));
    }

    public final Bitmap LJJ(Bitmap bitmap, float f, float f2) {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Float fValueOf = Float.valueOf(f);
        Context context = getContext();
        eCDensityUtil.getClass();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, ECDensityUtil.LIZJ(fValueOf, context, true), ECDensityUtil.LIZJ(Float.valueOf(f2), getContext(), true), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
    }
}
