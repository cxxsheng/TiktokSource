package wr;

import X.C02YE;
import X.C0DRT;
import X.C348120De3;
import X.C348180De9;
import X.C348190DeA;
import X.C348200DeB;
import X.C348260DeH;
import X.C348360DeR;
import X.C348750Df4;
import X.C349720Dgd;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IPageStateListener;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.IPageStateService;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.image.IECImageOptService;
import com.bytedance.android.ec.common.api.image.IECImageService;
import com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService;
import com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import com.bytedance.android.ec.common.impl.hybrid.EShoppingBridgeProvider;
import com.bytedance.android.ec.common.impl.image.ECImageOptService;
import com.bytedance.android.ec.common.impl.image.ECImageService;
import com.bytedance.android.ec.common.impl.marketing.ECMarketingHybridLiveLynxViewService;
import com.bytedance.android.ec.common.impl.order.OpenOrderSchemaHelper;
import com.bytedance.android.ec.common.impl.order.OrderSchema;
import com.bytedance.android.ec.common.impl.sku.AddCartDirectlyHelper;
import com.bytedance.android.ec.common.impl.sku.SkuFragment;
import com.bytedance.android.ec.common.impl.sku.SkuPanelActivity;
import com.bytedance.android.ec.common.impl.sku.SkuPanelFragment;
import com.bytedance.android.ec.common.impl.sku.SkuPanelOptimizeFragment;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO;
import com.bytedance.android.ec.common.impl.view.ECShowResultDialog;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector;
import com.bytedance.android.ec.core.imagex.ImageMonitorHookRegistry;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAddCartExtraParams;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class a implements IECCommonService {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public Map<String, String> getExplainReplayCommonParams() {
        return new C348260DeH().LIZ;
    }

    public a() {
        EShoppingBridgeProvider eShoppingBridgeProvider = EShoppingBridgeProvider.LIZ;
        eShoppingBridgeProvider.getClass();
        ECBridgeProviderInjector.Companion.getINSTANCE().injectExternalBridges(eShoppingBridgeProvider);
        ImageMonitorHookRegistry.INSTANCE.injectMonitorHook();
        ServiceManager.get().bind(IECImageService.class, new ServiceProvider() { // from class: X.0DeJ
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new ECImageService();
            }
        }).asSingleton();
        ServiceManager.get().bind(IECImageOptService.class, new ServiceProvider() { // from class: X.0DeK
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return ECImageOptService.INSTANCE;
            }
        }).asSingleton();
        ServiceManager.get().bind(IMarketingLiveLynxViewService.class, new ServiceProvider() { // from class: X.0DeL
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new ECMarketingHybridLiveLynxViewService();
            }
        }).asSingleton();
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public IPageStateListenerHelper createPageStateListenerHelper(final String str, final String str2) {
        return new IPageStateListenerHelper(str, str2) { // from class: X.1H0c
            public final Map<String, Object> LIZ;
            public final IPageStateListener LIZIZ;
            public boolean LIZJ;
            public boolean LIZLLL;
            public boolean LJ;
            public boolean LJFF;
            public Integer LJI;

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onCreate() {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onCreate(this.LIZ);
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onPause() {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onPause(this.LIZ);
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onStart() {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onStart(this.LIZ);
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onStop() {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onStop(this.LIZ);
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onDestroy() {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onDestroy(this.LIZ);
                }
                if (!this.LIZLLL) {
                    this.LIZLLL = true;
                    IPageStateListener iPageStateListener2 = this.LIZIZ;
                    if (iPageStateListener2 != null) {
                        iPageStateListener2.onPageWillClose(this.LIZ);
                    }
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onResume() {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onResume(this.LIZ);
                }
                if (!this.LIZJ) {
                    this.LIZJ = true;
                    IPageStateListener iPageStateListener2 = this.LIZIZ;
                    if (iPageStateListener2 != null) {
                        iPageStateListener2.onPageWillOpen(this.LIZ);
                    }
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onPageExpandedStateChange(boolean z) {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onPageExpandedStateChange(this.LIZ, z);
                }
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onPageScroll(int i) {
                IPageStateListener iPageStateListener = this.LIZIZ;
                if (iPageStateListener != null) {
                    iPageStateListener.onPageScroll(this.LIZ, i);
                }
            }

            {
                IPageStateService iPageStateService;
                this.LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_state_listener_extra", str2));
                IPageStateListener pageStateListener = null;
                if (str != null && (iPageStateService = (IPageStateService) ECSdk.INSTANCE.getService(IPageStateService.class)) != null) {
                    pageStateListener = iPageStateService.getPageStateListener(str);
                }
                this.LIZIZ = pageStateListener;
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListenerHelper
            public final void onPageHeightChange(int i, int i2, float f) {
                IPageStateListener iPageStateListener;
                Integer num = this.LJI;
                if ((num == null || num.intValue() != i) && (iPageStateListener = this.LIZIZ) != null) {
                    iPageStateListener.onPageHeightChange(this.LIZ, i, i2, f);
                }
                this.LJI = Integer.valueOf(i);
                if (f == 0.0f && this.LIZJ && !this.LJ) {
                    this.LJ = true;
                    IPageStateListener iPageStateListener2 = this.LIZIZ;
                    if (iPageStateListener2 != null) {
                        iPageStateListener2.onPageDidOpen(this.LIZ);
                        return;
                    }
                    return;
                }
                if (f != -1.0f || !this.LIZLLL || this.LJFF) {
                    return;
                }
                this.LJFF = true;
                IPageStateListener iPageStateListener3 = this.LIZIZ;
                if (iPageStateListener3 == null) {
                    return;
                }
                iPageStateListener3.onPageDidClose(this.LIZ);
            }
        };
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public ECUICampaign convertCampaign(ECPromotionCampaign campaign, long j) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        return ECUICampaign.convertCampaign(campaign, j);
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public IOrderSchema convertToOrderSchema(String url, EntranceInfoScene entranceInfoScene) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        return new OrderSchema(url, entranceInfoScene);
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public IOrderSchema convertToOrderSchema(Uri uri, EntranceInfoScene entranceInfoScene) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        return new OrderSchema(new UrlBuilderV2(uri), entranceInfoScene);
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public IOpenOrderSchemaHelper getOpenOrderSchemaHelper(Class<? extends IOrderSchemaService> clazz, Function0<? extends IOrderSchemaService> function0) throws IllegalAccessException, InstantiationException {
        IOrderSchemaService iOrderSchemaServiceNewInstance;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Lazy<Map<Class<? extends IOrderSchemaService>, OpenOrderSchemaHelper>> lazy = OpenOrderSchemaHelper.LIZIZ;
        Lazy<Map<Class<? extends IOrderSchemaService>, OpenOrderSchemaHelper>> lazy2 = OpenOrderSchemaHelper.LIZIZ;
        if (lazy2.getValue().get(clazz) == null) {
            Map<Class<? extends IOrderSchemaService>, OpenOrderSchemaHelper> value = lazy2.getValue();
            if (function0 == null || (iOrderSchemaServiceNewInstance = function0.invoke()) == null) {
                iOrderSchemaServiceNewInstance = clazz.newInstance();
            }
            Intrinsics.checkNotNull(iOrderSchemaServiceNewInstance);
            value.put(clazz, new OpenOrderSchemaHelper(iOrderSchemaServiceNewInstance));
        }
        OpenOrderSchemaHelper openOrderSchemaHelper = lazy2.getValue().get(clazz);
        Intrinsics.checkNotNull(openOrderSchemaHelper);
        return openOrderSchemaHelper;
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public void openBuyNowSchemaWidthRouterHelper(String orderUrl, Activity activity, String packLogId, String skuLogId) {
        Intrinsics.checkNotNullParameter(orderUrl, "orderUrl");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(packLogId, "packLogId");
        Intrinsics.checkNotNullParameter(skuLogId, "skuLogId");
        C348750Df4.LIZ(activity, orderUrl, packLogId, skuLogId);
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public void buyNowDirectly(final Context context, final SkuParams skuParams, final String selectSkuId, final long j, final String str) throws JSONException {
        String creativeId;
        long j2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(selectSkuId, "selectSkuId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_multi", false);
        ECAdLogExtra adLogExtra = skuParams.getAdLogExtra();
        String marketChannel = null;
        if (adLogExtra != null) {
            creativeId = adLogExtra.getCreativeId();
        } else {
            creativeId = null;
        }
        jSONObject.putOpt("creative_id", creativeId);
        jSONObject.putOpt("cps_track", skuParams.getCpsTrack());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "let(...)");
        String promotionId = skuParams.getPromotionId();
        String productId = skuParams.getProductId();
        String authorId = skuParams.getAuthorId();
        String authorOpenId = skuParams.getAuthorOpenId();
        String secAuthorId = skuParams.getSecAuthorId();
        String roomId = skuParams.getRoomId();
        if (skuParams.isGroupingBuy()) {
            j2 = 1;
        } else {
            j2 = 0;
        }
        int sceneType = skuParams.getSceneType();
        int actionType = skuParams.getActionType();
        SkuExtraData skuExtraData = skuParams.getSkuExtraData();
        if (skuExtraData != null) {
            marketChannel = skuExtraData.getMarketChannel();
        }
        SchedulerUtilKt.io2main(C348360DeR.LIZJ(promotionId, productId, authorId, authorOpenId, secAuthorId, roomId, j2, sceneType, actionType, null, skuParams.getReceiveAddressId(), marketChannel, skuParams.getEntranceInfo(), skuParams.getCombinationId(), String.valueOf(skuParams.getDefaultSelect()), null, skuParams.getItemId(), skuParams.getEnterFrom(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null, 0, 0, 0, 2, 0L, null, skuParams.getBizCampaignType(), skuParams.getTouTiaoAppId(), skuParams.getNGroupBuyToken())).subscribe(new Observer<SkuInfoResponseDTO>() { // from class: X.0DeP
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Context context2 = context;
                UIUtils.displayToast(context2, PluginResourcesKt.string(context2, R.string.__res_0x7f11825c));
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x011c  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO r25) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C348340DeP.onNext(java.lang.Object):void");
            }
        });
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public void showResultDialog(Context context, ECResultDialogContentVO eCResultDialogContentVO, int i, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ECShowResultDialog(context, eCResultDialogContentVO, i, function0, function02, function03, function04));
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public void addCartMotion(View sourceView, View destinationView, long j, Integer num, Boolean bool, View view, Float f, Float f2, AnimatorSet animatorSet, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(destinationView, "destinationView");
        C0DRT.LIZIZ(sourceView, destinationView, j, num, bool, view, f, f2, animatorSet, function0);
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public void addCartMotion(Context context, float[] sourceLocation, float[] destinationLocation, long j, View view, Float f, Float f2, Integer num, AnimatorSet animatorSet, Boolean bool, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceLocation, "sourceLocation");
        Intrinsics.checkNotNullParameter(destinationLocation, "destinationLocation");
        C0DRT.LIZ(context, sourceLocation, destinationLocation, j, view, f, f2, num, animatorSet, bool, function0);
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public ISkuPanelService showSkuPanel(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0<String> function0, Function2<? super SkuParams, ? super Long, Unit> function2, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13, Function1<? super SkuCartResult, Unit> function14, Function1<? super SkuCheckResult, Unit> function15, int i, SkuSchemaModel skuSchemaModel, Function0<Unit> function02) {
        IECSkuYataService skuYataService;
        boolean z;
        boolean z2;
        C349720Dgd c349720DgdLIZ;
        IECSkuYataService skuYataService2;
        Object objShowUltimateBuyPanelMultiSku;
        IECSkuYataService skuYataService3;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C348200DeB c348200DeB = new C348200DeB(fragmentManager, skuParams, iSkuLiveService, iBtmModel, function0, function2, function1, function12, function13, function14, function15, i, skuSchemaModel, function02);
        ECSdk eCSdk = ECSdk.INSTANCE;
        IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            skuYataService = iEShoppingService.getSkuYataService();
        } else {
            skuYataService = null;
        }
        if (skuYataService != null && skuYataService.checkUltimateBuyValidate(c348200DeB.LJIIJJI, c348200DeB.LIZIZ.getSceneType(), c348200DeB.LIZIZ.getActionType())) {
            z = true;
        } else {
            z = false;
        }
        Integer forceYataSku = c348200DeB.LIZIZ.getForceYataSku();
        if (forceYataSku != null && forceYataSku.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        String bizIdentifier = c348200DeB.LIZIZ.getBizIdentifier();
        if (bizIdentifier != null && bizIdentifier.length() != 0 && skuYataService != null) {
            if (skuYataService.LIZLLL(bizIdentifier) && z2) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z) {
            int i2 = c348200DeB.LJIIJJI;
            IEShoppingService iEShoppingService2 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
            if (iEShoppingService2 != null && (skuYataService3 = iEShoppingService2.getSkuYataService()) != null) {
                objShowUltimateBuyPanelMultiSku = skuYataService3.showUltimateBuyPanelMultiSku(c348200DeB.LIZ, c348200DeB.LIZIZ, c348200DeB.LIZLLL, c348200DeB.LIZJ, c348200DeB.LJI, c348200DeB.LJII, c348200DeB.LJIIIIZZ, i2);
            } else {
                objShowUltimateBuyPanelMultiSku = null;
            }
            if (!(objShowUltimateBuyPanelMultiSku instanceof ISkuPanelService)) {
                return null;
            }
            return (ISkuPanelService) objShowUltimateBuyPanelMultiSku;
        }
        if ((skuYataService == null || !skuYataService.enableSkuYataPanel(c348200DeB.LIZIZ.getSceneType())) && !z2) {
            if (c348200DeB.LIZ == null) {
                return null;
            }
            if (Intrinsics.areEqual(c348200DeB.LIZIZ.getCreateNewActivity(), Boolean.TRUE)) {
                Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                SkuParams skuParams2 = c348200DeB.LIZIZ;
                Intrinsics.checkNotNullParameter(skuParams2, "skuParams");
                Intent intent = new Intent(currentActivity, (Class<?>) SkuPanelActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("sku_param", skuParams2);
                intent.putExtras(bundle);
                if (currentActivity == null) {
                    return null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                return null;
            }
            SkuParams skuParams3 = c348200DeB.LIZIZ;
            Intrinsics.checkNotNullParameter(skuParams3, "skuParams");
            if ((C02YE.LIZ() == 1 || C02YE.LIZ() == 2) && skuParams3.getUsePrerenderSku() && C348120De3.LIZ(skuParams3.getSkuPrerenderId())) {
                SkuFragment.Companion companion = SkuFragment.Companion;
                FragmentManager fragmentManager2 = c348200DeB.LIZ;
                SkuParams skuParams4 = c348200DeB.LIZIZ;
                ISkuLiveService iSkuLiveService2 = c348200DeB.LIZJ;
                IBtmModel iBtmModel2 = c348200DeB.LIZLLL;
                Function0<String> function03 = c348200DeB.LJ;
                Function2<SkuParams, Long, Unit> function22 = c348200DeB.LJFF;
                Function1<String, Unit> function16 = c348200DeB.LJI;
                Function1<SkuShowAndDismissState, Unit> function17 = c348200DeB.LJII;
                Function1<SkuProductDetailInfo, Unit> function18 = c348200DeB.LJIIIIZZ;
                Function1<SkuCartResult, Unit> function19 = c348200DeB.LJIIIZ;
                Function1<SkuCheckResult, Unit> function110 = c348200DeB.LJIIJ;
                companion.getClass();
                return SkuFragment.Companion.LIZ(fragmentManager2, skuParams4, iSkuLiveService2, iBtmModel2, function03, function22, function16, function17, function18, function19, function110);
            }
            if (ECExperiments.LJJIJLIJ() != 0) {
                C348180De9 c348180De9 = SkuPanelOptimizeFragment.Companion;
                FragmentManager fragmentManager3 = c348200DeB.LIZ;
                SkuParams skuParams5 = c348200DeB.LIZIZ;
                ISkuLiveService iSkuLiveService3 = c348200DeB.LIZJ;
                IBtmModel iBtmModel3 = c348200DeB.LIZLLL;
                Function0<String> function04 = c348200DeB.LJ;
                Function2<SkuParams, Long, Unit> function23 = c348200DeB.LJFF;
                Function1<String, Unit> function111 = c348200DeB.LJI;
                Function1<SkuShowAndDismissState, Unit> function112 = c348200DeB.LJII;
                Function1<SkuProductDetailInfo, Unit> function113 = c348200DeB.LJIIIIZZ;
                Function1<SkuCartResult, Unit> function114 = c348200DeB.LJIIIZ;
                Function1<SkuCheckResult, Unit> function115 = c348200DeB.LJIIJ;
                c348180De9.getClass();
                return C348180De9.LIZ(fragmentManager3, skuParams5, iSkuLiveService3, iBtmModel3, function04, function23, function111, function112, function113, function114, function115);
            }
            C348190DeA c348190DeA = SkuPanelFragment.Companion;
            FragmentManager fragmentManager4 = c348200DeB.LIZ;
            SkuParams skuParams6 = c348200DeB.LIZIZ;
            ISkuLiveService iSkuLiveService4 = c348200DeB.LIZJ;
            IBtmModel iBtmModel4 = c348200DeB.LIZLLL;
            Function0<String> function05 = c348200DeB.LJ;
            Function2<SkuParams, Long, Unit> function24 = c348200DeB.LJFF;
            Function1<String, Unit> function116 = c348200DeB.LJI;
            Function1<SkuShowAndDismissState, Unit> function117 = c348200DeB.LJII;
            Function1<SkuProductDetailInfo, Unit> function118 = c348200DeB.LJIIIIZZ;
            Function1<SkuCartResult, Unit> function119 = c348200DeB.LJIIIZ;
            Function1<SkuCheckResult, Unit> function120 = c348200DeB.LJIIJ;
            c348190DeA.getClass();
            return C348190DeA.LIZ(fragmentManager4, skuParams6, iSkuLiveService4, iBtmModel4, function05, function24, function116, function117, function118, function119, function120);
        }
        IEShoppingService iEShoppingService3 = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
        if (iEShoppingService3 != null && (skuYataService2 = iEShoppingService3.getSkuYataService()) != null) {
            c349720DgdLIZ = skuYataService2.LIZ(c348200DeB.LIZ, c348200DeB.LIZIZ, c348200DeB.LIZLLL, c348200DeB.LIZJ, c348200DeB.LJFF, c348200DeB.LJI, c348200DeB.LJII, c348200DeB.LJIIIIZZ, c348200DeB.LJIIIZ, c348200DeB.LJIIJ, c348200DeB.LJIIL, c348200DeB.LJIILIIL);
        } else {
            c349720DgdLIZ = null;
        }
        if (!(c349720DgdLIZ instanceof ISkuPanelService)) {
            return null;
        }
        return c349720DgdLIZ;
    }

    @Override // com.bytedance.android.ec.common.api.IECCommonService
    public void addCartDirectly(final Context context, final int i, final int i2, final String originType, final String originId, final String promotionId, final String productId, final String authorId, String str, final String roomId, final String shopId, final String trackExtra, boolean z, String str2, String str3, final boolean z2, final String str4, String str5, final boolean z3, final String str6, final IBtmModel iBtmModel, final boolean z4, final String str7, final String str8, final Integer num, String str9, final Integer num2, final String str10, final ECAddCartExtraParams eCAddCartExtraParams, final AddCartListener addCartListener, final Map<String, ? extends Object> map, final String str11, final String str12, final Function1<? super Integer, Unit> function1) {
        long j;
        String string;
        final String str13 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(trackExtra, "trackExtra");
        if (AddCartDirectlyHelper.LIZIZ(i)) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZJ("ec_product_detail").LJIIIIZZ(i, z4);
        }
        if (AddCartDirectlyHelper.LIZ(i)) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZJ("ec_product_flow_page").LJIIIIZZ(i, z4);
        }
        final C348360DeR c348360DeR = new C348360DeR();
        if (str5 != null && (!StringsKt__StringsKt.isBlank(str5))) {
            if (str13 == null) {
                str13 = "";
            }
            if (num2 == null || (string = num2.toString()) == null) {
                string = ProfileManager.VERSION;
            }
            AddCartDirectlyHelper.LIZJ(i2, i, c348360DeR, null, context, originType, originId, promotionId, productId, authorId, str13, roomId, shopId, str5, string, new String[0], trackExtra, z2, str4, z3, str6, iBtmModel, z4, str7, addCartListener, function1, str8, num, map, str11, str12, str10, eCAddCartExtraParams);
            return;
        }
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        SchedulerUtilKt.io2main(C348360DeR.LIZJ(promotionId, productId, authorId, str9, str13, roomId, j, i, 2, 1, str2, str3, null, null, null, null, null, null, null, null, str8, num, 0, 0, 2, 0L, null, str10, 0, null)).subscribe(new Observer<SkuInfoResponseDTO>() { // from class: X.0DeO
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                AddCartListener addCartListener2 = addCartListener;
                if (addCartListener2 == null || addCartListener2.needHelperFailedToast()) {
                    Context context2 = context;
                    UIUtils.displayToast(context2, PluginResourcesKt.string(context2, R.string.__res_0x7f11822a));
                }
                AddCartListener addCartListener3 = addCartListener;
                if (addCartListener3 != null) {
                    addCartListener3.onFailed();
                }
                EcomBcmTracker.setUnitParams(PageFinder.via(str6), new BcmParams());
                if (AddCartDirectlyHelper.LIZIZ(i)) {
                    ECProcessMonitor.LIZ.getClass();
                    C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_product_detail"), -1, null, null, null, 14);
                }
                if (AddCartDirectlyHelper.LIZ(i)) {
                    ECProcessMonitor.LIZ.getClass();
                    C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_product_flow_page"), -1, null, null, null, 14);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x0181  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO r52) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 401
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C348330DeO.onNext(java.lang.Object):void");
            }
        });
    }
}
