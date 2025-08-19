package com.ss.android.ugc.aweme.search.visualsearch.container.quick.module;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardNativeAnchorPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.CardAnchorUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.IconListModel;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class VisualCardNativeAnchorModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualCardNativeAnchorModule";
    }

    public VisualCardNativeAnchorModule() {
        super(R.id.c4g);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new SearchCardNativeAnchorPresenter() { // from class: X.0YAu
            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardNativeAnchorPresenter
            public final void c0(Aweme aweme) {
                SearchAnchorStruct searchAnchorStruct;
                SearchAnchorInfo anchorInfo;
                IconListModel anchorIcon;
                SearchAnchorStruct searchAnchorStruct2;
                SearchAnchorInfo anchorInfo2;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                SearchCardStaggerModel searchCardStaggerModel = this.i;
                ItemMobParam itemMobParamLIZJ = null;
                if (searchCardStaggerModel != null) {
                    itemMobParamLIZJ = searchCardStaggerModel.LIZJ();
                }
                InterfaceC874140YAv interfaceC874140YAvE0 = e0();
                SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
                if (searchExtraStruct != null && (searchAnchorStruct2 = searchExtraStruct.getSearchAnchorStruct()) != null && (anchorInfo2 = searchAnchorStruct2.getAnchorInfo()) != null) {
                    anchorInfo2.getAnchorIcon();
                }
                PoiStruct poiStruct = aweme.getPoiStruct();
                if (poiStruct != null) {
                    String str = poiStruct.poiName;
                    SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
                    if (searchExtraStruct2 != null && (searchAnchorStruct = searchExtraStruct2.getSearchAnchorStruct()) != null && (anchorInfo = searchAnchorStruct.getAnchorInfo()) != null && (anchorIcon = anchorInfo.getAnchorIcon()) != null) {
                        if (interfaceC874140YAvE0 != null) {
                            interfaceC874140YAvE0.LIZLLL(C2227308hI.LIZJ(anchorIcon.getUri(), anchorIcon.getUrlList()), str);
                        } else {
                            return;
                        }
                    } else {
                        if (interfaceC874140YAvE0 == null) {
                            return;
                        }
                        interfaceC874140YAvE0.LIZJ();
                        interfaceC874140YAvE0.LJFF(Integer.valueOf(R.drawable.__res_0x7f085565), str);
                    }
                    interfaceC874140YAvE0.LIZ(aweme, itemMobParamLIZJ);
                    return;
                }
                if (interfaceC874140YAvE0 == null) {
                    return;
                }
                interfaceC874140YAvE0.LJII();
            }

            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardNativeAnchorPresenter
            public final void d0(Aweme aweme) {
                ItemMobParam itemMobParamLIZJ;
                SimplePromotion simplePromotion;
                String elasticTitle;
                View viewLIZIZ;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                SearchCardStaggerModel searchCardStaggerModel = this.i;
                Map<String, ? extends Object> mapLIZ = null;
                if (searchCardStaggerModel != null) {
                    itemMobParamLIZJ = searchCardStaggerModel.LIZJ();
                } else {
                    itemMobParamLIZJ = null;
                }
                InterfaceC874140YAv interfaceC874140YAvE0 = e0();
                List<SimplePromotion> simplePromotions = aweme.getSimplePromotions();
                Intrinsics.checkNotNullExpressionValue(simplePromotions, "getSimplePromotions(...)");
                if ((!simplePromotions.isEmpty()) && (simplePromotion = (SimplePromotion) CollectionsKt___CollectionsKt.getOrNull(simplePromotions, 0)) != null && (elasticTitle = simplePromotion.getElasticTitle()) != null && elasticTitle.length() != 0) {
                    String elasticTitle2 = simplePromotions.get(0).getElasticTitle();
                    if (interfaceC874140YAvE0 != null) {
                        interfaceC874140YAvE0.LJI();
                        interfaceC874140YAvE0.LJFF(Integer.valueOf(R.drawable.__res_0x7f08556a), elasticTitle2);
                    }
                    SimplePromotion simplePromotion2 = simplePromotions.get(0);
                    if (interfaceC874140YAvE0 != null) {
                        viewLIZIZ = interfaceC874140YAvE0.LIZIZ();
                    } else {
                        viewLIZIZ = null;
                    }
                    Intrinsics.checkNotNullParameter(simplePromotion2, "simplePromotion");
                    ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                    C1027860ckH c1027860ckH = new C1027860ckH();
                    c1027860ckH.LJI = aweme.getAuthorUid();
                    c1027860ckH.LJIIJJI = simplePromotion2.getPromotionId();
                    String str3 = "general_search";
                    if (itemMobParamLIZJ == null || (str = itemMobParamLIZJ.LJII) == null) {
                        str = "general_search";
                    }
                    c1027860ckH.LJ = str;
                    c1027860ckH.LJFF = aweme.getAid();
                    c1027860ckH.LJIILLIIL = Integer.valueOf(aweme.getFollowStatus());
                    c1027860ckH.LJJIFFI = "video_card";
                    if (itemMobParamLIZJ != null && (str2 = itemMobParamLIZJ.LJII) != null) {
                        str3 = str2;
                    }
                    c1027860ckH.LIZIZ = C0YR2.LIZLLL(aweme, "product_entrance_show", str3);
                    c1027860ckH.LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(CardAnchorUtils.LIZIZ(aweme, itemMobParamLIZJ));
                    c1027860ckH.LJJIIJ = "shopping_cart";
                    c1027860ckH.LJIIL = Long.valueOf(simplePromotion2.getPromotionSource());
                    c1027860ckH.LJJII = simplePromotion2.getProductId();
                    if (viewLIZIZ != null) {
                        mapLIZ = SearchCardMobHelper.LIZ(viewLIZIZ, aweme);
                    }
                    c1027860ckH.LJLILLLLZI = mapLIZ;
                    iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
                    return;
                }
                if (interfaceC874140YAvE0 == null) {
                    return;
                }
                interfaceC874140YAvE0.LJII();
            }
        });
        return qGroupPresenter;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel
            if (r0 == 0) goto Ld1
            r2 = r8
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r2 = (com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel) r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r2.f8617m
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r4 = r2.LIZJ()
            if (r1 == 0) goto Ld1
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r1.getSearchExtraStruct()
            r6 = 0
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct r0 = r0.getSearchAnchorStruct()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r1.getSearchExtraStruct()
            r3 = 1
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct r0 = r0.getSearchViewControlStruct()
            if (r0 == 0) goto L54
            boolean r0 = r0.getHideAllAnchor()
            if (r0 != r3) goto L54
        L2f:
            boolean r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.CardAnchorUtils.LJI(r1)
            if (r0 != 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.CardAnchorUtils.LIZLLL(r1)
            if (r0 != 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.CardAnchorUtils.LJIIIIZZ(r1)
            if (r0 != 0) goto L51
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel$AnchorType r1 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel.AnchorType.ANCHOR_NONE
        L43:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.g1 = r1
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel$AnchorType r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel.AnchorType.ANCHOR_NATIVE
            if (r1 == r0) goto L50
            r6 = 8
        L50:
            return r6
        L51:
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel$AnchorType r1 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel.AnchorType.ANCHOR_NATIVE
            goto L43
        L54:
            r5 = 0
            if (r4 == 0) goto Lcf
            java.lang.String r0 = r4.LJJJLL
        L59:
            java.lang.String r3 = "dual"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r1.getSearchExtraStruct()
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct r0 = r0.getSearchAnchorStruct()
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.getSchema()
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r1.getSearchExtraStruct()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct r0 = r0.getSearchAnchorStruct()
            if (r0 == 0) goto L90
            java.lang.String r0 = r0.getRawData()
        L87:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L94
        L8d:
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel$AnchorType r1 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel.AnchorType.ANCHOR_LYNX
            goto L43
        L90:
            r0 = r5
            goto L87
        L92:
            r0 = r5
            goto L71
        L94:
            if (r4 == 0) goto Lcd
            java.lang.String r0 = r4.LJJJLL
        L98:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r1.getSearchExtraStruct()
            if (r0 == 0) goto Lcb
            com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct r0 = r0.getSearchAnchorStruct()
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.getWaterfallLayoutSchema()
        Lae:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r1.getSearchExtraStruct()
            if (r0 == 0) goto Lc4
            com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct r0 = r0.getSearchAnchorStruct()
            if (r0 == 0) goto Lc4
            java.lang.String r5 = r0.getRawData()
        Lc4:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L2f
            goto L8d
        Lcb:
            r0 = r5
            goto Lae
        Lcd:
            r0 = r5
            goto L98
        Lcf:
            r0 = r5
            goto L59
        Ld1:
            int r0 = super.visibility(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.container.quick.module.VisualCardNativeAnchorModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d30ca, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            layoutParams2.width = -2;
            layoutParams2.gravity = 8388691;
            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 8;
            layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
