package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C0DU9;
import X.C0OIF;
import X.C0OP6;
import X.C1358510lLa;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionLinearLayoutManager;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListListingPresenter$initViews$11 extends FunctionReferenceImpl implements Function1<String, Pair<? extends float[], ? extends float[]>> {
    public LivePromotionListListingPresenter$initViews$11(Object obj) {
        super(1, obj, LivePromotionListListingPresenter.class, "getCardLocation", "getCardLocation(Ljava/lang/String;)Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Pair<float[], float[]> invoke(String p0) {
        PromotionLinearLayoutManager promotionLinearLayoutManager;
        C0OIF c0oif;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListListingPresenter livePromotionListListingPresenter = (LivePromotionListListingPresenter) this.receiver;
        if (livePromotionListListingPresenter.f == null || livePromotionListListingPresenter.h == null || (promotionLinearLayoutManager = livePromotionListListingPresenter.g) == null) {
            return null;
        }
        int iFindFirstVisibleItemPosition = promotionLinearLayoutManager.findFirstVisibleItemPosition();
        PromotionLinearLayoutManager promotionLinearLayoutManager2 = livePromotionListListingPresenter.g;
        if (promotionLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager2 = null;
        }
        int iFindLastVisibleItemPosition = promotionLinearLayoutManager2.findLastVisibleItemPosition();
        Iterator<C0OP6> it = livePromotionListListingPresenter.LLJJL().jl1().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getProductId(), p0)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        LivePromotionListPageAdapter livePromotionListPageAdapter = livePromotionListListingPresenter.h;
        if (livePromotionListPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            livePromotionListPageAdapter = null;
        }
        int i2 = iIntValue + (livePromotionListPageAdapter.d ? 1 : 0);
        if (iFindFirstVisibleItemPosition <= i2 && i2 < iFindLastVisibleItemPosition) {
            PromotionRecyclerView promotionRecyclerView = livePromotionListListingPresenter.f;
            if (promotionRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                promotionRecyclerView = null;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = promotionRecyclerView.findViewHolderForAdapterPosition(i2);
            if (!(viewHolderFindViewHolderForAdapterPosition instanceof C0OIF) || (c0oif = (C0OIF) viewHolderFindViewHolderForAdapterPosition) == null) {
                return null;
            }
            float f = C0DU9.LIZJ(c0oif.a.getView(PromotionCardModuleName.CardModule))[0];
            return new Pair<>(new float[]{f, r5[1]}, new float[]{f + r6.getWidth(), r5[1] + r6.getHeight()});
        }
        View view = livePromotionListListingPresenter.getFragment().getView();
        if (view == null) {
            return null;
        }
        float[] fArrLIZ = C1358510lLa.LIZ(view);
        return new Pair<>(fArrLIZ, fArrLIZ);
    }
}
