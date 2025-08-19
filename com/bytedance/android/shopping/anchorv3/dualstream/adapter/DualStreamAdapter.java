package com.bytedance.android.shopping.anchorv3.dualstream.adapter;

import X.AbstractC328880Co7;
import X.C0DWZ;
import X.C343730DSu;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.shopping.anchorv3.dualstream.holders.DualStreamItemVH;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DualStreamAdapter extends AbstractC328880Co7<Object> {
    public final LifecycleOwner w;
    public final JediViewHolderFactoryManager<JediViewHolder> x;
    public final Set<String> y;

    @Override // X.C0DW0, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.x.findItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualStreamAdapter(LifecycleOwner parent) {
        super(parent, new DiffUtil.ItemCallback<Object>() { // from class: X.0DWY
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object pre, Object post) {
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                if ((pre instanceof PromotionProductCommentDTO) && (post instanceof PromotionProductCommentDTO)) {
                    return Intrinsics.areEqual(pre, post);
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object pre, Object post) {
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                if ((pre instanceof PromotionProductCommentDTO) && (post instanceof PromotionProductCommentDTO)) {
                    return Intrinsics.areEqual(((PromotionProductCommentDTO) pre).getId(), ((PromotionProductCommentDTO) post).getId());
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(Object pre, Object post) {
                Boolean liked;
                PromotionProductCommentDTO promotionProductCommentDTO;
                PromotionProductCommentDTO promotionProductCommentDTO2;
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                ArrayList arrayList = new ArrayList();
                Boolean liked2 = null;
                if ((pre instanceof PromotionProductCommentDTO) && (promotionProductCommentDTO2 = (PromotionProductCommentDTO) pre) != null) {
                    liked = promotionProductCommentDTO2.getLiked();
                } else {
                    liked = null;
                }
                if ((post instanceof PromotionProductCommentDTO) && (promotionProductCommentDTO = (PromotionProductCommentDTO) post) != null) {
                    liked2 = promotionProductCommentDTO.getLiked();
                }
                if (!Intrinsics.areEqual(liked, liked2)) {
                    arrayList.add("dig_changed");
                }
                return arrayList;
            }
        }, 4);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.w = parent;
        this.x = this.u;
        this.y = new LinkedHashSet();
    }

    @Override // X.C0DW0
    public final void LLLLLL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 72), (Function2) null, new ALambdaS891S0100000_7(this, 73), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 74), (Function2) null, AFLambdaS359S0000000_7.get$arr$(76), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 75), (Function2) null, AFLambdaS359S0000000_7.get$arr$(77), 2, (Object) null);
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof DualStreamItemVH) {
            DualStreamItemVH dualStreamItemVH = (DualStreamItemVH) holder;
            if (!dualStreamItemVH.b.contains(String.valueOf(((PromotionProductCommentDTO) dualStreamItemVH.getItem()).getId()))) {
                dualStreamItemVH.b.add(String.valueOf(((PromotionProductCommentDTO) dualStreamItemVH.getItem()).getId()));
                Context context = dualStreamItemVH.itemView.getContext();
                String commentId = String.valueOf(((PromotionProductCommentDTO) dualStreamItemVH.getItem()).getId());
                String commentRank = String.valueOf(dualStreamItemVH.getItemPosition() + 1);
                Intrinsics.checkNotNullParameter(commentId, "commentId");
                Intrinsics.checkNotNullParameter(commentRank, "commentRank");
                C0DWZ c0dwz = new C0DWZ();
                c0dwz.a = commentId;
                c0dwz.b = commentRank;
                C343730DSu.LIZ(c0dwz, context);
            }
        }
    }
}
