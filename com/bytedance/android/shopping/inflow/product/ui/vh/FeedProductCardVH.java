package com.bytedance.android.shopping.inflow.product.ui.vh;

import X.C0BPH;
import X.C0XNL;
import X.C20620215fh;
import X.C338810D9w;
import X.C338820D9x;
import X.C339470DCk;
import X.C342080DMl;
import X.C342200DMx;
import X.C342250DNc;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.common.action.ProductFeedActionHelper;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.ui.vh.FeedProductCardVH;
import com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS75S0210000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class FeedProductCardVH extends JediSimpleViewHolder<FeedCard> {
    public final C342080DMl a;
    public final HashMap<PromotionProductStruct, C20620215fh> b;
    public final Lazy c;
    public FeedCard d;
    public boolean e;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ProductFeedViewModel h2() {
        return (ProductFeedViewModel) this.c.getValue();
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
        FeedCard feedCard = this.d;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && this.e) {
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0DNG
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
        this.d = item;
        FeedCardProduct product2 = item.getProduct();
        if (product2 != null && (product = product2.getProduct()) != null) {
            C20620215fh c20620215fh = this.b.get(product);
            if (c20620215fh == null) {
                c20620215fh = new C20620215fh();
                this.b.put(product, c20620215fh);
            }
            ActivityVO activityVOLIZJ = C339470DCk.LIZJ(product);
            C338820D9x c338820D9xLIZ = C338810D9w.LIZ(product);
            this.a.getHeader().LIZ(product, c20620215fh.LIZ, c20620215fh.LIZIZ, null);
            this.a.getPriceSale().LIZ(product, activityVOLIZJ, c338820D9xLIZ, null);
            this.a.getMaskTitle().LIZ(product, c338820D9xLIZ);
            this.a.getRecReason().LIZ(product);
            this.a.getAbilityBar().LIZ(product, c20620215fh.LIZJ, Contants$InflowType.ORIGIN);
        }
    }

    public final void j2(boolean z) {
        final PromotionProductStruct product;
        C342200DMx c342200DMx;
        C342200DMx c342200DMx2;
        C342200DMx c342200DMx3;
        C342200DMx c342200DMx4;
        C342200DMx c342200DMx5;
        C342200DMx c342200DMx6;
        this.e = z;
        if (!z) {
            this.a.getHeader().LIZLLL();
            return;
        }
        FeedCardProduct product2 = ((FeedCard) getItem()).getProduct();
        if (product2 != null) {
            product = product2.getProduct();
        } else {
            product = null;
        }
        if (product != null) {
            C20620215fh c20620215fh = this.b.get(product);
            if (c20620215fh != null && !c20620215fh.LIZIZ) {
                this.a.getHeader().LIZJ();
            }
            ProductCardAbilityComment abilityComment = this.a.getAbilityBar().getAbilityComment();
            if (C342250DNc.LIZ(abilityComment) && c20620215fh != null && !c20620215fh.LIZJ) {
                abilityComment.LIZLLL(product);
                c20620215fh.LIZJ = true;
            }
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0DNH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.getPriceSale().LIZIZ(product);
                }
            }, 500L);
        }
        FeedCard feedCard = this.d;
        if (feedCard != null) {
            C342200DMx c342200DMx7 = h2().c;
            if (c342200DMx7 != null && !c342200DMx7.LJ(feedCard)) {
                return;
            }
            C342200DMx c342200DMx8 = h2().c;
            if (c342200DMx8 != null) {
                c342200DMx8.LJIIZILJ(getAdapterPosition(), null);
            }
            C342200DMx c342200DMx9 = h2().c;
            if (c342200DMx9 != null) {
                c342200DMx9.LJJ(getAdapterPosition(), null, feedCard);
            }
            if (this.a.getRecReason().getShowServiceRight() && (c342200DMx6 = h2().c) != null) {
                c342200DMx6.LIZLLL(getAdapterPosition(), null);
            }
            if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShop()) && (c342200DMx5 = h2().c) != null) {
                c342200DMx5.LJJIIJ(getAdapterPosition(), null, null);
            }
            if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityComment()) && (c342200DMx4 = h2().c) != null) {
                c342200DMx4.LJIILL(getAdapterPosition(), null, null);
            }
            if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShare()) && (c342200DMx3 = h2().c) != null) {
                c342200DMx3.LJJIFFI(getAdapterPosition(), null, null);
            }
            if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityCollect()) && (c342200DMx2 = h2().c) != null) {
                c342200DMx2.LJIILIIL(getAdapterPosition(), null, null);
            }
            if (!C342250DNc.LIZ(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart()) || (c342200DMx = h2().c) == null) {
                return;
            }
            c342200DMx.LJII(getAdapterPosition(), null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedProductCardVH(C342080DMl productCard, HashMap<PromotionProductStruct, C20620215fh> productViewStatusMap, FeedCardProductGlobalRecycler feedCardRecycler) {
        super(productCard);
        Intrinsics.checkNotNullParameter(productCard, "productCard");
        Intrinsics.checkNotNullParameter(productViewStatusMap, "productViewStatusMap");
        Intrinsics.checkNotNullParameter(feedCardRecycler, "feedCardRecycler");
        this.a = productCard;
        this.b = productViewStatusMap;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductFeedViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 38));
        ACListenerS44S0100000_7 aCListenerS44S0100000_7 = new ACListenerS44S0100000_7(this, 42);
        ACListenerS44S0100000_7 aCListenerS44S0100000_72 = new ACListenerS44S0100000_7(this, 40);
        ACListenerS44S0100000_7 aCListenerS44S0100000_73 = new ACListenerS44S0100000_7(this, 41);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.shopping.inflow.product.ui.vh.FeedProductCardVH$abilityCollectClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FeedProductCardVH$abilityCollectClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FeedProductCardVH$abilityCollectClickListener$1 feedProductCardVH$abilityCollectClickListener$1, View view) {
                FeedCardProduct product;
                PromotionProductStruct product2;
                boolean zAreEqual;
                FeedCard feedCard = feedProductCardVH$abilityCollectClickListener$1.a.d;
                String simpleName = null;
                if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null) {
                    FeedProductCardVH feedProductCardVH = feedProductCardVH$abilityCollectClickListener$1.a;
                    PromotionProductExtraStruct extraInfo = product2.getExtraInfo();
                    if (extraInfo != null) {
                        zAreEqual = Intrinsics.areEqual(extraInfo.getFavorited(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (feedProductCardVH.h2().b != null) {
                        ProductFeedActionHelper.LIZIZ(!zAreEqual, product2, new ALambdaS75S0210000_7(zAreEqual, feedProductCardVH, product2, 2));
                    }
                    C342200DMx c342200DMx = feedProductCardVH.h2().c;
                    if (c342200DMx != null) {
                        c342200DMx.LJIIL(feedProductCardVH.getAdapterPosition(), null, null);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(feedProductCardVH$abilityCollectClickListener$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$abilityCollectClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$abilityCollectClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        ACListenerS44S0100000_7 aCListenerS44S0100000_74 = new ACListenerS44S0100000_7(this, 39);
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.bytedance.android.shopping.inflow.product.ui.vh.FeedProductCardVH$abilityBuyClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FeedProductCardVH$abilityBuyClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(FeedProductCardVH$abilityBuyClickListener$1 feedProductCardVH$abilityBuyClickListener$1, View view) throws JSONException {
                String simpleName;
                FeedCardProduct product;
                FeedProductCardVH feedProductCardVH = feedProductCardVH$abilityBuyClickListener$1.a;
                FeedCard feedCard = feedProductCardVH.d;
                if (feedCard != null) {
                    feedProductCardVH.h2().Yk1(feedCard, feedProductCardVH.getAdapterPosition(), new ALambdaS532S0200000_7(feedProductCardVH, feedCard, 110));
                }
                FeedCard feedCard2 = feedProductCardVH$abilityBuyClickListener$1.a.d;
                if (feedCard2 != null && (product = feedCard2.getProduct()) != null && product.getProduct() != null) {
                    FeedProductCardVH feedProductCardVH2 = feedProductCardVH$abilityBuyClickListener$1.a;
                    C342200DMx c342200DMx = feedProductCardVH2.h2().c;
                    if (c342200DMx != null) {
                        c342200DMx.LJIL(feedProductCardVH2.d, feedProductCardVH2.getAdapterPosition(), true, "立即购买", null);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(feedProductCardVH$abilityBuyClickListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$abilityBuyClickListener$1", "com_bytedance_android_shopping_inflow_product_ui_vh_FeedProductCardVH$abilityBuyClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        ACListenerS44S0100000_7 aCListenerS44S0100000_75 = new ACListenerS44S0100000_7(this, 43);
        InterfaceC342360DNn interfaceC342360DNn = new InterfaceC342360DNn() { // from class: X.0DN6
            @Override // X.InterfaceC342360DNn
            public final void LIZ(int i, boolean z, boolean z2) {
                FeedCardProduct product;
                PromotionProductStruct product2;
                C20620215fh c20620215fh;
                C342200DMx c342200DMx = this.LIZ.h2().c;
                if (c342200DMx != null) {
                    c342200DMx.LJJII(i, this.LIZ.getAdapterPosition(), z2, null);
                }
                FeedCard feedCard = this.LIZ.d;
                if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (c20620215fh = this.LIZ.b.get(product2)) != null) {
                    c20620215fh.LIZ = i;
                    c20620215fh.LIZIZ = z;
                }
            }
        };
        InterfaceC344340DVd interfaceC344340DVd = new InterfaceC344340DVd() { // from class: X.0DN8
            @Override // X.InterfaceC344340DVd
            public final void LIZ() {
                FeedProductCardVH feedProductCardVH = this.LIZ;
                FeedCard feedCard = feedProductCardVH.d;
                if (feedCard != null) {
                    ProductFeedViewModel productFeedViewModelH2 = feedProductCardVH.h2();
                    Context context = feedProductCardVH.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    productFeedViewModelH2.al1(context, feedProductCardVH.getAdapterPosition(), feedCard);
                }
            }
        };
        ACListenerS44S0100000_7 aCListenerS44S0100000_76 = new ACListenerS44S0100000_7(this, 44);
        ACListenerS44S0100000_7 aCListenerS44S0100000_77 = new ACListenerS44S0100000_7(this, 46);
        ACListenerS44S0100000_7 aCListenerS44S0100000_78 = new ACListenerS44S0100000_7(this, 47);
        ACListenerS44S0100000_7 aCListenerS44S0100000_79 = new ACListenerS44S0100000_7(this, 45);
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
        productCard.getPriceSale().setWaistRecycler((C0BPH) feedCardRecycler.LIZJ.getValue());
        productCard.getPriceSale().setLabelPriceRecycler((C0BPH) feedCardRecycler.LIZLLL.getValue());
        productCard.getPriceSale().setCommonPriceRecycler((C0BPH) feedCardRecycler.LJ.getValue());
        productCard.getRecReason().setRecTextRecycler(feedCardRecycler.LIZ());
        productCard.getRecReason().setRecCouponRecycler(feedCardRecycler.LIZIZ());
    }
}
