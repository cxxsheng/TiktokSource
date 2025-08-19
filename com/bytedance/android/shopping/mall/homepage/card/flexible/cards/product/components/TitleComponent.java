package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import X.C0N1N;
import X.C0N45;
import X.C590980Mzt;
import X.InterfaceC591390N1i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TitleComponent extends BaseComponent {
    public static final /* synthetic */ int LJIIIZ = 0;
    public ProductTextWithImage LJIIIIZZ;

    public static final class Companion {

        public static final class TitleCommon {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final ProductTextWithImage.Companion.TextBaseUIParams content;

            @SerializedName("max_line")
            public final Integer maxLine;

            @SerializedName("client_style")
            public final ProductStyle style;

            @SerializedName("tag")
            public final ProductTextWithImage.Companion.TagUIParams tag;

            public final TitleCommon copy(ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams, ProductTextWithImage.Companion.TagUIParams tagUIParams, Integer num, ProductStyle productStyle) {
                return new TitleCommon(textBaseUIParams, tagUIParams, num, productStyle);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TitleCommon)) {
                    return false;
                }
                TitleCommon titleCommon = (TitleCommon) obj;
                return Intrinsics.areEqual(this.content, titleCommon.content) && Intrinsics.areEqual(this.tag, titleCommon.tag) && Intrinsics.areEqual(this.maxLine, titleCommon.maxLine) && Intrinsics.areEqual(this.style, titleCommon.style);
            }

            public int hashCode() {
                ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams = this.content;
                int iHashCode = (textBaseUIParams == null ? 0 : textBaseUIParams.hashCode()) * 31;
                ProductTextWithImage.Companion.TagUIParams tagUIParams = this.tag;
                int iHashCode2 = (iHashCode + (tagUIParams == null ? 0 : tagUIParams.hashCode())) * 31;
                Integer num = this.maxLine;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                ProductStyle productStyle = this.style;
                return iHashCode3 + (productStyle != null ? productStyle.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TitleCommon(content=");
                sb.append(this.content);
                sb.append(", tag=");
                sb.append(this.tag);
                sb.append(", maxLine=");
                sb.append(this.maxLine);
                sb.append(", style=");
                sb.append(this.style);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getContent() {
                return this.content;
            }

            public final Integer getMaxLine() {
                return this.maxLine;
            }

            public final ProductStyle getStyle() {
                return this.style;
            }

            public final ProductTextWithImage.Companion.TagUIParams getTag() {
                return this.tag;
            }

            public TitleCommon(ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams, ProductTextWithImage.Companion.TagUIParams tagUIParams, Integer num, ProductStyle productStyle) {
                this.content = textBaseUIParams;
                this.tag = tagUIParams;
                this.maxLine = num;
                this.style = productStyle;
            }
        }

        public static final class TitleComponentParams extends BaseComponentParams {

            @SerializedName("url")
            public String background;

            public final String getBackground() {
                return this.background;
            }

            public final void setBackground(String str) {
                this.background = str;
            }

            public TitleComponentParams(Integer num, Integer num2, List<Integer> list, List<Integer> list2, String str) {
                super(num, num2, list, list2);
                this.background = str;
            }
        }

        public static final class TitleData {

            @SerializedName("event_names")
            public List<String> eventNames;

            @SerializedName("schema")
            public Schema schema;

            @SerializedName("title_common")
            public TitleCommon title;

            public final TitleData copy(Schema schema, TitleCommon titleCommon, List<String> list) {
                return new TitleData(schema, titleCommon, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TitleData)) {
                    return false;
                }
                TitleData titleData = (TitleData) obj;
                return Intrinsics.areEqual(this.schema, titleData.schema) && Intrinsics.areEqual(this.title, titleData.title) && Intrinsics.areEqual(this.eventNames, titleData.eventNames);
            }

            public int hashCode() {
                Schema schema = this.schema;
                int iHashCode = (schema == null ? 0 : schema.hashCode()) * 31;
                TitleCommon titleCommon = this.title;
                int iHashCode2 = (iHashCode + (titleCommon == null ? 0 : titleCommon.hashCode())) * 31;
                List<String> list = this.eventNames;
                return iHashCode2 + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TitleData(schema=");
                sb.append(this.schema);
                sb.append(", title=");
                sb.append(this.title);
                sb.append(", eventNames=");
                sb.append(this.eventNames);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final List<String> getEventNames() {
                return this.eventNames;
            }

            public final Schema getSchema() {
                return this.schema;
            }

            public final TitleCommon getTitle() {
                return this.title;
            }

            public TitleData() {
                this(null, null, null);
            }

            public final void setEventNames(List<String> list) {
                this.eventNames = list;
            }

            public final void setSchema(Schema schema) {
                this.schema = schema;
            }

            public final void setTitle(TitleCommon titleCommon) {
                this.title = titleCommon;
            }

            public TitleData(Schema schema, TitleCommon titleCommon, List<String> list) {
                this.schema = schema;
                this.title = titleCommon;
                this.eventNames = list;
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
        return "Title";
    }

    @Override // X.C0N1O
    public final View getView() {
        return this.LJIIIIZZ;
    }

    public TitleComponent(C0N1N c0n1n) {
        super(c0n1n);
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        Companion.TitleData titleData;
        Context context;
        ProductTextWithImage.Companion.TextBaseUIParams content;
        ProductStyle style;
        ProductTextWithImage.Companion.TextBaseUIParams content2;
        ProductStyle style2;
        String backGround;
        ProductStyle style3;
        ProductStyle style4;
        String backGround2;
        Integer numLJ;
        super.updateData(obj);
        boolean z = obj instanceof Companion.TitleData;
        if (z && ((Companion.TitleData) obj).getTitle() != null) {
            ProductTextWithImage productTextWithImage = this.LJIIIIZZ;
            if (productTextWithImage != null) {
                productTextWithImage.setVisibility(0);
            }
        } else {
            ProductTextWithImage productTextWithImage2 = this.LJIIIIZZ;
            if (productTextWithImage2 != null) {
                productTextWithImage2.setVisibility(8);
            }
        }
        if (z && (titleData = (Companion.TitleData) obj) != null) {
            Companion.TitleCommon title = ((Companion.TitleData) obj).getTitle();
            if (title != null) {
                ProductStyle style5 = title.getStyle();
                if (style5 != null && (backGround2 = style5.getBackGround()) != null && (numLJ = C0N45.LJ(backGround2)) != null) {
                    int iIntValue = numLJ.intValue();
                    ProductTextWithImage productTextWithImage3 = this.LJIIIIZZ;
                    if (productTextWithImage3 != null) {
                        productTextWithImage3.g = iIntValue;
                    }
                }
                ProductTextWithImage productTextWithImage4 = this.LJIIIIZZ;
                if (productTextWithImage4 != null && (context = productTextWithImage4.getContext()) != null) {
                    ProductTextWithImage.Companion.TextBaseUIParams content3 = title.getContent();
                    if ((content3 == null || (style4 = content3.getStyle()) == null || style4.getMaxLine() == null) && (content = title.getContent()) != null && (style = content.getStyle()) != null) {
                        style.setMaxLine(title.getMaxLine());
                    }
                    ProductTextWithImage.Companion.TextBaseUIParams content4 = title.getContent();
                    if ((content4 == null || (style3 = content4.getStyle()) == null || style3.getBackGround() == null) && (content2 = title.getContent()) != null && (style2 = content2.getStyle()) != null) {
                        ProductStyle style6 = title.getStyle();
                        if (style6 != null) {
                            backGround = style6.getBackGround();
                        } else {
                            backGround = null;
                        }
                        style2.setBackGround(backGround);
                    }
                    productTextWithImage4.LJJIFFI(new ProductTextWithImage.Companion.TextWithIconConfig(context, new ProductTextWithImage.Companion.UIConfig(title.getContent(), title.getTag(), null, title.getStyle()), new InterfaceC591390N1i() { // from class: X.0N1g
                        @Override // X.InterfaceC591390N1i
                        public final void LIZ(String url, String bizTag, String sceneTag, Function1 function1) {
                            Boolean boolValueOf;
                            InterfaceC589740Mxt iHybridHostFrescoService;
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                            Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                            if (iHybridHostServiceObtainECHostService != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService.getIHybridHostFrescoService()) != null) {
                                boolValueOf = Boolean.valueOf(iHybridHostFrescoService.LIZ(url, bizTag, sceneTag, function1));
                            } else {
                                boolValueOf = null;
                            }
                            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                C0N45.LIZ(url, function1);
                            }
                        }
                    }));
                }
            }
            this.LJ = titleData.getSchema();
            this.LJFF = titleData.getEventNames();
        }
    }

    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ProductTextWithImage productTextWithImage = new ProductTextWithImage(context);
        this.LJIIIIZZ = productTextWithImage;
        productTextWithImage.e = true;
        productTextWithImage.f = true;
        linearLayout.addView(productTextWithImage);
        LJIIIZ(parent, linearLayout, layoutItem.getParams(), layoutItem.getId());
        return linearLayout;
    }
}
