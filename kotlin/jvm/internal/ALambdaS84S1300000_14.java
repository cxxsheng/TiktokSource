package kotlin.jvm.internal;

import X.C0NB3;
import X.C0NXQ;
import X.C0OP7;
import X.C2344151Gig;
import X.C587700Mub;
import X.C592120N4d;
import X.C593800NAp;
import X.C598120NRf;
import X.C600060NYr;
import X.C613940Nvp;
import X.C622130OLo;
import X.C625110OXa;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.opt.session.ECPerfSessionManager;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImplV2;
import com.bytedance.android.livesdk.livecommerce.router.ECLiveSchemaBuilder;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.mall.IECMallDeliveryService;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallOpenSchemaJsb;
import com.bytedance.android.shopping.store.home.presenter.ECShopTabKitCompatPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallDeliveryService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS84S1300000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1300000_14(C0NB3 c0nb3, C0NB3 c0nb32, String str, Map<String, ? extends IDLXBridgeMethod> map, C593800NAp c593800NAp) {
        super(0);
        this.$t = c593800NAp;
        this.l2 = c0nb3;
        this.s0 = c0nb32;
        this.l1 = str;
        this.l3 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1300000_14(BufferBtm bufferBtm, BcmRawChain.Item item, String str, BcmRawChain bcmRawChain, int i) {
        super(0);
        this.$t = i;
        this.l1 = bufferBtm;
        this.l2 = item;
        this.s0 = str;
        this.l3 = bcmRawChain;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        ((NativePrefetch) aLambdaS84S1300000_14.l3).LJIILLIIL((String) aLambdaS84S1300000_14.l2, ((C613940Nvp) aLambdaS84S1300000_14.l1).LJII, aLambdaS84S1300000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        final PromotionListEventActionImplV2 promotionListEventActionImplV2 = (PromotionListEventActionImplV2) aLambdaS84S1300000_14.l3;
        final String str = aLambdaS84S1300000_14.s0;
        final PromotionParams promotionParams = (PromotionParams) aLambdaS84S1300000_14.l1;
        final Map map = (Map) aLambdaS84S1300000_14.l2;
        AsyncTaskKt.asyncEventWithoutLibra("showFindSimilarEvent", new Runnable() { // from class: X.0OJt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                C622230OLy c622230OLy = new C622230OLy(str, promotionParams);
                c622230OLy.LIZLLL(map);
                promotionListEventActionImplV22.LJIIL(c622230OLy, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        final String str = aLambdaS84S1300000_14.s0;
        final PromotionListEventActionImplV2 promotionListEventActionImplV2 = (PromotionListEventActionImplV2) aLambdaS84S1300000_14.l3;
        final PromotionParams promotionParams = (PromotionParams) aLambdaS84S1300000_14.l2;
        final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) aLambdaS84S1300000_14.l1;
        AsyncTaskKt.asyncEventWithoutLibra(str, new Runnable() { // from class: X.0OMt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapLIZIZ;
                C0OJZ c0ojzLJIIIZ;
                PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                C622230OLy c622230OLy = new C622230OLy(str, promotionParams);
                C622630ONm extend = eCUIPromotionV2.getExtend();
                if (extend != null && (c0ojzLJIIIZ = extend.LJIIIZ()) != null) {
                    mapLIZIZ = c0ojzLJIIIZ.LIZIZ();
                } else {
                    mapLIZIZ = null;
                }
                c622230OLy.LIZLLL(mapLIZIZ);
                promotionListEventActionImplV22.LJIIL(c622230OLy, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        final String str = aLambdaS84S1300000_14.s0;
        final PromotionListEventActionImplV2 promotionListEventActionImplV2 = (PromotionListEventActionImplV2) aLambdaS84S1300000_14.l3;
        final PromotionParams promotionParams = (PromotionParams) aLambdaS84S1300000_14.l2;
        final ECUIPromotionV2 eCUIPromotionV2 = (ECUIPromotionV2) aLambdaS84S1300000_14.l1;
        AsyncTaskKt.asyncEventWithoutLibra(str, new Runnable() { // from class: X.0OMu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapLIZIZ;
                C0OJZ c0ojzLJIIIZ;
                PromotionListEventActionImplV2 promotionListEventActionImplV22 = promotionListEventActionImplV2;
                C622230OLy c622230OLy = new C622230OLy(str, promotionParams);
                C622630ONm extend = eCUIPromotionV2.getExtend();
                String strLIZLLL = null;
                if (extend != null && (c0ojzLJIIIZ = extend.LJIIIZ()) != null) {
                    mapLIZIZ = c0ojzLJIIIZ.LIZIZ();
                } else {
                    mapLIZIZ = null;
                }
                c622230OLy.LIZLLL(mapLIZIZ);
                C622630ONm extend2 = eCUIPromotionV2.getExtend();
                if (extend2 != null) {
                    strLIZLLL = extend2.LIZLLL();
                }
                promotionListEventActionImplV22.LJIIL(c622230OLy, strLIZLLL);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        Lazy lazy = ECLynxAnnieXCompat.LIZ;
        C0NB3 c0nb3 = (C0NB3) aLambdaS84S1300000_14.l2;
        String str = aLambdaS84S1300000_14.s0;
        Map map = (Map) aLambdaS84S1300000_14.l1;
        C593800NAp c593800NAp = (C593800NAp) aLambdaS84S1300000_14.l3;
        ECLynxAnnieXBridgeRegistry eCLynxAnnieXBridgeRegistryLIZLLL = ECLynxAnnieXCompat.LIZLLL(str, c593800NAp.LJ, map, c0nb3);
        eCLynxAnnieXBridgeRegistryLIZLLL.LIZ(c593800NAp);
        AnnieXLynxView annieXLynxViewLIZ = c0nb3.LIZ();
        if (annieXLynxViewLIZ != null) {
            ECLynxAnnieXCompat.LJIL(annieXLynxViewLIZ, eCLynxAnnieXBridgeRegistryLIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not add cd,BufferBtm:");
        sb.append((BufferBtm) aLambdaS84S1300000_14.l1);
        sb.append(",lastItem:");
        sb.append(((BcmRawChain.Item) aLambdaS84S1300000_14.l2).LIZ());
        sb.append(",path:");
        sb.append(aLambdaS84S1300000_14.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        String string;
        C600060NYr c600060NYr;
        Integer num;
        String string2;
        ECShopTabKitCompatPresenter eCShopTabKitCompatPresenter = (ECShopTabKitCompatPresenter) aLambdaS84S1300000_14.l3;
        String str = aLambdaS84S1300000_14.s0;
        C598120NRf c598120NRf = (C598120NRf) aLambdaS84S1300000_14.l2;
        Map mapEmptyMap = (Map) aLambdaS84S1300000_14.l1;
        eCShopTabKitCompatPresenter.getClass();
        String strLIZIZ = c598120NRf.LIZIZ();
        String strLIZ = c598120NRf.LIZ(eCShopTabKitCompatPresenter.getView());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        Map<String, String> mapEmptyMap2 = c598120NRf.LJIILIIL;
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap2);
        ECStoreViewModel eCStoreViewModelD0 = eCShopTabKitCompatPresenter.d0();
        PageFinder pageFinderVia = PageFinder.via(eCShopTabKitCompatPresenter.getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Pair<String, ? extends Object>[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("author_id", eCShopTabKitCompatPresenter.d0().f.getStoreAccountParam().getUserId());
        Integer followStatus = eCShopTabKitCompatPresenter.d0().f.getFollowStatus();
        String str2 = "";
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("follow_status", string);
        Map<String, String> map = eCShopTabKitCompatPresenter.s;
        Map<String, String> map2 = c598120NRf.LJIILIIL;
        String str3 = null;
        if (map2 != null) {
            str3 = map2.get("auto_category");
        }
        String str4 = map.get(str3);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("page_version", str4);
        C0NXQ value = eCShopTabKitCompatPresenter.d0().f7288m.getValue();
        if (value != null && (c600060NYr = value.LJ) != null && (num = c600060NYr.LIZ) != null && (string2 = num.toString()) != null) {
            str2 = string2;
        }
        pairArr[3] = TuplesKt.to("product_count", str2);
        pairArr[4] = TuplesKt.to("temp_id", eCShopTabKitCompatPresenter.d0().f.getTempId());
        pairArr[5] = TuplesKt.to("tab_name", strLIZIZ);
        pairArr[6] = TuplesKt.to("tab_id", Integer.valueOf(c598120NRf.LIZLLL));
        eCStoreViewModelD0.doAnyEventActionWithBtm(strLIZ, pageFinderVia, str, linkedHashMap, pairArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS84S1300000_14 aLambdaS84S1300000_14) throws JSONException {
        IECHostRouterManager iECHostRouterManager;
        IVideoFloatWindowAdapter liveWindowService;
        String str = aLambdaS84S1300000_14.s0;
        if (str != null) {
            Context context = (Context) aLambdaS84S1300000_14.l2;
            BtmModel btmModel = (BtmModel) aLambdaS84S1300000_14.l1;
            Map map = (Map) aLambdaS84S1300000_14.l3;
            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
            String strLJFF = C622130OLo.LJFF();
            Intrinsics.checkNotNull(strLJFF);
            urlBuilderV2.addOrReplaceParam("store_source_page", strLJFF);
            String strLJI = C622130OLo.LJI();
            Intrinsics.checkNotNullExpressionValue(strLJI, "getEventEnterMethod(...)");
            urlBuilderV2.addOrReplaceParam("store_source_method", strLJI);
            String str2 = (String) map.get("room_id");
            if (str2 == null) {
                str2 = "";
            }
            urlBuilderV2.addOrReplaceParam("pre_room_id", str2);
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV2.getMMap().get("entrance_info"));
            if (jSONObjectOrNull == null) {
                jSONObjectOrNull = new JSONObject();
            }
            String strLJIILIIL = C622130OLo.LJIILIIL();
            if (strLJIILIIL != null) {
                jSONObjectOrNull.put("request_id", strLJIILIIL);
            }
            jSONObjectOrNull.put("chnid", strLJFF);
            ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
            Map<String, String> mapLJJJJLL = C2344151Gig.LIZJ(null, (String) map.get("room_id")).LJJJJLL();
            eCEventUtilsV2.getClass();
            jSONObjectOrNull.put("live_guide_store", ECEventUtilsV2.LIZLLL(mapLJJJJLL));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            urlBuilderV2.addOrReplaceParam("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                Activity activity = PluginHelper.getActivity(context);
                FloatExtra floatExtra = new FloatExtra();
                floatExtra.setRequestPage("ecom_store_page");
                liveWindowService.startShowFloatInNextLifecycle(activity, floatExtra);
            }
            IECHostService iECHostService = (IECHostService) eCSdk.getService(IECHostService.class);
            if (iECHostService != null && (iECHostRouterManager = iECHostService.getIECHostRouterManager()) != null) {
                BtmUtilsKt.LIZJ(urlBuilderV2, btmModel);
                iECHostRouterManager.openSchema(context, urlBuilderV2.toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS84S1300000_14 aLambdaS84S1300000_14) throws JSONException {
        String enterMethod;
        String enterFromMerge;
        String enterFromMerge2;
        String enterMethod2;
        String authorId;
        JSONObject jSONObject;
        String roomId;
        Map<String, String> mapEmptyMap;
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(aLambdaS84S1300000_14.s0);
        LiveRoomParams liveRoomParams = (LiveRoomParams) aLambdaS84S1300000_14.l3;
        urlBuilderV2.addOrReplaceParam("entrance_location", "live_brand_speical");
        urlBuilderV2.addOrReplaceParam("enter_from", "live_brand_speical");
        Map<String, String> chainParams = null;
        if (liveRoomParams != null) {
            enterMethod = liveRoomParams.getEnterMethod();
        } else {
            enterMethod = null;
        }
        String str = "";
        if (enterMethod == null) {
            enterMethod = "";
        }
        urlBuilderV2.addOrReplaceParam("enter_method", enterMethod);
        if (liveRoomParams == null || (enterFromMerge = liveRoomParams.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        urlBuilderV2.addOrReplaceParam("enter_from_merge", enterFromMerge);
        if (liveRoomParams == null || (enterFromMerge2 = liveRoomParams.getEnterFromMerge()) == null) {
            enterFromMerge2 = "";
        }
        urlBuilderV2.addOrReplaceParam("store_source_page", enterFromMerge2);
        if (liveRoomParams == null || (enterMethod2 = liveRoomParams.getEnterMethod()) == null) {
            enterMethod2 = "";
        }
        urlBuilderV2.addOrReplaceParam("store_source_method", enterMethod2);
        urlBuilderV2.addOrReplaceParam("store_group_type", "live");
        if (liveRoomParams == null || (authorId = liveRoomParams.getAuthorId()) == null) {
            authorId = "";
        }
        urlBuilderV2.addOrReplaceParam("live_anchor_id", authorId);
        String str2 = urlBuilderV2.getMMap().get("entrance_info");
        if (str2 == null || (jSONObject = StringExtensionsKt.toJSONObjectOrNull(str2)) == null) {
            jSONObject = new JSONObject();
        }
        if (liveRoomParams == null || (roomId = liveRoomParams.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("room_id", roomId);
        if (liveRoomParams != null) {
            String requestId = liveRoomParams.getRequestId();
            if (requestId != null) {
                jSONObject.put("request_id", requestId);
            }
            String enterFromMerge3 = liveRoomParams.getEnterFromMerge();
            if (enterFromMerge3 != null) {
                str = enterFromMerge3;
            }
        }
        jSONObject.put("chnid", str);
        ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
        if (liveRoomParams == null || (mapEmptyMap = liveRoomParams.getReportParams()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        eCEventUtilsV2.getClass();
        jSONObject.put("live_guide_store", ECEventUtilsV2.LIZLLL(mapEmptyMap));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        urlBuilderV2.addOrReplaceParam("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        BtmModel btmModel = (BtmModel) aLambdaS84S1300000_14.l1;
        LiveRoomParams liveRoomParams2 = (LiveRoomParams) aLambdaS84S1300000_14.l3;
        if (liveRoomParams2 != null) {
            chainParams = liveRoomParams2.getChainParams();
        }
        BtmUtilsKt.LIZ(btmModel, chainParams);
        BtmUtilsKt.LIZJ(urlBuilderV2, btmModel);
        String strBuild = urlBuilderV2.build();
        ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14((Context) aLambdaS84S1300000_14.l2, 52));
        ECRouterService.INSTANCE.openSchema((Context) aLambdaS84S1300000_14.l2, strBuild);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS84S1300000_14 aLambdaS84S1300000_14) {
        String str;
        boolean z;
        boolean z2;
        String string;
        String path;
        IECMallDeliveryService iECMallDeliveryServiceLIZIZ;
        String str2 = ProfileManager.VERSION;
        String str3 = "";
        Uri uriBuild = Uri.parse(aLambdaS84S1300000_14.s0);
        String queryParameter = uriBuild.getQueryParameter("ec_perf_click_time");
        try {
            Object obj = ((ECMallOpenSchemaJsb) aLambdaS84S1300000_14.l3).c.LIZIZ.LIZIZ.getGlobalProps().get("delivery_type");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.js.ECMallOpenSchemaJsb$ensurePerfParams$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            str = "";
        }
        String queryParameter2 = uriBuild.getQueryParameter("delivery_session_id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if (!Intrinsics.areEqual(str, "") && !Intrinsics.areEqual(queryParameter2, "") && CollectionsKt___CollectionsKt.contains((ArrayList) ((ECMallOpenSchemaJsb) aLambdaS84S1300000_14.l3).i.getValue(), str)) {
            String queryParameter3 = uriBuild.getQueryParameter("url");
            if (queryParameter3 == null || (path = Uri.parse(queryParameter3).getPath()) == null) {
                path = "";
            }
            String str4 = ((ECMallOpenSchemaJsb) aLambdaS84S1300000_14.l3).c.LIZIZ.LIZJ.LIZJ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallDeliveryService.class, false);
            if (serviceFromMap != null) {
                iECMallDeliveryServiceLIZIZ = (IECMallDeliveryService) serviceFromMap;
            } else {
                iECMallDeliveryServiceLIZIZ = ECMallDeliveryService.LIZIZ();
            }
            if (iECMallDeliveryServiceLIZIZ != null) {
                iECMallDeliveryServiceLIZIZ.LIZ(path, str4);
            }
        }
        if (queryParameter != null && queryParameter.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            queryParameter = String.valueOf(System.currentTimeMillis());
            ECMallOpenSchemaJsb eCMallOpenSchemaJsb = (ECMallOpenSchemaJsb) aLambdaS84S1300000_14.l3;
            Intrinsics.checkNotNull(uriBuild);
            eCMallOpenSchemaJsb.getClass();
            if (!uriBuild.getQueryParameterNames().contains("ec_perf_click_time")) {
                uriBuild = uriBuild.buildUpon().appendQueryParameter("ec_perf_click_time", queryParameter).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS84S1300000_14.l1;
            ?? string2 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            objectRef.element = string2;
            z2 = true;
        } else {
            z2 = false;
        }
        String queryParameter4 = uriBuild.getQueryParameter("ec_perf_session_id");
        if (queryParameter4 == null || queryParameter4.length() == 0) {
            ECPerfSessionManager eCPerfSessionManager = ECPerfSessionManager.LIZ;
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            ECMallOpenSchemaJsb eCMallOpenSchemaJsb2 = (ECMallOpenSchemaJsb) aLambdaS84S1300000_14.l3;
            Intrinsics.checkNotNull(uriBuild);
            eCMallOpenSchemaJsb2.getClass();
            if (!uriBuild.getQueryParameterNames().contains("ec_perf_session_id")) {
                uriBuild = uriBuild.buildUpon().appendQueryParameter("ec_perf_session_id", string3).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS84S1300000_14.l1;
            ?? string4 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            objectRef2.element = string4;
            C592120N4d c592120N4d = new C592120N4d("Navigate", queryParameter);
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aLambdaS84S1300000_14.l1;
            ECMallOpenSchemaJsb eCMallOpenSchemaJsb3 = (ECMallOpenSchemaJsb) aLambdaS84S1300000_14.l3;
            Map map = (Map) aLambdaS84S1300000_14.l2;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C587700Mub.LIZ(objectRef3.element, "open_url", linkedHashMap);
            C587700Mub.LIZ(eCMallOpenSchemaJsb3.c.LIZIZ.LIZJ.LIZJ, "page_name", linkedHashMap);
            Object obj2 = eCMallOpenSchemaJsb3.c.LIZIZ.LIZIZ.getGlobalProps().get("enter_from");
            if (obj2 == null) {
                obj2 = "";
            }
            C587700Mub.LIZ(obj2, "enter_from", linkedHashMap);
            Object obj3 = map.get("btm");
            if (!(obj3 instanceof String) || obj3 == null) {
                obj3 = "";
            }
            C587700Mub.LIZ(obj3, "mall_open_btm", linkedHashMap);
            Object obj4 = map.get(Scene.SCENE_SERVICE);
            if (!(obj4 instanceof String) || obj4 == null) {
                obj4 = "";
            }
            C587700Mub.LIZ(obj4, "mall_open_scene", linkedHashMap);
            if (!z2) {
                str2 = "0";
            }
            C587700Mub.LIZ(str2, "is_perf_click_time_missing", linkedHashMap);
            Object obj5 = map.get("jsb_call_time");
            if (obj5 != null && (string = obj5.toString()) != null) {
                str3 = string;
            }
            C587700Mub.LIZ(str3, "mall_jsb_call_time", linkedHashMap);
            C587700Mub.LIZ(String.valueOf(System.currentTimeMillis()), "mall_open_time", linkedHashMap);
            c592120N4d.LIZJ(linkedHashMap);
            eCPerfSessionManager.LIZLLL(string3, "Navigate", c592120N4d);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS84S1300000_14 aLambdaS84S1300000_14) throws JSONException {
        String str;
        String strTakeIfNotEmpty;
        String strTakeIfNotEmpty2;
        String strTakeIfNotEmpty3;
        String strTakeIfNotEmpty4;
        String strTakeIfNotEmpty5;
        String strTakeIfNotEmpty6;
        String strTakeIfNotEmpty7;
        String strTakeIfNotEmpty8;
        String strTakeIfNotEmpty9;
        String strTakeIfNotEmpty10;
        String strTakeIfNotEmpty11;
        String strTakeIfNotEmpty12;
        String strTakeIfNotEmpty13;
        String strTakeIfNotEmpty14;
        String strTakeIfNotEmpty15;
        String strOptString;
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(aLambdaS84S1300000_14.s0);
        String strTakeIfNotEmpty16 = StringUtilsKt.takeIfNotEmpty(urlBuilderV2.getMMap().get("small_window_room_path"));
        if (strTakeIfNotEmpty16 != null) {
            Map map = (Map) aLambdaS84S1300000_14.l3;
            Map map2 = (Map) aLambdaS84S1300000_14.l2;
            ECLiveSchemaBuilder eCLiveSchemaBuilder = new ECLiveSchemaBuilder();
            eCLiveSchemaBuilder.LIZIZ = strTakeIfNotEmpty16;
            String str2 = (String) map.get("enter_from_merge");
            String str3 = (String) map.get("enter_method");
            String str4 = (String) map.get("group_id");
            String str5 = (String) map.get("creative_id");
            String str6 = (String) map.get("is_other_channel");
            String str7 = (String) map.get("log_extra");
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) map.get("live_tracker_params"));
            String strTakeIfNotEmpty17 = null;
            if (jSONObjectOrNull != null && (strOptString = jSONObjectOrNull.optString("search_params")) != null) {
                strTakeIfNotEmpty17 = StringUtilsKt.takeIfNotEmpty(strOptString);
            }
            String str8 = (String) map.get("search_id");
            String str9 = (String) map.get("search_type");
            String str10 = (String) map.get("request_id");
            String str11 = (String) map.get("live_recommend_info");
            String str12 = (String) map2.get("pass_through_log_data");
            String str13 = (String) map2.get("multi_room_data");
            String str14 = (String) map2.get("extra_request_params");
            HashMap map3 = new HashMap();
            if (str2 != null && (strTakeIfNotEmpty15 = StringUtilsKt.takeIfNotEmpty(str2)) != null) {
                map3.put("enter_from_merge", strTakeIfNotEmpty15);
            }
            if (str3 != null && (strTakeIfNotEmpty14 = StringUtilsKt.takeIfNotEmpty(str3)) != null) {
                map3.put("enter_method", strTakeIfNotEmpty14);
            }
            if (str4 != null && (strTakeIfNotEmpty13 = StringUtilsKt.takeIfNotEmpty(str4)) != null) {
                map3.put("video_id", strTakeIfNotEmpty13);
            }
            if (str5 != null && (strTakeIfNotEmpty12 = StringUtilsKt.takeIfNotEmpty(str5)) != null) {
                map3.put("creative_id", strTakeIfNotEmpty12);
            }
            if (str6 != null && (strTakeIfNotEmpty11 = StringUtilsKt.takeIfNotEmpty(str6)) != null) {
                map3.put("is_other_channel", strTakeIfNotEmpty11);
            }
            if (str7 != null && (strTakeIfNotEmpty10 = StringUtilsKt.takeIfNotEmpty(str7)) != null) {
                map3.put("log_extra", strTakeIfNotEmpty10);
            }
            if (strTakeIfNotEmpty17 != null && (strTakeIfNotEmpty9 = StringUtilsKt.takeIfNotEmpty(strTakeIfNotEmpty17)) != null) {
                map3.put("search_params", strTakeIfNotEmpty9);
            }
            if (str8 != null && (strTakeIfNotEmpty8 = StringUtilsKt.takeIfNotEmpty(str8)) != null) {
                map3.put("search_id", strTakeIfNotEmpty8);
            }
            if (str9 != null && (strTakeIfNotEmpty7 = StringUtilsKt.takeIfNotEmpty(str9)) != null) {
                map3.put("search_type", strTakeIfNotEmpty7);
            }
            if (str10 != null && (strTakeIfNotEmpty6 = StringUtilsKt.takeIfNotEmpty(str10)) != null) {
                map3.put("request_id", strTakeIfNotEmpty6);
            }
            if (str11 != null && (strTakeIfNotEmpty5 = StringUtilsKt.takeIfNotEmpty(str11)) != null) {
                map3.put("live_recommend_info", strTakeIfNotEmpty5);
            }
            HashMap map4 = new HashMap();
            if (str12 != null && (strTakeIfNotEmpty4 = StringUtilsKt.takeIfNotEmpty(str12)) != null) {
                map4.put("pass_through_log_data", strTakeIfNotEmpty4);
            }
            if (str13 != null && (strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(str13)) != null) {
                map4.put("multi_room_data", strTakeIfNotEmpty3);
            }
            if (str14 != null && (strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(str14)) != null) {
                map4.put("extra_request_params", strTakeIfNotEmpty2);
            }
            Map<String, String> mapJumpXtabMallLiveEntranceParams = EComABUtils.jumpXtabMallLiveEntranceParams();
            Intrinsics.checkNotNullExpressionValue(mapJumpXtabMallLiveEntranceParams, "jumpXtabMallLiveEntranceParams(...)");
            for (Map.Entry<String, String> entry : mapJumpXtabMallLiveEntranceParams.entrySet()) {
                Object obj = map.get(entry.getKey());
                if (obj != null || (obj = map2.get(entry.getKey())) != null) {
                    map3.put(entry.getValue(), obj);
                }
            }
            Map<String, String> mapJumpXtabMallLiveEntranceEcomParams = EComABUtils.jumpXtabMallLiveEntranceEcomParams();
            Intrinsics.checkNotNullExpressionValue(mapJumpXtabMallLiveEntranceEcomParams, "jumpXtabMallLiveEntranceEcomParams(...)");
            for (Map.Entry<String, String> entry2 : mapJumpXtabMallLiveEntranceEcomParams.entrySet()) {
                String str15 = (String) map2.get(entry2.getKey());
                if ((str15 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str15)) != null) || ((str = (String) map.get(entry2.getKey())) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) != null)) {
                    map4.put(entry2.getValue(), strTakeIfNotEmpty);
                }
            }
            eCLiveSchemaBuilder.addQuery(map3);
            eCLiveSchemaBuilder.addECOMLiveParams(map4);
            urlBuilderV2.addOrReplaceParam("small_window_room_path", eCLiveSchemaBuilder.build());
        }
        JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV2.getMMap().get("entrance_info"));
        if (jSONObjectOrNull2 == null) {
            jSONObjectOrNull2 = new JSONObject();
        }
        Map map5 = (Map) aLambdaS84S1300000_14.l3;
        ECEventUtilsV2.LIZ.getClass();
        jSONObjectOrNull2.put("live_guide_store", ECEventUtilsV2.LIZLLL(map5));
        urlBuilderV2.addOrReplaceParam("entrance_info", jSONObjectOrNull2);
        Context context = (Context) aLambdaS84S1300000_14.l1;
        String strBuild = urlBuilderV2.build();
        TransmitHandler transmitHandler = C0OP7.LIZ;
        C625110OXa.LIZIZ(context, strBuild);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1300000_14(PromotionListEventActionImplV2 promotionListEventActionImplV2, PromotionListEventActionImplV2 promotionListEventActionImplV22, String str, PromotionParams promotionParams, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = promotionListEventActionImplV2;
        this.s0 = promotionListEventActionImplV22;
        this.l1 = str;
        this.l2 = promotionParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1300000_14(ECShopTabKitCompatPresenter eCShopTabKitCompatPresenter, ECShopTabKitCompatPresenter eCShopTabKitCompatPresenter2, String str, C598120NRf c598120NRf, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = eCShopTabKitCompatPresenter;
        this.s0 = eCShopTabKitCompatPresenter2;
        this.l2 = str;
        this.l1 = c598120NRf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1300000_14(NativePrefetch nativePrefetch, Object obj, C613940Nvp c613940Nvp, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = nativePrefetch;
        this.l2 = obj;
        this.l1 = c613940Nvp;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1300000_14(String str, String str2, Context context, BtmModel btmModel, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = context;
        this.l3 = btmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1300000_14(String str, String str2, ECMallOpenSchemaJsb eCMallOpenSchemaJsb, Ref.ObjectRef<String> objectRef, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = eCMallOpenSchemaJsb;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1300000_14(String str, PromotionListEventActionImplV2 promotionListEventActionImplV2, PromotionParams promotionParams, ECUIPromotionV2 eCUIPromotionV2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = promotionListEventActionImplV2;
        this.l2 = promotionParams;
        this.l1 = eCUIPromotionV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1300000_14(String str, BtmModel btmModel, LiveRoomParams liveRoomParams, Context context, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = btmModel;
        this.l3 = liveRoomParams;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1300000_14(String str, String str2, Context context, Map<String, String> map, Map<String, String> map2) {
        super(0);
        this.$t = map2;
        this.s0 = str;
        this.l1 = str2;
        this.l3 = context;
        this.l2 = map;
    }
}
