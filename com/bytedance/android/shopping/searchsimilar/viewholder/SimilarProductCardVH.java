package com.bytedance.android.shopping.searchsimilar.viewholder;

import X.C0DKJ;
import X.C341290DJk;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.searchsimilar.viewholder.SimilarProductCardVH;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimilarProductCardVH extends RecyclerView.ViewHolder {
    public final RecyclerView a;
    public final C0DKJ b;
    public final Set<String> c;
    public final Function0<Unit> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarProductCardVH(C341290DJk view, RecyclerView recyclerView, C0DKJ adapter, Set<String> watchList) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(watchList, "watchList");
        this.a = recyclerView;
        this.b = adapter;
        this.c = watchList;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS3S0100000_7(this, 35));
        }
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0DKG
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                C341290DJk c341290DJk;
                String productId;
                String productId2;
                Promotion promotionLJFF;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                Promotion promotionLJFF2;
                PromotionProductStruct promotionInfo2;
                PromotionProductBaseStruct baseInfo2;
                Intrinsics.checkNotNullParameter(v, "v");
                SimilarProductCardVH similarProductCardVH = this.a;
                View view2 = similarProductCardVH.itemView;
                String strValueOf = null;
                if ((view2 instanceof C341290DJk) && (c341290DJk = (C341290DJk) view2) != null) {
                    Set<String> watchList2 = similarProductCardVH.c;
                    Intrinsics.checkNotNullParameter(watchList2, "watchList");
                    C0DE8 c0de8 = c341290DJk.l;
                    if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                        productId = baseInfo2.getProductId();
                    } else {
                        productId = null;
                    }
                    if (!watchList2.contains(productId)) {
                        C0DE8 c0de82 = c341290DJk.l;
                        if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                            productId2 = baseInfo.getProductId();
                        } else {
                            productId2 = null;
                        }
                        watchList2.add(productId2);
                        Context context = c341290DJk.getContext();
                        Integer num = c341290DJk.f1506m;
                        if (num != null) {
                            strValueOf = String.valueOf(num.intValue() + 1);
                        }
                        C342110DMo.LIZ(context, "show_product", strValueOf, c341290DJk.n, c341290DJk.l);
                    }
                }
            }
        });
        this.d = new ALambdaS838S0100000_7(this, 932);
    }
}
