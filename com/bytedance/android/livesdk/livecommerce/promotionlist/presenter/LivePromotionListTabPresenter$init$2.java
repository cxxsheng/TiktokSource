package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2345581Gkz;
import X.C2345921GlX;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryViewHolder;
import com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTabPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public /* synthetic */ class LivePromotionListTabPresenter$init$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public LivePromotionListTabPresenter$init$2(Object obj) {
        super(1, obj, LivePromotionListTabPresenter.class, "updateStyle", "updateStyle(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        boolean z;
        CategoryViewHolder categoryViewHolder;
        final LivePromotionListTabPresenter livePromotionListTabPresenter = (LivePromotionListTabPresenter) this.receiver;
        LivePromotionListScene livePromotionListScene = livePromotionListTabPresenter.LLJJL().K;
        LivePromotionListScene livePromotionListScene2 = LivePromotionListScene.INSTANT_RETAIL_FUSION;
        if (livePromotionListScene == livePromotionListScene2) {
            View view = livePromotionListTabPresenter.getQuery().find(R.id.i75).view();
            view.setPadding(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(12.0f)), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        } else {
            View view2 = livePromotionListTabPresenter.getQuery().find(R.id.i75).view();
            view2.setPadding(0, view2.getPaddingTop(), view2.getPaddingRight(), view2.getPaddingBottom());
        }
        if (livePromotionListTabPresenter.LLJJL().K == livePromotionListScene2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            CategoryExpandView categoryExpandView = livePromotionListTabPresenter.g;
            if (categoryExpandView != null) {
                categoryExpandView.setVisibility(8);
            }
        } else if (livePromotionListTabPresenter.h) {
            CategoryExpandView categoryExpandView2 = livePromotionListTabPresenter.g;
            if (categoryExpandView2 != null) {
                categoryExpandView2.setVisibility(0);
            }
        } else {
            CategoryExpandView categoryExpandView3 = livePromotionListTabPresenter.g;
            if (categoryExpandView3 != null && categoryExpandView3.getVisibility() == 8) {
                CategoryRecyclerView categoryRecyclerView = livePromotionListTabPresenter.e;
                if (categoryRecyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                    categoryRecyclerView = null;
                }
                TimonTransmit.android_view_View_post(categoryRecyclerView, new Runnable() { // from class: X.1GlA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CategoryRecyclerView categoryRecyclerView2 = livePromotionListTabPresenter.e;
                        CategoryRecyclerView categoryRecyclerView3 = null;
                        if (categoryRecyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                            categoryRecyclerView2 = null;
                        }
                        if (!categoryRecyclerView2.canScrollHorizontally(-1)) {
                            CategoryRecyclerView categoryRecyclerView4 = livePromotionListTabPresenter.e;
                            if (categoryRecyclerView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                            } else {
                                categoryRecyclerView3 = categoryRecyclerView4;
                            }
                            if (!categoryRecyclerView3.canScrollHorizontally(1)) {
                                CategoryExpandView categoryExpandView4 = livePromotionListTabPresenter.g;
                                if (categoryExpandView4 != null) {
                                    categoryExpandView4.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                        }
                        LivePromotionListTabPresenter livePromotionListTabPresenter2 = livePromotionListTabPresenter;
                        livePromotionListTabPresenter2.h = true;
                        CategoryExpandView categoryExpandView5 = livePromotionListTabPresenter2.g;
                        if (categoryExpandView5 == null) {
                            return;
                        }
                        categoryExpandView5.setVisibility(0);
                    }
                });
            }
        }
        if (num != null) {
            final int iIntValue = num.intValue();
            final CategoryRecyclerView categoryRecyclerView2 = livePromotionListTabPresenter.e;
            if (categoryRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                categoryRecyclerView2 = null;
            }
            C2345581Gkz c2345581Gkz = categoryRecyclerView2.a;
            if (c2345581Gkz != null) {
                int itemCount = c2345581Gkz.getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = categoryRecyclerView2.findViewHolderForAdapterPosition(i);
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof CategoryViewHolder) && (categoryViewHolder = (CategoryViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                        categoryViewHolder.a.LIZJ(iIntValue);
                    }
                }
            }
            TimonTransmit.android_view_View_post(categoryRecyclerView2, new Runnable() { // from class: X.1Gll
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    C2345581Gkz c2345581Gkz2 = categoryRecyclerView2.a;
                    if (c2345581Gkz2 != null && c2345581Gkz2.j != (i2 = iIntValue)) {
                        c2345581Gkz2.j = i2;
                        c2345581Gkz2.notifyItemRangeChanged(0, c2345581Gkz2.getItemCount(), new C2346621Gmf(i2));
                    }
                }
            });
            if (iIntValue != categoryRecyclerView2.b) {
                C2345921GlX c2345921GlX = C2345921GlX.LIZ;
                int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(8);
                c2345921GlX.getClass();
                RecyclerView.ItemDecoration itemDecorationLIZIZ = C2345921GlX.LIZIZ(iIntValue, iLIZJ, 0, false, z);
                categoryRecyclerView2.LJJ();
                categoryRecyclerView2.addItemDecoration(itemDecorationLIZIZ);
            }
            categoryRecyclerView2.b = iIntValue;
        }
    }
}
