package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0CWB;
import X.C0D0B;
import X.C0D0D;
import X.C0D0S;
import X.C0D9T;
import X.C0DAK;
import X.C326810Ckm;
import X.C334590CxK;
import X.C334620CxN;
import X.C336090Czk;
import X.C337620D5h;
import X.C451301iW;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.sku.DefaultSelect;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.shopping.anchorv3.sku.SkuDataCollection;
import com.bytedance.android.shopping.anchorv3.sku.SkuParam;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS629S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuComponentComponent {
    public final Activity LIZ;
    public final C0D0B LIZIZ;
    public final C0CWB LIZJ;
    public final SkuMeta LIZLLL;
    public final AnchorV4VM LJ;
    public final BtmModel LJFF;
    public final RecyclerView LJI;
    public final IChainMonitor LJII;
    public boolean LJIIIIZZ;

    public final boolean LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis < this.LIZLLL.getSecActivityEndTime() && jCurrentTimeMillis > this.LIZLLL.getSecActivityBeginTime()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r9 = this;
            X.0D0B r0 = r9.LIZIZ
            java.lang.String r1 = r0.LJIIJJI
            java.lang.String r0 = "dou_installment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L48
            X.0D0B r0 = r9.LIZIZ
            java.util.List<java.lang.String> r1 = r0.LJIILJJIL
            if (r1 == 0) goto Lb5
            java.lang.String[] r0 = new java.lang.String[r4]
            java.lang.Object[] r8 = r1.toArray(r0)
            java.lang.String[] r8 = (java.lang.String[]) r8
            if (r8 == 0) goto Lb5
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r2 = r9.LJ
            com.bytedance.android.ec.model.sku.SkuRestoreState r7 = r2.k
            if (r7 == 0) goto L3b
            java.lang.String[] r6 = r7.getSelectSkuKeys()
            int r3 = r6.length
            r2 = 0
            r1 = 1
        L2b:
            if (r2 >= r3) goto La2
            r0 = r6[r2]
            if (r0 == 0) goto L37
            int r0 = r0.length()
            if (r0 != 0) goto L38
        L37:
            r1 = 0
        L38:
            int r2 = r2 + 1
            goto L2b
        L3b:
            com.bytedance.android.ec.model.sku.SkuRestoreState r1 = new com.bytedance.android.ec.model.sku.SkuRestoreState
            int r0 = r8.length
            r1.<init>(r0)
            r1.setSelectSkuKeys(r8)
            r2.Gl1(r1, r5)
            goto Lb5
        L48:
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r9.LJ
            com.bytedance.android.ec.model.sku.SkuRestoreState r0 = r0.k
            if (r0 == 0) goto La0
            java.lang.String[] r6 = r0.getSelectSkuKeys()
            if (r6 == 0) goto La0
            int r3 = r6.length
            r2 = 0
        L56:
            if (r2 >= r3) goto La0
            r1 = r6[r2]
            boolean r0 = X.C337620D5h.LIZJ(r1)
            if (r0 == 0) goto L9d
            if (r1 == 0) goto La0
            r1 = 1
        L63:
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r9.LJ
            X.0Cn3 r0 = r0.pl1()
            boolean r0 = r0.LJIJI
            if (r0 == 0) goto Lb7
            if (r1 != 0) goto Lb7
            com.bytedance.android.shopping.anchorv4.bottom.SkuMeta r0 = r9.LIZLLL
            java.util.List r1 = r0.getDefaultSpecIds()
            if (r1 == 0) goto L8d
            java.lang.String[] r0 = new java.lang.String[r4]
            java.lang.Object[] r3 = r1.toArray(r0)
            java.lang.String[] r3 = (java.lang.String[]) r3
            if (r3 == 0) goto L8d
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r2 = r9.LJ
            com.bytedance.android.ec.model.sku.SkuRestoreState r0 = r2.k
            if (r0 == 0) goto L90
            r0.setSelectSkuKeys(r3)
            r2.Gl1(r0, r5)
        L8d:
            r9.LJIIIIZZ = r5
            goto Lb7
        L90:
            com.bytedance.android.ec.model.sku.SkuRestoreState r1 = new com.bytedance.android.ec.model.sku.SkuRestoreState
            int r0 = r3.length
            r1.<init>(r0)
            r1.setSelectSkuKeys(r3)
            r2.Gl1(r1, r5)
            goto L8d
        L9d:
            int r2 = r2 + 1
            goto L56
        La0:
            r1 = 0
            goto L63
        La2:
            java.lang.String[] r0 = r7.getSelectSkuKeys()
            if (r0 == 0) goto Lad
            int r0 = r0.length
            if (r0 == 0) goto Lad
            if (r1 != 0) goto Lb5
        Lad:
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r9.LJ
            r7.setSelectSkuKeys(r8)
            r0.Gl1(r7, r5)
        Lb5:
            r9.LJIIIIZZ = r5
        Lb7:
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r9.LJ
            X.0Cn3 r0 = r0.pl1()
            r0.LJIJI = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.bottom.SkuComponentComponent.LJIIIZ():void");
    }

    public final SkuParams LIZLLL() throws JSONException {
        boolean z;
        SkuRestoreState skuRestoreStateDeepCopy;
        SkuParam skuParamLJII = LJII();
        String entranceInfo = this.LIZLLL.getEntranceInfo();
        String sourcePage = this.LIZLLL.getSourcePage();
        String str = "";
        if (sourcePage == null) {
            sourcePage = "";
        }
        ECOrderTrackerData eCOrderTrackerData = new ECOrderTrackerData(entranceInfo, sourcePage, Integer.valueOf(this.LIZLLL.getFollowStatus()), this.LIZLLL.getAuthorId(), this.LIZLLL.getSecAuthorId(), this.LIZLLL.getItemId(), this.LIZLLL.getEComEntranceFrom(), this.LIZLLL.getEnterMethod(), this.LIZLLL.getAdLogExtra(), this.LIZLLL.getBoltParam(), this.LIZLLL.getApplyCouponIds(), this.LIZLLL.getLabelNameLive(), this.LIZLLL.getBaseVerifiedCategory(), null, this.LIZIZ.LJ, this.LIZLLL.getCardStatus(), this.LIZLLL.getRecommendInfo(), null);
        String requestAdditions = this.LIZLLL.getRequestAdditions();
        String v3EventsAdditions = this.LIZLLL.getV3EventsAdditions();
        String metaParam = this.LIZLLL.getMetaParam();
        boolean fromVideo = this.LIZLLL.getFromVideo();
        boolean fromLive = this.LIZLLL.getFromLive();
        String liveRoomId = this.LIZLLL.getLiveRoomId();
        String transmissibleJson = this.LIZLLL.getTransmissibleJson();
        C0D0B c0d0b = this.LIZIZ;
        ProductDetailPageParams productDetailPageParams = new ProductDetailPageParams(requestAdditions, v3EventsAdditions, metaParam, fromVideo, fromLive, liveRoomId, transmissibleJson, c0d0b.LIZJ, c0d0b.LIZIZ, this.LIZLLL.getWhichAccount(), null, this.LIZIZ.LIZLLL, this.LIZLLL.getReceiveAddressId(), this.LIZLLL.getThreeDLogData(), this.LIZLLL.getBizCampaignType(), null, null);
        long promotionSource = this.LIZLLL.getPromotionSource();
        SkuMeta skuMeta = this.LIZLLL;
        C0D0B c0d0b2 = this.LIZIZ;
        String strChooseTheRightOrderUrl = skuMeta.chooseTheRightOrderUrl(c0d0b2.LJFF, c0d0b2.LJIIIZ);
        boolean zIsVirtual = this.LIZLLL.isVirtual();
        ECUrlModel firstImage = this.LIZLLL.getFirstImage();
        boolean zLIZ = LIZ();
        boolean hasSecActivity = this.LIZLLL.getHasSecActivity();
        if (this.LIZLLL.getSecActivityServerTime() > this.LIZLLL.getSecActivityBeginTime() && this.LIZLLL.getSecActivityServerTime() < this.LIZLLL.getSecActivityEndTime()) {
            z = true;
        } else {
            z = false;
        }
        C0D0B c0d0b3 = this.LIZIZ;
        SkuDataCollection skuDataCollection = new SkuDataCollection(promotionSource, strChooseTheRightOrderUrl, zIsVirtual, firstImage, zLIZ, c0d0b3.LJI, c0d0b3.LJII, this.LIZLLL.getApplyCoupon(), this.LIZLLL.getPreSellType(), this.LIZLLL.getPreSellDelayDes(), this.LIZLLL.getDeliveryDelayDes(), hasSecActivity, z, this.LIZLLL.getKolUserTags(), this.LIZIZ.LJFF, C337620D5h.LIZ(this.LIZLLL.getLogData(), new ALambdaS891S0100000_7(this, 108)), this.LIZLLL.getShowInstallmentFlag(), this.LIZLLL.getDepositPreSaleActivity());
        Map<String, ? extends Object> map = this.LIZJ.LIZ;
        String rebateId = this.LIZLLL.getRebateId();
        if (rebateId == null) {
            rebateId = "";
        }
        String shopId = this.LIZLLL.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        String withSku = this.LIZLLL.getWithSku();
        if (withSku == null) {
            withSku = "";
        }
        String campaignType = this.LIZLLL.getCampaignType();
        String avlDiscount = this.LIZLLL.getAvlDiscount();
        String couponId = this.LIZLLL.getCouponId();
        if (couponId != null) {
            str = couponId;
        }
        SkuRestoreState skuRestoreState = this.LJ.k;
        if (skuRestoreState != null) {
            skuRestoreStateDeepCopy = skuRestoreState.deepCopy();
        } else {
            skuRestoreStateDeepCopy = null;
        }
        return C0D9T.LIZ(eCOrderTrackerData, productDetailPageParams, skuDataCollection, skuParamLJII, map, skuRestoreStateDeepCopy, null, rebateId, shopId, withSku, campaignType, avlDiscount, str, this.LIZIZ.LJIIIIZZ, this.LJ.c, 0);
    }

    public final SkuParam LJII() throws JSONException {
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String entranceInfoString;
        Long longOrNull;
        boolean z;
        boolean scrollToDouInstallment;
        JSONObject jSONObjectLJIJI;
        LJIIIZ();
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        Integer numValueOf = null;
        if (iEntranceInfoService != null) {
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("productDetail", "enterSku"), this.LIZLLL.getEntranceInfo());
        } else {
            iEntranceInfoInitEntranceInfo = null;
        }
        String str = "";
        if (iEntranceInfoInitEntranceInfo != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            String itemId = this.LIZLLL.getItemId();
            if (itemId == null) {
                itemId = "";
            }
            pairArr[0] = TuplesKt.to("item_id", itemId);
            iEntranceInfoInitEntranceInfo.putAll(pairArr);
            String passThroughEventData = this.LIZLLL.getPassThroughEventData();
            if (passThroughEventData != null) {
                jSONObjectLJIJI = C337620D5h.LJIJI(passThroughEventData);
            } else {
                jSONObjectLJIJI = null;
            }
            iEntranceInfoInitEntranceInfo.putAll(jSONObjectLJIJI);
        }
        if (!this.LIZIZ.LJ && !C0DAK.LJFF(this.LIZLLL.getPassThroughEventData())) {
            if (iEntranceInfoInitEntranceInfo != null) {
                iEntranceInfoInitEntranceInfo.putWithValueFilter(new Pair[]{TuplesKt.to("base_verified_category", this.LIZLLL.getProductTypeVerified()), TuplesKt.to("brand_verified", this.LIZLLL.getBrandVerified()), TuplesKt.to("label_name", this.LIZLLL.getLabelName()), TuplesKt.to("label_name_live", this.LIZLLL.getLabelNameLive()), TuplesKt.to("is_replay", this.LIZLLL.getHasReplay()), TuplesKt.to("is_with_video", this.LIZLLL.getWithVideo())}, AFLambdaS359S0000000_7.get$arr$(83));
            }
        } else if (iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.deleteAll((String[]) C334590CxK.LIZ.toArray(new String[0]));
            iEntranceInfoInitEntranceInfo.putWithValueFilter(new Pair[]{TuplesKt.to("base_verified_category", this.LIZLLL.getProductTypeVerified()), TuplesKt.to("brand_verified", this.LIZLLL.getBrandVerified()), TuplesKt.to("label_name", this.LIZLLL.getLabelName()), TuplesKt.to("label_name_live", this.LIZLLL.getLabelNameLive()), TuplesKt.to("is_replay", this.LIZLLL.getHasReplay()), TuplesKt.to("is_with_video", this.LIZLLL.getWithVideo())}, AFLambdaS359S0000000_7.get$arr$(83));
        }
        String promotionId = this.LIZLLL.getPromotionId();
        String productId = this.LIZLLL.getProductId();
        int promotionSource = (int) this.LIZLLL.getPromotionSource();
        long j = this.LIZIZ.LIZIZ;
        C334620CxN.LIZ.getClass();
        String authorId = this.LIZLLL.getAuthorId();
        String secAuthorId = this.LIZLLL.getSecAuthorId();
        String itemId2 = this.LIZLLL.getItemId();
        int followStatus = this.LIZLLL.getFollowStatus();
        String sourcePage = this.LIZLLL.getSourcePage();
        String shopId = this.LIZLLL.getShopId();
        String enterMethod = this.LIZLLL.getEnterMethod();
        if (iEntranceInfoInitEntranceInfo != null) {
            entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
        } else {
            entranceInfoString = null;
        }
        ECAdLogExtra adLogExtra = this.LIZLLL.getAdLogExtra();
        ECBoltParam boltParam = this.LIZLLL.getBoltParam();
        boolean zIsLuban = this.LIZLLL.isLuban();
        String str2 = this.LIZIZ.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        String pageId = this.LIZLLL.getPageId();
        String originType = this.LIZLLL.getOriginType();
        if (originType == null) {
            originType = "";
        }
        String originId = this.LIZLLL.getOriginId();
        if (originId == null) {
            originId = "";
        }
        String whichAccount = this.LIZLLL.getWhichAccount();
        String eComEntranceFrom = this.LIZLLL.getEComEntranceFrom();
        String strLJFF = LJFF(this.LIZLLL.getTrackExtra());
        String liveRoomId = this.LIZLLL.getLiveRoomId();
        if (liveRoomId == null) {
            liveRoomId = "";
        }
        String cashRebate = this.LIZLLL.getCashRebate();
        if (cashRebate != null) {
            str = cashRebate;
        }
        String recommendInfo = this.LIZLLL.getRecommendInfo();
        String v3EventsAdditions = this.LIZLLL.getV3EventsAdditions();
        String groupId = this.LIZLLL.getGroupId();
        if (groupId != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(groupId);
        } else {
            longOrNull = null;
        }
        boolean z2 = this.LIZIZ.LJFF;
        SkuExtraData skuExtraData = new SkuExtraData(this.LIZLLL.getProductTypeVerified(), this.LIZLLL.getBrandVerified(), this.LIZLLL.isCrossBorderProduct(), this.LIZLLL.getGoodsType(), this.LIZLLL.isAuthenticInsure(), this.LIZLLL.getLabelName(), this.LIZLLL.getLabelNameLive(), this.LIZLLL.getHasReplay(), this.LIZLLL.getSourcePage(), this.LIZLLL.getWithVideo(), this.LIZLLL.getMarketingChannel(), this.LIZLLL.getPassThroughEventData(), this.LIZJ.LIZIZ);
        String receiveAddressId = this.LIZLLL.getReceiveAddressId();
        String hotSaleSkuId = this.LIZLLL.getHotSaleSkuId();
        String hotSaleType = this.LIZLLL.getHotSaleType();
        if (hotSaleType != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(hotSaleType));
        }
        if (this.LJ.k != null) {
            z = true;
        } else {
            z = false;
        }
        DefaultSelect defaultSelect = new DefaultSelect(hotSaleSkuId, numValueOf, null, null, z, z);
        String strLJ = LJ(this.LIZIZ.LIZ, this.LJ);
        Boolean bool = this.LIZIZ.LJIIL;
        if (bool != null) {
            scrollToDouInstallment = bool.booleanValue();
        } else {
            scrollToDouInstallment = this.LIZLLL.getScrollToDouInstallment();
        }
        String selectedCarId = this.LIZLLL.getSelectedCarId();
        String enterFrom = this.LIZLLL.getEnterFrom();
        String channelId = this.LIZLLL.getChannelId();
        Integer channelType = this.LIZLLL.getChannelType();
        String cpsTrack = this.LIZLLL.getCpsTrack();
        C0D0B c0d0b = this.LIZIZ;
        return new SkuParam(promotionId, productId, Integer.valueOf(promotionSource), j, "large_stabilization", authorId, secAuthorId, itemId2, Integer.valueOf(followStatus), sourcePage, null, enterMethod, entranceInfoString, adLogExtra, boltParam, zIsLuban, pageId, "", str2, null, v3EventsAdditions, originType, originId, shopId, str, whichAccount, eComEntranceFrom, strLJFF, liveRoomId, recommendInfo, longOrNull, z2, skuExtraData, receiveAddressId, -1, true, null, null, scrollToDouInstallment, defaultSelect, selectedCarId, enterFrom, strLJ, channelId, channelType, cpsTrack, c0d0b.LJIIJ, c0d0b.LJIILIIL, null, c0d0b.LJIILLIIL, c0d0b.LJIIZILJ);
    }

    public final void LJIIIIZZ() throws JSONException {
        boolean z;
        SkuRestoreState skuRestoreStateDeepCopy;
        String str;
        SkuParam skuParamLJII = LJII();
        FragmentManager fragmentManager = this.LIZIZ.LIZ;
        String entranceInfo = this.LIZLLL.getEntranceInfo();
        String sourcePage = this.LIZLLL.getSourcePage();
        String str2 = "";
        if (sourcePage == null) {
            sourcePage = "";
        }
        ECOrderTrackerData eCOrderTrackerData = new ECOrderTrackerData(entranceInfo, sourcePage, Integer.valueOf(this.LIZLLL.getFollowStatus()), this.LIZLLL.getAuthorId(), this.LIZLLL.getSecAuthorId(), this.LIZLLL.getItemId(), this.LIZLLL.getEComEntranceFrom(), this.LIZLLL.getEnterMethod(), this.LIZLLL.getAdLogExtra(), this.LIZLLL.getBoltParam(), this.LIZLLL.getApplyCouponIds(), this.LIZLLL.getLabelNameLive(), this.LIZLLL.getBaseVerifiedCategory(), null, this.LIZIZ.LJ, this.LIZLLL.getCardStatus(), this.LIZLLL.getRecommendInfo(), null);
        BtmModel btmModel = this.LJFF;
        if (btmModel == null) {
            btmModel = new BtmModel();
            if (this.LIZIZ.LJI) {
                str = "a1.b8094.c7963.d8736";
            } else {
                str = "a1.b8094.c7963.d2435";
            }
            btmModel.setBtm(str);
            PageFinder pageFinderVia = PageFinder.via(this.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
        }
        String requestAdditions = this.LIZLLL.getRequestAdditions();
        String v3EventsAdditions = this.LIZLLL.getV3EventsAdditions();
        String metaParam = this.LIZLLL.getMetaParam();
        boolean fromVideo = this.LIZLLL.getFromVideo();
        boolean fromLive = this.LIZLLL.getFromLive();
        String liveRoomId = this.LIZLLL.getLiveRoomId();
        String transmissibleJson = this.LIZLLL.getTransmissibleJson();
        C0D0B c0d0b = this.LIZIZ;
        ProductDetailPageParams productDetailPageParams = new ProductDetailPageParams(requestAdditions, v3EventsAdditions, metaParam, fromVideo, fromLive, liveRoomId, transmissibleJson, c0d0b.LIZJ, c0d0b.LIZIZ, this.LIZLLL.getWhichAccount(), null, this.LIZIZ.LIZLLL, this.LIZLLL.getReceiveAddressId(), this.LIZLLL.getThreeDLogData(), this.LIZLLL.getBizCampaignType(), null, null);
        long promotionSource = this.LIZLLL.getPromotionSource();
        SkuMeta skuMeta = this.LIZLLL;
        C0D0B c0d0b2 = this.LIZIZ;
        String strChooseTheRightOrderUrl = skuMeta.chooseTheRightOrderUrl(c0d0b2.LJFF, c0d0b2.LJIIIZ);
        boolean zIsVirtual = this.LIZLLL.isVirtual();
        ECUrlModel firstImage = this.LIZLLL.getFirstImage();
        boolean zLIZ = LIZ();
        boolean hasSecActivity = this.LIZLLL.getHasSecActivity();
        if (this.LIZLLL.getSecActivityServerTime() > this.LIZLLL.getSecActivityBeginTime() && this.LIZLLL.getSecActivityServerTime() < this.LIZLLL.getSecActivityEndTime()) {
            z = true;
        } else {
            z = false;
        }
        C0D0B c0d0b3 = this.LIZIZ;
        SkuDataCollection skuDataCollection = new SkuDataCollection(promotionSource, strChooseTheRightOrderUrl, zIsVirtual, firstImage, zLIZ, c0d0b3.LJI, c0d0b3.LJII, this.LIZLLL.getApplyCoupon(), this.LIZLLL.getPreSellType(), this.LIZLLL.getPreSellDelayDes(), this.LIZLLL.getDeliveryDelayDes(), hasSecActivity, z, this.LIZLLL.getKolUserTags(), this.LIZIZ.LJFF, C337620D5h.LIZ(this.LIZLLL.getLogData(), new ALambdaS891S0100000_7(this, 109)), this.LIZLLL.getShowInstallmentFlag(), this.LIZLLL.getDepositPreSaleActivity());
        Map<String, ? extends Object> map = this.LIZJ.LIZ;
        String rebateId = this.LIZLLL.getRebateId();
        if (rebateId == null) {
            rebateId = "";
        }
        String shopId = this.LIZLLL.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        String withSku = this.LIZLLL.getWithSku();
        if (withSku == null) {
            withSku = "";
        }
        String campaignType = this.LIZLLL.getCampaignType();
        String avlDiscount = this.LIZLLL.getAvlDiscount();
        String couponId = this.LIZLLL.getCouponId();
        if (couponId != null) {
            str2 = couponId;
        }
        SkuRestoreState skuRestoreState = this.LJ.k;
        if (skuRestoreState != null) {
            skuRestoreStateDeepCopy = skuRestoreState.deepCopy();
        } else {
            skuRestoreStateDeepCopy = null;
        }
        C0D0B c0d0b4 = this.LIZIZ;
        BtmModel btmModel2 = btmModel;
        C0D9T.LIZLLL(fragmentManager, eCOrderTrackerData, productDetailPageParams, skuDataCollection, skuParamLJII, map, skuRestoreStateDeepCopy, new ALambdaS838S0100000_7(this, 228), null, new ALambdaS891S0100000_7(this, 110), new ALambdaS891S0100000_7(this, 111), null, rebateId, shopId, withSku, campaignType, avlDiscount, str2, btmModel2, new ALambdaS995S0100000_7(this, 3), c0d0b4.LJIILL, c0d0b4.LJIIIIZZ, this.LJ.c, null, 16783616);
    }

    public final boolean LJI(View view) {
        AnchorV4Adapter anchorV4Adapter;
        SlcContext slcContext;
        SkuMeta skuMeta = this.LIZLLL;
        C0D0B c0d0b = this.LIZIZ;
        IAction schemaSkuAction = skuMeta.getSchemaSkuAction(c0d0b.LJI, c0d0b.LJFF, c0d0b.LJIIIZ);
        if (schemaSkuAction == null) {
            return false;
        }
        RecyclerView recyclerView = this.LJI;
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if (!(adapter instanceof AnchorV4Adapter) || (anchorV4Adapter = (AnchorV4Adapter) adapter) == null || (slcContext = anchorV4Adapter.I) == null) {
            return false;
        }
        SlcBaseViewHolderKt.handleAction(slcContext, null, schemaSkuAction, view, null);
        return true;
    }

    public final String LJFF(String str) throws JSONException {
        JSONObject jSONObjectLJIJI;
        String string;
        Map<String, Object> map = this.LIZIZ.LJIJ;
        if (map != null && !map.isEmpty() && (jSONObjectLJIJI = C337620D5h.LJIJI(str)) != null) {
            for (Map.Entry<String, Object> entry : this.LIZIZ.LJIJ.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value == null || (string = value.toString()) == null) {
                    string = "";
                }
                jSONObjectLJIJI.put(key, string);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(FragmentManager fragmentManager, AnchorV4VM anchorV4VM) {
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param = anchorV4VM.e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && !nativeParams.getFullMode()) {
            List<Fragment> fragments = fragmentManager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if (((fragment instanceof AnchorV4Fragment) && Intrinsics.areEqual(((AnchorV4Fragment) fragment).getViewModel().c, anchorV4VM.c)) || ((fragment instanceof C0D0D) && Intrinsics.areEqual(((C0D0D) fragment).getSessionId(), anchorV4VM.c))) {
                    return String.valueOf(fragment.hashCode());
                }
            }
        }
        String str = anchorV4VM.c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void LIZJ(View btmView, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(btmView, "btmView");
        Boolean bool = this.LJ.pl1().LJIILJJIL;
        String str2 = ProfileManager.VERSION;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            SkuMeta skuMeta = this.LIZLLL;
            String entranceInfo = skuMeta.getEntranceInfo();
            if (!zBooleanValue) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            skuMeta.setEntranceInfo(C451301iW.LIZ(entranceInfo, str));
        }
        this.LIZIZ.LJIIJ = Integer.valueOf(this.LJ.rl1());
        if (this.LIZIZ.LJI) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c7963.d8736", Boolean.FALSE);
            btmItemBuilder.withView(btmView);
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.LJ;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null && z) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("btm_id", strCreateBtmId);
                if (this.LIZLLL.getSetCartGray()) {
                    str2 = "0";
                }
                pairArr[1] = TuplesKt.to("cart_button_status", str2);
                pairArr[2] = TuplesKt.to("add_cart_guide_popup_show", "0");
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Map<String, ? extends Object> map = this.LIZJ.LIZIZ;
                if (map != null) {
                    for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                        mapMutableMapOf.put(entry.getKey(), entry.getValue());
                    }
                }
                anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
                anchorV4TrackerImplLIZIZ.LIZ("click_add_to_cart", true, "", true, null);
            }
        }
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            Activity activity = this.LIZ;
            long promotionSource = this.LIZLLL.getPromotionSource();
            ALambdaS583S0200000_7 aLambdaS583S0200000_7 = new ALambdaS583S0200000_7(this, btmView, 9);
            authUtils.getClass();
            AuthUtils.LIZ(activity, promotionSource, null, aLambdaS583S0200000_7);
            return;
        }
        if (LJI(btmView)) {
            return;
        }
        LJIIIZ();
        LIZIZ(this.LIZLLL, this.LIZIZ, btmView);
    }

    public final void LIZIZ(SkuMeta skuMeta, C0D0B c0d0b, View view) {
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String entranceInfoString;
        Long longOrNull;
        Integer numValueOf;
        boolean z;
        boolean scrollToDouInstallment;
        boolean z2;
        SkuRestoreState skuRestoreStateDeepCopy;
        V4NativeParams nativeParams;
        String str;
        JSONObject jSONObjectLJIJI;
        JSONObject jSONObjectLJIJI2;
        Integer touTiaoAppId = null;
        if (c0d0b.LJI && (skuMeta.getThirdParty() || skuMeta.getSetCartGray())) {
            UIUtils.displayToast(this.LIZ, R.string.__res_0x7f1116db);
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LJIILJJIL().LJIIIIZZ(-4, null);
            return;
        }
        IChainMonitor iChainMonitor = this.LJII;
        if (iChainMonitor != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor, ChainPoint.CREATE_SCHEMA_START, null, 2, null);
        }
        ECProcessMonitor.LIZ.getClass();
        C0D0S c0d0sLJIILJJIL = ECProcessMonitor.LJIILJJIL();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", skuMeta.getSourcePage());
            String entranceInfo = skuMeta.getEntranceInfo();
            if (entranceInfo != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo)) != null) {
                jSONObject.put("product_source_page", jSONObjectLJIJI2.optString("product_source_page"));
                jSONObject.put("module_label", jSONObjectLJIJI2.optString("module_label"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.sku41", "dorea1ju", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        ActionRateListener.LIZJ(c0d0sLJIILJJIL, jSONObject, ECHybridGsonUtilKt.toJSONObject(skuMeta), false, 4);
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("productDetail", "enterSku"), skuMeta.getEntranceInfo());
        } else {
            iEntranceInfoInitEntranceInfo = null;
        }
        String str2 = "";
        if (iEntranceInfoInitEntranceInfo != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            String itemId = skuMeta.getItemId();
            if (itemId == null) {
                itemId = "";
            }
            pairArr[0] = TuplesKt.to("item_id", itemId);
            iEntranceInfoInitEntranceInfo.putAll(pairArr);
            String passThroughEventData = skuMeta.getPassThroughEventData();
            if (passThroughEventData != null) {
                jSONObjectLJIJI = C337620D5h.LJIJI(passThroughEventData);
            } else {
                jSONObjectLJIJI = null;
            }
            iEntranceInfoInitEntranceInfo.putAll(jSONObjectLJIJI);
        }
        if (!this.LIZIZ.LJ && !C0DAK.LJFF(skuMeta.getPassThroughEventData())) {
            if (iEntranceInfoInitEntranceInfo != null) {
                iEntranceInfoInitEntranceInfo.putWithValueFilter(new Pair[]{TuplesKt.to("base_verified_category", skuMeta.getProductTypeVerified()), TuplesKt.to("brand_verified", skuMeta.getBrandVerified()), TuplesKt.to("label_name", skuMeta.getLabelName()), TuplesKt.to("label_name_live", skuMeta.getLabelNameLive()), TuplesKt.to("is_replay", skuMeta.getHasReplay()), TuplesKt.to("is_with_video", skuMeta.getWithVideo())}, AFLambdaS359S0000000_7.get$arr$(82));
            }
        } else if (iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.deleteAll((String[]) C334590CxK.LIZ.toArray(new String[0]));
            iEntranceInfoInitEntranceInfo.putWithValueFilter(new Pair[]{TuplesKt.to("base_verified_category", skuMeta.getProductTypeVerified()), TuplesKt.to("brand_verified", skuMeta.getBrandVerified()), TuplesKt.to("label_name", skuMeta.getLabelName()), TuplesKt.to("label_name_live", skuMeta.getLabelNameLive()), TuplesKt.to("is_replay", skuMeta.getHasReplay()), TuplesKt.to("is_with_video", skuMeta.getWithVideo())}, AFLambdaS359S0000000_7.get$arr$(82));
        }
        String promotionId = skuMeta.getPromotionId();
        String productId = skuMeta.getProductId();
        int promotionSource = (int) skuMeta.getPromotionSource();
        long j = c0d0b.LIZIZ;
        C334620CxN.LIZ.getClass();
        String authorId = skuMeta.getAuthorId();
        String secAuthorId = skuMeta.getSecAuthorId();
        String itemId2 = skuMeta.getItemId();
        int followStatus = skuMeta.getFollowStatus();
        String sourcePage = skuMeta.getSourcePage();
        String shopId = skuMeta.getShopId();
        String enterMethod = skuMeta.getEnterMethod();
        if (iEntranceInfoInitEntranceInfo != null) {
            entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
        } else {
            entranceInfoString = null;
        }
        ECAdLogExtra adLogExtra = skuMeta.getAdLogExtra();
        ECBoltParam boltParam = skuMeta.getBoltParam();
        boolean zIsLuban = skuMeta.isLuban();
        String str3 = c0d0b.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        String pageId = skuMeta.getPageId();
        String originType = skuMeta.getOriginType();
        if (originType == null) {
            originType = "";
        }
        String originId = skuMeta.getOriginId();
        if (originId == null) {
            originId = "";
        }
        String whichAccount = skuMeta.getWhichAccount();
        String eComEntranceFrom = skuMeta.getEComEntranceFrom();
        String strLJFF = LJFF(skuMeta.getTrackExtra());
        String liveRoomId = skuMeta.getLiveRoomId();
        if (liveRoomId == null) {
            liveRoomId = "";
        }
        String cashRebate = skuMeta.getCashRebate();
        if (cashRebate == null) {
            cashRebate = "";
        }
        String recommendInfo = skuMeta.getRecommendInfo();
        String v3EventsAdditions = skuMeta.getV3EventsAdditions();
        String groupId = skuMeta.getGroupId();
        if (groupId != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(groupId);
        } else {
            longOrNull = null;
        }
        boolean z3 = this.LIZIZ.LJFF;
        SkuExtraData skuExtraData = new SkuExtraData(skuMeta.getProductTypeVerified(), skuMeta.getBrandVerified(), skuMeta.isCrossBorderProduct(), skuMeta.getGoodsType(), skuMeta.isAuthenticInsure(), skuMeta.getLabelName(), skuMeta.getLabelNameLive(), skuMeta.getHasReplay(), skuMeta.getSourcePage(), skuMeta.getWithVideo(), skuMeta.getMarketingChannel(), skuMeta.getPassThroughEventData(), this.LIZJ.LIZIZ);
        String receiveAddressId = skuMeta.getReceiveAddressId();
        String hotSaleSkuId = skuMeta.getHotSaleSkuId();
        String hotSaleType = skuMeta.getHotSaleType();
        if (hotSaleType != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(hotSaleType));
        } else {
            numValueOf = null;
        }
        if (this.LJ.k != null) {
            z = true;
        } else {
            z = false;
        }
        DefaultSelect defaultSelect = new DefaultSelect(hotSaleSkuId, numValueOf, null, null, z, z);
        String strLJ = LJ(this.LIZIZ.LIZ, this.LJ);
        Boolean bool = this.LIZIZ.LJIIL;
        if (bool != null) {
            scrollToDouInstallment = bool.booleanValue();
        } else {
            scrollToDouInstallment = skuMeta.getScrollToDouInstallment();
        }
        SkuParam skuParam = new SkuParam(promotionId, productId, Integer.valueOf(promotionSource), j, "large_stabilization", authorId, secAuthorId, itemId2, Integer.valueOf(followStatus), sourcePage, null, enterMethod, entranceInfoString, adLogExtra, boltParam, zIsLuban, pageId, "", str3, null, v3EventsAdditions, originType, originId, shopId, cashRebate, whichAccount, eComEntranceFrom, strLJFF, liveRoomId, recommendInfo, longOrNull, z3, skuExtraData, receiveAddressId, -1, true, null, null, scrollToDouInstallment, defaultSelect, skuMeta.getSelectedCarId(), skuMeta.getEnterFrom(), strLJ, skuMeta.getChannelId(), skuMeta.getChannelType(), skuMeta.getCpsTrack(), c0d0b.LJIIJ, this.LIZIZ.LJIILIIL, null, c0d0b.LJIILLIIL, c0d0b.LJIIZILJ);
        IChainMonitor iChainMonitor2 = this.LJII;
        if (iChainMonitor2 != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor2, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
        }
        FragmentManager fragmentManager = this.LIZIZ.LIZ;
        String entranceInfo2 = skuMeta.getEntranceInfo();
        String sourcePage2 = skuMeta.getSourcePage();
        if (sourcePage2 == null) {
            sourcePage2 = "";
        }
        ECOrderTrackerData eCOrderTrackerData = new ECOrderTrackerData(entranceInfo2, sourcePage2, Integer.valueOf(skuMeta.getFollowStatus()), skuMeta.getAuthorId(), skuMeta.getSecAuthorId(), skuMeta.getItemId(), skuMeta.getEComEntranceFrom(), skuMeta.getEnterMethod(), skuMeta.getAdLogExtra(), skuMeta.getBoltParam(), skuMeta.getApplyCouponIds(), skuMeta.getLabelNameLive(), skuMeta.getBaseVerifiedCategory(), null, this.LIZIZ.LJ, skuMeta.getCardStatus(), skuMeta.getRecommendInfo(), null);
        BtmModel btmModel = this.LJFF;
        if (btmModel == null) {
            btmModel = new BtmModel();
            if (this.LIZIZ.LJI) {
                str = "a1.b8094.c7963.d8736";
            } else {
                str = "a1.b8094.c7963.d2435";
            }
            btmModel.setBtm(str);
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
        }
        ProductDetailPageParams productDetailPageParams = new ProductDetailPageParams(skuMeta.getRequestAdditions(), skuMeta.getV3EventsAdditions(), skuMeta.getMetaParam(), skuMeta.getFromVideo(), skuMeta.getFromLive(), skuMeta.getLiveRoomId(), skuMeta.getTransmissibleJson(), c0d0b.LIZJ, c0d0b.LIZIZ, skuMeta.getWhichAccount(), null, c0d0b.LIZLLL, skuMeta.getReceiveAddressId(), skuMeta.getThreeDLogData(), skuMeta.getBizCampaignType(), skuMeta.getNGroupBuyToken(), null);
        long promotionSource2 = skuMeta.getPromotionSource();
        C0D0B c0d0b2 = this.LIZIZ;
        String strChooseTheRightOrderUrl = skuMeta.chooseTheRightOrderUrl(c0d0b2.LJFF, c0d0b2.LJIIIZ);
        boolean zIsVirtual = skuMeta.isVirtual();
        ECUrlModel firstImage = skuMeta.getFirstImage();
        boolean zLIZ = LIZ();
        boolean hasSecActivity = skuMeta.getHasSecActivity();
        if (skuMeta.getSecActivityServerTime() > skuMeta.getSecActivityBeginTime() && skuMeta.getSecActivityServerTime() < skuMeta.getSecActivityEndTime()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0D0B c0d0b3 = this.LIZIZ;
        SkuDataCollection skuDataCollection = new SkuDataCollection(promotionSource2, strChooseTheRightOrderUrl, zIsVirtual, firstImage, zLIZ, c0d0b3.LJI, c0d0b3.LJII, skuMeta.getApplyCoupon(), skuMeta.getPreSellType(), skuMeta.getPreSellDelayDes(), skuMeta.getDeliveryDelayDes(), hasSecActivity, z2, skuMeta.getKolUserTags(), this.LIZIZ.LJFF, C337620D5h.LIZ(skuMeta.getLogData(), new ALambdaS891S0100000_7(skuMeta, 105)), skuMeta.getShowInstallmentFlag(), skuMeta.getDepositPreSaleActivity());
        Map<String, ? extends Object> map = this.LIZJ.LIZ;
        String rebateId = skuMeta.getRebateId();
        if (rebateId == null) {
            rebateId = "";
        }
        String shopId2 = skuMeta.getShopId();
        if (shopId2 == null) {
            shopId2 = "";
        }
        String withSku = skuMeta.getWithSku();
        if (withSku == null) {
            withSku = "";
        }
        String campaignType = skuMeta.getCampaignType();
        String avlDiscount = skuMeta.getAvlDiscount();
        String couponId = skuMeta.getCouponId();
        if (couponId != null) {
            str2 = couponId;
        }
        SkuRestoreState skuRestoreState = this.LJ.k;
        if (skuRestoreState != null) {
            skuRestoreStateDeepCopy = skuRestoreState.deepCopy();
        } else {
            skuRestoreStateDeepCopy = null;
        }
        int i = c0d0b.LJIILL;
        Integer num = c0d0b.LJIIIIZZ;
        AnchorV4VM anchorV4VM = this.LJ;
        String str4 = anchorV4VM.c;
        AnchorV4Param anchorV4Param = anchorV4VM.e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            touTiaoAppId = nativeParams.getTouTiaoAppId();
        }
        C0D9T.LIZLLL(fragmentManager, eCOrderTrackerData, productDetailPageParams, skuDataCollection, skuParam, map, skuRestoreStateDeepCopy, new ALambdaS838S0100000_7(this, 225), new ALambdaS838S0100000_7(this, 226), new ALambdaS891S0100000_7(this, 106), new ALambdaS891S0100000_7(this, 107), new ALambdaS838S0100000_7(this, 227), rebateId, shopId2, withSku, campaignType, avlDiscount, str2, btmModel, new ALambdaS629S0200000_7(skuMeta, this, 0), i, num, str4, touTiaoAppId, 4096);
    }

    public /* synthetic */ SkuComponentComponent(Activity activity, C0D0B c0d0b, C0CWB c0cwb, SkuMeta skuMeta, AnchorV4VM anchorV4VM, BtmModel btmModel, int i) {
        this(activity, c0d0b, c0cwb, skuMeta, anchorV4VM, (i & 32) != 0 ? null : btmModel, null, null);
    }

    public SkuComponentComponent(Activity activity, C0D0B nativeParam, C0CWB trackParam, SkuMeta skuMeta, AnchorV4VM anchorV4VM, BtmModel btmModel, RecyclerView recyclerView, IChainMonitor iChainMonitor) {
        Intrinsics.checkNotNullParameter(nativeParam, "nativeParam");
        Intrinsics.checkNotNullParameter(trackParam, "trackParam");
        Intrinsics.checkNotNullParameter(skuMeta, "skuMeta");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = activity;
        this.LIZIZ = nativeParam;
        this.LIZJ = trackParam;
        this.LIZLLL = skuMeta;
        this.LJ = anchorV4VM;
        this.LJFF = btmModel;
        this.LJI = recyclerView;
        this.LJII = iChainMonitor;
    }
}
