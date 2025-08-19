package com.bytedance.android.shopping.inflow.theme.ui.vh;

import X.C0BPH;
import X.C0XNL;
import X.C1886380z4z;
import X.C20620215fh;
import X.C338810D9w;
import X.C338820D9x;
import X.C339470DCk;
import X.C342030DMg;
import X.C342080DMl;
import X.C342200DMx;
import X.C342250DNc;
import X.C342290DNg;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.common.action.ProductFeedActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS75S0210000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ThemeProductCardVH extends JediSimpleViewHolder<FeedCard> {
    public final C342080DMl a;
    public final HashMap<PromotionProductStruct, C20620215fh> b;
    public final C1886380z4z c;
    public final Lazy d;
    public FeedCard e;
    public boolean f;
    public BtmItemBuilder g;
    public BtmItemBuilder h;
    public BtmItemBuilder i;
    public BtmItemBuilder j;
    public BtmItemBuilder k;
    public BtmItemBuilder l;

    /* renamed from: m, reason: collision with root package name */
    public BtmItemBuilder f7153m;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ThemeFeedViewModel h2() {
        return (ThemeFeedViewModel) this.d.getValue();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onPause() {
        super.onPause();
        this.a.getHeader().LIZLLL();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        FeedCardProduct product;
        final PromotionProductStruct product2;
        super.onResume();
        FeedCard feedCard = this.e;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && this.f) {
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0DNI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.getPriceSale().LIZIZ(product2);
                }
            }, 500L);
            this.a.getHeader().LIZJ();
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public final void onBind(FeedCard item) {
        PromotionProductStruct product;
        Intrinsics.checkNotNullParameter(item, "item");
        this.e = item;
        FeedCardProduct product2 = item.getProduct();
        if (product2 != null && (product = product2.getProduct()) != null) {
            C20620215fh c20620215fh = this.b.get(product);
            if (c20620215fh == null) {
                c20620215fh = new C20620215fh();
                this.b.put(product, c20620215fh);
            }
            ActivityVO activityVOLIZJ = C339470DCk.LIZJ(product);
            C338820D9x c338820D9xLIZ = C338810D9w.LIZ(product);
            this.a.getHeader().LIZ(product, c20620215fh.LIZ, c20620215fh.LIZIZ, this.c);
            this.a.getPriceSale().LIZ(product, activityVOLIZJ, c338820D9xLIZ, item.getProductV2());
            this.a.getMaskTitle().LIZ(product, c338820D9xLIZ);
            this.a.getRecReason().LIZ(product);
            this.a.getAbilityBar().LIZ(product, c20620215fh.LIZJ, Contants$InflowType.ORIGIN);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c0214.d9024_i");
        sb.append(getAdapterPosition() + 1);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = Boolean.TRUE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, bool);
        btmItemBuilder.withView(this.a);
        this.g = btmItemBuilder;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("c72469.d9367_i");
        sb2.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(StringBuilderCache.release(sb2), bool);
        btmItemBuilder2.withView(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart());
        this.h = btmItemBuilder2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("c72469.d3627_i");
        sb3.append(getAdapterPosition() + 1);
        String strRelease2 = StringBuilderCache.release(sb3);
        Boolean bool2 = Boolean.FALSE;
        BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder(strRelease2, bool2);
        btmItemBuilder3.withView(this.a.getAbilityBar().getAbilityCollect());
        this.i = btmItemBuilder3;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("c72469.d4430_i");
        sb4.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder4 = new BtmItemBuilder(StringBuilderCache.release(sb4), bool2);
        btmItemBuilder4.withView(this.a.getAbilityBar().getAbilityShare());
        this.j = btmItemBuilder4;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("c72469.d76152_i");
        sb5.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder5 = new BtmItemBuilder(StringBuilderCache.release(sb5), bool);
        btmItemBuilder5.withView(this.a.getAbilityBar().getAbilityComment());
        this.k = btmItemBuilder5;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("c72469.d2028_i");
        sb6.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder6 = new BtmItemBuilder(StringBuilderCache.release(sb6), bool);
        btmItemBuilder6.withView(this.a.getAbilityBar().getAbilityShop());
        this.l = btmItemBuilder6;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("c72469.d6185_i");
        sb7.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder7 = new BtmItemBuilder(StringBuilderCache.release(sb7), bool);
        btmItemBuilder7.withView(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy());
        this.f7153m = btmItemBuilder7;
    }

    public final void j2(boolean z) {
        C342200DMx c342200DMx;
        C342200DMx c342200DMx2;
        C342200DMx c342200DMx3;
        C342200DMx c342200DMx4;
        C342200DMx c342200DMx5;
        C342200DMx c342200DMx6;
        String pageName;
        C342200DMx c342200DMx7;
        PromotionProductStruct product;
        String productId;
        String recommendInfo;
        final PromotionProductStruct product2;
        FeedCardProduct product3;
        PromotionProductStruct product4;
        PromotionProductBaseStruct baseInfo;
        String productId2;
        C342200DMx c342200DMx8;
        String updateProductIdLogExtra;
        this.f = z;
        String strLIZ = null;
        if (z) {
            FeedCard feedCard = this.e;
            if (feedCard != null && (product3 = feedCard.getProduct()) != null && (product4 = product3.getProduct()) != null && (baseInfo = product4.getBaseInfo()) != null && (productId2 = baseInfo.getProductId()) != null && (c342200DMx8 = h2().c) != null) {
                Pair<String, ? extends Object>[] pairArr = new Pair[1];
                InFeedParams inFeedParams = h2().a;
                if (inFeedParams == null || (updateProductIdLogExtra = inFeedParams.getUpdateProductIdLogExtra(productId2)) == null) {
                    updateProductIdLogExtra = "";
                }
                pairArr[0] = TuplesKt.to("label_info", updateProductIdLogExtra);
                c342200DMx8.LIZ(pairArr);
            }
            FeedCardProduct product5 = ((FeedCard) getItem()).getProduct();
            if (product5 != null && (product2 = product5.getProduct()) != null) {
                C20620215fh c20620215fh = this.b.get(product2);
                if (c20620215fh != null && !c20620215fh.LIZIZ) {
                    this.a.getHeader().LIZJ();
                }
                ProductCardAbilityComment abilityComment = this.a.getAbilityBar().getAbilityComment();
                if (C342250DNc.LIZ(abilityComment) && c20620215fh != null && !c20620215fh.LIZJ) {
                    abilityComment.LIZLLL(product2);
                    c20620215fh.LIZJ = true;
                }
                TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0DNJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.getPriceSale().LIZIZ(product2);
                    }
                }, 500L);
            }
            FeedCard feedCard2 = this.e;
            if (feedCard2 != null) {
                C342200DMx c342200DMx9 = h2().c;
                if (c342200DMx9 != null && !c342200DMx9.LJ(feedCard2)) {
                    return;
                }
                FeedCard feedCard3 = this.e;
                if (feedCard3 != null) {
                    if (getAdapterPosition() == 0) {
                        InFeedParams inFeedParams2 = h2().a;
                        if (inFeedParams2 != null) {
                            pageName = inFeedParams2.getPageName();
                        } else {
                            pageName = null;
                        }
                        if (Intrinsics.areEqual(pageName, "feed_product_page") && (c342200DMx7 = h2().c) != null) {
                            BtmItemBuilder btmItemBuilder = this.g;
                            FeedCardProduct product6 = feedCard3.getProduct();
                            if (product6 != null && (product = product6.getProduct()) != null) {
                                Pair[] pairArr2 = new Pair[4];
                                pairArr2[0] = TuplesKt.to("page_name", "feed_product_page");
                                PromotionProductBaseStruct baseInfo2 = product.getBaseInfo();
                                if (baseInfo2 != null) {
                                    productId = baseInfo2.getProductId();
                                } else {
                                    productId = null;
                                }
                                pairArr2[1] = TuplesKt.to("product_id", productId);
                                FeedCardProduct product7 = feedCard3.getProduct();
                                if (product7 != null) {
                                    recommendInfo = product7.getRecommendInfo();
                                } else {
                                    recommendInfo = null;
                                }
                                pairArr2[2] = TuplesKt.to("recommend_info", recommendInfo);
                                C342030DMg respExtra = feedCard3.getRespExtra();
                                if (respExtra != null) {
                                    strLIZ = respExtra.LIZ();
                                }
                                pairArr2[3] = TuplesKt.to("request_id", strLIZ);
                                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                                C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
                                c342200DMx7.LIZIZ("enter_feed_product_page", mapMutableMapOf);
                            }
                        }
                    }
                    C342200DMx c342200DMx10 = h2().c;
                    if (c342200DMx10 != null) {
                        c342200DMx10.LJIIZILJ(getAdapterPosition(), this.g);
                    }
                    C342200DMx c342200DMx11 = h2().c;
                    if (c342200DMx11 != null) {
                        c342200DMx11.LJJ(getAdapterPosition(), this.g, feedCard3);
                    }
                }
                if (this.a.getRecReason().getShowServiceRight() && (c342200DMx6 = h2().c) != null) {
                    c342200DMx6.LIZLLL(getAdapterPosition(), this.g);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShop()) && (c342200DMx5 = h2().c) != null) {
                    c342200DMx5.LJJIIJ(getAdapterPosition(), this.l, this.e);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityComment()) && (c342200DMx4 = h2().c) != null) {
                    c342200DMx4.LJIILL(getAdapterPosition(), this.k, this.e);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShare()) && (c342200DMx3 = h2().c) != null) {
                    c342200DMx3.LJJIFFI(getAdapterPosition(), this.j, this.e);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityCollect()) && (c342200DMx2 = h2().c) != null) {
                    c342200DMx2.LJIILIIL(getAdapterPosition(), this.i, this.e);
                }
                if (!C342250DNc.LIZ(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart()) || (c342200DMx = h2().c) == null) {
                    return;
                }
                c342200DMx.LJII(getAdapterPosition(), this.h, this.e);
                return;
            }
            return;
        }
        this.a.getHeader().LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeProductCardVH(C342080DMl productCard, HashMap<PromotionProductStruct, C20620215fh> productViewStatusMap, FeedCardProductGlobalRecycler productCardRecycler, C1886380z4z imageCallerContext) {
        super(productCard);
        Intrinsics.checkNotNullParameter(productCard, "productCard");
        Intrinsics.checkNotNullParameter(productViewStatusMap, "productViewStatusMap");
        Intrinsics.checkNotNullParameter(productCardRecycler, "productCardRecycler");
        Intrinsics.checkNotNullParameter(imageCallerContext, "imageCallerContext");
        this.a = productCard;
        this.b = productViewStatusMap;
        this.c = imageCallerContext;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ThemeFeedViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 43));
        ACListenerS44S0100000_7 aCListenerS44S0100000_7 = new ACListenerS44S0100000_7(this, 53);
        ACListenerS44S0100000_7 aCListenerS44S0100000_72 = new ACListenerS44S0100000_7(this, 51);
        ACListenerS44S0100000_7 aCListenerS44S0100000_73 = new ACListenerS44S0100000_7(this, 52);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH$abilityCollectClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ThemeProductCardVH$abilityCollectClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ThemeProductCardVH$abilityCollectClickListener$1 themeProductCardVH$abilityCollectClickListener$1, View view) {
                String simpleName;
                FeedCardProduct product;
                PromotionProductStruct product2;
                boolean zAreEqual;
                FeedCard feedCard = themeProductCardVH$abilityCollectClickListener$1.a.e;
                if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
                    ThemeProductCardVH themeProductCardVH = themeProductCardVH$abilityCollectClickListener$1.a;
                    PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
                    if (extraInfo != null) {
                        zAreEqual = Intrinsics.areEqual(extraInfo.getFavorited(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (themeProductCardVH.h2().b != null) {
                        ProductFeedActionHelper.LIZIZ(!zAreEqual, product2, new ALambdaS75S0210000_7(zAreEqual, themeProductCardVH, product2, 3));
                    }
                    C342200DMx c342200DMx = themeProductCardVH.h2().c;
                    if (c342200DMx != null) {
                        c342200DMx.LJIIL(themeProductCardVH.getAdapterPosition(), themeProductCardVH.i, themeProductCardVH.e);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(themeProductCardVH$abilityCollectClickListener$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$abilityCollectClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$abilityCollectClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        ACListenerS44S0100000_7 aCListenerS44S0100000_74 = new ACListenerS44S0100000_7(this, 50);
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH$abilityBuyClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ThemeProductCardVH$abilityBuyClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ThemeProductCardVH$abilityBuyClickListener$1 themeProductCardVH$abilityBuyClickListener$1, View view) throws JSONException {
                String simpleName;
                FeedCardProduct product;
                ThemeProductCardVH themeProductCardVH = themeProductCardVH$abilityBuyClickListener$1.a;
                FeedCard feedCard = themeProductCardVH.e;
                if (feedCard != null) {
                    themeProductCardVH.h2().Yk1(feedCard, themeProductCardVH.getAdapterPosition(), new ALambdaS532S0200000_7(themeProductCardVH, feedCard, 113), themeProductCardVH.f7153m);
                }
                FeedCard feedCard2 = themeProductCardVH$abilityBuyClickListener$1.a.e;
                if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
                    ThemeProductCardVH themeProductCardVH2 = themeProductCardVH$abilityBuyClickListener$1.a;
                    C342200DMx c342200DMx = themeProductCardVH2.h2().c;
                    if (c342200DMx != null) {
                        c342200DMx.LJIL(themeProductCardVH2.e, themeProductCardVH2.getAdapterPosition(), true, "立即购买", themeProductCardVH2.f7153m);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(themeProductCardVH$abilityBuyClickListener$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$abilityBuyClickListener$1", "com_bytedance_android_shopping_inflow_theme_ui_vh_ThemeProductCardVH$abilityBuyClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        ACListenerS44S0100000_7 aCListenerS44S0100000_75 = new ACListenerS44S0100000_7(this, 54);
        InterfaceC342360DNn interfaceC342360DNn = new InterfaceC342360DNn() { // from class: X.0DN3
            @Override // X.InterfaceC342360DNn
            public final void LIZ(int i, boolean z, boolean z2) {
                FeedCardProduct product;
                PromotionProductStruct product2;
                C20620215fh c20620215fh;
                int currentSelected = this.LIZ.a.getHeader().getCurrentSelected();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c0214.d9024_i");
                sb.append(this.LIZ.getAdapterPosition() + 1);
                sb.append("_i");
                sb.append(currentSelected + 1);
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
                btmItemBuilder.withView(this.LIZ.a.getHeader());
                C342200DMx c342200DMx = this.LIZ.h2().c;
                if (c342200DMx != null) {
                    c342200DMx.LJJII(i, this.LIZ.getAdapterPosition(), z2, btmItemBuilder);
                }
                FeedCard feedCard = this.LIZ.e;
                if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (c20620215fh = this.LIZ.b.get(product2)) != null) {
                    c20620215fh.LIZ = i;
                    c20620215fh.LIZIZ = z;
                }
            }
        };
        InterfaceC344340DVd interfaceC344340DVd = new InterfaceC344340DVd() { // from class: X.0DN5
            @Override // X.InterfaceC344340DVd
            public final void LIZ() {
                ThemeProductCardVH themeProductCardVH = this.LIZ;
                FeedCard feedCard = themeProductCardVH.e;
                if (feedCard != null) {
                    int itemCount = themeProductCardVH.a.getHeader().getItemCount() - 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("c0214.d9024_i");
                    sb.append(themeProductCardVH.getAdapterPosition() + 1);
                    sb.append("_i");
                    sb.append(itemCount + 1);
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.TRUE);
                    btmItemBuilder.withView(themeProductCardVH.a.getHeader());
                    ThemeFeedViewModel themeFeedViewModelH2 = themeProductCardVH.h2();
                    Context context = themeProductCardVH.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    themeFeedViewModelH2.al1(context, themeProductCardVH.getAdapterPosition(), feedCard, btmItemBuilder);
                }
            }
        };
        ACListenerS44S0100000_7 aCListenerS44S0100000_76 = new ACListenerS44S0100000_7(this, 55);
        ACListenerS44S0100000_7 aCListenerS44S0100000_77 = new ACListenerS44S0100000_7(this, 57);
        ACListenerS44S0100000_7 aCListenerS44S0100000_78 = new ACListenerS44S0100000_7(this, 58);
        ACListenerS44S0100000_7 aCListenerS44S0100000_79 = new ACListenerS44S0100000_7(this, 56);
        productCard.getHeader().LIZIZ(interfaceC342360DNn, aCListenerS44S0100000_75, interfaceC344340DVd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getPriceSale(), aCListenerS44S0100000_76);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getPriceSale().getTvSales(), aCListenerS44S0100000_77);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getMaskTitle(), aCListenerS44S0100000_78);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getRecReason(), aCListenerS44S0100000_79);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityShop(), aCListenerS44S0100000_7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityComment(), aCListenerS44S0100000_72);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityShare(), aCListenerS44S0100000_73);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityCollect(), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart(), aCListenerS44S0100000_74);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy(), onClickListener2);
        productCard.getPriceSale().setWaistRecycler((C0BPH) productCardRecycler.LIZJ.getValue());
        productCard.getPriceSale().setLabelPriceRecycler((C0BPH) productCardRecycler.LIZLLL.getValue());
        productCard.getPriceSale().setCommonPriceRecycler((C0BPH) productCardRecycler.LJ.getValue());
        productCard.getRecReason().setRecTextRecycler(productCardRecycler.LIZ());
        productCard.getRecReason().setRecCouponRecycler(productCardRecycler.LIZIZ());
    }
}
