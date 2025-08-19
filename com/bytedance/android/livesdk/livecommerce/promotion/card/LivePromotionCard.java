package com.bytedance.android.livesdk.livecommerce.promotion.card;

import X.C0OIG;
import X.C0OP6;
import X.C621580OJl;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemRootModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionCard implements ILivePromotionCard, ViewTreeObserver.OnPreDrawListener {
    public final LivePromotionCardArgs a;
    public final QUIManager b;
    public C621580OJl c;
    public boolean d;
    public C0OIG e;
    public final Map<PromotionCardModuleName, Integer> f;
    public final Rect g;

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final Map<PromotionCardModuleName, IPromotionUIConfig.Style> getUIConfig() {
        return this.e.a;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final PromotionParams getPromotion() {
        C621580OJl c621580OJl = this.c;
        if (c621580OJl != null) {
            return c621580OJl.b;
        }
        return null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        PromotionParams promotion;
        View viewRootView = this.b.rootView();
        if (viewRootView.getGlobalVisibleRect(this.g) && viewRootView.isShown() && this.d && (promotion = getPromotion()) != null) {
            C0OP6 c0op6 = promotion.a;
            ECEventHistoryMap historyMap = this.a.getHistoryMap();
            String uniTag = c0op6.getUniTag();
            if (uniTag == null) {
                uniTag = "";
            }
            historyMap.doActionIfNotContains("livesdk_show_product", uniTag, new ALambdaS288S0300000_14(this, promotion, c0op6, 10));
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void release() {
        C621580OJl c621580OJl = this.c;
        if (c621580OJl != null) {
            this.b.bind(ListItemRootModule.class, new PromotionCardItem(c621580OJl, UpdateType.VIEW_RECYCLED, this.e));
        }
        this.a.LJFF.clearDisposable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.b.rootView().getViewTreeObserver(), this);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void updateUIConfig(Map<PromotionCardModuleName, IPromotionUIConfig.Style> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0OIG c0oig = new C0OIG(config);
        this.e = c0oig;
        C621580OJl c621580OJl = this.c;
        if (c621580OJl != null) {
            this.b.bind(ListItemRootModule.class, new PromotionCardItem(c621580OJl, UpdateType.UPDATE_ALL, c0oig));
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final View getView(PromotionCardModuleName module) {
        Intrinsics.checkNotNullParameter(module, "module");
        Integer num = (Integer) ((LinkedHashMap) this.f).get(module);
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return this.b.rootView();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b.rootView(), iIntValue);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return this.b.rootView();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIL(final com.bytedance.android.ec.common.api.jump.model.PromotionParams r12, com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r13) {
        /*
            r11 = this;
            java.lang.String r0 = "promotionParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "updateType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r5 = r11
            X.0OJl r0 = r5.c
            r1 = 0
            if (r0 == 0) goto Lcf
            com.bytedance.android.ec.common.api.jump.model.PromotionParams r0 = r0.b
        L12:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
            if (r0 == 0) goto L26
            X.0OJl r0 = r5.c
            if (r0 == 0) goto L1e
            com.bytedance.android.ec.model.promotion.ECUIPromotion r1 = r0.a
        L1e:
            X.0OP6 r0 = r12.a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4a
        L26:
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r0 = r12.getParent()
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r4 = com.bytedance.android.ec.common.api.jump.model.BaseParamsKt.orEmpty(r0)
            java.lang.Class<X.0OJl> r0 = X.C621580OJl.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            X.0OJm r2 = new X.0OJm
            X.0OP6 r1 = r12.a
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.ec.model.promotion.ECUIPromotion r1 = (com.bytedance.android.ec.model.promotion.ECUIPromotion) r1
            r2.<init>(r1, r12)
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r0 = r4.buildParams(r3, r2)
            X.0OJl r0 = (X.C621580OJl) r0
            r5.c = r0
        L4a:
            X.0OJl r8 = r5.c
            if (r8 == 0) goto Lc8
            r0 = 1
            r5.d = r0
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r3 = r5.b
            java.lang.Class<com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemRootModule> r2 = com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemRootModule.class
            com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem r1 = new com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem
            X.0OIG r0 = r5.e
            r1.<init>(r8, r13, r0)
            r3.bind(r2, r1)
            com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType.UPDATE_EXPOSE
            if (r13 == r0) goto Lc8
            com.bytedance.android.ec.model.promotion.ECUIPromotion r7 = r8.a
            com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs r0 = r5.a
            com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument$BtmInfo r2 = r0.getBtmInfo()
            if (r2 == 0) goto L79
            com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1 r1 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1
                static {
                    /*
                        com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1 r0 = new com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1) com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1.INSTANCE com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument$BtmInfo> r3 = com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument.BtmInfo.class
                        java.lang.String r2 = "getItemBtm()Ljava/lang/String;"
                        r1 = 0
                        java.lang.String r0 = "itemBtm"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument$BtmInfo r2 = (com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument.BtmInfo) r2
                        java.lang.String r0 = r2.getItemBtm()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$promotionBtm$1.get(java.lang.Object):java.lang.Object");
                }
            }
            int r0 = r7.getIronIndex()
            java.lang.String r6 = r2.appendIndexIfInList(r1, r0)
            if (r6 != 0) goto L7b
        L79:
            java.lang.String r6 = ""
        L7b:
            com.bytedance.android.bst.api.BstItemBuilder r9 = new com.bytedance.android.bst.api.BstItemBuilder
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r5.b
            android.view.View r0 = r0.rootView()
            r9.<init>(r0)
            r9.setBtm(r6)
            boolean r0 = r7.isLottery()
            if (r0 == 0) goto Lcc
            java.lang.String r0 = "livesdk_unrec_show_product"
        L91:
            r9.setEvent(r0)
            boolean r0 = r7.isLottery()
            if (r0 == 0) goto Lc9
            java.lang.String r0 = "live_shopping_lottery"
        L9c:
            r9.setRuleKey(r0)
            java.lang.String r0 = r7.getUniTag()
            r9.setUniqueKey(r0)
            r0 = 2131374023(0x7f0a2fc7, float:1.8368154E38)
            r9.setBusinessTagId(r0)
            com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport r1 = new com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport
            com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$builder$1$1 r0 = new com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$bindNewBst$builder$1$1
            r0.<init>()
            kotlin.jvm.internal.ALambdaS49S1400000_14 r4 = new kotlin.jvm.internal.ALambdaS49S1400000_14
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r1.<init>(r0, r4)
            r9.setReporter(r1)
            com.bytedance.android.bst.api.BstSDK r1 = com.bytedance.android.bst.api.BstSDK.INSTANCE
            com.bytedance.android.bst.api.BstItem r0 = com.bytedance.android.ec.core.utils.BtmUtilsKt.LJII(r9)
            r1.autoShowTrack(r0)
        Lc8:
            return
        Lc9:
            java.lang.String r0 = "live_shopping"
            goto L9c
        Lcc:
            java.lang.String r0 = "livesdk_show_product"
            goto L91
        Lcf:
            r0 = r1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard.LLLIL(com.bytedance.android.ec.common.api.jump.model.PromotionParams, com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType):void");
    }

    public LivePromotionCard(ViewGroup parent, LivePromotionCardArgument argument) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(argument, "argument");
        LivePromotionCardArgs livePromotionCardArgs = new LivePromotionCardArgs(argument.getBtmInfo(), argument.getContainerHandler(), argument.getJumpDispatcherListener(), argument.getReportIntercept(), argument.getHistoryMap());
        this.a = livePromotionCardArgs;
        QUIManager qUIManager = new QUIManager();
        this.b = qUIManager;
        IPromotionUIConfig.Companion.getClass();
        this.e = IPromotionUIConfig.Companion.LIZ();
        Pair[] pairArr = {TuplesKt.to(PromotionCardModuleName.Title, Integer.valueOf(R.id.tv_title)), TuplesKt.to(PromotionCardModuleName.ImageAreaModule, Integer.valueOf(R.id.ort)), TuplesKt.to(PromotionCardModuleName.InfoAreaModule, Integer.valueOf(R.id.l6c)), TuplesKt.to(PromotionCardModuleName.PriceAreaModule, Integer.valueOf(R.id.e1p)), TuplesKt.to(PromotionCardModuleName.ButtonAreaModule, Integer.valueOf(R.id.oq__res_0x7f0a627d)), TuplesKt.to(PromotionCardModuleName.BottomModule, Integer.valueOf(R.id.oq__res_0x7f0a627c)), TuplesKt.to(PromotionCardModuleName.TopModule, Integer.valueOf(R.id.i8s)), TuplesKt.to(PromotionCardModuleName.CloseModule, Integer.valueOf(R.id.ndy)), TuplesKt.to(PromotionCardModuleName.AddCartModule, Integer.valueOf(R.id.k5d)), TuplesKt.to(PromotionCardModuleName.BuyModule, Integer.valueOf(R.id._2cp_res_0x7f0ab876)), TuplesKt.to(PromotionCardModuleName.CardModule, Integer.valueOf(R.id.l8t))};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        linkedHashMap.put(PromotionCardModuleName.Parent, 0);
        this.f = linkedHashMap;
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ListItemRootModule listItemRootModule = new ListItemRootModule(companion.get(context).getView(R.layout.__res_0x7f0d3486, parent, false), livePromotionCardArgs, linkedHashMap, new ALambdaS845S0100000_14(this, 155));
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        qUIManager.init((QUIModule) listItemRootModule, context2, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(qUIManager.rootView().getViewTreeObserver(), this);
        this.g = new Rect();
    }
}
