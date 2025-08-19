package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemBottomCarryNewView;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemBottomCarryModule extends QUIModule {
    public final View a;
    public final LivePromotionCardArgs b;
    public final ILigoContext<?> c;
    public final Lazy<ILigoViewManager> d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ListItemBottomCarryModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final LivePromotionCardArgs livePromotionCardArgs = this.b;
        final ILigoContext<?> iLigoContext = this.c;
        final Lazy<ILigoViewManager> lazy = this.d;
        return new QPresenter(livePromotionCardArgs, iLigoContext, lazy) { // from class: X.0OPL
            public final LivePromotionCardArgs a;
            public final ILigoContext<?> b;
            public final Lazy<ILigoViewManager> c;
            public boolean d;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                PromotionCardItem promotionCardItem;
                DynamicRegion bottomDynamicRegion;
                Integer numValueOf;
                Lazy<? extends ILigoViewManager> lazy2;
                ILigoViewManager value;
                Lazy<? extends ILigoViewManager> lazy3;
                ILigoViewManager value2;
                Integer numValueOf2;
                if ((qModel instanceof PromotionCardItem) && (promotionCardItem = (PromotionCardItem) qModel) != null) {
                    if (!this.d) {
                        this.d = true;
                        ListItemBottomCarryNewView listItemBottomCarryNewView = (ListItemBottomCarryNewView) getQuery().view();
                        LivePromotionCardArgs argument = this.a;
                        Lazy<ILigoViewManager> lazy4 = this.c;
                        ILigoContext<?> iLigoContext2 = this.b;
                        listItemBottomCarryNewView.getClass();
                        Intrinsics.checkNotNullParameter(argument, "argument");
                        listItemBottomCarryNewView.a = lazy4;
                        listItemBottomCarryNewView.b = iLigoContext2;
                    }
                    int i = C0OPS.LIZ[promotionCardItem.b.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            ListItemBottomCarryNewView listItemBottomCarryNewView2 = (ListItemBottomCarryNewView) getQuery().view();
                            DynamicRegion dynamicRegion = listItemBottomCarryNewView2.c;
                            if (dynamicRegion != null) {
                                numValueOf2 = Integer.valueOf(dynamicRegion.getDynamicType());
                            } else {
                                numValueOf2 = null;
                            }
                            int value3 = DynamicType.NATIVE.getValue();
                            if (numValueOf2 != null && numValueOf2.intValue() == value3) {
                                listItemBottomCarryNewView2.LIZIZ();
                            } else {
                                int value4 = DynamicType.LYNX.getValue();
                                if (numValueOf2 != null && numValueOf2.intValue() == value4) {
                                    listItemBottomCarryNewView2.LIZ();
                                }
                            }
                            listItemBottomCarryNewView2.c = null;
                            return;
                        }
                        return;
                    }
                    ListItemBottomCarryNewView listItemBottomCarryNewView3 = (ListItemBottomCarryNewView) getQuery().view();
                    listItemBottomCarryNewView3.getClass();
                    C624140OTh dynamicSlot = promotionCardItem.a.a.getDynamicSlot();
                    if (dynamicSlot == null || (bottomDynamicRegion = dynamicSlot.LIZIZ()) == null) {
                        bottomDynamicRegion = promotionCardItem.a.a.getClientData().getBottomDynamicRegion();
                    }
                    if (bottomDynamicRegion != null) {
                        String productId = promotionCardItem.a.a.getProductId();
                        listItemBottomCarryNewView3.setVisibility(0);
                        int dynamicType = bottomDynamicRegion.getDynamicType();
                        if (dynamicType == DynamicType.NATIVE.getValue()) {
                            listItemBottomCarryNewView3.setVisibility(0);
                            Lazy<? extends ILigoViewManager> lazy5 = listItemBottomCarryNewView3.a;
                            if (lazy5 != null && lazy5.isInitialized() && (lazy3 = listItemBottomCarryNewView3.a) != null && (value2 = lazy3.getValue()) != null) {
                                ILigoViewManager.DefaultImpls.load$default(value2, listItemBottomCarryNewView3, bottomDynamicRegion, true, null, 8, null);
                            }
                        } else if (dynamicType == DynamicType.LYNX.getValue()) {
                            listItemBottomCarryNewView3.setVisibility(0);
                            Lazy<? extends ILigoViewManager> lazy6 = listItemBottomCarryNewView3.a;
                            if (lazy6 != null && lazy6.isInitialized() && (lazy2 = listItemBottomCarryNewView3.a) != null && (value = lazy2.getValue()) != null) {
                                value.LIZIZ(listItemBottomCarryNewView3, bottomDynamicRegion, productId, true, null);
                            }
                        }
                        listItemBottomCarryNewView3.c = bottomDynamicRegion;
                        return;
                    }
                    DynamicRegion dynamicRegion2 = listItemBottomCarryNewView3.c;
                    if (dynamicRegion2 != null) {
                        numValueOf = Integer.valueOf(dynamicRegion2.getDynamicType());
                    } else {
                        numValueOf = null;
                    }
                    int value5 = DynamicType.NATIVE.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value5) {
                        listItemBottomCarryNewView3.LIZIZ();
                    } else {
                        int value6 = DynamicType.LYNX.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value6) {
                            listItemBottomCarryNewView3.LIZ();
                        }
                    }
                    listItemBottomCarryNewView3.c = null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(livePromotionCardArgs, "arguments");
                Intrinsics.checkNotNullParameter(lazy, "ligoViewManager");
                this.a = livePromotionCardArgs;
                this.b = iLigoContext;
                this.c = lazy;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListItemBottomCarryModule(View rootView, LivePromotionCardArgs arguments, ILigoContext<?> ligoContext, Lazy<? extends ILigoViewManager> ligoViewManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(ligoContext, "ligoContext");
        Intrinsics.checkNotNullParameter(ligoViewManager, "ligoViewManager");
        this.a = rootView;
        this.b = arguments;
        this.c = ligoContext;
        this.d = ligoViewManager;
    }
}
