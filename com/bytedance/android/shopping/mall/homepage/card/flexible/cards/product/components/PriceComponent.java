package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import X.C0N1N;
import X.C590980Mzt;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductPriceView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PriceComponent extends BaseComponent {
    public static final /* synthetic */ int LJIIIZ = 0;
    public ProductPriceView LJIIIIZZ;

    public static final class Companion {

        public static final class PriceData {

            @SerializedName("price_common")
            public final ProductPriceView.Companion.PriceCommon data;

            @SerializedName("event_names")
            public List<String> eventNames;

            @SerializedName("schema")
            public Schema schema;

            public final PriceData copy(ProductPriceView.Companion.PriceCommon priceCommon, Schema schema, List<String> list) {
                return new PriceData(priceCommon, schema, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PriceData)) {
                    return false;
                }
                PriceData priceData = (PriceData) obj;
                return Intrinsics.areEqual(this.data, priceData.data) && Intrinsics.areEqual(this.schema, priceData.schema) && Intrinsics.areEqual(this.eventNames, priceData.eventNames);
            }

            public int hashCode() {
                ProductPriceView.Companion.PriceCommon priceCommon = this.data;
                int iHashCode = (priceCommon == null ? 0 : priceCommon.hashCode()) * 31;
                Schema schema = this.schema;
                int iHashCode2 = (iHashCode + (schema == null ? 0 : schema.hashCode())) * 31;
                List<String> list = this.eventNames;
                return iHashCode2 + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PriceData(data=");
                sb.append(this.data);
                sb.append(", schema=");
                sb.append(this.schema);
                sb.append(", eventNames=");
                sb.append(this.eventNames);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final ProductPriceView.Companion.PriceCommon getData() {
                return this.data;
            }

            public final List<String> getEventNames() {
                return this.eventNames;
            }

            public final Schema getSchema() {
                return this.schema;
            }

            public PriceData() {
                this(null, null, null);
            }

            public final void setEventNames(List<String> list) {
                this.eventNames = list;
            }

            public final void setSchema(Schema schema) {
                this.schema = schema;
            }

            public PriceData(ProductPriceView.Companion.PriceCommon priceCommon, Schema schema, List<String> list) {
                this.data = priceCommon;
                this.schema = schema;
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
        return "Price";
    }

    @Override // X.C0N1O
    public final View getView() {
        return this.LJIIIIZZ;
    }

    public PriceComponent(C0N1N c0n1n) {
        super(c0n1n);
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        ProductPriceView productPriceView;
        ProductPriceView.Companion.PriceCommon data;
        super.updateData(obj);
        boolean z = obj instanceof Companion.PriceData;
        if (z && (data = ((Companion.PriceData) obj).getData()) != null && data.getPrice() != null) {
            ProductPriceView productPriceView2 = this.LJIIIIZZ;
            if (productPriceView2 != null) {
                productPriceView2.setVisibility(0);
            }
        } else {
            ProductPriceView productPriceView3 = this.LJIIIIZZ;
            if (productPriceView3 != null) {
                productPriceView3.setVisibility(8);
            }
            if (!z) {
                return;
            }
        }
        Companion.PriceData priceData = (Companion.PriceData) obj;
        if (priceData != null) {
            ProductPriceView.Companion.PriceCommon data2 = ((Companion.PriceData) obj).getData();
            if (data2 != null && (productPriceView = this.LJIIIIZZ) != null) {
                productPriceView.LIZ(data2);
            }
            this.LJ = priceData.getSchema();
            this.LJFF = priceData.getEventNames();
        }
    }

    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        ProductPriceView productPriceView = new ProductPriceView(parent.getContext());
        this.LJIIIIZZ = productPriceView;
        LJIIIZ(parent, productPriceView, layoutItem.getParams(), layoutItem.getId());
        return productPriceView;
    }
}
