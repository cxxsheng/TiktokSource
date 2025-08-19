package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0DCU;
import X.C326810Ckm;
import X.C328180Cmz;
import X.C332260CtZ;
import X.C332270Cta;
import X.C334460Cx7;
import X.C334620CxN;
import X.C335100Cy9;
import X.C336090Czk;
import X.C337620D5h;
import X.InterfaceC332420Ctp;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.verify.AuthUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class CollectComponent {
    public static final boolean LJIIIIZZ = ECSettingKeys.getEC_PDP_COLLECT_DISABLE_LAW_CHECK();
    public final AnchorV4VM LIZ;
    public final Context LIZIZ;
    public final TagsScrollBoxComponentView LIZJ;
    public final TagsScrollBoxComponentView LIZLLL;
    public final TagsScrollBoxComponentView LJ;
    public final CollectMeta LJFF;
    public final C332260CtZ LJI;
    public final InterfaceC332420Ctp LJII;

    public final void LIZIZ() {
        if (C336090Czk.LIZ() && !LJIIIIZZ) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            TagsScrollBoxComponentView tagsScrollBoxComponentView = this.LIZLLL;
            c332270Cta.getClass();
            Activity activityLIZIZ = C332270Cta.LIZIZ(tagsScrollBoxComponentView);
            long promotionSource = this.LJFF.getPromotionSource();
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 19);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZIZ, promotionSource, null, aLambdaS944S0100000_7);
            return;
        }
        LIZ();
    }

    public final void LIZ() {
        int i;
        View iconView;
        Boolean boolValueOf;
        String promotionId;
        long promotionSource;
        ECAdLogExtra adLogExtra;
        Long productMinPrice;
        long jLongValue;
        IECUserTrackerMarketingService marketingService;
        String str = "";
        if (!this.LJFF.getCollected()) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c9263.d2093", Boolean.FALSE);
            InterfaceC332420Ctp interfaceC332420Ctp = this.LJII;
            if (interfaceC332420Ctp == null || (iconView = interfaceC332420Ctp.getIconView()) == null) {
                iconView = this.LIZJ;
            }
            btmItemBuilder.withView(iconView);
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.LIZ;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId), TuplesKt.to("button_location", this.LJI.LIZJ));
                anchorV4TrackerImplLIZIZ.LIZ("click_wish_button", true, "", true, null);
            }
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("product_detail_add_favoriate", PostActionType.DO, "product_detail");
            }
            C334620CxN c334620CxN = C334620CxN.LIZ;
            CommonMeta commonMetaBl1 = this.LIZ.bl1();
            String strLIZIZ = null;
            if (commonMetaBl1 != null) {
                boolValueOf = Boolean.valueOf(commonMetaBl1.isLuban());
            } else {
                boolValueOf = null;
            }
            boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
            CommonMeta commonMetaBl12 = this.LIZ.bl1();
            if (commonMetaBl12 == null || (promotionId = commonMetaBl12.getPromotionId()) == null) {
                promotionId = "";
            }
            CommonMeta commonMetaBl13 = this.LIZ.bl1();
            long jLongValue2 = 0;
            if (commonMetaBl13 != null) {
                promotionSource = commonMetaBl13.getPromotionSource();
            } else {
                promotionSource = 0;
            }
            CommonMeta commonMetaBl14 = this.LIZ.bl1();
            if (commonMetaBl14 != null) {
                adLogExtra = commonMetaBl14.getAdLogExtra();
            } else {
                adLogExtra = null;
            }
            CommonMeta commonMetaBl15 = this.LIZ.bl1();
            if (commonMetaBl15 != null) {
                productMinPrice = commonMetaBl15.getProductMinPrice();
            } else {
                productMinPrice = null;
            }
            long jKl1 = this.LIZ.kl1();
            c334620CxN.getClass();
            if (!zLJIIIIZZ && adLogExtra != null) {
                C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                int i2 = (int) promotionSource;
                if (productMinPrice != null) {
                    jLongValue = productMinPrice.longValue();
                } else {
                    jLongValue = -1;
                }
                c334460Cx7.getClass();
                HashMap map = new HashMap();
                map.put("commodity_id", promotionId);
                map.put("commodity_type", String.valueOf(i2));
                map.put("commodity_price", Long.valueOf(jLongValue));
                map.put("commodity_duration", Long.valueOf(jKl1));
                if (!TextUtils.isEmpty("large_stabilization")) {
                    map.put("page_source", "large_stabilization");
                }
                C0DCU c0dcu = C0DCU.LIZ;
                String creativeId = adLogExtra.getCreativeId();
                creativeId.toString();
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
                if (longOrNull != null) {
                    jLongValue2 = longOrNull.longValue();
                }
                String logExtra = adLogExtra.getLogExtra();
                String adExtraData = adLogExtra.getAdExtraData();
                c0dcu.getClass();
                C0DCU.LJ(jLongValue2, "click_want", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
            }
            CommonMeta commonMetaBl16 = this.LIZ.bl1();
            CommonMeta commonMetaBl17 = this.LIZ.bl1();
            if (commonMetaBl17 != null) {
                strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl17);
            }
            if (commonMetaBl16 != null && strLIZIZ != null && !Intrinsics.areEqual(strLIZIZ, "")) {
                AdLogUtils adLogUtils = AdLogUtils.LIZ;
                Map<String, Object> mapLIZ = C328180Cmz.LIZ(commonMetaBl16);
                String strLIZJ = C328180Cmz.LIZJ(commonMetaBl16);
                adLogUtils.getClass();
                AdLogUtils.LJIIIZ(strLIZIZ, strLIZJ, mapLIZ);
            }
        } else {
            C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM2 = this.LIZ;
            c326810Ckm2.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
            if (anchorV4TrackerImplLIZIZ2 != null) {
                anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_location", this.LJI.LIZJ));
                anchorV4TrackerImplLIZIZ2.LIZ("cancel_wish_button", true, "", true, null);
            }
        }
        CompositeDisposable compositeDisposable = this.LJI.LIZLLL;
        C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
        String itemId = this.LJFF.getItemId();
        if (itemId == null) {
            itemId = "";
        }
        String promotionId2 = this.LJFF.getPromotionId();
        if (promotionId2 == null) {
            promotionId2 = "";
        }
        String authorId = this.LJFF.getAuthorId();
        if (authorId == null) {
            authorId = "";
        }
        String secAuthorId = this.LJFF.getSecAuthorId();
        if (secAuthorId == null) {
            secAuthorId = "";
        }
        if (this.LJFF.getCollected()) {
            i = 2;
        } else {
            i = 1;
        }
        String metaParam = this.LJFF.getMetaParam();
        String promotionId3 = this.LJFF.getPromotionId();
        if (promotionId3 == null) {
            promotionId3 = "";
        }
        String productId = this.LJFF.getProductId();
        if (productId != null) {
            str = productId;
        }
        c335100Cy9.getClass();
        compositeDisposable.add(C335100Cy9.LIZ(itemId, promotionId2, 1, authorId, secAuthorId, metaParam, promotionId3, i, null, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 99), 19), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 100), 19)));
    }

    public /* synthetic */ CollectComponent(AnchorV4VM anchorV4VM, Context context, TagsScrollBoxComponentView tagsScrollBoxComponentView, TagsScrollBoxComponentView tagsScrollBoxComponentView2, TagsScrollBoxComponentView tagsScrollBoxComponentView3, CollectMeta collectMeta, C332260CtZ c332260CtZ) {
        this(anchorV4VM, context, tagsScrollBoxComponentView, tagsScrollBoxComponentView2, tagsScrollBoxComponentView3, collectMeta, c332260CtZ, null);
    }

    public CollectComponent(AnchorV4VM anchorV4VM, Context context, TagsScrollBoxComponentView tagsScrollBoxComponentView, TagsScrollBoxComponentView tagsScrollBoxComponentView2, TagsScrollBoxComponentView tagsScrollBoxComponentView3, CollectMeta collectMeta, C332260CtZ collectNativeParam, InterfaceC332420Ctp interfaceC332420Ctp) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(collectMeta, "collectMeta");
        Intrinsics.checkNotNullParameter(collectNativeParam, "collectNativeParam");
        this.LIZ = anchorV4VM;
        this.LIZIZ = context;
        this.LIZJ = tagsScrollBoxComponentView;
        this.LIZLLL = tagsScrollBoxComponentView2;
        this.LJ = tagsScrollBoxComponentView3;
        this.LJFF = collectMeta;
        this.LJI = collectNativeParam;
        this.LJII = interfaceC332420Ctp;
    }
}
