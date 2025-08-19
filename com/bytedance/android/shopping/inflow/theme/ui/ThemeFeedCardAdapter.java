package com.bytedance.android.shopping.inflow.theme.ui;

import X.C1886380z4z;
import X.C20620215fh;
import X.C342080DMl;
import X.C342200DMx;
import X.C342330DNk;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ThemeFeedCardAdapter extends JediBaseSingleTypeAdapter<FeedCard> {
    public boolean A;
    public RecyclerView.ViewHolder B;
    public int C;
    public final Lazy D;
    public final ThemeFeedViewModel w;
    public final FeedCardProductGlobalRecycler x;
    public final HashMap<PromotionProductStruct, C20620215fh> y;
    public boolean z;

    @Override // X.C0DW0, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.u.findItemViewType(i);
    }

    @Override // com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLLLJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ThemeProductCardVH(new C342080DMl(context), this.y, this.x, (C1886380z4z) this.D.getValue());
    }

    public final void LLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        ThemeProductCardVH themeProductCardVH;
        ThemeProductCardVH themeProductCardVH2;
        int i2 = this.C;
        if (i2 != i) {
            this.C = i;
            RecyclerView.ViewHolder viewHolder2 = this.B;
            if ((viewHolder2 instanceof ThemeProductCardVH) && (themeProductCardVH2 = (ThemeProductCardVH) viewHolder2) != null) {
                themeProductCardVH2.j2(false);
            }
            this.B = viewHolder;
            if ((viewHolder instanceof ThemeProductCardVH) && (themeProductCardVH = (ThemeProductCardVH) viewHolder) != null) {
                themeProductCardVH.j2(true);
            }
            if (i2 != -1) {
                if (i2 < i) {
                    C342200DMx c342200DMx = this.w.c;
                    if (c342200DMx != null) {
                        c342200DMx.LJIIIIZZ(i2);
                        return;
                    }
                    return;
                }
                C342200DMx c342200DMx2 = this.w.c;
                if (c342200DMx2 == null) {
                    return;
                }
                c342200DMx2.LJIIIZ(i2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeFeedCardAdapter(LifecycleOwner parent, ThemeFeedViewModel viewModel, FeedCardProductGlobalRecycler feedCardRecycler) {
        super(parent, new DiffUtil.ItemCallback<FeedCard>() { // from class: X.0DNA
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(FeedCard oldItem, FeedCard newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(FeedCard feedCard, FeedCard feedCard2) {
                String productId;
                String productId2;
                String promotionId;
                PromotionProductStruct product;
                PromotionProductBaseStruct baseInfo;
                PromotionProductStruct product2;
                PromotionProductBaseStruct baseInfo2;
                PromotionProductStruct product3;
                PromotionProductBaseStruct baseInfo3;
                PromotionProductStruct product4;
                PromotionProductBaseStruct baseInfo4;
                FeedCard oldItem = feedCard;
                FeedCard newItem = feedCard2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                FeedCardProduct product5 = oldItem.getProduct();
                String promotionId2 = null;
                if (product5 != null && (product4 = product5.getProduct()) != null && (baseInfo4 = product4.getBaseInfo()) != null) {
                    productId = baseInfo4.getProductId();
                } else {
                    productId = null;
                }
                FeedCardProduct product6 = newItem.getProduct();
                if (product6 != null && (product3 = product6.getProduct()) != null && (baseInfo3 = product3.getBaseInfo()) != null) {
                    productId2 = baseInfo3.getProductId();
                } else {
                    productId2 = null;
                }
                if (TextUtils.equals(productId, productId2)) {
                    FeedCardProduct product7 = oldItem.getProduct();
                    if (product7 != null && (product2 = product7.getProduct()) != null && (baseInfo2 = product2.getBaseInfo()) != null) {
                        promotionId = baseInfo2.getPromotionId();
                    } else {
                        promotionId = null;
                    }
                    FeedCardProduct product8 = newItem.getProduct();
                    if (product8 != null && (product = product8.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null) {
                        promotionId2 = baseInfo.getPromotionId();
                    }
                    if (TextUtils.equals(promotionId, promotionId2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, 4);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(feedCardRecycler, "feedCardRecycler");
        this.w = viewModel;
        this.x = feedCardRecycler;
        this.y = new HashMap<>();
        this.A = true;
        this.C = -1;
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(413));
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if ((holder instanceof ThemeProductCardVH) && !this.z) {
            this.z = true;
            LLLLLLL(0, holder);
        }
        if (this.A) {
            this.A = false;
            C342330DNk.LIZ(System.currentTimeMillis(), "render_end");
            C342330DNk.LIZIZ();
        }
    }
}
