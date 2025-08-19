package com.bytedance.android.livesdk.livecommerce.promotion.cardV2;

import X.C0OIG;
import X.C0OO5;
import X.C0OP6;
import X.C622640ONn;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.module.PromotionCardRootModule;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS49S1400000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class LivePromotionCardV2 implements ILivePromotionCard, ViewTreeObserver.OnPreDrawListener {
    public final LivePromotionCardArgsV2 a;
    public final QUIManager b;
    public PromotionParams c;
    public boolean d;
    public C0OIG e;
    public final Map<PromotionCardModuleName, Integer> f;
    public final C622640ONn g;
    public final Rect h;

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final PromotionParams getPromotion() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final Map<PromotionCardModuleName, IPromotionUIConfig.Style> getUIConfig() {
        return this.e.a;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        PromotionParams promotionParams;
        View viewRootView = this.b.rootView();
        if (viewRootView.getGlobalVisibleRect(this.h) && viewRootView.isShown() && this.d && (promotionParams = this.c) != null) {
            C0OP6 c0op6 = promotionParams.a;
            this.a.getHistoryMap().doActionIfNotContains("livesdk_show_product", c0op6.getUniTag(), new ALambdaS288S0300000_14(this, promotionParams, c0op6, 13));
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void release() {
        PromotionParams promotionParams = this.c;
        if (promotionParams != null) {
            this.b.bind(PromotionCardRootModule.class, new C0OO5(promotionParams, UpdateType.VIEW_RECYCLED, this.e));
        }
        this.a.LJFF.clearDisposable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.b.rootView().getViewTreeObserver(), this);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void updateUIConfig(Map<PromotionCardModuleName, IPromotionUIConfig.Style> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0OIG c0oig = new C0OIG(config);
        this.e = c0oig;
        PromotionParams promotionParams = this.c;
        if (promotionParams != null) {
            this.b.bind(PromotionCardRootModule.class, new C0OO5(promotionParams, UpdateType.UPDATE_ALL, c0oig));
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

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void LLLIL(PromotionParams promotionParams, UpdateType updateType) {
        String strAppendIndexIfInList;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.c = promotionParams;
        this.d = true;
        this.b.bind(PromotionCardRootModule.class, new C0OO5(promotionParams, updateType, this.e));
        if (updateType != UpdateType.UPDATE_EXPOSE) {
            C0OP6 c0op6 = promotionParams.a;
            LivePromotionCardArgument.BtmInfo btmInfo = this.a.getBtmInfo();
            if (btmInfo == null || (strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$bindNewBst$promotionBtm$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getItemBtm();
                }
            }, c0op6.getIronIndex())) == null) {
                strAppendIndexIfInList = "";
            }
            BstItemBuilder bstItemBuilder = new BstItemBuilder(this.b.rootView());
            bstItemBuilder.setBtm(strAppendIndexIfInList);
            if (c0op6.isLottery()) {
                str = "livesdk_unrec_show_product";
            } else {
                str = "livesdk_show_product";
            }
            bstItemBuilder.setEvent(str);
            if (c0op6.isLottery()) {
                str2 = "live_shopping_lottery";
            } else {
                str2 = "live_shopping";
            }
            bstItemBuilder.setRuleKey(str2);
            bstItemBuilder.setUniqueKey(c0op6.getUniTag());
            bstItemBuilder.setBusinessTagId(R.id.grq);
            bstItemBuilder.setReporter(new LiveBstReport(new ALambdaS190S1100000_14(this, strAppendIndexIfInList, 10), new ALambdaS49S1400000_14(this, strAppendIndexIfInList, c0op6, promotionParams, bstItemBuilder, 1)));
            BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
        }
    }

    public LivePromotionCardV2(ViewGroup parent, LivePromotionCardArgument argument) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = new LivePromotionCardArgsV2(argument, context, new ALambdaS845S0100000_14(this, 169));
        this.a = livePromotionCardArgsV2;
        QUIManager qUIManager = new QUIManager();
        this.b = qUIManager;
        IPromotionUIConfig.Companion.getClass();
        this.e = IPromotionUIConfig.LIZIZ.getValue();
        Pair[] pairArr = {TuplesKt.to(PromotionCardModuleName.Title, Integer.valueOf(R.id.tv_title)), TuplesKt.to(PromotionCardModuleName.ImageAreaModule, Integer.valueOf(R.id.ort)), TuplesKt.to(PromotionCardModuleName.InfoAreaModule, Integer.valueOf(R.id.l6c)), TuplesKt.to(PromotionCardModuleName.PriceAreaModule, Integer.valueOf(R.id.e1p)), TuplesKt.to(PromotionCardModuleName.ButtonAreaModule, Integer.valueOf(R.id.oq__res_0x7f0a627d)), TuplesKt.to(PromotionCardModuleName.BottomModule, Integer.valueOf(R.id.oq__res_0x7f0a627c)), TuplesKt.to(PromotionCardModuleName.CloseModule, Integer.valueOf(R.id.ndy)), TuplesKt.to(PromotionCardModuleName.AddCartModule, Integer.valueOf(R.id.k5d)), TuplesKt.to(PromotionCardModuleName.BuyModule, Integer.valueOf(R.id._2cp_res_0x7f0ab876)), TuplesKt.to(PromotionCardModuleName.CardModule, Integer.valueOf(R.id.l8t))};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        linkedHashMap.put(PromotionCardModuleName.Parent, 0);
        this.f = linkedHashMap;
        C622640ONn c622640ONn = new C622640ONn(this, parent, argument);
        this.g = c622640ONn;
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        PromotionCardRootModule promotionCardRootModule = new PromotionCardRootModule(companion.get(context2).getView(R.layout.__res_0x7f0d3497, parent, false), livePromotionCardArgsV2, c622640ONn, linkedHashMap);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        qUIManager.init((QUIModule) promotionCardRootModule, context3, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(qUIManager.rootView().getViewTreeObserver(), this);
        this.h = new Rect();
    }
}
