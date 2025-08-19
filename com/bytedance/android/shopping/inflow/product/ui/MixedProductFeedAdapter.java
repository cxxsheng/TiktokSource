package com.bytedance.android.shopping.inflow.product.ui;

import X.AbstractC328880Co7;
import X.C20620215fh;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.product.ui.vh.MixedProductCardVH;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MixedProductFeedAdapter extends AbstractC328880Co7<MixedFeedCard> {
    public final JediViewHolderFactoryManager<JediViewHolder> A;
    public final HashMap<PromotionProductStruct, C20620215fh> w;
    public RecyclerView.ViewHolder x;
    public boolean y;
    public MixedFeedCard z;

    @Override // X.C0DW0, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.A.findItemViewType(i);
    }

    @Override // X.AbstractC328880Co7, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<MixedFeedCard> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        DiffableAdapter.DefaultImpls.submitList(this, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixedProductFeedAdapter(LifecycleOwner parent) {
        super(parent, new DiffUtil.ItemCallback<MixedFeedCard>() { // from class: X.0DND
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(MixedFeedCard oldItem, MixedFeedCard newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(MixedFeedCard mixedFeedCard, MixedFeedCard mixedFeedCard2) {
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
                MixedFeedCard oldItem = mixedFeedCard;
                MixedFeedCard newItem = mixedFeedCard2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                FeedCardProduct promotion = oldItem.getPromotion();
                String promotionId2 = null;
                if (promotion != null && (product4 = promotion.getProduct()) != null && (baseInfo4 = product4.getBaseInfo()) != null) {
                    productId = baseInfo4.getProductId();
                } else {
                    productId = null;
                }
                FeedCardProduct promotion2 = newItem.getPromotion();
                if (promotion2 != null && (product3 = promotion2.getProduct()) != null && (baseInfo3 = product3.getBaseInfo()) != null) {
                    productId2 = baseInfo3.getProductId();
                } else {
                    productId2 = null;
                }
                if (TextUtils.equals(productId, productId2)) {
                    FeedCardProduct promotion3 = oldItem.getPromotion();
                    if (promotion3 != null && (product2 = promotion3.getProduct()) != null && (baseInfo2 = product2.getBaseInfo()) != null) {
                        promotionId = baseInfo2.getPromotionId();
                    } else {
                        promotionId = null;
                    }
                    FeedCardProduct promotion4 = newItem.getPromotion();
                    if (promotion4 != null && (product = promotion4.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null) {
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
        new ArrayList();
        this.w = new HashMap<>();
        this.y = true;
        this.A = this.u;
    }

    @Override // X.C0DW0
    public final void LLLLLL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 396), (Function2) null, new ALambdaS480S0200000_7(this, new LinearLayout.LayoutParams(-1, -1), 117), 2, (Object) null);
    }

    public final void LLLLLLJ(int i, RecyclerView.ViewHolder viewHolder) {
        MixedProductCardVH mixedProductCardVH;
        MixedProductCardVH mixedProductCardVH2;
        if (!Intrinsics.areEqual(this.x, viewHolder) && (viewHolder instanceof MixedProductCardVH)) {
            RecyclerView.ViewHolder viewHolder2 = this.x;
            if ((viewHolder2 instanceof MixedProductCardVH) && (mixedProductCardVH2 = (MixedProductCardVH) viewHolder2) != null) {
                mixedProductCardVH2.k2(false);
            }
            this.x = viewHolder;
            if ((viewHolder instanceof MixedProductCardVH) && (mixedProductCardVH = (MixedProductCardVH) viewHolder) != null) {
                mixedProductCardVH.k2(true);
            }
        }
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        FeedCardProduct promotion;
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        ECUrlModel eCUrlModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (holder instanceof MixedProductCardVH) {
            if (!this.y && i == 0 && !Intrinsics.areEqual(DiffableAdapter.DefaultImpls.getItem$default(this, 0, false, 2, null), this.z)) {
                ((MixedProductCardVH) holder).k2(true);
                this.z = (MixedFeedCard) DiffableAdapter.DefaultImpls.getItem$default(this, 0, false, 2, null);
            }
            if (this.y) {
                LLLLLLJ(0, holder);
                this.y = false;
                this.z = (MixedFeedCard) DiffableAdapter.DefaultImpls.getItem$default(this, 0, false, 2, null);
                MixedProductCardVH mixedProductCardVH = (MixedProductCardVH) holder;
                mixedProductCardVH.a.getBottomContainer().setTranslationY(100.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(mixedProductCardVH.a.getBottomContainer(), "translationY", 100.0f, 0.0f).setDuration(300L));
                animatorSet.start();
            }
        }
        int i2 = 0;
        do {
            MixedFeedCard mixedFeedCard = (MixedFeedCard) DiffableAdapter.DefaultImpls.getItem$default(this, i + i2, false, 2, null);
            if (mixedFeedCard != null && (promotion = mixedFeedCard.getPromotion()) != null && (product = promotion.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null) {
                ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0DNK
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onFailure(Exception exc) {
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        if (dataSource != null) {
                            dataSource.close();
                        }
                    }
                });
            }
            i2++;
        } while (i2 < 2);
    }
}
