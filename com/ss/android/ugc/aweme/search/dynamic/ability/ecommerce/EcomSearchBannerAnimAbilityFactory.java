package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.AbstractC892640YtH;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class EcomSearchBannerAnimAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile EcomSearchBannerAnimAbilityFactory LIZ;

    public static EcomSearchBannerAnimAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (EcomSearchBannerAnimAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new EcomSearchBannerAnimAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "EcomSearchBannerAnim";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0YvD
            public SearchAggregateCommodity c;

            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "EcomSearchBannerAnim";
            }

            public final AbsSearchViewHolder LJIILL() {
                InterfaceC889970Yoy interfaceC889970YoyLIZJ;
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                if (interfaceC889820YojLJIIJ != null) {
                    interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
                } else {
                    interfaceC889970YoyLIZJ = null;
                }
                if (!(interfaceC889970YoyLIZJ instanceof AbsSearchViewHolder)) {
                    return null;
                }
                return (AbsSearchViewHolder) interfaceC889970YoyLIZJ;
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJII() {
                int rank;
                String cardSlotType;
                AbsSearchViewHolder absSearchViewHolderLJIILL;
                View view;
                ViewGroup.LayoutParams layoutParams;
                AbsSearchViewHolder absSearchViewHolderLJIILL2;
                View view2;
                ViewGroup.LayoutParams layoutParams2;
                int i;
                SearchShopWindowControlInfo controlInfo;
                SearchAggregateCommodity searchAggregateCommodity = this.c;
                int i2 = 0;
                if (searchAggregateCommodity != null) {
                    rank = searchAggregateCommodity.getRank();
                } else {
                    rank = 0;
                }
                SearchAggregateCommodity searchAggregateCommodity2 = this.c;
                if (searchAggregateCommodity2 != null && (controlInfo = searchAggregateCommodity2.getControlInfo()) != null) {
                    cardSlotType = controlInfo.getCardSlotType();
                } else {
                    cardSlotType = null;
                }
                if (Intrinsics.areEqual(cardSlotType, "ecom_search_marketing_banner") && (absSearchViewHolderLJIILL2 = LJIILL()) != null && (view2 = absSearchViewHolderLJIILL2.itemView) != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                    if (rank == 0) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    layoutParams2.height = i;
                }
                SearchAggregateCommodity searchAggregateCommodity3 = this.c;
                if (searchAggregateCommodity3 != null && searchAggregateCommodity3.getBannerNeedAnim() && (absSearchViewHolderLJIILL = LJIILL()) != null && (view = absSearchViewHolderLJIILL.itemView) != null && (layoutParams = view.getLayoutParams()) != null) {
                    if (rank == 0) {
                        i2 = 1;
                    }
                    layoutParams.height = i2;
                }
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJ(C893960YvP cardData) {
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                this.b = cardData;
                this.c = C889660YoT.LIZLLL(cardData);
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                Context context;
                String cardTypeName;
                final ViewGroup viewGroup;
                int i;
                SearchCommodityDynamicPatch dynamicPatch;
                View view;
                SearchAggregateCommodity searchAggregateCommodity = this.c;
                if (searchAggregateCommodity != null && searchAggregateCommodity.getBannerNeedAnim()) {
                    float fLIZ = C893850YvE.LIZ.LIZ();
                    AbsSearchViewHolder absSearchViewHolderLJIILL = LJIILL();
                    View view2 = null;
                    if (absSearchViewHolderLJIILL != null && (view = absSearchViewHolderLJIILL.itemView) != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    final int iLIZ = (int) DuxUnitExtensionKt.LIZ(context, fLIZ);
                    SearchAggregateCommodity searchAggregateCommodity2 = this.c;
                    if (searchAggregateCommodity2 != null && (dynamicPatch = searchAggregateCommodity2.getDynamicPatch()) != null) {
                        cardTypeName = dynamicPatch.getCardTypeName();
                    } else {
                        cardTypeName = null;
                    }
                    if (Intrinsics.areEqual(cardTypeName, "ecom_search_marketing_banner")) {
                        AbsSearchViewHolder absSearchViewHolderLJIILL2 = LJIILL();
                        if (absSearchViewHolderLJIILL2 != null) {
                            view2 = absSearchViewHolderLJIILL2.itemView;
                        }
                        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                            SearchAggregateCommodity searchAggregateCommodity3 = this.c;
                            if (searchAggregateCommodity3 != null && searchAggregateCommodity3.getRank() != 0) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, iLIZ);
                            valueAnimatorOfInt.setDuration(400L);
                            valueAnimatorOfInt.setInterpolator(new C1383480lzr());
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) viewGroup, 244));
                            Intrinsics.checkNotNull(valueAnimatorOfInt);
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.03Yi
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    if (viewGroup.getLayoutParams().height != iLIZ) {
                                        viewGroup.getLayoutParams().height = iLIZ;
                                        viewGroup.requestLayout();
                                    }
                                }
                            });
                            valueAnimatorOfInt.start();
                            SearchAggregateCommodity searchAggregateCommodity4 = this.c;
                            if (searchAggregateCommodity4 != null) {
                                searchAggregateCommodity4.setBannerNeedAnim(false);
                            }
                        }
                    }
                }
            }
        };
    }
}
