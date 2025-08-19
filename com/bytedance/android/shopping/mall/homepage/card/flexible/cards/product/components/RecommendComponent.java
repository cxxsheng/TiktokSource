package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import X.C0N1N;
import X.C0N3H;
import X.C0N45;
import X.C1442405dz;
import X.C590980Mzt;
import X.C591360N1f;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextView;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RecommendComponent extends BaseComponent {
    public static final /* synthetic */ int LJIIIZ = 0;
    public C1442405dz LJIIIIZZ;

    public static final class Companion {

        public static final class ProductRecommendCommon {

            @SerializedName("rec_reasons")
            public final List<RecommendCommon> recReasons;

            @SerializedName("client_style")
            public final ProductStyle style;

            @SerializedName("type")
            public final String type;

            public final ProductRecommendCommon copy(List<RecommendCommon> list, ProductStyle productStyle, String str) {
                return new ProductRecommendCommon(list, productStyle, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ProductRecommendCommon)) {
                    return false;
                }
                ProductRecommendCommon productRecommendCommon = (ProductRecommendCommon) obj;
                return Intrinsics.areEqual(this.recReasons, productRecommendCommon.recReasons) && Intrinsics.areEqual(this.style, productRecommendCommon.style) && Intrinsics.areEqual(this.type, productRecommendCommon.type);
            }

            public int hashCode() {
                List<RecommendCommon> list = this.recReasons;
                int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                ProductStyle productStyle = this.style;
                int iHashCode2 = (iHashCode + (productStyle == null ? 0 : productStyle.hashCode())) * 31;
                String str = this.type;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProductRecommendCommon(recReasons=");
                sb.append(this.recReasons);
                sb.append(", style=");
                sb.append(this.style);
                sb.append(", type=");
                sb.append(this.type);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final List<RecommendCommon> getRecReasons() {
                return this.recReasons;
            }

            public final ProductStyle getStyle() {
                return this.style;
            }

            public final String getType() {
                return this.type;
            }

            public ProductRecommendCommon() {
                this(null, null, null);
            }

            public ProductRecommendCommon(List<RecommendCommon> list, ProductStyle productStyle, String str) {
                this.recReasons = list;
                this.style = productStyle;
                this.type = str;
            }
        }

        public static final class ProductRecommendData {

            @SerializedName("event_names")
            public List<String> eventNames;

            @SerializedName("rec_reason_common")
            public final ProductRecommendCommon recReasons;

            @SerializedName("schema")
            public Schema schema;

            public final ProductRecommendData copy(ProductRecommendCommon productRecommendCommon, Schema schema, List<String> list) {
                return new ProductRecommendData(productRecommendCommon, schema, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ProductRecommendData)) {
                    return false;
                }
                ProductRecommendData productRecommendData = (ProductRecommendData) obj;
                return Intrinsics.areEqual(this.recReasons, productRecommendData.recReasons) && Intrinsics.areEqual(this.schema, productRecommendData.schema) && Intrinsics.areEqual(this.eventNames, productRecommendData.eventNames);
            }

            public int hashCode() {
                ProductRecommendCommon productRecommendCommon = this.recReasons;
                int iHashCode = (productRecommendCommon == null ? 0 : productRecommendCommon.hashCode()) * 31;
                Schema schema = this.schema;
                int iHashCode2 = (iHashCode + (schema == null ? 0 : schema.hashCode())) * 31;
                List<String> list = this.eventNames;
                return iHashCode2 + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProductRecommendData(recReasons=");
                sb.append(this.recReasons);
                sb.append(", schema=");
                sb.append(this.schema);
                sb.append(", eventNames=");
                sb.append(this.eventNames);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final List<String> getEventNames() {
                return this.eventNames;
            }

            public final ProductRecommendCommon getRecReasons() {
                return this.recReasons;
            }

            public final Schema getSchema() {
                return this.schema;
            }

            public ProductRecommendData() {
                this(null, null, null);
            }

            public final void setEventNames(List<String> list) {
                this.eventNames = list;
            }

            public final void setSchema(Schema schema) {
                this.schema = schema;
            }

            public ProductRecommendData(ProductRecommendCommon productRecommendCommon, Schema schema, List<String> list) {
                this.recReasons = productRecommendCommon;
                this.schema = schema;
                this.eventNames = list;
            }
        }

        public static final class ProductRecommendParams extends BaseComponentParams {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final String content;

            @SerializedName("cover")
            public final String cover;

            @SerializedName("position")
            public final Integer position;

            @SerializedName("rec_reason_common")
            public final ProductTextWithImage.Companion.UIConfig recReasonCommon;

            @SerializedName("type")
            public final Integer type;

            @SerializedName("type_name")
            public final String typeName;

            public final String getContent() {
                return this.content;
            }

            public final String getCover() {
                return this.cover;
            }

            public final Integer getPosition() {
                return this.position;
            }

            public final ProductTextWithImage.Companion.UIConfig getRecReasonCommon() {
                return this.recReasonCommon;
            }

            public final Integer getType() {
                return this.type;
            }

            public final String getTypeName() {
                return this.typeName;
            }

            public ProductRecommendParams(Integer num, Integer num2, List<Integer> list, List<Integer> list2, Integer num3, String str, String str2, Integer num4, String str3, ProductTextWithImage.Companion.UIConfig uIConfig) {
                super(num, num2, list, list2);
                this.type = num3;
                this.content = str;
                this.typeName = str2;
                this.position = num4;
                this.cover = str3;
                this.recReasonCommon = uIConfig;
            }
        }

        public static final class RecommendCommon {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final ProductTextWithImage.Companion.TextBaseUIParams content;

            @SerializedName("icon_left")
            public final ProductTextWithImage.Companion.TagUIParams iconLeft;

            @SerializedName("icon_right")
            public final ProductTextWithImage.Companion.TagUIParams iconRight;

            @SerializedName("client_style")
            public final ProductStyle style;

            public final ProductTextWithImage.Companion.TextBaseUIParams getContent() {
                return this.content;
            }

            public final ProductTextWithImage.Companion.TagUIParams getIconLeft() {
                return this.iconLeft;
            }

            public final ProductTextWithImage.Companion.TagUIParams getIconRight() {
                return this.iconRight;
            }

            public final ProductStyle getStyle() {
                return this.style;
            }

            public RecommendCommon() {
                this(null, null, null, null);
            }

            public RecommendCommon(ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams, ProductTextWithImage.Companion.TagUIParams tagUIParams, ProductTextWithImage.Companion.TagUIParams tagUIParams2, ProductStyle productStyle) {
                this.content = textBaseUIParams;
                this.iconLeft = tagUIParams;
                this.iconRight = tagUIParams2;
                this.style = productStyle;
            }
        }
    }

    @Override // X.C0N1O
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.C0N1O
    public final boolean LIZLLL(C590980Mzt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.C0N1O
    public final void LJFF() {
    }

    @Override // X.C0N1O
    public final String getComponentName() {
        return "Recommend";
    }

    @Override // X.C0N1O
    public final View getView() {
        return this.LJIIIIZZ;
    }

    public RecommendComponent(C0N1N c0n1n) {
        super(c0n1n);
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        String url;
        String url2;
        Companion.ProductRecommendCommon recReasons;
        List<Companion.RecommendCommon> recReasons2;
        super.updateData(obj);
        boolean z = obj instanceof Companion.ProductRecommendData;
        if (z && (recReasons = ((Companion.ProductRecommendData) obj).getRecReasons()) != null && (recReasons2 = recReasons.getRecReasons()) != null && recReasons2.size() > 0) {
            C1442405dz c1442405dz = this.LJIIIIZZ;
            if (c1442405dz != null) {
                c1442405dz.setVisibility(0);
            }
        } else {
            C1442405dz c1442405dz2 = this.LJIIIIZZ;
            if (c1442405dz2 != null) {
                c1442405dz2.setVisibility(8);
            }
            if (!z) {
                return;
            }
        }
        Companion.ProductRecommendData productRecommendData = (Companion.ProductRecommendData) obj;
        if (productRecommendData != null) {
            Companion.ProductRecommendCommon recReasons3 = ((Companion.ProductRecommendData) obj).getRecReasons();
            if (recReasons3 != null) {
                ArrayList arrayList = new ArrayList();
                List<Companion.RecommendCommon> recReasons4 = recReasons3.getRecReasons();
                if (recReasons4 != null) {
                    for (Companion.RecommendCommon recommendCommon : recReasons4) {
                        if (recommendCommon != null) {
                            arrayList.add(new ProductTextWithImage.Companion.UIConfig(recommendCommon.getContent(), recommendCommon.getIconLeft(), recommendCommon.getIconRight(), recommendCommon.getStyle()));
                        }
                    }
                }
                C1442405dz c1442405dz3 = this.LJIIIIZZ;
                if (c1442405dz3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1442405dz3);
                    if (arrayList.isEmpty()) {
                        c1442405dz3.setVisibility(8);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ProductTextWithImage.Companion.UIConfig config = (ProductTextWithImage.Companion.UIConfig) it.next();
                        final Context context = c1442405dz3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Intrinsics.checkNotNullParameter(config, "config");
                        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0N1f
                            public static final /* synthetic */ int a = 0;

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
                                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.pro14.RecommendInnerView", "com_bytedance_android_shopping_mall_homepage_card_product_RecommendInnerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            public static void LIZ(final SimpleDraweeView simpleDraweeView, String str) {
                                Boolean boolValueOf;
                                InterfaceC589740Mxt iHybridHostFrescoService;
                                BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0Dc2
                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFinalImageSet(String str2, Object obj2, Animatable animatable) {
                                        ImageInfo imageInfo = (ImageInfo) obj2;
                                        if (imageInfo != null && imageInfo.getHeight() > 0) {
                                            simpleDraweeView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
                                        }
                                    }
                                };
                                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                                if (iHybridHostServiceObtainECHostService != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService.getIHybridHostFrescoService()) != null) {
                                    boolValueOf = Boolean.valueOf(iHybridHostFrescoService.LIZLLL(simpleDraweeView, baseControllerListener, str, null, null, new HashMap<>(), null, null));
                                } else {
                                    boolValueOf = null;
                                }
                                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                    simpleDraweeView.setImageURI(str);
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public static void LIZIZ(com.facebook.drawee.view.SimpleDraweeView r5, com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle r6) {
                                /*
                                    java.lang.Float r1 = r6.getWidth()
                                    r4 = 0
                                    r0 = -2
                                    if (r1 == 0) goto L60
                                    float r2 = r1.floatValue()
                                    int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                    if (r1 <= 0) goto L60
                                    com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r1 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
                                    java.lang.Float r3 = java.lang.Float.valueOf(r2)
                                    android.content.Context r2 = r5.getContext()
                                    r1.getClass()
                                    r1 = 1
                                    int r3 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.LIZJ(r3, r2, r1)
                                L22:
                                    java.lang.Float r1 = r6.getHeight()
                                    if (r1 == 0) goto L42
                                    float r2 = r1.floatValue()
                                    int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                    if (r1 <= 0) goto L42
                                    com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r0 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
                                    java.lang.Float r2 = java.lang.Float.valueOf(r2)
                                    android.content.Context r1 = r5.getContext()
                                    r0.getClass()
                                    r0 = 1
                                    int r0 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.LIZJ(r2, r1, r0)
                                L42:
                                    android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
                                    r2.<init>(r3, r0)
                                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0N3H> r0 = X.C0N45.LIZ
                                    android.content.Context r1 = r5.getContext()
                                    java.lang.String r0 = "getContext(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    X.C0N45.LJI(r2, r6, r1)
                                    r0 = 16
                                    r2.gravity = r0
                                    X.C0N45.LJII(r5, r6)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r2)
                                    return
                                L60:
                                    r3 = -2
                                    goto L22
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C591360N1f.LIZIZ(com.facebook.drawee.view.SimpleDraweeView, com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle):void");
                            }
                        };
                        ProductTextWithImage.Companion.TagUIParams iconLeft = config.getIconLeft();
                        if (iconLeft != null && (url2 = iconLeft.getUrl()) != null) {
                            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(linearLayout.getContext());
                            ProductStyle style = iconLeft.getStyle();
                            if (style != null) {
                                C591360N1f.LIZIZ(simpleDraweeView, style);
                            }
                            C591360N1f.LIZ(simpleDraweeView, url2);
                            linearLayout.addView(simpleDraweeView);
                        }
                        ProductTextWithImage.Companion.TextBaseUIParams content = config.getContent();
                        if (content != null) {
                            Context context2 = linearLayout.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            ProductTextView productTextView = new ProductTextView(context2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productTextView, new LinearLayout.LayoutParams(-2, -2));
                            if (content.getStyle() != null) {
                                productTextView.LJIJJLI(content);
                            }
                            linearLayout.addView(productTextView);
                        }
                        ProductTextWithImage.Companion.TagUIParams iconRight = config.getIconRight();
                        if (iconRight != null && (url = iconRight.getUrl()) != null) {
                            SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(linearLayout.getContext());
                            ProductStyle style2 = iconRight.getStyle();
                            if (style2 != null) {
                                C591360N1f.LIZIZ(simpleDraweeView2, style2);
                            }
                            C591360N1f.LIZ(simpleDraweeView2, url);
                            linearLayout.addView(simpleDraweeView2);
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        ConcurrentHashMap<String, C0N3H> concurrentHashMap = C0N45.LIZ;
                        ProductStyle componentStyle = config.getComponentStyle();
                        Context context3 = linearLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C0N45.LJI(layoutParams, componentStyle, context3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                        C0N45.LJII(linearLayout, config.getComponentStyle());
                        linearLayout.setGravity(17);
                        c1442405dz3.addView(linearLayout);
                    }
                }
                if (LoaderUtils.INSTANCE.isNotNullOrEmpty(recReasons3.getType())) {
                    this.LJI = recReasons3.getType();
                }
            }
            this.LJ = productRecommendData.getSchema();
            this.LJFF = productRecommendData.getEventNames();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.05dz, android.view.View] */
    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        final Context context = parent.getContext();
        ?? r2 = new LinearLayout(context) { // from class: X.05dz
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.pro14.RemoveUnFullDisplayLinearLayout", "com_bytedance_android_shopping_mall_homepage_card_product_RemoveUnFullDisplayLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.LinearLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
                if (getChildCount() > 1) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = C589700Mxp.LIZJ(this).size();
                    int i3 = -1;
                    int measuredWidth = 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt != null) {
                            measureChild(childAt, i, i2);
                            measuredWidth += childAt.getMeasuredWidth();
                            if (measuredWidth > size) {
                                i3 = i4;
                            }
                        }
                    }
                    if (i3 > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(this, i3, getChildCount() - i3);
                    }
                }
                super.onMeasure(i, i2);
            }
        };
        this.LJIIIIZZ = r2;
        LJIIIZ(parent, r2, layoutItem.getParams(), layoutItem.getId());
        return r2;
    }
}
