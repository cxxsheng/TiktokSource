package kotlin.jvm.internal;

import X.C0A42;
import X.C0N50;
import X.C0NHH;
import X.C0NHL;
import X.C0NIM;
import X.C0ONV;
import X.C0ONW;
import X.C0ONX;
import X.C0OXX;
import X.C611020Nr7;
import X.C613940Nvp;
import X.C614010Nvw;
import X.C621340OIn;
import X.InterfaceC622650ONo;
import X.InterfaceC623520OQx;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.host.api.core.api.ImagePreloadConfig;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.list.bridge.SaasAuthenticationBridge;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.search.ECPromotionListSearchBarView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS96S1200000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(C611020Nr7 c611020Nr7, String str, ECWindowParam eCWindowParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = c611020Nr7;
        this.s0 = str;
        this.l1 = eCWindowParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManager, String str, ShopAPIPreloadConfig shopAPIPreloadConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = eCStoreTabKitAPIDataCacheManager;
        this.s0 = str;
        this.l1 = shopAPIPreloadConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(Ref.ObjectRef objectRef, String str, XReadableMap xReadableMap, int i) {
        super(1);
        this.$t = i;
        this.l2 = objectRef;
        this.s0 = str;
        this.l1 = xReadableMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        Map<String, Object> map;
        BtmModel btmModel = (BtmModel) obj;
        PageFinder pageFinderVia = PageFinder.via((View) ((Ref.ObjectRef) aLambdaS96S1200000_14.l2).element);
        Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
        btmModel.setPageFinder(pageFinderVia);
        String str = aLambdaS96S1200000_14.s0;
        if (str == null) {
            str = "";
        }
        btmModel.setBtm(str);
        BcmParams.Companion companion = BcmParams.Companion;
        XReadableMap xReadableMap = (XReadableMap) aLambdaS96S1200000_14.l1;
        if (xReadableMap != null) {
            map = xReadableMap.toMap();
        } else {
            map = null;
        }
        btmModel.setBcm(companion.fromMap(map));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        Map<String, Object> map;
        BtmModel btmModel = (BtmModel) obj;
        btmModel.setBtm(aLambdaS96S1200000_14.s0);
        BcmParams.Companion companion = BcmParams.Companion;
        XReadableMap xReadableMap = (XReadableMap) aLambdaS96S1200000_14.l1;
        if (xReadableMap != null) {
            map = xReadableMap.toMap();
        } else {
            map = null;
        }
        btmModel.setBcm(companion.fromMap(map));
        PageFinder pageFinderVia = PageFinder.via((View) aLambdaS96S1200000_14.l2);
        Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
        btmModel.setPageFinder(pageFinderVia);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        ECShopHeadInfoBlock eCShopHeadInfoBlock = (ECShopHeadInfoBlock) obj;
        if (eCShopHeadInfoBlock.getStatusCode() == 0) {
            ((ECStoreTabKitAPIDataCacheManager) aLambdaS96S1200000_14.l2).LIZJ.put(aLambdaS96S1200000_14.s0, new Triple<>(eCShopHeadInfoBlock, Long.valueOf(System.currentTimeMillis()), (ShopAPIPreloadConfig) aLambdaS96S1200000_14.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        ECStoreHomeTabResponseTabkit eCStoreHomeTabResponseTabkit = (ECStoreHomeTabResponseTabkit) obj;
        if (eCStoreHomeTabResponseTabkit.getStatusCode() == 0) {
            ((ECStoreTabKitAPIDataCacheManager) aLambdaS96S1200000_14.l2).LIZLLL.put(aLambdaS96S1200000_14.s0, new Triple<>(eCStoreHomeTabResponseTabkit, Long.valueOf(System.currentTimeMillis()), (ShopAPIPreloadConfig) aLambdaS96S1200000_14.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C611020Nr7 c611020Nr7 = (C611020Nr7) aLambdaS96S1200000_14.l2;
            List<Runnable> list = c611020Nr7.LIZ;
            final String str = aLambdaS96S1200000_14.s0;
            final String authorId = ((ECWindowParam) aLambdaS96S1200000_14.l1).getAuthorId();
            final String secAuthorId = ((ECWindowParam) aLambdaS96S1200000_14.l1).getSecAuthorId();
            c611020Nr7.getClass();
            ((ArrayList) list).add(new Runnable() { // from class: X.0D3K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                    ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                    eCUrlBuilder.addParam("author_id", authorId);
                    eCUrlBuilder.addParam("sec_author_id", secAuthorId);
                    ECRouterService.INSTANCE.openSchema(currentActivity, eCUrlBuilder.build());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        Serializable serializable = (Serializable) obj;
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end post request success, api key is ");
        sb.append(aLambdaS96S1200000_14.s0);
        String strRelease = StringBuilderCache.release(sb);
        nativePrefetchUtil.getClass();
        NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
        ((NativePrefetch) aLambdaS96S1200000_14.l2).LJIILIIL(aLambdaS96S1200000_14.s0);
        NativePrefetch nativePrefetch = (NativePrefetch) aLambdaS96S1200000_14.l2;
        Intrinsics.checkNotNull(serializable);
        nativePrefetch.LJIIIZ(serializable, (C613940Nvp) aLambdaS96S1200000_14.l1, aLambdaS96S1200000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        Serializable serializable = (Serializable) obj;
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end get request success, api key is ");
        sb.append(aLambdaS96S1200000_14.s0);
        sb.append(", thread is ");
        sb.append(ThreadMethodProxy.currentThread());
        String strRelease = StringBuilderCache.release(sb);
        nativePrefetchUtil.getClass();
        NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
        ((NativePrefetch) aLambdaS96S1200000_14.l2).LJIILIIL(aLambdaS96S1200000_14.s0);
        NativePrefetch nativePrefetch = (NativePrefetch) aLambdaS96S1200000_14.l2;
        Intrinsics.checkNotNull(serializable);
        nativePrefetch.LJIIIZ(serializable, (C613940Nvp) aLambdaS96S1200000_14.l1, aLambdaS96S1200000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end get request failed, api key is ");
        sb.append(aLambdaS96S1200000_14.s0);
        sb.append(", error is ");
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        nativePrefetchUtil.getClass();
        NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
        String str = ((C613940Nvp) aLambdaS96S1200000_14.l1).LIZ;
        if (th != null) {
            message2 = th.getMessage();
        }
        C0NIM.LIZ(str, 2001, message2, aLambdaS96S1200000_14.s0);
        ((NativePrefetch) aLambdaS96S1200000_14.l2).LJIILIIL(aLambdaS96S1200000_14.s0);
        NativePrefetch nativePrefetch = (NativePrefetch) aLambdaS96S1200000_14.l2;
        String str2 = aLambdaS96S1200000_14.s0;
        nativePrefetch.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("net fail reason is : ");
        sb2.append(th);
        nativePrefetch.LJIJJLI(new C614010Nvw("", 2, StringBuilderCache.release(sb2)), str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end post request failed, api key is ");
        sb.append(aLambdaS96S1200000_14.s0);
        sb.append(", error is ");
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        nativePrefetchUtil.getClass();
        NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
        ((NativePrefetch) aLambdaS96S1200000_14.l2).LJIILIIL(aLambdaS96S1200000_14.s0);
        NativePrefetch nativePrefetch = (NativePrefetch) aLambdaS96S1200000_14.l2;
        String str = aLambdaS96S1200000_14.s0;
        nativePrefetch.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("net fail reason is : ");
        sb2.append(th);
        nativePrefetch.LJIJJLI(new C614010Nvw("", 2, StringBuilderCache.release(sb2)), str);
        String str2 = ((C613940Nvp) aLambdaS96S1200000_14.l1).LIZ;
        if (th != null) {
            message2 = th.getMessage();
        }
        C0NIM.LIZ(str2, 2001, message2, aLambdaS96S1200000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) throws JSONException {
        C0N50 iHybridHostEventService;
        int i;
        IHybridHostUserService iHybridHostUserService;
        String str = (String) obj;
        ((SaasAuthenticationBridge) aLambdaS96S1200000_14.l2).getClass();
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostUserService = iHybridHostServiceObtainECHostService.getIHybridHostUserService()) != null) {
            iHybridHostUserService.LIZIZ();
        }
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService2.getIHybridHostEventService()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("source", aLambdaS96S1200000_14.s0);
            if (Intrinsics.areEqual(str, "cancel")) {
                i = -1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("interact_authorized_type", Integer.valueOf(i));
            jSONObject.putOpt("aweme_authorization_error_code", "");
            iHybridHostEventService.logV3("tobsdk_livesdk_aweme_authorization_result", jSONObject);
        }
        SaasAuthenticationBridge saasAuthenticationBridge = (SaasAuthenticationBridge) aLambdaS96S1200000_14.l2;
        IDLXBridgeMethod.Callback callback = (IDLXBridgeMethod.Callback) aLambdaS96S1200000_14.l1;
        saasAuthenticationBridge.getClass();
        SaasAuthenticationBridge.LIZIZ(callback, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        boolean z;
        boolean z2;
        String str = (String) obj;
        ECPrefetchSetting.LIZ.getClass();
        String str2 = "";
        if (ECPrefetchSetting.LIZ().LIZ()) {
            JSONObject jSONObject = (JSONObject) ((LinkedHashMap) C0NHH.LJFF).get(((C0NHL) aLambdaS96S1200000_14.l1).LIZ);
            if (jSONObject != null) {
                Uri uri = (Uri) aLambdaS96S1200000_14.l2;
                String queryParameter = uri.getQueryParameter("biz_tag");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                String queryParameter2 = uri.getQueryParameter("scene_tag");
                if (queryParameter2 != null) {
                    str2 = queryParameter2;
                }
                JSONObject jSONObject2 = C0NHH.LJI;
                if (jSONObject2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                    jSONObject2 = new JSONObject();
                }
                ImagePreloadConfig imagePreloadConfig = new ImagePreloadConfig(queryParameter, str2, z2, jSONObject2, uri.getQueryParameter("ecom_prefetch"), null, C0NHH.LIZJ(), Priority.IMMEDIATE);
                IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                if (iECImageXService != null) {
                    iECImageXService.preloadImages(jSONObject, new JSONObject(str), imagePreloadConfig);
                }
            }
        } else if (ECPrefetchSetting.LIZ().LIZJ()) {
            String queryParameter3 = ((Uri) aLambdaS96S1200000_14.l2).getQueryParameter("scene_tag");
            if (queryParameter3 != null) {
                str2 = queryParameter3;
            }
            JSONObject jSONObject3 = C0NHH.LJI;
            if (jSONObject3 != null) {
                z = true;
            } else {
                z = false;
                jSONObject3 = new JSONObject();
            }
            ImagePreloadConfig imagePreloadConfig2 = new ImagePreloadConfig("", str2, z, jSONObject3, ((Uri) aLambdaS96S1200000_14.l2).getQueryParameter("ecom_prefetch"), null, C0NHH.LIZJ(), Priority.MEDIUM);
            IECImageXService iECImageXService2 = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
            if (iECImageXService2 != null) {
                iECImageXService2.savePreloadConfig(imagePreloadConfig2);
            }
        }
        C0NHH c0nhh = C0NHH.LIZ;
        String str3 = aLambdaS96S1200000_14.s0;
        Intrinsics.checkNotNull(str);
        c0nhh.LJ(str3, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((ECPromotionListSearchBarView) aLambdaS96S1200000_14.l2).getContext();
        String str6 = aLambdaS96S1200000_14.s0;
        Map map = (Map) aLambdaS96S1200000_14.l1;
        String str7 = null;
        if (map != null) {
            str = (String) map.get("anchor_id");
        } else {
            str = null;
        }
        Map map2 = (Map) aLambdaS96S1200000_14.l1;
        if (map2 != null) {
            str2 = (String) map2.get("room_id");
        } else {
            str2 = null;
        }
        Map map3 = (Map) aLambdaS96S1200000_14.l1;
        if (map3 != null) {
            map3.get("room_unique_key");
        }
        Map map4 = (Map) aLambdaS96S1200000_14.l1;
        if (map4 != null) {
            str3 = (String) map4.get("live_list_channel");
        } else {
            str3 = null;
        }
        Map map5 = (Map) aLambdaS96S1200000_14.l1;
        if (map5 != null) {
            str4 = (String) map5.get("anchor_sell_score");
        } else {
            str4 = null;
        }
        Map map6 = (Map) aLambdaS96S1200000_14.l1;
        if (map6 != null) {
            str5 = (String) map6.get("entrance_info");
        } else {
            str5 = null;
        }
        Map map7 = (Map) aLambdaS96S1200000_14.l1;
        if (map7 != null) {
            str7 = (String) map7.get("promotion_live_list_config");
        }
        eCRouterService.openSchema(context, C621340OIn.LIZ(str6, str, str2, str3, str4, str5, str7));
        Function0<Unit> function0 = ((ECPromotionListSearchBarView) aLambdaS96S1200000_14.l2).e;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS96S1200000_14 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS96S1200000_14.invoke$9(kotlin.jvm.internal.ALambdaS96S1200000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS96S1200000_14 aLambdaS96S1200000_14, Object obj) {
        C0OXX c0oxxLIZIZ;
        boolean z;
        boolean z2;
        C0ONV c0onv;
        PromotionCardImageComponent promotionCardImageComponent;
        C0ONW c0onw;
        C0OXX c0oxxLIZIZ2;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        C0ONV c0onv2;
        ILivePromotionCardContainerHandler containerHandler;
        InterfaceC623520OQx interfaceC623520OQxLJ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) ((PromotionCardImageComponent) aLambdaS96S1200000_14.l2).k), aLambdaS96S1200000_14.s0);
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = ((PromotionCardImageComponent) aLambdaS96S1200000_14.l2).a;
        C0ONX c0onxLIZJ = null;
        if (livePromotionCardArgsV2 != null && (containerHandler = livePromotionCardArgsV2.getContainerHandler()) != null && (interfaceC623520OQxLJ = containerHandler.LJ(btmModelLIZLLL)) != null) {
            c0oxxLIZIZ = interfaceC623520OQxLJ.LIZIZ("click_3d", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "source_3d")), null, null);
        } else {
            c0oxxLIZIZ = null;
        }
        C0ONW c0onw2 = ((PromotionCardImageComponent) aLambdaS96S1200000_14.l2).c;
        if (c0onw2 != null && (c0onv2 = c0onw2.LIZ) != null) {
            c0onxLIZJ = c0onv2.LIZJ();
        }
        if (c0onxLIZJ != null && (c0onw = (promotionCardImageComponent = (PromotionCardImageComponent) aLambdaS96S1200000_14.l2).c) != null && c0onw.LJFF) {
            InterfaceC622650ONo interfaceC622650ONo = promotionCardImageComponent.b;
            if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJFF(aLambdaS96S1200000_14.s0);
            }
            C0A42 c0a42LIZ = ((C0ONX) aLambdaS96S1200000_14.l1).LIZ();
            if (c0a42LIZ != null) {
                PromotionCardImageComponent promotionCardImageComponent2 = (PromotionCardImageComponent) aLambdaS96S1200000_14.l2;
                if (c0oxxLIZIZ != null) {
                    c0oxxLIZIZ.LIZIZ("check_3d", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ)), null, null);
                }
                InterfaceC622650ONo interfaceC622650ONo2 = promotionCardImageComponent2.b;
                if (interfaceC622650ONo2 != null) {
                    interfaceC622650ONo2.LIZ("source_3d", null, c0a42LIZ, 0, 0, null, btmModelLIZLLL, c0oxxLIZIZ);
                }
            } else if (c0oxxLIZIZ != null && (c0oxxLIZIZ2 = c0oxxLIZIZ.LIZIZ("check_3d", "bottom_banner_action_empty", false, null, null, null)) != null) {
                c0oxxLIZIZ2.LIZLLL(false);
            }
        } else if (c0oxxLIZIZ != null) {
            Pair[] pairArr = new Pair[2];
            C0ONW c0onw3 = ((PromotionCardImageComponent) aLambdaS96S1200000_14.l2).c;
            if (c0onw3 != null && (c0onv = c0onw3.LIZ) != null && c0onv.LIZJ() != null) {
                z = true;
            } else {
                z = false;
            }
            pairArr[0] = TuplesKt.to("has_bottom_banner", String.valueOf(z));
            C0ONW c0onw4 = ((PromotionCardImageComponent) aLambdaS96S1200000_14.l2).c;
            if (c0onw4 != null && c0onw4.LJFF) {
                z2 = true;
            } else {
                z2 = false;
            }
            pairArr[1] = TuplesKt.to("is_explain", String.valueOf(z2));
            C0OXX c0oxxLIZIZ3 = c0oxxLIZIZ.LIZIZ("check_3d", "three_d_info_error", false, MapsKt__MapsKt.mapOf(pairArr), null, null);
            if (c0oxxLIZIZ3 != null) {
                c0oxxLIZIZ3.LIZLLL(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(String str, C613940Nvp c613940Nvp, NativePrefetch nativePrefetch, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c613940Nvp;
        this.l2 = nativePrefetch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(String str, XReadableMap xReadableMap, View view, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = xReadableMap;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(C0NHL c0nhl, Uri uri, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0nhl;
        this.l2 = uri;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(SaasAuthenticationBridge saasAuthenticationBridge, IDLXBridgeMethod.Callback callback, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = saasAuthenticationBridge;
        this.l1 = callback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(String str, PromotionCardImageComponent promotionCardImageComponent, C0ONX c0onx, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = promotionCardImageComponent;
        this.l1 = c0onx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(String str, NativePrefetch nativePrefetch, C613940Nvp c613940Nvp, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = nativePrefetch;
        this.l1 = c613940Nvp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1200000_14(PromotionCardImageComponent promotionCardImageComponent, String str, C0ONX c0onx, int i) {
        super(1);
        this.$t = i;
        this.l2 = promotionCardImageComponent;
        this.s0 = str;
        this.l1 = c0onx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS96S1200000_14(ECPromotionListSearchBarView eCPromotionListSearchBarView, ECPromotionListSearchBarView eCPromotionListSearchBarView2, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = eCPromotionListSearchBarView;
        this.s0 = eCPromotionListSearchBarView2;
        this.l1 = str;
    }
}
