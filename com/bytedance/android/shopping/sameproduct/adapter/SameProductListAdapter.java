package com.bytedance.android.shopping.sameproduct.adapter;

import X.C0D66;
import X.C0D91;
import X.C0DE8;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class SameProductListAdapter extends C0D66<Object> {

    /* renamed from: t, reason: collision with root package name */
    public final Fragment f7215t;
    public final int u;

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.r.findItemViewType(i);
    }

    @Override // X.AbstractC342630DOo, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.u == 2 && (holder instanceof C0D91)) {
            ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
        }
    }

    @Override // X.AbstractC344560DVz
    public final void LLLLJI(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 446), (Function2) null, new ALambdaS891S0100000_7(this, 447), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 448), (Function2) null, AFLambdaS359S0000000_7.get$arr$(262), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 449), (Function2) null, new ALambdaS891S0100000_7(this, 450), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 451), (Function2) null, new ALambdaS891S0100000_7(this, 452), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 453), (Function2) null, AFLambdaS359S0000000_7.get$arr$(260), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 445), (Function2) null, AFLambdaS359S0000000_7.get$arr$(261), 2, (Object) null);
    }

    @Override // X.AbstractC344560DVz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C0DE8 c0de8;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        ECUrlModel eCUrlModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        for (int i2 = 0; i2 < 2; i2++) {
            Object item$default = DiffableAdapter.DefaultImpls.getItem$default(this, i + i2, false, 2, null);
            if ((item$default instanceof C0DE8) && (c0de8 = (C0DE8) item$default) != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null) {
                ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0DBZ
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SameProductListAdapter(Fragment fragment, RecyclerView recyclerView, int i) {
        super(fragment, new DiffUtil.ItemCallback<Object>() { // from class: X.0DBY
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object pre, Object post) {
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                return Intrinsics.areEqual(pre, post);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object pre, Object post) {
                String productId;
                String productId2;
                String promotionId;
                String productId3;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                PromotionProductStruct promotionInfo2;
                PromotionProductBaseStruct baseInfo2;
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(post, "post");
                String promotionId2 = null;
                if ((pre instanceof C0DE8) && (post instanceof C0DE8)) {
                    Promotion promotionLJFF = ((C0DE8) pre).LJFF();
                    if (promotionLJFF != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                        productId3 = baseInfo2.getProductId();
                    } else {
                        productId3 = null;
                    }
                    Promotion promotionLJFF2 = ((C0DE8) post).LJFF();
                    if (promotionLJFF2 != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                        promotionId2 = baseInfo.getProductId();
                    }
                    return TextUtils.equals(productId3, promotionId2);
                }
                if ((pre instanceof PromotionProductStruct) && (post instanceof PromotionProductStruct)) {
                    PromotionProductStruct promotionProductStruct = (PromotionProductStruct) pre;
                    PromotionProductBaseStruct baseInfo3 = promotionProductStruct.getBaseInfo();
                    if (baseInfo3 != null) {
                        productId = baseInfo3.getProductId();
                    } else {
                        productId = null;
                    }
                    PromotionProductStruct promotionProductStruct2 = (PromotionProductStruct) post;
                    PromotionProductBaseStruct baseInfo4 = promotionProductStruct2.getBaseInfo();
                    if (baseInfo4 != null) {
                        productId2 = baseInfo4.getProductId();
                    } else {
                        productId2 = null;
                    }
                    if (TextUtils.equals(productId, productId2)) {
                        PromotionProductBaseStruct baseInfo5 = promotionProductStruct.getBaseInfo();
                        if (baseInfo5 != null) {
                            promotionId = baseInfo5.getPromotionId();
                        } else {
                            promotionId = null;
                        }
                        PromotionProductBaseStruct baseInfo6 = promotionProductStruct2.getBaseInfo();
                        if (baseInfo6 != null) {
                            promotionId2 = baseInfo6.getPromotionId();
                        }
                        if (TextUtils.equals(promotionId, promotionId2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if ((pre instanceof C0DBX) && (post instanceof C0DBX)) {
                    return true;
                }
                if ((pre instanceof C0DBW) && (post instanceof C0DBW)) {
                    return true;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f7215t = fragment;
        this.u = i;
        Context context = recyclerView.getContext();
        setShowFooter(true);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.h = 0;
        this.j = iRoundToInt;
        this.i = 0;
        this.g = iRoundToInt2;
        Integer num = 14;
        this.k = num;
        TextView textView = this.e;
        if (textView != null) {
            Intrinsics.checkNotNull(num);
            textView.setTextSize(num.intValue());
        }
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Intrinsics.checkNotNull(context);
        this.c = companion.getColor(context, R.color.TextReverse3);
        this.b = companion.getColor(context, R.color.TextReverse3);
        String string = companion.getString(context, R.string.__res_0x7f118301, new Object[0]);
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText(string);
        }
        this.d = string;
        resetLoadMoreState();
    }
}
