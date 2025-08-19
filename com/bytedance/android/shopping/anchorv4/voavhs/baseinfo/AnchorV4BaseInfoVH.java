package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0CWW;
import X.C0D60;
import X.C326810Ckm;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import X.InterfaceC327120ClH;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuBaseInfoDataModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoVH extends C0D60<C0CWW> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final FragmentActivity d;
    public final FragmentManager e;
    public final IDisposableScope f;
    public final AnchorV4VM g;
    public C0CWW h;
    public final Lazy i;
    public SkuProductDetailInfo j;

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() throws JSONException {
        AnchorV4BaseInfoView anchorV4BaseInfoView;
        super.onDestroy();
        View view = this.itemView;
        View viewLIZ = null;
        if ((view instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView = (AnchorV4BaseInfoView) view) != null) {
            viewLIZ = anchorV4BaseInfoView.LIZ(R.id.bp9);
        }
        AnchorV4ActivityLayout anchorV4ActivityLayout = (AnchorV4ActivityLayout) viewLIZ;
        if (anchorV4ActivityLayout != null) {
            anchorV4ActivityLayout.d.unbind(AnchorV4RuleUIModule.class);
        }
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        AnchorV4BaseInfoBusinessMeta businessMeta;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view = this.itemView;
        String taxDesc = null;
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
            ExtensionsKt.LJFF(viewGroup2, new Function1<ShowEvent, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoVH.onScan.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ShowEvent showEvent) {
                    AnchorV4BaseInfoMeta anchorV4BaseInfoMeta;
                    LinkedTreeMap<String, Object> trackMeta;
                    ShowEvent showEvent2 = showEvent;
                    Intrinsics.checkNotNullParameter(showEvent2, "showEvent");
                    String eventName = showEvent2.getEventName();
                    if (eventName != null) {
                        AnchorV4BaseInfoVH anchorV4BaseInfoVH = AnchorV4BaseInfoVH.this;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C0CWW c0cww = anchorV4BaseInfoVH.h;
                        if (c0cww != null && (anchorV4BaseInfoMeta = c0cww.c) != null && (trackMeta = anchorV4BaseInfoMeta.getTrackMeta()) != null) {
                            linkedHashMap.putAll(trackMeta);
                        }
                        String btmId = showEvent2.getBtmId();
                        if (btmId != null) {
                            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btmId, Boolean.FALSE);
                            btmItemBuilder.withView(anchorV4BaseInfoVH.itemView);
                            linkedHashMap.put("btm_id", btmItemBuilder.createBtmId());
                        }
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4BaseInfoVH.g;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LJ = linkedHashMap;
                            anchorV4TrackerImplLIZIZ.LIZLLL = showEvent2.getMeta();
                            anchorV4TrackerImplLIZIZ.LIZ(eventName, false, showEvent2.getId(), false, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        View view2 = this.itemView;
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
            ExtensionsKt.LIZIZ(viewGroup, this);
        }
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta = ((C0CWW) getItem()).c;
        if (anchorV4BaseInfoMeta != null && (businessMeta = anchorV4BaseInfoMeta.getBusinessMeta()) != null) {
            taxDesc = businessMeta.getTaxDesc();
        }
        if (C337620D5h.LIZJ(taxDesc)) {
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.g;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZ("tax_information_show", false, "", false, null);
            }
        }
    }

    public final void h2(SkuBaseInfoDataModel skuBaseInfoDataModel) {
        AnchorV4BaseInfoView anchorV4BaseInfoView;
        View viewLIZ;
        View viewLIZ2;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay;
        AnchorV4BaseInfoView anchorV4BaseInfoView2;
        AnchorV4BaseInfoView anchorV4BaseInfoView3;
        PriceAndSalesLayout priceAndSalesLayout;
        AnchorV4BaseInfoView anchorV4BaseInfoView4;
        PriceAndSalesLayout priceAndSalesLayout2;
        PriceElement price;
        PriceElement discountPrice;
        PriceElement marketPrice;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay2;
        BaseInfoVO baseInfo;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay3;
        BaseInfoVO baseInfo2;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay4;
        BaseInfoVO baseInfo3;
        AnchorV4BaseInfoView anchorV4BaseInfoView5;
        View viewLIZ3;
        View viewLIZ4;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay5;
        ActivityVO activityInfo;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay6;
        ActivityVO activityInfo2;
        AnchorV4BaseInfoView anchorV4BaseInfoView6;
        AnchorV4BaseInfoView anchorV4BaseInfoView7;
        PriceAndSalesLayout priceAndSalesLayout3;
        AnchorV4BaseInfoView anchorV4BaseInfoView8;
        PriceAndSalesLayout priceAndSalesLayout4;
        ActivityVO activityInfo3 = null;
        subsidy = null;
        subsidy = null;
        PromotionSubsidizedActivity subsidy = null;
        activityVOCopy = null;
        activityVOCopy = null;
        ActivityVO activityVOCopy = null;
        activityInfo3 = null;
        if (skuBaseInfoDataModel != null) {
            View view = this.itemView;
            if ((view instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView7 = (AnchorV4BaseInfoView) view) != null && (priceAndSalesLayout3 = anchorV4BaseInfoView7.getPriceAndSalesLayout()) != null && priceAndSalesLayout3.getVisibility() == 0) {
                View view2 = this.itemView;
                if ((view2 instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView8 = (AnchorV4BaseInfoView) view2) != null && (priceAndSalesLayout4 = anchorV4BaseInfoView8.getPriceAndSalesLayout()) != null) {
                    priceAndSalesLayout4.E1(skuBaseInfoDataModel.getEffectivePrice(), skuBaseInfoDataModel.getDiscountPrice(), skuBaseInfoDataModel.getMarketPrice());
                }
            }
            View view3 = this.itemView;
            if ((view3 instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView5 = (AnchorV4BaseInfoView) view3) != null && (viewLIZ3 = anchorV4BaseInfoView5.LIZ(R.id.bp9)) != null && viewLIZ3.getVisibility() == 0) {
                View view4 = this.itemView;
                if ((view4 instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView6 = (AnchorV4BaseInfoView) view4) != null) {
                    viewLIZ4 = anchorV4BaseInfoView6.LIZ(R.id.bp9);
                } else {
                    viewLIZ4 = null;
                }
                AnchorV4ActivityLayout anchorV4ActivityLayout = (AnchorV4ActivityLayout) viewLIZ4;
                if (anchorV4ActivityLayout != null) {
                    C0CWW c0cww = this.h;
                    if (c0cww != null && (anchorV4BaseInfoDisplay5 = c0cww.b) != null && (activityInfo = anchorV4BaseInfoDisplay5.getActivityInfo()) != null) {
                        PriceElement effectivePrice = skuBaseInfoDataModel.getEffectivePrice();
                        PriceElement discountPrice2 = skuBaseInfoDataModel.getDiscountPrice();
                        PriceElement marketPrice2 = skuBaseInfoDataModel.getMarketPrice();
                        AnchorV4VM anchorV4VM = this.g;
                        C0CWW c0cww2 = this.h;
                        if (c0cww2 != null && (anchorV4BaseInfoDisplay6 = c0cww2.b) != null && (activityInfo2 = anchorV4BaseInfoDisplay6.getActivityInfo()) != null) {
                            subsidy = activityInfo2.getSubsidy();
                        }
                        anchorV4VM.getClass();
                        activityVOCopy = activityInfo.copy(activityInfo.activityId, activityInfo.activityType, activityInfo.priceDesc, activityInfo.activityTime, activityInfo.activityBgUrl, activityInfo.activityIconImage, activityInfo.activityHintText, effectivePrice, marketPrice2, discountPrice2, activityInfo.sales, activityInfo.groupId, activityInfo.joined, activityInfo.groupSize, activityInfo.percent, activityInfo.skuMinPrice, activityInfo.skuMaxPrice, activityInfo.rulePageUrl, activityInfo.depositPrice, activityInfo.auctionId, activityInfo.auctionStatus, AnchorV4VM.nl1(subsidy, skuBaseInfoDataModel), activityInfo.skuInfo, activityInfo.isGroupBuying);
                    }
                    anchorV4ActivityLayout.LIZIZ(activityVOCopy, this.d, this.g);
                    return;
                }
                return;
            }
            return;
        }
        View view5 = this.itemView;
        if ((view5 instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView3 = (AnchorV4BaseInfoView) view5) != null && (priceAndSalesLayout = anchorV4BaseInfoView3.getPriceAndSalesLayout()) != null && priceAndSalesLayout.getVisibility() == 0) {
            View view6 = this.itemView;
            if ((view6 instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView4 = (AnchorV4BaseInfoView) view6) != null && (priceAndSalesLayout2 = anchorV4BaseInfoView4.getPriceAndSalesLayout()) != null) {
                C0CWW c0cww3 = this.h;
                if (c0cww3 != null && (anchorV4BaseInfoDisplay4 = c0cww3.b) != null && (baseInfo3 = anchorV4BaseInfoDisplay4.getBaseInfo()) != null) {
                    price = baseInfo3.getPrice();
                } else {
                    price = null;
                }
                C0CWW c0cww4 = this.h;
                if (c0cww4 != null && (anchorV4BaseInfoDisplay3 = c0cww4.b) != null && (baseInfo2 = anchorV4BaseInfoDisplay3.getBaseInfo()) != null) {
                    discountPrice = baseInfo2.getDiscountPrice();
                } else {
                    discountPrice = null;
                }
                C0CWW c0cww5 = this.h;
                if (c0cww5 != null && (anchorV4BaseInfoDisplay2 = c0cww5.b) != null && (baseInfo = anchorV4BaseInfoDisplay2.getBaseInfo()) != null) {
                    marketPrice = baseInfo.getMarketPrice();
                } else {
                    marketPrice = null;
                }
                priceAndSalesLayout2.E1(price, discountPrice, marketPrice);
            }
        }
        View view7 = this.itemView;
        if (!(view7 instanceof AnchorV4BaseInfoView) || (anchorV4BaseInfoView = (AnchorV4BaseInfoView) view7) == null || (viewLIZ = anchorV4BaseInfoView.LIZ(R.id.bp9)) == null || viewLIZ.getVisibility() != 0) {
            return;
        }
        View view8 = this.itemView;
        if ((view8 instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView2 = (AnchorV4BaseInfoView) view8) != null) {
            viewLIZ2 = anchorV4BaseInfoView2.LIZ(R.id.bp9);
        } else {
            viewLIZ2 = null;
        }
        AnchorV4ActivityLayout anchorV4ActivityLayout2 = (AnchorV4ActivityLayout) viewLIZ2;
        if (anchorV4ActivityLayout2 == null) {
            return;
        }
        C0CWW c0cww6 = this.h;
        if (c0cww6 != null && (anchorV4BaseInfoDisplay = c0cww6.b) != null) {
            activityInfo3 = anchorV4BaseInfoDisplay.getActivityInfo();
        }
        anchorV4ActivityLayout2.LIZIZ(activityInfo3, this.d, this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoVH.onBind(java.lang.Object):void");
    }

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        ((AnchorV4BaseInfoActionHandler) this.i.getValue()).G(action, obj);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        ((AnchorV4BaseInfoActionHandler) this.i.getValue()).h0(view, action, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4BaseInfoVH(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, FragmentManager fragmentManager, IDisposableScope disposableScope, AnchorV4VM viewModel) {
        super(new AnchorV4BaseInfoView(viewGroup.getContext()), false);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = fragmentManager;
        this.f = disposableScope;
        this.g = viewModel;
        this.i = LazyKt__LazyJVMKt.lazy(new Function0<AnchorV4BaseInfoActionHandler>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoVH$actionHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnchorV4BaseInfoActionHandler invoke() {
                AnchorV4BaseInfoView anchorV4BaseInfoView;
                AnchorV4BaseInfoVH anchorV4BaseInfoVH = this.this$0;
                AnchorV4VM anchorV4VM = anchorV4BaseInfoVH.g;
                FragmentActivity fragmentActivity = anchorV4BaseInfoVH.d;
                C0CWW c0cww = anchorV4BaseInfoVH.h;
                AnchorV4BaseInfoMeta anchorV4BaseInfoMeta = null;
                if (c0cww != null) {
                    anchorV4BaseInfoMeta = c0cww.c;
                }
                AnchorV4BaseInfoActionHandler anchorV4BaseInfoActionHandler = new AnchorV4BaseInfoActionHandler(anchorV4VM, fragmentActivity, anchorV4BaseInfoMeta, anchorV4BaseInfoVH.e, anchorV4BaseInfoVH.f);
                View view = this.this$0.itemView;
                if ((view instanceof AnchorV4BaseInfoView) && (anchorV4BaseInfoView = (AnchorV4BaseInfoView) view) != null) {
                    anchorV4BaseInfoActionHandler.g = anchorV4BaseInfoView.getLikeView();
                }
                return anchorV4BaseInfoActionHandler;
            }
        });
    }
}
