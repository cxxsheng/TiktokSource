package com.bytedance.android.shopping.inflow.common.ui.vh;

import X.C0BPH;
import X.C0DNT;
import X.C0XNL;
import X.C1886380z4z;
import X.C20620215fh;
import X.C338810D9w;
import X.C338820D9x;
import X.C339470DCk;
import X.C342030DMg;
import X.C342080DMl;
import X.C342090DMm;
import X.C342200DMx;
import X.C342250DNc;
import X.C342290DNg;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import Y.ACListenerS44S0100000_7;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.ui.vh.InFeedCardProductVH;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class InFeedCardProductVH extends JediSimpleViewHolder<FeedCard> implements View.OnClickListener {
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
    public BtmItemBuilder f7144m;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InFeedCardViewModel i2() {
        return (InFeedCardViewModel) this.d.getValue();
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
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0DN9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.getPriceSale().LIZIZ(product2);
                }
            }, 500L);
            this.a.getHeader().LIZJ();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, InFeedCardProductVH.class.getName());
            h2(this, view);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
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
        sb.append(getAdapterPosition());
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = Boolean.TRUE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, bool);
        btmItemBuilder.withView(this.a);
        this.g = btmItemBuilder;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("c72469.d9367_i");
        sb2.append(getAdapterPosition());
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(StringBuilderCache.release(sb2), bool);
        btmItemBuilder2.withView(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart());
        this.h = btmItemBuilder2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("c72469.d3627_i");
        sb3.append(getAdapterPosition());
        String strRelease2 = StringBuilderCache.release(sb3);
        Boolean bool2 = Boolean.FALSE;
        BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder(strRelease2, bool2);
        btmItemBuilder3.withView(this.a.getAbilityBar().getAbilityCollect());
        this.i = btmItemBuilder3;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("c72469.d4430_i");
        sb4.append(getAdapterPosition());
        BtmItemBuilder btmItemBuilder4 = new BtmItemBuilder(StringBuilderCache.release(sb4), bool2);
        btmItemBuilder4.withView(this.a.getAbilityBar().getAbilityShare());
        this.j = btmItemBuilder4;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("c72469.d76152_i");
        sb5.append(getAdapterPosition());
        BtmItemBuilder btmItemBuilder5 = new BtmItemBuilder(StringBuilderCache.release(sb5), bool);
        btmItemBuilder5.withView(this.a.getAbilityBar().getAbilityComment());
        this.k = btmItemBuilder5;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("c72469.d2028_i");
        sb6.append(getAdapterPosition());
        BtmItemBuilder btmItemBuilder6 = new BtmItemBuilder(StringBuilderCache.release(sb6), bool);
        btmItemBuilder6.withView(this.a.getAbilityBar().getAbilityShop());
        this.l = btmItemBuilder6;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("c72469.d6185_i");
        sb7.append(getAdapterPosition());
        BtmItemBuilder btmItemBuilder7 = new BtmItemBuilder(StringBuilderCache.release(sb7), bool);
        btmItemBuilder7.withView(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy());
        this.f7144m = btmItemBuilder7;
    }

    public final void k2(boolean z) {
        Integer numBl1;
        C342200DMx c342200DMx;
        C342200DMx c342200DMx2;
        C342200DMx c342200DMx3;
        C342200DMx c342200DMx4;
        C342200DMx c342200DMx5;
        C342200DMx c342200DMx6;
        FeedCardProduct product;
        final PromotionProductStruct product2;
        FeedCardProduct product3;
        PromotionProductStruct product4;
        PromotionProductBaseStruct baseInfo;
        String productId;
        C342200DMx c342200DMx7;
        String updateProductIdLogExtra;
        InFeedCardViewModel inFeedCardViewModelI2 = i2();
        Integer numBl12 = inFeedCardViewModelI2.bl1(this.e);
        if (numBl12 != null) {
            int iIntValue = numBl12.intValue();
            int i = inFeedCardViewModelI2.f7145m;
            if (i == -1) {
                inFeedCardViewModelI2.f7145m = iIntValue;
            } else {
                if (iIntValue > i) {
                    C342200DMx c342200DMx8 = inFeedCardViewModelI2.d;
                    if (c342200DMx8 != null) {
                        c342200DMx8.LJIIIIZZ(i);
                    }
                } else {
                    C342200DMx c342200DMx9 = inFeedCardViewModelI2.d;
                    if (c342200DMx9 != null) {
                        c342200DMx9.LJIIIZ(i);
                    }
                }
                inFeedCardViewModelI2.f7145m = iIntValue;
            }
        }
        this.f = z;
        if (z) {
            FeedCard feedCard = this.e;
            if (feedCard != null && (product3 = feedCard.getProduct()) != null && (product4 = product3.getProduct()) != null && (baseInfo = product4.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null && (c342200DMx7 = i2().d) != null) {
                Pair<String, ? extends Object>[] pairArr = new Pair[1];
                InFeedParams inFeedParams = i2().b;
                if (inFeedParams == null || (updateProductIdLogExtra = inFeedParams.getUpdateProductIdLogExtra(productId)) == null) {
                    updateProductIdLogExtra = "";
                }
                pairArr[0] = TuplesKt.to("label_info", updateProductIdLogExtra);
                c342200DMx7.LIZ(pairArr);
            }
            FeedCard feedCard2 = this.e;
            if (feedCard2 != null && (product = feedCard2.getProduct()) != null && (product2 = product.getProduct()) != null) {
                C20620215fh c20620215fh = this.b.get(product2);
                if (c20620215fh != null && !c20620215fh.LIZIZ) {
                    this.a.getHeader().LIZJ();
                }
                ProductCardAbilityComment abilityComment = this.a.getAbilityBar().getAbilityComment();
                if (C342250DNc.LIZ(abilityComment) && c20620215fh != null && !c20620215fh.LIZJ) {
                    abilityComment.LIZLLL(product2);
                    c20620215fh.LIZJ = true;
                }
                TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0DNF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.getPriceSale().LIZIZ(product2);
                    }
                }, 500L);
            }
            FeedCard feedCard3 = this.e;
            if (feedCard3 != null) {
                C342200DMx c342200DMx10 = i2().d;
                if ((c342200DMx10 != null && !c342200DMx10.LJ(feedCard3)) || (numBl1 = i2().bl1(feedCard3)) == null) {
                    return;
                }
                int iIntValue2 = numBl1.intValue();
                C342200DMx c342200DMx11 = i2().d;
                if (c342200DMx11 != null) {
                    c342200DMx11.LJIIZILJ(iIntValue2, this.g);
                }
                C342200DMx c342200DMx12 = i2().d;
                if (c342200DMx12 != null) {
                    c342200DMx12.LJJ(iIntValue2, this.g, feedCard3);
                }
                if (this.a.getRecReason().getShowServiceRight() && (c342200DMx6 = i2().d) != null) {
                    c342200DMx6.LIZLLL(iIntValue2, this.g);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShop()) && (c342200DMx5 = i2().d) != null) {
                    c342200DMx5.LJJIIJ(iIntValue2, this.l, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityComment()) && (c342200DMx4 = i2().d) != null) {
                    c342200DMx4.LJIILL(iIntValue2, this.k, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShare()) && (c342200DMx3 = i2().d) != null) {
                    c342200DMx3.LJJIFFI(iIntValue2, this.j, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityCollect()) && (c342200DMx2 = i2().d) != null) {
                    c342200DMx2.LJIILIIL(iIntValue2, this.i, null);
                }
                if (!C342250DNc.LIZ(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart()) || (c342200DMx = i2().d) == null) {
                    return;
                }
                c342200DMx.LJII(iIntValue2, this.h, null);
                return;
            }
            return;
        }
        this.a.getHeader().LIZLLL();
    }

    public static void h2(InFeedCardProductVH inFeedCardProductVH, View view) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String promotionId;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        String strLIZ;
        C342030DMg respExtra;
        Map<String, Object> tracker;
        String simpleName = null;
        if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getPriceSale())) {
            inFeedCardProductVH.i2().al1(inFeedCardProductVH.e, "价格", inFeedCardProductVH.g);
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getPriceSale().getTvSales())) {
            inFeedCardProductVH.i2().al1(inFeedCardProductVH.e, "销量", inFeedCardProductVH.g);
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getMaskTitle())) {
            inFeedCardProductVH.i2().al1(inFeedCardProductVH.e, "标题", inFeedCardProductVH.g);
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getRecReason())) {
            inFeedCardProductVH.i2().al1(inFeedCardProductVH.e, "服务保障", inFeedCardProductVH.g);
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getAbilityBar().getAbilityShop())) {
            InFeedCardViewModel inFeedCardViewModelI2 = inFeedCardProductVH.i2();
            FeedCard feedCard = inFeedCardProductVH.e;
            BtmItemBuilder btmItemBuilder = inFeedCardProductVH.l;
            Integer numBl1 = inFeedCardViewModelI2.bl1(feedCard);
            if (numBl1 != null) {
                int iIntValue = numBl1.intValue();
                InFeedCardActionHelper inFeedCardActionHelper = inFeedCardViewModelI2.c;
                if (inFeedCardActionHelper != null) {
                    inFeedCardActionHelper.LJI(feedCard, inFeedCardViewModelI2.b, iIntValue, btmItemBuilder);
                }
                C342200DMx c342200DMx = inFeedCardViewModelI2.d;
                if (c342200DMx != null) {
                    c342200DMx.LJJIII(iIntValue, btmItemBuilder, null);
                }
            }
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getAbilityBar().getAbilityComment())) {
            InFeedCardViewModel inFeedCardViewModelI22 = inFeedCardProductVH.i2();
            FeedCard feedCard2 = inFeedCardProductVH.e;
            BtmItemBuilder btmItemBuilder2 = inFeedCardProductVH.k;
            Integer numBl12 = inFeedCardViewModelI22.bl1(feedCard2);
            if (numBl12 != null) {
                int iIntValue2 = numBl12.intValue();
                InFeedCardActionHelper inFeedCardActionHelper2 = inFeedCardViewModelI22.c;
                if (inFeedCardActionHelper2 != null) {
                    inFeedCardActionHelper2.LJ(feedCard2, btmItemBuilder2);
                }
                C342200DMx c342200DMx2 = inFeedCardViewModelI22.d;
                if (c342200DMx2 != null) {
                    c342200DMx2.LJIILJJIL(iIntValue2, btmItemBuilder2, null);
                }
            }
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getAbilityBar().getAbilityShare())) {
            InFeedCardViewModel inFeedCardViewModelI23 = inFeedCardProductVH.i2();
            FeedCard feedCard3 = inFeedCardProductVH.e;
            BtmItemBuilder btmItemBuilder3 = inFeedCardProductVH.j;
            Integer numBl13 = inFeedCardViewModelI23.bl1(feedCard3);
            if (numBl13 != null) {
                int iIntValue3 = numBl13.intValue();
                InFeedCardActionHelper inFeedCardActionHelper3 = inFeedCardViewModelI23.c;
                if (inFeedCardActionHelper3 != null) {
                    inFeedCardActionHelper3.LJIIIIZZ(feedCard3, inFeedCardViewModelI23.b);
                }
                C342200DMx c342200DMx3 = inFeedCardViewModelI23.d;
                if (c342200DMx3 != null) {
                    c342200DMx3.LJJI(iIntValue3, btmItemBuilder3, null);
                }
            }
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getAbilityBar().getAbilityCollect())) {
            inFeedCardProductVH.i2().Zk1(inFeedCardProductVH.e, inFeedCardProductVH.i);
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart())) {
            Intrinsics.checkNotNullParameter(view, "view");
            C0DNT.LIZIZ = new WeakReference<>(view);
            InFeedCardViewModel inFeedCardViewModelI24 = inFeedCardProductVH.i2();
            FeedCard feedCard4 = inFeedCardProductVH.e;
            int adapterPosition = inFeedCardProductVH.getAdapterPosition();
            inFeedCardViewModelI24.getClass();
            try {
                JSONObject jSONObject = new JSONObject();
                InFeedParams inFeedParams = inFeedCardViewModelI24.b;
                if (inFeedParams != null && (tracker = inFeedParams.getTracker()) != null) {
                    ArrayList arrayList = new ArrayList(tracker.size());
                    for (Map.Entry<String, Object> entry : tracker.entrySet()) {
                        arrayList.add(jSONObject.put(entry.getKey(), entry.getValue()));
                    }
                }
                if (feedCard4 != null && (respExtra = feedCard4.getRespExtra()) != null) {
                    strLIZ = respExtra.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONObject.put("request_id", strLIZ);
                jSONObject.put("inflow_order", adapterPosition);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.com.vie1.inf72", "gentifoacar1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            InFeedCardViewModel inFeedCardViewModelI25 = inFeedCardProductVH.i2();
            FeedCard feedCard5 = inFeedCardProductVH.e;
            BtmItemBuilder btmItemBuilder4 = inFeedCardProductVH.h;
            Integer numBl14 = inFeedCardViewModelI25.bl1(feedCard5);
            if (numBl14 != null) {
                int iIntValue4 = numBl14.intValue();
                BcmParams bcmParams = new BcmParams();
                InFeedCardActionHelper inFeedCardActionHelper4 = inFeedCardViewModelI25.c;
                if (inFeedCardActionHelper4 != null) {
                    inFeedCardActionHelper4.LIZ(feedCard5, inFeedCardViewModelI25.b, new AddCartListener() { // from class: X.0DNd
                        @Override // com.bytedance.android.shopping.data.api.AddCartListener
                        public final boolean needToast() {
                            return true;
                        }

                        @Override // com.bytedance.android.shopping.data.api.AddCartListener
                        public final void onSuccess(int i) {
                        }
                    }, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C342290DNg.LJI(btmItemBuilder4, bcmParams));
                }
                if (feedCard5 != null && (product = feedCard5.getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
                    promotionId = baseInfo.getPromotionId();
                } else {
                    promotionId = null;
                }
                JSONObject jSONObjectLIZ = C342090DMm.LIZ(view, promotionId);
                C342200DMx c342200DMx4 = inFeedCardViewModelI25.d;
                if (c342200DMx4 != null) {
                    c342200DMx4.LJFF(iIntValue4, btmItemBuilder4, jSONObjectLIZ, null);
                }
            }
        } else if (Intrinsics.areEqual(view, inFeedCardProductVH.a.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy())) {
            inFeedCardProductVH.i2().Yk1(inFeedCardProductVH.e, inFeedCardProductVH.f7144m);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(inFeedCardProductVH.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf6.com.ui.vh.InFeedCardProductVH", "com_bytedance_android_shopping_inflow_common_ui_vh_InFeedCardProductVH_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFeedCardProductVH(C342080DMl productCard, HashMap<PromotionProductStruct, C20620215fh> productViewStatusMap, FeedCardProductGlobalRecycler productCardRecycler, C1886380z4z imageCallerContext) {
        super(productCard);
        Intrinsics.checkNotNullParameter(productCard, "productCard");
        Intrinsics.checkNotNullParameter(productViewStatusMap, "productViewStatusMap");
        Intrinsics.checkNotNullParameter(productCardRecycler, "productCardRecycler");
        Intrinsics.checkNotNullParameter(imageCallerContext, "imageCallerContext");
        this.a = productCard;
        this.b = productViewStatusMap;
        this.c = imageCallerContext;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedCardViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 36));
        ACListenerS44S0100000_7 aCListenerS44S0100000_7 = new ACListenerS44S0100000_7(this, 35);
        productCard.getHeader().LIZIZ(new InterfaceC342360DNn() { // from class: X.0DN2
            @Override // X.InterfaceC342360DNn
            public final void LIZ(int i, boolean z, boolean z2) {
                FeedCardProduct product;
                PromotionProductStruct product2;
                C20620215fh c20620215fh;
                Integer numBl1 = this.LIZ.i2().bl1(this.LIZ.e);
                if (numBl1 != null) {
                    int iIntValue = numBl1.intValue();
                    int currentSelected = this.LIZ.a.getHeader().getCurrentSelected();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("c0214.d9024_i");
                    sb.append(iIntValue + 1);
                    sb.append("_i");
                    sb.append(currentSelected + 1);
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
                    btmItemBuilder.withView(this.LIZ.a.getHeader());
                    C342200DMx c342200DMx = this.LIZ.i2().d;
                    if (c342200DMx != null) {
                        c342200DMx.LJJII(i, iIntValue, z2, btmItemBuilder);
                    }
                    FeedCard feedCard = this.LIZ.e;
                    if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (c20620215fh = this.LIZ.b.get(product2)) != null) {
                        c20620215fh.LIZ = i;
                        c20620215fh.LIZIZ = z;
                    }
                }
            }
        }, aCListenerS44S0100000_7, new InterfaceC344340DVd() { // from class: X.0DN4
            @Override // X.InterfaceC344340DVd
            public final void LIZ() throws JSONException {
                BtmItemBuilder btmItemBuilder;
                Integer numBl1 = this.LIZ.i2().bl1(this.LIZ.e);
                int itemCount = this.LIZ.a.getHeader().getItemCount() - 1;
                if (numBl1 != null) {
                    InFeedCardProductVH inFeedCardProductVH = this.LIZ;
                    int iIntValue = numBl1.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("c0214.d9024_i");
                    sb.append(iIntValue + 1);
                    sb.append("_i");
                    sb.append(itemCount + 1);
                    btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.TRUE);
                    btmItemBuilder.withView(inFeedCardProductVH.a.getHeader());
                } else {
                    btmItemBuilder = null;
                }
                InFeedCardViewModel inFeedCardViewModelI2 = this.LIZ.i2();
                FeedCard feedCard = this.LIZ.e;
                Integer numBl12 = inFeedCardViewModelI2.bl1(feedCard);
                if (numBl12 != null) {
                    int iIntValue2 = numBl12.intValue();
                    BcmParams bcmParams = new BcmParams();
                    InFeedCardActionHelper inFeedCardActionHelper = inFeedCardViewModelI2.c;
                    if (inFeedCardActionHelper != null) {
                        inFeedCardActionHelper.LJFF(feedCard, iIntValue2, inFeedCardViewModelI2.b, btmItemBuilder, bcmParams);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getPriceSale(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getPriceSale().getTvSales(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getMaskTitle(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getRecReason(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityShop(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityComment(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityShare(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityCollect(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy(), this);
        productCard.getPriceSale().setWaistRecycler((C0BPH) productCardRecycler.LIZJ.getValue());
        productCard.getPriceSale().setLabelPriceRecycler((C0BPH) productCardRecycler.LIZLLL.getValue());
        productCard.getPriceSale().setCommonPriceRecycler((C0BPH) productCardRecycler.LJ.getValue());
        productCard.getRecReason().setRecTextRecycler(productCardRecycler.LIZ());
        productCard.getRecReason().setRecCouponRecycler(productCardRecycler.LIZIZ());
    }
}
