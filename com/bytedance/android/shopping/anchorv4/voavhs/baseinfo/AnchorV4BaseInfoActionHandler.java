package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0CWB;
import X.C0D0B;
import X.C0D3C;
import X.C326810Ckm;
import X.C331310Cs2;
import X.C332260CtZ;
import X.C332270Cta;
import X.C332290Ctc;
import X.C332350Cti;
import X.C332670CuE;
import X.C333640Cvn;
import X.C334620CxN;
import X.C334650CxQ;
import X.C335990Cza;
import X.C337620D5h;
import X.InterfaceC319430CXi;
import X.InterfaceC327460Clp;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.abilities.CollectCallback;
import com.bytedance.android.ec.common.api.abilities.CollectOptional;
import com.bytedance.android.ec.common.api.abilities.CollectRequired;
import com.bytedance.android.ec.common.api.abilities.ECShareResources;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.ShareCallback;
import com.bytedance.android.ec.common.api.abilities.ShareOptional;
import com.bytedance.android.ec.common.api.abilities.ShareRequired;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.collect.CollectionChangedEvent;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.bottom.CollectComponent;
import com.bytedance.android.shopping.anchorv4.bottom.CollectMeta;
import com.bytedance.android.shopping.anchorv4.bottom.LikeComponent;
import com.bytedance.android.shopping.anchorv4.bottom.LikeMeta;
import com.bytedance.android.shopping.anchorv4.bottom.SkuComponentComponent;
import com.bytedance.android.shopping.anchorv4.bottom.SkuMeta;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.android.shopping.anchorv4.dto.business.EmptyShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuSpecInfo;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.SupermarketType;
import com.bytedance.android.shopping.anchorv4.nav.ShareComponent;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$showSku$1;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoActionHandler implements InterfaceC319430CXi, ILogClickBuyButtonCallback {
    public final AnchorV4VM a;
    public final Context b;
    public final AnchorV4BaseInfoMeta c;
    public final FragmentManager d;
    public final IDisposableScope e;
    public final Lazy f;
    public TagsScrollBoxComponentView g;

    @Override // X.InterfaceC319430CXi
    public final void h0(final View view, Action action, Object obj) throws JSONException {
        String strLIZJ;
        AnchorV4BaseInfoBusinessMeta businessMeta;
        String windowUrl;
        List<SkuSpecInfo> skuSpecInfo;
        CommonMeta commonMetaBl1;
        List<SkuSpecInfo> skuSpecInfo2;
        JSONObject jSONObject;
        AnchorV4BaseInfoBusinessMeta businessMeta2;
        String taxDesc;
        AnchorV4BaseInfoBusinessMeta businessMeta3;
        String aboardInfo;
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta;
        AnchorV4BaseInfoBusinessMeta businessMeta4;
        final CollectMeta collect;
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta2;
        AnchorV4BaseInfoBusinessMeta businessMeta5;
        final ShareMeta share;
        Observable<ShopGuideInfoResponse> observableOnErrorReturnItem;
        Disposable disposableSubscribe;
        AnchorV4BaseInfoBusinessMeta businessMeta6;
        LinkedTreeMap<String, Object> trackMeta;
        AnchorV4BaseInfoBusinessMeta businessMeta7;
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta3;
        AnchorV4BaseInfoBusinessMeta businessMeta8;
        SkuMeta skuMeta;
        V4NativeParams nativeParams;
        JSONObject jSONObjectOrNull;
        ArrayList arrayList;
        TextWithOneIconElement textWithOneIconElement;
        Link link;
        String linkUrl;
        AnchorV4BaseInfoBusinessMeta businessMeta9;
        List<AnchorV4BannerMeta> bannerMetaList;
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta4 = this.c;
        strLIZJ = "";
        map = null;
        Map map = null;
        like = null;
        LikeMeta like = null;
        if (anchorV4BaseInfoMeta4 != null && (businessMeta9 = anchorV4BaseInfoMeta4.getBusinessMeta()) != null && (bannerMetaList = businessMeta9.getBannerMetaList()) != null) {
            Iterator<T> it = bannerMetaList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(String.valueOf(((AnchorV4BannerMeta) next).getBannerType()), action.getId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorV4BannerMeta anchorV4BannerMeta = (AnchorV4BannerMeta) next;
            if (anchorV4BannerMeta != null) {
                Context context = this.b;
                String bannerUrl = anchorV4BannerMeta.getBannerUrl();
                JSONObject jSONObject2 = new JSONObject();
                this.a.pl1();
                C334650CxQ.LIZIZ(context, bannerUrl, jSONObject2);
                Integer bannerType = anchorV4BannerMeta.getBannerType();
                if (bannerType != null) {
                    if (bannerType.intValue() == 1 || bannerType.intValue() == 131 || bannerType.intValue() == 132) {
                        CommonMeta commonMetaBl12 = this.a.bl1();
                        Integer numValueOf = commonMetaBl12 != null ? Integer.valueOf(commonMetaBl12.getSupermarketType()) : null;
                        int type = SupermarketType.TYPE_POP.getType();
                        if (numValueOf == null || numValueOf.intValue() != type) {
                            int type2 = SupermarketType.TYPE_RETAIL.getType();
                            if (numValueOf != null && numValueOf.intValue() == type2) {
                                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f112779);
                            }
                        } else {
                            strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f112778);
                        }
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.a;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("brand_name", strLIZJ));
                            anchorV4TrackerImplLIZIZ.LIZ("brand_name_click", true, "", false, null);
                            return;
                        }
                        return;
                    }
                    if (bannerType.intValue() == 2) {
                        C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = this.a;
                        c326810Ckm2.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ2 != null) {
                            anchorV4TrackerImplLIZIZ2.LIZ("base_verified_click", true, "", false, null);
                            return;
                        }
                        return;
                    }
                    if (bannerType.intValue() == 19) {
                        C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM3 = this.a;
                        c326810Ckm3.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
                        if (anchorV4TrackerImplLIZIZ3 != null) {
                            anchorV4TrackerImplLIZIZ3.LIZ("click_activity_entrance", true, "", false, null);
                            return;
                        }
                        return;
                    }
                    if (bannerType.intValue() == 4) {
                        return;
                    }
                }
                C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM4 = this.a;
                c326810Ckm4.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM4);
                if (anchorV4TrackerImplLIZIZ4 != null) {
                    anchorV4TrackerImplLIZIZ4.LIZ("label_explanation_click", true, "", false, null);
                    return;
                }
                return;
            }
        }
        String id = action.getId();
        if (id != null) {
            switch (id.hashCode()) {
                case -1832062687:
                    if (id.equals("base_info_view_open_global")) {
                        Context context2 = this.b;
                        if ((obj instanceof TextWithOneIconElement) && (textWithOneIconElement = (TextWithOneIconElement) obj) != null && (link = textWithOneIconElement.getLink()) != null && (linkUrl = link.getLinkUrl()) != null) {
                            strLIZJ = linkUrl;
                        }
                        ECLiveHybridUtil.LIZLLL(context2, strLIZJ, null, false, false);
                        C326810Ckm c326810Ckm5 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM5 = this.a;
                        c326810Ckm5.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM5);
                        if (anchorV4TrackerImplLIZIZ5 != null) {
                            anchorV4TrackerImplLIZIZ5.LIZ("product_detail_label_click", true, "", false, null);
                        }
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(this.a);
                        if (anchorV4TrackerImplLIZIZ6 != null) {
                            anchorV4TrackerImplLIZIZ6.LIZ("global_product_introduction_click", true, "", false, null);
                            return;
                        }
                        return;
                    }
                    return;
                case -1420697885:
                    if (!id.equals("base_info_view_sku_open") || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(action.getMeta())) == null) {
                        return;
                    }
                    Integer numValueOf2 = Integer.valueOf(jSONObjectOrNull.optInt("scene_type"));
                    Integer numValueOf3 = Integer.valueOf(jSONObjectOrNull.optInt("action_type"));
                    String strOptString = jSONObjectOrNull.optString("sku_from");
                    boolean zOptBoolean = jSONObjectOrNull.optBoolean("scroll_to_installment");
                    int iOptInt = jSONObjectOrNull.optInt("term_count");
                    boolean zOptBoolean2 = jSONObjectOrNull.optBoolean("is_groupbuying");
                    boolean zOptBoolean3 = jSONObjectOrNull.optBoolean("is_custombuying");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOrNull.optJSONArray("default_spec_ids");
                    if (jSONArrayOptJSONArray != null) {
                        arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (jSONArrayOptJSONArray.get(i) == null) {
                                arrayList.add(null);
                            }
                            if (jSONArrayOptJSONArray.get(i) instanceof String) {
                                Object obj2 = jSONArrayOptJSONArray.get(i);
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    C332350Cti c332350Cti = new C332350Cti(numValueOf2, numValueOf3, new C332670CuE(strOptString, Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean), Integer.valueOf(iOptInt), arrayList, null, 0, null, null), null);
                    AnchorV4VM anchorV4VM6 = this.a;
                    anchorV4VM6.getClass();
                    anchorV4VM6.setState(new AnchorV4VM$showSku$1(c332350Cti));
                    C326810Ckm c326810Ckm6 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM7 = this.a;
                    c326810Ckm6.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM7);
                    if (anchorV4TrackerImplLIZIZ7 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("track_meta");
                        anchorV4TrackerImplLIZIZ7.LIZLLL = jSONObjectOptJSONObject != null ? StringExtensionsKt.toMap(jSONObjectOptJSONObject) : null;
                        anchorV4TrackerImplLIZIZ7.LIZ("click_product_activity", true, "", false, null);
                        return;
                    }
                    return;
                case -1269463478:
                    if (!id.equals("base_info_view_preselected_sku_panel") || (anchorV4BaseInfoMeta3 = this.c) == null || (businessMeta8 = anchorV4BaseInfoMeta3.getBusinessMeta()) == null || (skuMeta = businessMeta8.getSkuMeta()) == null) {
                        return;
                    }
                    skuMeta.fillCommonMeta(this.a.bl1());
                    FragmentManager fragmentManager = this.d;
                    if (fragmentManager == null) {
                        "Required value was null.".toString();
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str = this.a.pl1().LJFF ? "full_screen" : "half_screen";
                    String str2 = this.a.vl1().LIZIZ;
                    long j = this.a.pl1().LIZ;
                    AnchorV4Param anchorV4Param = this.a.e;
                    boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ((anchorV4Param == null || (nativeParams = anchorV4Param.getNativeParams()) == null) ? null : Boolean.valueOf(nativeParams.isFromFeedProductGuessULike()));
                    CommonMeta commonMetaBl13 = this.a.bl1();
                    C0D0B c0d0b = new C0D0B(fragmentManager, j, str2, str, zLJIIIIZZ, StringUtilsKt.isNonNullOrEmpty(commonMetaBl13 != null ? commonMetaBl13.getGroupId() : null), false, null, null, false, null, null, null, null, null, 0, null, null, null, 523648);
                    C332270Cta.LIZ.getClass();
                    Activity activityLIZIZ = C332270Cta.LIZIZ(view);
                    LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.a.im1();
                    if (linkedTreeMapIm1 == null) {
                        "Required value was null.".toString();
                        throw new IllegalStateException("Required value was null.");
                    }
                    new SkuComponentComponent(activityLIZIZ, c0d0b, new C0CWB(linkedTreeMapIm1, 2), skuMeta, this.a, null, 224).LIZJ(view, true);
                    C326810Ckm c326810Ckm7 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM8 = this.a;
                    c326810Ckm7.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ8 = C326810Ckm.LIZIZ(anchorV4VM8);
                    if (anchorV4TrackerImplLIZIZ8 != null) {
                        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta5 = this.c;
                        anchorV4TrackerImplLIZIZ8.LIZLLL = anchorV4BaseInfoMeta5 != null ? anchorV4BaseInfoMeta5.getTrackMeta() : null;
                        anchorV4TrackerImplLIZIZ8.LIZ("product_detail_campaign_preselect_click", true, "", false, null);
                        return;
                    }
                    return;
                case -75456708:
                    if (id.equals("base_info_view_rank_event_id")) {
                        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta6 = this.c;
                        String rankUrl = (anchorV4BaseInfoMeta6 == null || (businessMeta7 = anchorV4BaseInfoMeta6.getBusinessMeta()) == null) ? null : businessMeta7.getRankUrl();
                        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                        if (rankUrl == null) {
                            rankUrl = "";
                        }
                        String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(rankUrl, "enter_from", "product_detail");
                        CommonMeta commonMetaBl14 = this.a.bl1();
                        try {
                            JSONObject jSONObject3 = new JSONObject(commonMetaBl14 != null ? commonMetaBl14.getEntranceInfo() : null);
                            if (strReplaceOrAppend == null) {
                                strReplaceOrAppend = "";
                            }
                            String strOptString2 = jSONObject3.optString("carrier_source", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            String strReplaceOrAppend2 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "previous_page", strOptString2);
                            if (strReplaceOrAppend2 == null) {
                                strReplaceOrAppend2 = "";
                            }
                            String strOptString3 = jSONObject3.optString("search_params", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            strReplaceOrAppend = eCUrlUtil.replaceOrAppend(strReplaceOrAppend2, "search_params", strOptString3);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.bas45.anc123", "oclran1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        ECRouterService.INSTANCE.openSchema(this.b, strReplaceOrAppend);
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c25937.d18117", Boolean.TRUE);
                        btmItemBuilder.withView(view);
                        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                        C326810Ckm c326810Ckm8 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM9 = this.a;
                        c326810Ckm8.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ9 = C326810Ckm.LIZIZ(anchorV4VM9);
                        if (anchorV4TrackerImplLIZIZ9 != null) {
                            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId));
                            AnchorV4BaseInfoMeta anchorV4BaseInfoMeta7 = this.c;
                            if (anchorV4BaseInfoMeta7 != null && (trackMeta = anchorV4BaseInfoMeta7.getTrackMeta()) != null) {
                                map = MapsKt__MapsKt.toMap(trackMeta);
                            }
                            Intrinsics.checkNotNullParameter(mapMapOf, "<this>");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.putAll(mapMapOf);
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                                }
                            }
                            anchorV4TrackerImplLIZIZ9.LIZLLL = linkedHashMap;
                            anchorV4TrackerImplLIZIZ9.LIZ("product_ranking_entrance_click", true, "", false, null);
                            return;
                        }
                        return;
                    }
                    return;
                case 147470825:
                    if (id.equals("base_info_view_action_like")) {
                        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta8 = this.c;
                        if (anchorV4BaseInfoMeta8 != null && (businessMeta6 = anchorV4BaseInfoMeta8.getBusinessMeta()) != null) {
                            like = businessMeta6.getLike();
                        }
                        CommonMeta commonMetaBl15 = this.a.bl1();
                        C332260CtZ c332260CtZ = new C332260CtZ(this.a.pl1().LIZ, this.a.pl1().LJFF, "middle", this.a.compositeDisposable(), obj);
                        if (like != null) {
                            like.fillLikeMeta(commonMetaBl15);
                            new LikeComponent(this.a, this.g, like, c332260CtZ).LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                case 283054029:
                    if (!id.equals("base_info_view_action_share") || (anchorV4BaseInfoMeta2 = this.c) == null || (businessMeta5 = anchorV4BaseInfoMeta2.getBusinessMeta()) == null || (share = businessMeta5.getShare()) == null) {
                        return;
                    }
                    final String str3 = "middle";
                    share.fillCommonMeta(this.a.bl1());
                    if (ShoppingAbilitiesAB.getPDP_SHARE() != 1) {
                        new ShareComponent(this.a, view, share, "middle", this.e, (InterfaceC327460Clp) null, 96).LIZ();
                        return;
                    }
                    C326810Ckm c326810Ckm9 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM10 = this.a;
                    c326810Ckm9.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ10 = C326810Ckm.LIZIZ(anchorV4VM10);
                    if (anchorV4TrackerImplLIZIZ10 != null) {
                        anchorV4TrackerImplLIZIZ10.LIZ("share_product", true, "", true, null);
                    }
                    Observable<ShopGuideInfoResponse> observableWl1 = this.a.wl1();
                    if (observableWl1 == null || (observableOnErrorReturnItem = observableWl1.onErrorReturnItem(EmptyShopGuideInfoResponse.INSTANCE)) == null || (disposableSubscribe = observableOnErrorReturnItem.subscribe(new AConsumerS95S0100000_7((Function1) new Function1<ShopGuideInfoResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoActionHandler$handleShareWithMeta$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ShopGuideInfoResponse shopGuideInfoResponse) {
                            String detailUrlWithoutSceneId;
                            ShopGuideInfoResponse shopGuideInfoResponse2 = shopGuideInfoResponse;
                            IShoppingAbilities iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class);
                            if (iShoppingAbilities != null) {
                                Context context3 = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                ECShareResources eCShareResources = new ECShareResources(context3, view);
                                String sourcePage = share.getSourcePage();
                                String str4 = "";
                                if (sourcePage == null) {
                                    sourcePage = "";
                                }
                                String detailUrlWithoutSceneId2 = share.getDetailUrlWithoutSceneId();
                                if ((detailUrlWithoutSceneId2 == null || !shopGuideInfoResponse2.isShopGuide() || (detailUrlWithoutSceneId = ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(detailUrlWithoutSceneId2, "shop_guide_id", shopGuideInfoResponse2.getShopGuideId())) == null) && (detailUrlWithoutSceneId = share.getDetailUrlWithoutSceneId()) == null) {
                                    detailUrlWithoutSceneId = "";
                                }
                                String shareTemplate = share.getShareTemplate();
                                if (shareTemplate == null) {
                                    shareTemplate = "";
                                }
                                String title = share.getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                long productMinPrice = share.getProductMinPrice();
                                ECUrlModel firstImage = share.getFirstImage();
                                if (firstImage == null) {
                                    firstImage = new ECUrlModel();
                                }
                                String promotionId = share.getPromotionId();
                                if (promotionId == null) {
                                    promotionId = "";
                                }
                                String productId = share.getProductId();
                                if (productId == null) {
                                    productId = "";
                                }
                                String shopId = share.getShopId();
                                if (shopId == null) {
                                    shopId = "";
                                }
                                ShareRequired shareRequired = new ShareRequired(sourcePage, detailUrlWithoutSceneId, shareTemplate, title, productMinPrice, firstImage, promotionId, productId, shopId, "click", share.getVisitorCount(), share.getPromotionSource(), 1, null, 0);
                                ShareOptional.Companion companion = ShareOptional.Companion;
                                boolean millionDiscount = share.getMillionDiscount();
                                String marketChannel = share.getMarketChannel();
                                String enterMethod = share.getEnterMethod();
                                if (enterMethod == null) {
                                    enterMethod = "";
                                }
                                String metaParamWithoutSceneId = share.getMetaParamWithoutSceneId();
                                if (metaParamWithoutSceneId != null) {
                                    str4 = metaParamWithoutSceneId;
                                }
                                ShareOptional shareOptionalBuildPDPShare$default = ShareOptional.Companion.buildPDPShare$default(companion, share.getItemId(), share.getLiveRoomId(), share.getAuthorId(), share.getCarrierSource(), shopGuideInfoResponse2.getShopGuideId(), marketChannel, millionDiscount, shopGuideInfoResponse2.isShopGuide(), share.getSecAuthorId(), enterMethod, str4, str3, null, null, null, null, null, 126976, null);
                                final AnchorV4BaseInfoActionHandler anchorV4BaseInfoActionHandler = this;
                                final ShareMeta shareMeta = share;
                                iShoppingAbilities.pdpShare(eCShareResources, shareRequired, shareOptionalBuildPDPShare$default, new ShareCallback() { // from class: X.0Cth
                                    @Override // com.bytedance.android.ec.common.api.abilities.ShareCallback
                                    public final void logCallback() {
                                        ShareCallback.DefaultImpls.logCallback(this);
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
                                    @Override // com.bytedance.android.ec.common.api.abilities.ShareCallback
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void logWithEventParams(android.os.Bundle r5) {
                                        /*
                                            r4 = this;
                                            java.lang.String r0 = "bundle"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                                            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoActionHandler r0 = r1
                                            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.a
                                            com.google.gson.internal.LinkedTreeMap r1 = r0.im1()
                                            if (r1 == 0) goto L46
                                            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                                            int r0 = r1.size()
                                            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
                                            r3.<init>(r0)
                                            java.util.Set r0 = r1.entrySet()
                                            java.util.Iterator r2 = r0.iterator()
                                        L24:
                                            boolean r0 = r2.hasNext()
                                            if (r0 == 0) goto L40
                                            java.lang.Object r0 = r2.next()
                                            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                                            java.lang.Object r1 = r0.getKey()
                                            java.lang.Object r0 = r0.getValue()
                                            java.lang.String r0 = java.lang.String.valueOf(r0)
                                            r3.put(r1, r0)
                                            goto L24
                                        L40:
                                            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r3)
                                            if (r2 != 0) goto L4b
                                        L46:
                                            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                                            r2.<init>()
                                        L4b:
                                            java.lang.String r1 = "carrier_type"
                                            java.lang.String r0 = "full_screen_card"
                                            r2.put(r1, r0)
                                            com.bytedance.android.shopping.model.ProductDetailGoodShareParams r3 = new com.bytedance.android.shopping.model.ProductDetailGoodShareParams
                                            r3.<init>(r5, r2)
                                            X.0DTi r2 = X.C343870DTi.LIZIZ
                                            com.bytedance.android.shopping.anchorv4.nav.ShareMeta r0 = r2
                                            java.lang.String r1 = r0.getSourcePage()
                                            java.lang.String r0 = "click"
                                            r2.reportECShareClick(r3, r0, r1)
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C332340Cth.logWithEventParams(android.os.Bundle):void");
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }
                    }, 38), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoActionHandler$handleShareWithMeta$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            return Unit.INSTANCE;
                        }
                    }, 38))) == null) {
                        return;
                    }
                    DisposableScopeKt.addTo(disposableSubscribe, this.e);
                    return;
                case 327212440:
                    if (!id.equals("base_info_view_action_collect") || (anchorV4BaseInfoMeta = this.c) == null || (businessMeta4 = anchorV4BaseInfoMeta.getBusinessMeta()) == null || (collect = businessMeta4.getCollect()) == null) {
                        return;
                    }
                    ECProcessMonitor.LIZ.getClass();
                    C335990Cza c335990CzaLIZIZ = ECProcessMonitor.LIZIZ("ec_product_detail", "collect");
                    String strLIZ = C331310Cs2.LIZ(this.a);
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    c335990CzaLIZIZ.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("product_type", strLIZ)));
                    CommonMeta commonMetaBl16 = this.a.bl1();
                    final C332260CtZ c332260CtZ2 = new C332260CtZ(this.a.pl1().LIZ, this.a.pl1().LJFF, "middle", this.a.compositeDisposable(), obj);
                    collect.fillCommonMeta(commonMetaBl16);
                    if (ShoppingAbilitiesAB.getPDP_COLLECT() != 1) {
                        AnchorV4VM anchorV4VM11 = this.a;
                        TagsScrollBoxComponentView tagsScrollBoxComponentView = this.g;
                        new CollectComponent(anchorV4VM11, tagsScrollBoxComponentView != null ? tagsScrollBoxComponentView.getContext() : null, this.g, null, null, collect, c332260CtZ2).LIZIZ();
                        return;
                    }
                    IShoppingAbilities iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class);
                    if (iShoppingAbilities != null) {
                        Context context3 = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        boolean collected = collect.getCollected();
                        String sourcePage = collect.getSourcePage();
                        if (sourcePage == null) {
                            sourcePage = "";
                        }
                        String promotionId = collect.getPromotionId();
                        if (promotionId == null) {
                            promotionId = "";
                        }
                        String productId = collect.getProductId();
                        if (productId == null) {
                            productId = "";
                        }
                        CollectRequired collectRequired = new CollectRequired(collected, sourcePage, promotionId, productId);
                        String itemId = collect.getItemId();
                        Disposable disposablePdpCollect = iShoppingAbilities.pdpCollect(context3, collectRequired, new CollectOptional(collect.getPromotionSource(), itemId != null ? itemId : "", collect.getAuthorId(), collect.getMetaParam(), collect.getSecAuthorId()), new CollectCallback() { // from class: X.0Ctk
                            @Override // com.bytedance.android.ec.common.api.abilities.CollectCallback
                            public final void logCallBack() {
                                IECUserTrackerMarketingService marketingService;
                                if (!collect.getCollected()) {
                                    IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                                    if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                                        marketingService.postAction("product_detail_add_favoriate", PostActionType.DO, "product_detail");
                                    }
                                    BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                    BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b8094.c9263.d2093", Boolean.FALSE);
                                    btmItemBuilder2.withView(this.LIZ.g);
                                    String strCreateBtmId2 = btmSDK2.createBtmId(btmItemBuilder2.build());
                                    C326810Ckm c326810Ckm10 = C326810Ckm.LIZ;
                                    AnchorV4VM anchorV4VM12 = this.LIZ.a;
                                    c326810Ckm10.getClass();
                                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ11 = C326810Ckm.LIZIZ(anchorV4VM12);
                                    if (anchorV4TrackerImplLIZIZ11 != null) {
                                        anchorV4TrackerImplLIZIZ11.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId2), TuplesKt.to("button_location", c332260CtZ2.LIZJ));
                                        anchorV4TrackerImplLIZIZ11.LIZ("click_wish_button", true, "", true, null);
                                        return;
                                    }
                                    return;
                                }
                                C326810Ckm c326810Ckm11 = C326810Ckm.LIZ;
                                AnchorV4VM anchorV4VM13 = this.LIZ.a;
                                c326810Ckm11.getClass();
                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ12 = C326810Ckm.LIZIZ(anchorV4VM13);
                                if (anchorV4TrackerImplLIZIZ12 == null) {
                                    return;
                                }
                                anchorV4TrackerImplLIZIZ12.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_location", c332260CtZ2.LIZJ));
                                anchorV4TrackerImplLIZIZ12.LIZ("cancel_wish_button", true, "", true, null);
                            }

                            @Override // com.bytedance.android.ec.common.api.abilities.CollectCallback
                            public final void onSuccess(boolean z) {
                                Context context4;
                                String strLIZJ2;
                                TextWithOneIconElementView textWithOneIconElementView;
                                String str4;
                                C346720Dbn.LIZIZ.notifyCollectionChanged();
                                TagsScrollBoxComponentView tagsScrollBoxComponentView2 = this.LIZ.g;
                                View viewLJIIJ = null;
                                if (tagsScrollBoxComponentView2 != null) {
                                    context4 = tagsScrollBoxComponentView2.getContext();
                                } else {
                                    context4 = null;
                                }
                                if (z) {
                                    strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f1115d0);
                                } else {
                                    strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f11274a);
                                }
                                UIUtils.displayToast(context4, strLIZJ2);
                                collect.setCollected(z);
                                TagsScrollBoxComponentView tagsScrollBoxComponentView3 = this.LIZ.g;
                                if (tagsScrollBoxComponentView3 != null) {
                                    viewLJIIJ = ExtensionsKt.LJIIJ(tagsScrollBoxComponentView3, "ref_dark_icon");
                                }
                                if ((viewLJIIJ instanceof TextWithOneIconElementView) && (textWithOneIconElementView = (TextWithOneIconElementView) viewLJIIJ) != null) {
                                    if (z) {
                                        str4 = "status_collected";
                                    } else {
                                        str4 = "status_collect";
                                    }
                                    textWithOneIconElementView.LIZIZ(str4);
                                }
                                String promotionId2 = collect.getPromotionId();
                                if (promotionId2 == null) {
                                    promotionId2 = "";
                                }
                                EventBusWrapper.post(new CollectionChangedEvent(z, promotionId2));
                            }

                            @Override // com.bytedance.android.ec.common.api.abilities.CollectCallback
                            public final void onError(Throwable e2, boolean z) throws JSONException {
                                Exception exc;
                                Intrinsics.checkNotNullParameter(e2, "e");
                                C332400Ctn c332400Ctn = new C332400Ctn();
                                c332400Ctn.a.put("api_path", "https://ecom.snssdk.com/aweme/v2/shop/want");
                                c332400Ctn.e = "https://ecom.snssdk.com/aweme/v2/shop/want";
                                c332400Ctn.a.put("type", "server_error");
                                c332400Ctn.f = "server_error";
                                c332400Ctn.LIZ();
                                ECEventService eCEventService = ECEventService.INSTANCE;
                                if (e2 instanceof Exception) {
                                    exc = (Exception) e2;
                                } else {
                                    exc = null;
                                }
                                eCEventService.monitorALog(exc);
                                C0D9M.LIZ.getClass();
                                C0D9M.LJ(z);
                            }
                        });
                        if (disposablePdpCollect != null) {
                            c332260CtZ2.LIZLLL.add(disposablePdpCollect);
                            return;
                        }
                        return;
                    }
                    return;
                case 572555819:
                    if (id.equals("base_info_view_tax_event_id")) {
                        C326810Ckm c326810Ckm10 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM12 = this.a;
                        c326810Ckm10.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ11 = C326810Ckm.LIZIZ(anchorV4VM12);
                        if (anchorV4TrackerImplLIZIZ11 != null) {
                            anchorV4TrackerImplLIZIZ11.LIZ("tax_information_click", true, "", false, null);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta9 = this.c;
                        if (anchorV4BaseInfoMeta9 == null || (businessMeta3 = anchorV4BaseInfoMeta9.getBusinessMeta()) == null || (aboardInfo = businessMeta3.getAboardInfo()) == null || (jSONObject = StringExtensionsKt.toJSONObjectOrNull(aboardInfo)) == null) {
                            jSONObject = new JSONObject();
                        }
                        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta10 = this.c;
                        jSONObject.put("tax_describe", (anchorV4BaseInfoMeta10 == null || (businessMeta2 = anchorV4BaseInfoMeta10.getBusinessMeta()) == null || (taxDesc = businessMeta2.getTaxDesc()) == null) ? null : StringExtensionsKt.toJSONObjectOrNull(taxDesc));
                        jSONObject4.put("crossborder_data", jSONObject);
                        C334650CxQ c334650CxQ = C334650CxQ.LIZ;
                        CommonMeta commonMetaBl17 = this.a.bl1();
                        LinkedTreeMap<String, Object> linkedTreeMapIm12 = this.a.im1();
                        c334650CxQ.getClass();
                        jSONObject4.put("log_data", C334650CxQ.LIZ(commonMetaBl17, linkedTreeMapIm12));
                        Context context4 = this.b;
                        C332290Ctc c332290Ctc = (C332290Ctc) this.f.getValue();
                        String strLIZJ2 = c332290Ctc != null ? c332290Ctc.LIZJ() : null;
                        this.a.pl1();
                        C334650CxQ.LIZIZ(context4, strLIZJ2, jSONObject4);
                        return;
                    }
                    return;
                case 933684484:
                    if (!id.equals("base_info_view_main_pic_click") || action.getRefId() == null || (commonMetaBl1 = this.a.bl1()) == null || (skuSpecInfo2 = commonMetaBl1.getSkuSpecInfo()) == null) {
                        return;
                    }
                    skuSpecInfo2.size();
                    SkuRestoreState skuRestoreState = this.a.k;
                    if (skuRestoreState != null) {
                        skuRestoreState.setElementToNull(0);
                    }
                    this.a.Ml1(new SkuProductDetailInfo(null, new ProductPriceInfo(null, null, new PromotionDiscountPrice(null, null, "", ""), null, null, 24, null), null, null, true, null, false, 108, null));
                    return;
                case 941880784:
                    if (id.equals("activity_group_event_id")) {
                        Context context5 = this.b;
                        C332290Ctc c332290Ctc2 = (C332290Ctc) this.f.getValue();
                        String strLIZ2 = c332290Ctc2 != null ? c332290Ctc2.LIZ() : null;
                        JSONObject jSONObject5 = new JSONObject();
                        this.a.pl1();
                        C334650CxQ.LIZIZ(context5, strLIZ2, jSONObject5);
                        return;
                    }
                    return;
                case 1440860570:
                    if (id.equals("base_info_view_sku_pic_click")) {
                        String refId = action.getRefId();
                        if (refId != null) {
                            CommonMeta commonMetaBl18 = this.a.bl1();
                            if (commonMetaBl18 != null && (skuSpecInfo = commonMetaBl18.getSkuSpecInfo()) != null) {
                                int size = skuSpecInfo.size();
                                AnchorV4VM anchorV4VM13 = this.a;
                                SkuRestoreState skuRestoreState2 = anchorV4VM13.k;
                                if (skuRestoreState2 != null) {
                                    skuRestoreState2.getSelectSkuKeys()[0] = refId;
                                    anchorV4VM13.Gl1(skuRestoreState2, true);
                                } else {
                                    SkuRestoreState skuRestoreState3 = new SkuRestoreState(size);
                                    skuRestoreState3.getSelectSkuKeys()[0] = refId;
                                    anchorV4VM13.Gl1(skuRestoreState3, true);
                                }
                            }
                            this.a.Ml1(new SkuProductDetailInfo(null, new ProductPriceInfo(null, null, new PromotionDiscountPrice(null, null, "", ""), null, null, 24, null), null, null, true, null, false, 108, null));
                        }
                        C326810Ckm c326810Ckm11 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM14 = this.a;
                        c326810Ckm11.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ12 = C326810Ckm.LIZIZ(anchorV4VM14);
                        if (anchorV4TrackerImplLIZIZ12 != null) {
                            anchorV4TrackerImplLIZIZ12.LIZ("click_product_sku_picture", true, "", false, null);
                            return;
                        }
                        return;
                    }
                    return;
                case 2077892220:
                    if (id.equals("base_info_window_click")) {
                        C326810Ckm c326810Ckm12 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM15 = this.a;
                        c326810Ckm12.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ13 = C326810Ckm.LIZIZ(anchorV4VM15);
                        if (anchorV4TrackerImplLIZIZ13 != null) {
                            JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(action.getMeta());
                            anchorV4TrackerImplLIZIZ13.LIZLLL = jSONObjectOrNull2 != null ? StringExtensionsKt.toMap(jSONObjectOrNull2) : null;
                            anchorV4TrackerImplLIZIZ13.LIZ("click_store_entrance", true, "", false, null);
                        }
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        Context context6 = this.b;
                        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta11 = this.c;
                        if (anchorV4BaseInfoMeta11 != null && (businessMeta = anchorV4BaseInfoMeta11.getBusinessMeta()) != null && (windowUrl = businessMeta.getWindowUrl()) != null) {
                            strLIZJ = windowUrl;
                        }
                        eCRouterService.openSchema(context6, strLIZJ);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        String id;
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta;
        AnchorV4BaseInfoBusinessMeta businessMeta;
        SkuMeta skuMeta;
        if (action != null) {
            id = action.getId();
        } else {
            id = null;
        }
        if (!Intrinsics.areEqual(id, "base_info_view_preselected_sku_panel") || (anchorV4BaseInfoMeta = this.c) == null || (businessMeta = anchorV4BaseInfoMeta.getBusinessMeta()) == null || (skuMeta = businessMeta.getSkuMeta()) == null) {
            return null;
        }
        skuMeta.fillCommonMeta(this.a.bl1());
        return new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoActionHandler$getPreAction$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ILogClickBuyButtonCallback.DefaultImpls.logWhenClickBuyButton$default(this.this$0, "2", true, null, 4, null);
                return Unit.INSTANCE;
            }
        };
    }

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        String id;
        Long lValueOf;
        AnchorV4BaseInfoBusinessMeta businessMeta;
        LikeMeta like;
        AnchorV4BaseInfoBusinessMeta businessMeta2;
        LikeMeta like2;
        Long lValueOf2 = null;
        if (action != null && (id = action.getId()) != null) {
            int iHashCode = id.hashCode();
            if (iHashCode != 147470825) {
                if (iHashCode != 283054029) {
                    if (iHashCode == 327212440 && id.equals("base_info_view_action_collect")) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.a;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("button_location", "middle"));
                            anchorV4TrackerImplLIZIZ.LIZ("show_wish_button", false, "", false, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!id.equals("base_info_view_action_share")) {
                    return;
                }
                C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM2 = this.a;
                c326810Ckm2.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                if (anchorV4TrackerImplLIZIZ2 == null) {
                    return;
                }
                anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("button_location", "middle"));
                anchorV4TrackerImplLIZIZ2.LIZ("ecom_share_button_show", false, "middle", false, null);
                return;
            }
            if (!id.equals("base_info_view_action_like")) {
                return;
            }
            C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM3 = this.a;
            c326810Ckm3.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
            if (anchorV4TrackerImplLIZIZ3 == null) {
                return;
            }
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("button_location", "middle");
            AnchorV4BaseInfoMeta anchorV4BaseInfoMeta = this.c;
            if (anchorV4BaseInfoMeta != null && (businessMeta2 = anchorV4BaseInfoMeta.getBusinessMeta()) != null && (like2 = businessMeta2.getLike()) != null) {
                lValueOf = Long.valueOf(like2.getCostPrice());
            } else {
                lValueOf = null;
            }
            pairArr[1] = TuplesKt.to("cost_price", lValueOf);
            AnchorV4BaseInfoMeta anchorV4BaseInfoMeta2 = this.c;
            if (anchorV4BaseInfoMeta2 != null && (businessMeta = anchorV4BaseInfoMeta2.getBusinessMeta()) != null && (like = businessMeta.getLike()) != null) {
                lValueOf2 = Long.valueOf(like.getRealPrice());
            }
            pairArr[2] = TuplesKt.to("real_price", lValueOf2);
            anchorV4TrackerImplLIZIZ3.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
            anchorV4TrackerImplLIZIZ3.LIZ("show_like_button", false, "", false, null);
        }
    }

    @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
    public final void logWhenClickBuyButton(String enterPageType, boolean z, Map<String, String> map) {
        boolean z2;
        ECAdLogExtra adLogExtra;
        String promotionId;
        boolean z3;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.a;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("carrier_type", "full_screen_card"), TuplesKt.to("click_to_areacode", enterPageType));
            anchorV4TrackerImplLIZIZ.LIZ("click_product", true, "", true, null);
        }
        C0D3C c0d3c = C0D3C.LIZ;
        AnchorV4VM mViewModel = this.a;
        c0d3c.getClass();
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        C0D3C.LIZLLL("click_buy_right_now_btn", mViewModel, new HashMap());
        C334620CxN c334620CxN = C334620CxN.LIZ;
        CommonMeta commonMetaBl1 = this.a.bl1();
        if (commonMetaBl1 != null && commonMetaBl1.isLuban()) {
            z2 = true;
        } else {
            z2 = false;
        }
        CommonMeta commonMetaBl12 = this.a.bl1();
        Long productMinPrice = null;
        if (commonMetaBl12 != null) {
            adLogExtra = commonMetaBl12.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        long jKl1 = this.a.kl1();
        CommonMeta commonMetaBl13 = this.a.bl1();
        if (commonMetaBl13 != null) {
            promotionId = commonMetaBl13.getPromotionId();
        } else {
            promotionId = null;
        }
        CommonMeta commonMetaBl14 = this.a.bl1();
        if (commonMetaBl14 != null && commonMetaBl14.getFromLive()) {
            z3 = true;
        } else {
            z3 = false;
        }
        CommonMeta commonMetaBl15 = this.a.bl1();
        if (commonMetaBl15 != null) {
            lValueOf = Long.valueOf(commonMetaBl15.getPromotionSource());
        } else {
            lValueOf = null;
        }
        CommonMeta commonMetaBl16 = this.a.bl1();
        if (commonMetaBl16 != null) {
            productMinPrice = commonMetaBl16.getProductMinPrice();
        }
        c334620CxN.getClass();
        C334620CxN.LIZ(z2, adLogExtra, jKl1, promotionId, z3, lValueOf, productMinPrice);
        this.a.pl1().LJIIIIZZ = true;
    }

    public AnchorV4BaseInfoActionHandler(AnchorV4VM viewModel, FragmentActivity context, AnchorV4BaseInfoMeta anchorV4BaseInfoMeta, FragmentManager fragmentManager, IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.a = viewModel;
        this.b = context;
        this.c = anchorV4BaseInfoMeta;
        this.d = fragmentManager;
        this.e = disposableScope;
        this.f = LazyKt__LazyJVMKt.lazy((AnchorV4BaseInfoActionHandler$hybridConfig$2) new Function0<C332290Ctc>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoActionHandler$hybridConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C332290Ctc invoke() {
                return (C332290Ctc) GsonProtectorUtils.fromJson(new Gson(), ECSettingKeys.getIESEC_GOODSDETAIL_HYBRID_SETTING(), C332290Ctc.class);
            }
        });
    }
}
