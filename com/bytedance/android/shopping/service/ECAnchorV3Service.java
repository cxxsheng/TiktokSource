package com.bytedance.android.shopping.service;

import X.C02YF;
import X.C0D4A;
import X.C0D9L;
import X.C0DD3;
import X.C323980CgD;
import X.C328920CoB;
import X.C336000Czb;
import X.C336780D2b;
import X.C336840D2h;
import X.C336850D2i;
import X.C336910D2o;
import X.C336930D2q;
import X.C336950D2s;
import X.C337020D2z;
import X.C337620D5h;
import X.C340300DFp;
import X.C343520DRz;
import X.InterfaceC336920D2p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.base.pdp.PackDataSource;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.promotion.ECSimilarProductFunctionDescriptionViewUri;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper;
import com.bytedance.android.shopping.anchorv3.detail.vo.AuthorizationDialogImageInfo;
import com.bytedance.android.shopping.anchorv3.detail.vo.DialogImageInfo;
import com.bytedance.android.shopping.anchorv3.utils.purchaseV2.ECVideoPurchaseCallback;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaProcessor;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpStarter;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECLubanData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.android.shopping.api.common.IBuyButtonProxy;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.feed.ProductFeedStarter;
import com.bytedance.android.shopping.feed.activity.LynxTransparentProxyActivity;
import com.bytedance.android.shopping.feed.fragment.VideoProductFeedFragment;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.android.shopping.qrcode.dto.BarCodeResponse;
import com.bytedance.android.shopping.qrcode.dto.CodeCheckResponseDTO;
import com.bytedance.android.shopping.searchsimilar.api.SimilarProductApi;
import com.bytedance.android.shopping.searchsimilar.model.QuerySimilarProductGuideResponse;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECAnchorV3Service implements IECAnchorV3Service {
    public static final ECAnchorV3Service LIZ = new ECAnchorV3Service();
    public static final CopyOnWriteArrayList<Function2<String, Float, Unit>> LIZIZ;
    public static final CopyOnWriteArrayList<Function2<String, Integer, Unit>> LIZJ;
    public static final CopyOnWriteArrayList<Function1<String, Unit>> LIZLLL;
    public static final CopyOnWriteArrayList<Function1<String, Unit>> LJ;
    public static final CopyOnWriteArrayList<Function1<String, Unit>> LJFF;
    public static final CopyOnWriteArrayList<Function1<String, Unit>> LJI;
    public static final CopyOnWriteArrayList<Function1<String, Unit>> LJII;
    public static final CopyOnWriteArrayList<Function2<String, String, Unit>> LJIIIIZZ;

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final Function1<Object, Unit> getPublishVideoCB() {
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        return null;
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void doFeedCartEntryIconMotion() {
        C336930D2q.LIZ();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final View getProductFeedCartView() {
        return C336930D2q.LIZIZ();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void clearRoomLifecycleData() {
        C328920CoB.LIZ.getClass();
        C328920CoB.LIZJ.clear();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final String getSearchSimilarBlackInstructionSchema() {
        ECSimilarProductFunctionDescriptionViewUri similar_product_function_description_view_uri = ECSettingKeys.getSIMILAR_PRODUCT_FUNCTION_DESCRIPTION_VIEW_URI();
        if (similar_product_function_description_view_uri != null) {
            return similar_product_function_description_view_uri.getBlackBackgroundUri();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final String getSearchSimilarWhiteInstructionSchema() {
        ECSimilarProductFunctionDescriptionViewUri similar_product_function_description_view_uri = ECSettingKeys.getSIMILAR_PRODUCT_FUNCTION_DESCRIPTION_VIEW_URI();
        if (similar_product_function_description_view_uri != null) {
            return similar_product_function_description_view_uri.getWhiteBackgroundUri();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void requestShowSimilarProductGuide() {
        Observable<QuerySimilarProductGuideResponse> observableQueryShowSimilarProductGuide;
        Observable<QuerySimilarProductGuideResponse> observableSubscribeOn;
        Observable<QuerySimilarProductGuideResponse> observableObserveOn;
        C336850D2i.LIZ.getClass();
        if (C02YF.LIZ() == 2 || C02YF.LIZ() == 4) {
            SimilarProductApi.LIZ.getClass();
            SimilarProductApi similarProductApi = C336840D2h.LIZIZ;
            if (similarProductApi != null && (observableQueryShowSimilarProductGuide = similarProductApi.queryShowSimilarProductGuide()) != null && (observableSubscribeOn = observableQueryShowSimilarProductGuide.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new Observer<QuerySimilarProductGuideResponse>() { // from class: X.0D2f
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(QuerySimilarProductGuideResponse querySimilarProductGuideResponse) {
                        QuerySimilarProductGuideResponse t2 = querySimilarProductGuideResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        if (t2.getStatusCode() == 0) {
                            C336850D2i.LIZIZ = t2.getEnableShowGuide();
                        }
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void unRegisterAllCallbacks() {
        ECVideoPurchaseCallback eCVideoPurchaseCallback = ECVideoPurchaseCallback.LIZ;
        ECVideoPurchaseCallback.LIZIZ.clear();
        ECVideoPurchaseCallback.LIZJ.clear();
        if (ECVideoPurchaseCallback.LIZLLL.compareAndSet(true, false)) {
            EventBusWrapper.unregister(eCVideoPurchaseCallback);
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.buynow", (C337020D2z) ECVideoPurchaseCallback.LJFF.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x012d  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Exception, java.lang.Throwable] */
    static {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.service.ECAnchorV3Service.<clinit>():void");
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final IBuyButtonProxy createBuyButtonProxy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0DD3(context);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void addVideoZoomControllerImplWeak(IVideoZoomController videoZoomController) {
        Intrinsics.checkNotNullParameter(videoZoomController, "videoZoomController");
        C336910D2o.LIZ.put(Integer.valueOf(videoZoomController.hashCode()), videoZoomController);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final boolean isShopAnchorDialogShow(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object activity = PluginHelper.getActivity(context);
        if (activity == null) {
            activity = Boolean.FALSE;
        }
        if (!(activity instanceof FragmentActivity)) {
            return false;
        }
        List<Fragment> fragments = ((FragmentActivity) activity).getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments);
        if (!(fragment instanceof VideoProductFeedFragment) || !fragment.isVisible()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final String getNativeCheckScriptPath(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2117730519:
                if (!str.equals("ecom_native_mall_product")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJFF();
            case -1763492913:
                if (!str.equals("ecom_native_mall_oneoff")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJ();
            case -1713140427:
                if (!str.equals("ecom_native_mall_video")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJII();
            case -1657404370:
                if (!str.equals("ecom_native_mall_search")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIJJI();
            case -1069306051:
                if (!str.equals("ecom_native_mall_channel")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LIZJ();
            case -55559950:
                if (!str.equals("ecom_native_mall_live")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LIZLLL();
            case -55316066:
                if (!str.equals("ecom_native_mall_tool")) {
                    return null;
                }
                return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJI();
            default:
                return null;
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final boolean checkQrcodePromotionSource(Context context, String str) {
        String detailUrl;
        try {
            BarCodeResponse data = ((CodeCheckResponseDTO) C336950D2s.LIZ(str).blockingFirst()).getData();
            if (data != null) {
                detailUrl = data.getDetailUrl();
            } else {
                detailUrl = null;
            }
            if (C337620D5h.LIZJ(detailUrl) && context != null) {
                if (detailUrl == null) {
                    detailUrl = "";
                }
                ECLiveHybridUtil.LIZLLL(context, detailUrl, null, false, false);
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.qr.qrc16", "blochpro11so", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void startAnchorMall(Activity activity, final String scheme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        LynxTransparentProxyActivity.c.push(new Pair<>(activity, new InterfaceC336920D2p() { // from class: X.0D2m
            @Override // X.InterfaceC336920D2p
            public final void LIZ(LynxTransparentProxyActivity transparentProxyActivity) {
                Intrinsics.checkNotNullParameter(transparentProxyActivity, "transparentProxyActivity");
                ECRouterService.INSTANCE.openAllSchema(scheme, transparentProxyActivity);
            }
        }));
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) LynxTransparentProxyActivity.class));
        LynxTransparentProxyActivity.d = C340300DFp.LIZIZ.isPlaying();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void showSearchSimilarAuthorizationDialog(final Context context, String str) {
        boolean z;
        Integer numValueOf;
        DialogImageInfo values;
        ECUrlModel openStatusImage;
        C336850D2i.LIZ.getClass();
        ECSdk eCSdk = ECSdk.INSTANCE;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        final boolean z2 = false;
        if (iEShoppingHostService != null && iEShoppingHostService.getSearchSimilarProductPermission() == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService2 != null && (numValueOf = Integer.valueOf(iEShoppingHostService2.getSearchSimilarProductPermission())) != null && numValueOf.intValue() == 0) {
            if ((C02YF.LIZ() == 2 || C02YF.LIZ() == 4) && Intrinsics.areEqual(ECUserService.INSTANCE.getCurrentUserId(), str) && C336850D2i.LIZIZ && !z3) {
                if (C02YF.LIZ() != 1 && C02YF.LIZ() != 2) {
                    z2 = true;
                }
                AuthorizationDialogImageInfo search_similar_dialog_image = SettingKeys.getSEARCH_SIMILAR_DIALOG_IMAGE();
                if (search_similar_dialog_image != null && (values = search_similar_dialog_image.getValues()) != null) {
                    if (z2) {
                        openStatusImage = values.getCloseStatusImage();
                    } else {
                        openStatusImage = values.getOpenStatusImage();
                    }
                    ECFrescoHelper.requestImage(openStatusImage, new ECFrescoHelper.Callback() { // from class: X.0D2k
                        @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                        public final void onFailure(Exception exc) {
                            C336850D2i c336850D2i = C336850D2i.LIZ;
                            Context context2 = context;
                            boolean z4 = z2;
                            c336850D2i.getClass();
                            C336850D2i.LIZ(context2, z4);
                        }

                        @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                        public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            C336850D2i c336850D2i = C336850D2i.LIZ;
                            Context context2 = context;
                            boolean z4 = z2;
                            c336850D2i.getClass();
                            C336850D2i.LIZ(context2, z4);
                        }
                    });
                }
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final String getPDPSchema(Context context, String schema, PdpCustomizableParams pdpParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pdpParams, "pdpParams");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        PdpSchemaProcessor pdpSchemaProcessor = new PdpSchemaProcessor(context, uri);
        pdpSchemaProcessor.LIZ(pdpParams);
        return pdpSchemaProcessor.LJIILIIL();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void preloadPDP(Context context, String schema, PdpCustomizableParams pdpParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pdpParams, "pdpParams");
        PDPPreloadStrategy pDPPreloadStrategy = new PDPPreloadStrategy(PackDataSource.FORCE_NET);
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        new PdpStarter(context, uri, pdpParams).LJ(pDPPreloadStrategy);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void startPDP(Context context, String schema, PdpCustomizableParams pdpParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pdpParams, "pdpParams");
        Uri uri = Uri.parse(schema);
        try {
            Intrinsics.checkNotNull(uri);
            new PdpStarter(context, uri, pdpParams).LJIIIIZZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.se.ECAnchorV3Service", "startPDP", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECAnchorV3Service.startPDP err=");
            sb.append(th.getMessage());
            C0D4A.LIZIZ(StringBuilderCache.release(sb), null, 6);
            throw th;
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void startPdpWithSnapShot(Context context, String sessionId, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C336000Czb.LIZ.getClass();
        LruCache<String, C323980CgD> lruCache = C336000Czb.LIZJ;
        if (lruCache.get(sessionId) != null) {
            C323980CgD c323980CgD = lruCache.get(sessionId);
            if (c323980CgD != null) {
                Uri uri = c323980CgD.LIZ;
                PdpCustomizableParams pdpCustomizableParams = c323980CgD.LIZIZ;
                pdpCustomizableParams.setFullMode(Integer.valueOf(i));
                new PdpStarter(context, uri, pdpCustomizableParams).LJIIIIZZ();
                return;
            }
            return;
        }
        C336780D2b c336780D2b = C336000Czb.LIZIZ.get(sessionId);
        if (c336780D2b == null) {
            return;
        }
        ECProductInfo eCProductInfo = c336780D2b.LIZ;
        ECAwemeItemInfo eCAwemeItemInfo = c336780D2b.LIZIZ;
        JSONObject jSONObject = c336780D2b.LIZJ;
        ECAdLogExtra eCAdLogExtra = c336780D2b.LIZLLL;
        ECBoltParam eCBoltParam = c336780D2b.LJ;
        String str = c336780D2b.LJFF;
        String str2 = c336780D2b.LJJ;
        String str3 = c336780D2b.LJI;
        ECProductDetailPageShowStyle eCProductDetailPageShowStyle = c336780D2b.LJII;
        boolean z = false;
        boolean z2 = true;
        if (i != 1) {
            z2 = false;
        }
        eCProductDetailPageShowStyle.setFullMode(z2);
        ECLubanData eCLubanData = c336780D2b.LJIIIIZZ;
        ECLogExtraData eCLogExtraData = c336780D2b.LJIIIZ;
        JSONObject jSONObject2 = c336780D2b.LJIIJ;
        ECUIParam eCUIParam = c336780D2b.LJIIJJI;
        if (!ECSettingKeys.getEC_FIX_SIMILAR_CANT_BACK_SWITCH()) {
            z = c336780D2b.LJIIL;
        }
        new AnchorV3Starter(context, eCProductInfo, eCAwemeItemInfo, jSONObject, eCAdLogExtra, eCBoltParam, str, str2, str3, eCProductDetailPageShowStyle, eCLubanData, eCLogExtraData, jSONObject2, eCUIParam, z, c336780D2b.LJIILIIL, c336780D2b.LJIILJJIL, c336780D2b.LJIILL, c336780D2b.LJIILLIIL, c336780D2b.LJIIZILJ, c336780D2b.LJIJ, c336780D2b.LJIJI, c336780D2b.LJIJJ, c336780D2b.LJIJJLI, c336780D2b.LJIL, null, null, null, null, null, 1040187392).LJIILJJIL();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void enterGalleryViewer(int i, View view, List<? extends GalleryMediaModel> model, final Function0<Unit> dismissListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GalleryViewer galleryViewer = new GalleryViewer(context, new C343520DRz());
        GalleryViewer.setMedias$default(galleryViewer, model, false, 2, null);
        galleryViewer.setOnDismissListener(new OnDismissListener() { // from class: X.0D2n
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
            public final void onDismiss(int i2) {
                dismissListener.invoke();
            }
        });
        galleryViewer.showAnimated(i, view);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0CbD, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void showAwemeDetailLynxWidget(final Context context, final String taskRequestParams, final Function1<? super JSONObject, Unit> function1, final ViewGroup viewGroup) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(taskRequestParams, "taskRequestParams");
        if (context != null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ECAnchorV3Service_showAwemeDetailLynxWidget");
            transmitHandler.post(new Runnable() { // from class: X.0D2v
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x00ee  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 268
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC336980D2v.run():void");
                }
            });
            final ?? r2 = new IECJsEventSubscriber() { // from class: X.0CbD
                @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                public void onReceiveJsEvent(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Function1<JSONObject, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(params);
                    }
                }
            };
            ECLiveHybridUtil.registerJsEventSubscriber("IESLiveKit_ecom_pendant_close_event", r2);
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Cft
                    public final /* synthetic */ String a = "IESLiveKit_ecom_pendant_close_event";

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        ECLiveHybridUtil.unregisterJsEventSubscriber(this.a, r2);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void preloadPDP(Context context, String schema, PdpCustomizableParams pdpParams, PDPPreloadStrategy pDPPreloadStrategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pdpParams, "pdpParams");
        if (pDPPreloadStrategy == null) {
            pDPPreloadStrategy = new PDPPreloadStrategy(PackDataSource.FORCE_NET);
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        new PdpStarter(context, uri, pdpParams).LJ(pDPPreloadStrategy);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void monitor(Context context, String scene, String params, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
        if (iMonitorService != null) {
            iMonitorService.monitor(context, scene, params, str, str2);
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void startPdpWithTraxex(final Context context, final String sessionId, final List<String> list, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (str == null || list == null) {
            return;
        }
        final JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(Uri.decode(str));
        if (jSONObjectOrNull == null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str);
        }
        final boolean zOptBoolean = true;
        if (jSONObjectOrNull != null) {
            zOptBoolean = jSONObjectOrNull.optBoolean("full_mode", true);
        }
        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreatedWithErrorMessage(context, z, null, new Function2<Activity, String, Unit>() { // from class: com.bytedance.android.shopping.service.ECAnchorV3Service.startPdpWithTraxex.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:4:0x002c, B:5:0x003b, B:7:0x0041, B:8:0x0053, B:10:0x005b, B:12:0x0063, B:14:0x006b, B:16:0x0071, B:17:0x0075, B:19:0x007b, B:21:0x0081, B:28:0x008f, B:30:0x0095, B:31:0x0098, B:32:0x009b, B:33:0x009e, B:36:0x00b2, B:35:0x00a3), top: B:93:0x002c }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x020e  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x024d  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0296  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x02a8  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x02fe  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x0300  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0303  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0307  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x030a  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0310  */
            /* JADX WARN: Type inference failed for: r0v22 */
            /* JADX WARN: Type inference failed for: r0v23, types: [com.bytedance.android.shopping.api.IPdpTransitionDepend, com.bytedance.android.shopping.api.IVideoZoomController, kotlin.jvm.functions.Function0] */
            /* JADX WARN: Type inference failed for: r0v25 */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.app.Activity r64, java.lang.String r65) {
                /*
                    Method dump skipped, instructions count: 788
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.service.ECAnchorV3Service.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }, null);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function1<? super String, Unit> function15, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.add(listener);
        if (function2 != null) {
            LIZJ.add(function2);
        }
        if (function1 != null) {
            LIZLLL.add(function1);
        }
        if (function12 != null) {
            LJ.add(function12);
        }
        if (function13 != null) {
            LJFF.add(function13);
        }
        if (function14 != null) {
            LJI.add(function14);
        }
        if (function15 != null) {
            LJII.add(function15);
        }
        if (function22 != null) {
            LJIIIIZZ.add(function22);
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void jumpToPlaceOrder(FragmentActivity activity, ECOrderTrackerData trackerData, ProductPurchaseInfo purchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, BtmModel btmModel, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1<? super SkuProductDetailInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        Intrinsics.checkNotNullParameter(purchaseInfo, "purchaseInfo");
        C0D9L.LJ(C0D9L.LIZ, activity, trackerData, purchaseInfo, productDetailPageParams, btmItemBuilder, btmModel, iLogClickBuyButtonCallback, function1, null, 1792);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function1<? super String, Unit> function15, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.remove(listener);
        if (function2 != null) {
            LIZJ.remove(function2);
        }
        if (function1 != null) {
            LIZLLL.remove(function1);
        }
        if (function12 != null) {
            LJ.remove(function12);
        }
        if (function13 != null) {
            LJFF.remove(function13);
        }
        if (function14 != null) {
            LJI.remove(function14);
        }
        if (function15 != null) {
            LJII.remove(function15);
        }
        if (function22 != null) {
            LJIIIIZZ.remove(function22);
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service
    public final void startAnchorV3(Context context, ECProductInfo productInfo, ECAwemeItemInfo awemeInfo, JSONObject metaParam, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str, String str2, String str3, ECProductDetailPageShowStyle detailPageStyle, ECLubanData eCLubanData, ECLogExtraData logExtraData, JSONObject jSONObject, ECUIParam eCUIParam, boolean z, Boolean bool, IVideoZoomController iVideoZoomController, IVideoPlayController iVideoPlayController, String str4, Boolean bool2) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(detailPageStyle, "detailPageStyle");
        Intrinsics.checkNotNullParameter(logExtraData, "logExtraData");
        ECAnchorV3Helper.LIZ.getClass();
        boolean zBooleanValue = false;
        if (awemeInfo.getShouldEnterProductFeed()) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            new ProductFeedStarter(context, productInfo, awemeInfo, metaParam, str, str2, str3, detailPageStyle, logExtraData, jSONObject, eCUIParam, z, Boolean.valueOf(zBooleanValue), iVideoZoomController, iVideoPlayController).LJII();
        } else {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            new AnchorV3Starter(context, productInfo, awemeInfo, metaParam, eCAdLogExtra, eCBoltParam, str, str2, str3, detailPageStyle, eCLubanData, logExtraData, jSONObject, eCUIParam, z, null, null, Boolean.valueOf(zBooleanValue), null, null, iVideoZoomController, null, null, null, null, str4, null, bool2, null, null, 904757248).LJIILJJIL();
        }
    }
}
