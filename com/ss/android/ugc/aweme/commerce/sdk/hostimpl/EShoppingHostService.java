package com.ss.android.ugc.aweme.commerce.sdk.hostimpl;

import X.C0NA8;
import X.C0NGB;
import X.C0NKW;
import X.C0O4D;
import X.C0OEE;
import X.C1027220cjF;
import X.C1028660clZ;
import X.C1212510hY6;
import X.C1252150ia2;
import X.C1294110jfi;
import X.C1384400m1L;
import X.C1565020qif;
import X.C1679160tgl;
import X.C19818112Zc;
import X.C19K3;
import X.C202608149j;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C372501Qa;
import X.C502780Jgv;
import X.C587720Mud;
import X.C787810Uoa;
import X.C825810WKy;
import X.C895310Yxa;
import X.C917670ZsY;
import X.InterfaceC528500KhJ;
import X.InterfaceC595170NFw;
import X.InterfaceC789150Uqk;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.innerflow.di.IProductFlowCallback;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.shopping.api.AliTradeCallback;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.CertResult;
import com.bytedance.android.shopping.api.host.CertStatus;
import com.bytedance.android.shopping.api.host.ICertResultCallback;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IECBdTuringCallback;
import com.bytedance.android.shopping.api.host.IECCertService;
import com.bytedance.android.shopping.api.host.IECGeckoHostService;
import com.bytedance.android.shopping.api.host.IECLightMissionService;
import com.bytedance.android.shopping.api.host.IECMarketingService;
import com.bytedance.android.shopping.api.host.IECOrderListHostService;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IECWindowHostFeedService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import com.bytedance.android.shopping.api.host.downgrade.IECDowngradeService;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.api.playback.IVideoPlaybackService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.window.AwemeLoadMoreFetcher;
import com.bytedance.android.shopping.api.window.ProductDetailParam;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.google.common.base.Enums;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECPreloadClassOptAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.NativePrefetchSetting;
import com.ss.android.ugc.aweme.commerce.sdk.ab.TabKitDeeplinkPrefetchAB;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.jsb.ECAIGuideRequestBridgeMethod;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ordershow.api.OrderShowInfoUploadApi;
import com.ss.android.ugc.aweme.commerce.sdk.downgrade.ECDowngradeStrategyAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ad.ECTurnaroundService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.ECHostShare;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.store.ECStoreHostService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.video.ECHostVideo;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.ECShoppingGuideQueryDataMethod;
import com.ss.android.ugc.aweme.commerce.sdk.mall.NativePrefetchHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.commerce.sdk.marketing.ECMarketingService;
import com.ss.android.ugc.aweme.commerce.sdk.playback.VideoPlaybackServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import com.ss.android.ugc.aweme.commerce.sdk.weaknet.ECWeakNetOptAbility;
import com.ss.android.ugc.aweme.commerce.sdk.window.WindowFeedsAwemeProvider;
import com.ss.android.ugc.aweme.commerce.sdk.window.WindowVideoDataExtension;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.familiar.service.FamiliarServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feelgood.serviceimpl.FeelGoodServiceImpl;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.configservice.LaunchTimeProviderServiceImpl;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.ILaunchTimeProviderService;
import com.ss.android.ugc.aweme.marketing.api.DeliveryEventApi;
import com.ss.android.ugc.aweme.marketing.impl.delivery.DeliveryEventServiceImpl;
import com.ss.android.ugc.aweme.marketing.impl.service.MarketingFakeIconService;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewNoZoom;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EShoppingHostService implements IEShoppingHostService {
    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isProfileTabLandingStrategyEnable() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean needBootFinish() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void openTaobao(Context context, String url, Map<String, ? extends Object> map, AliTradeCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECDowngradeService getECDowngradeService() {
        return ECDowngradeStrategyAbility.INSTANCE;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECMarketingService getECMarketingService() {
        return ECMarketingService.INSTANCE;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECWeakNetService getECWeakNetService() {
        return ECWeakNetOptAbility.INSTANCE;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IVideoPlaybackService getPlaybackService() {
        return VideoPlaybackServiceImpl.INSTANCE;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IPreConnectAbility getPreConnectAbility() {
        return PreConnectAbility.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void injectMallPrefetchJsb() {
        NativePrefetchHelper.LIZ();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECCertService getCertService() {
        return new IECCertService() { // from class: X.0mxc
            public static HashMap LIZ(Map map) {
                Map map2;
                Object obj;
                Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                if (!mutableMap.containsKey("cert_app_id")) {
                    mutableMap.put("cert_app_id", String.valueOf(AppContextManager.INSTANCE.getAppId()));
                }
                Object obj2 = mutableMap.get("extra_params");
                if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null && (obj = map2.get("event_params")) != null) {
                    mutableMap.put(MiPushMessage.KEY_EXTRA, obj.toString());
                }
                mutableMap.put("use_new_api", "true");
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mutableMap.size()));
                for (Map.Entry entry : mutableMap.entrySet()) {
                    linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
                return linkedHashMap;
            }

            @Override // com.bytedance.android.shopping.api.host.IECCertService
            public final void startCertFlow(Context context, Map<String, ? extends Object> params, final ICertResultCallback iCertResultCallback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                HashMap<String, String> mapLIZ = LIZ(params);
                CertService certServiceLJII = CertServiceImpl.LJII();
                if (certServiceLJII != null) {
                    certServiceLJII.startBytedCertFlow(context, mapLIZ, new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.0mxa
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                        public final void onCertResult(int i, String str, BaseResult baseResult) {
                            AwemeCertResult awemeCertResult = (AwemeCertResult) baseResult;
                            JSONObject jSONObject = new JSONObject();
                            if (awemeCertResult != null) {
                                ICertResultCallback iCertResultCallback2 = iCertResultCallback;
                                if (iCertResultCallback2 != null) {
                                    iCertResultCallback2.onCertResult(new CertResult(new CertStatus(awemeCertResult.getCertStatus(), awemeCertResult.getManualStatus(), awemeCertResult.getAgeRange()), i, str, "", jSONObject));
                                    return;
                                }
                                return;
                            }
                            ICertResultCallback iCertResultCallback3 = iCertResultCallback;
                            if (iCertResultCallback3 == null) {
                                return;
                            }
                            iCertResultCallback3.onCertResult(new CertResult(new CertStatus(0, 0, 0), i, str, "", jSONObject));
                        }
                    });
                } else {
                    if (iCertResultCallback == null) {
                        return;
                    }
                    iCertResultCallback.onCertResult(new CertResult(null, -1, "", "", new JSONObject()));
                }
            }

            @Override // com.bytedance.android.shopping.api.host.IECCertService
            public final void startFaceAuth(Context context, Map<String, ? extends Object> params, final ICertResultCallback iCertResultCallback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                HashMap mapLIZ = LIZ(params);
                String str = (String) mapLIZ.get("identity_name");
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = (String) mapLIZ.get("identity_code");
                if (str3 != null) {
                    str2 = str3;
                }
                CertService certServiceLJII = CertServiceImpl.LJII();
                if (certServiceLJII != null) {
                    certServiceLJII.LIZIZ(context, str, str2, mapLIZ, new IAwemeCert.ICertResultCallbackProxy<FaceLiveResult>() { // from class: X.0mxZ
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onCertResult(int r8, java.lang.String r9, com.ss.android.ugc.aweme.cert_api.model.BaseResult r10) throws org.json.JSONException {
                            /*
                                r7 = this;
                                com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult r10 = (com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult) r10
                                org.json.JSONObject r6 = new org.json.JSONObject
                                r6.<init>()
                                if (r10 == 0) goto L32
                                java.lang.Integer r0 = r10.getRemainedTimes()
                                if (r0 == 0) goto L18
                                java.lang.String r1 = "remained_times"
                                java.lang.Integer r0 = r10.getRemainedTimes()
                                r6.put(r1, r0)
                            L18:
                                java.lang.String r0 = r10.getTicket()
                                if (r0 == 0) goto L32
                                java.lang.String r5 = r10.getTicket()
                            L22:
                                com.bytedance.android.shopping.api.host.ICertResultCallback r0 = r1
                                if (r0 == 0) goto L31
                                com.bytedance.android.shopping.api.host.CertResult r1 = new com.bytedance.android.shopping.api.host.CertResult
                                r2 = 0
                                r4 = r9
                                r3 = r8
                                r1.<init>(r2, r3, r4, r5, r6)
                                r0.onCertResult(r1)
                            L31:
                                return
                            L32:
                                java.lang.String r5 = ""
                                goto L22
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1420500mxZ.onCertResult(int, java.lang.String, com.ss.android.ugc.aweme.cert_api.model.BaseResult):void");
                        }
                    });
                } else {
                    if (iCertResultCallback == null) {
                        return;
                    }
                    iCertResultCallback.onCertResult(new CertResult(null, -1, "", "", new JSONObject()));
                }
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getHomePageMallSource() {
        return C0NA8.LIZ();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECAnchorV3HostService getIECAnchorV3HostService() {
        return new IECAnchorV3HostService() { // from class: X.0d8D
            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final boolean isHuaWeiFoldale() {
                if (SettingsManager.getInstance().getIntValue("huawei_foldable_device_model", 0) == 0) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final void notifyCollectionChanged() {
                EventBusWrapper.post(new C1341480ku7());
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final Boolean getExifPermissionEnabled() {
                ISettingService iSettingServiceLIZ = SettingServiceImpl.LIZ();
                if (iSettingServiceLIZ != null) {
                    return Boolean.valueOf(iSettingServiceLIZ.isExifPermissionSwitchOn());
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final String getShoppingDescString() {
                C1042600d83.LIZ.getClass();
                C1042610d84 c1042610d84LIZ = C1042600d83.LIZ();
                if (c1042610d84LIZ != null) {
                    try {
                        return new Gson().toJson(c1042610d84LIZ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.ecs28", "gconstr", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        return null;
                    }
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final Boolean getAnchorV3FirstLiveGuide(boolean z) {
                InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                if (interfaceC1042510d7uLIZ != null) {
                    return Boolean.valueOf(interfaceC1042510d7uLIZ.getAnchorV3FirstLiveGuide(z));
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final String getJump2ThirdPermissionDateMap(String defaultValue) {
                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                if (interfaceC1042510d7uLIZ != null) {
                    return interfaceC1042510d7uLIZ.getJump2ThirdPermissionDateMap(defaultValue);
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final Boolean getLiveWindowGuideVisited(boolean z) {
                InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                if (interfaceC1042510d7uLIZ != null) {
                    return Boolean.valueOf(interfaceC1042510d7uLIZ.LIZIZ(z));
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final String getShouldShowLawHintMap(String defaultValue) {
                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                if (interfaceC1042510d7uLIZ != null) {
                    return interfaceC1042510d7uLIZ.getShouldShowLawHintMap(defaultValue);
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final Integer getMainColorByPalette(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                IFamiliarService iFamiliarServiceLJIJ = FamiliarServiceImpl.LJIJ();
                if (iFamiliarServiceLJIJ != null) {
                    return Integer.valueOf(iFamiliarServiceLJIJ.LJIILJJIL(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), true));
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
            public final void reportBack(String shareContent, String shareObject, boolean z, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(shareContent, "shareContent");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                C1027220cjF.LIZIZ().getShareService().LIZJ(shareContent, shareObject, z, jSONObject);
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECFeedHostService getIECFeedHostService() {
        return new C202608149j();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECABHostService getIECHostABService() {
        return new IECABHostService() { // from class: X.017V
            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getDetailLiveDegradeAB() {
                return 0;
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int disableDynamicApi() {
                return ABManager.getInstance().getIntValue(true, "iesec_disable_dynamic", 31744, 0);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getAddShopCartAB() {
                return ABManager.getInstance().getIntValue(true, "add_shop_cart_style", 31744, 1);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getDisclaimerOptAB() {
                return ABManager.getInstance().getIntValue(true, "ec_disclaimer_optimize", 31744, 0);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final boolean getECPlayerMemLeakFixAB() {
                return ABManager.getInstance().getBooleanValue(true, "ec_player_listener_mem_leak_fix", 31744, false);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getFeedProductCardAB() {
                return ABManager.getInstance().getIntValue(true, "ec_follow_feed_show_ecommerce_card", 31744, 0);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getPreloadClassOptAB() {
                return ((Number) ECPreloadClassOptAB.LIZ.getValue()).intValue();
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getShowRecInShopAB() {
                return ABManager.getInstance().getIntValue(true, "ec_product_detail_shop_recommend_products", 31744, 0);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getStoreHotSearchNative() {
                return ABManager.getInstance().getIntValue(true, "store_hot_search_native", 31744, 0);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final int getStoreListStyleAB() {
                return ABManager.getInstance().getIntValue(true, "store_list_style", 31744, 3);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final boolean getShowSearchSameProductEntry() {
                if (ABManager.getInstance().getIntValue(true, "product_card_similarity_ab", 31744, 0) == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final JsonObject nativePrefetchSetting() {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = NativePrefetchSetting.LIZ;
                return (JsonObject) settingsManager.getValueSafely("native_prefetch_enable", JsonObject.class, null);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final boolean showChoosePanel() {
                if (ABManager.getInstance().getIntValue(true, "ec_product_detail_choose_panel_ab", 31744, 0) == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final <T> T getRawValue(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return (T) C02O6.LIZ(key);
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final Object getValue(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Map<String, Object> values = getValues(CollectionsKt__CollectionsJVMKt.listOf(key));
                if (values != null && !values.isEmpty()) {
                    return values.get(key);
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final Map<String, Object> getValues(List<String> keys) {
                Intrinsics.checkNotNullParameter(keys, "keys");
                if (keys.isEmpty()) {
                    return null;
                }
                Map<String, Object> settings = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getSettings(keys);
                Intrinsics.checkNotNull(settings);
                if (!(!settings.isEmpty())) {
                    return null;
                }
                return settings;
            }

            @Override // com.bytedance.android.shopping.api.host.IECABHostService
            public final Map<String, Object> getEnumerateValues(List<String> keys) {
                String str;
                String str2 = "buynow_firstscreen_container_opt";
                Intrinsics.checkNotNullParameter(keys, "keys");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str3 : keys) {
                    try {
                        switch (str3.hashCode()) {
                            case -1961550557:
                                str = str2;
                                try {
                                    if (str3.equals(str)) {
                                        try {
                                            linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, str, 31744, 0)));
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech13", "genuval4", "java/lang/Exception", ProfileManager.VERSION);
                                            EnsureManager.ensureNotReachHere(e);
                                            str2 = str;
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            case -1065527712:
                                try {
                                    if (str3.equals("iesec_enable_cache_recommend_info")) {
                                        try {
                                            linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "iesec_enable_cache_recommend_info", 31744, 0)));
                                        } catch (Exception e3) {
                                            e = e3;
                                            str = str2;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech13", "genuval4", "java/lang/Exception", ProfileManager.VERSION);
                                            EnsureManager.ensureNotReachHere(e);
                                            str2 = str;
                                        }
                                    }
                                    str = str2;
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            case -838605347:
                                try {
                                    if (str3.equals("buynow_enable_close_sku_opt")) {
                                        try {
                                            linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "buynow_enable_close_sku_opt", 31744, 0)));
                                        } catch (Exception e5) {
                                            e = e5;
                                            str = str2;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech13", "genuval4", "java/lang/Exception", ProfileManager.VERSION);
                                            EnsureManager.ensureNotReachHere(e);
                                            str2 = str;
                                        }
                                    }
                                    str = str2;
                                } catch (Exception e6) {
                                    e = e6;
                                }
                            case -516807952:
                                try {
                                    if (str3.equals("buy_now_render_simplify")) {
                                        try {
                                            linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "buy_now_render_simplify", 31744, 0)));
                                        } catch (Exception e7) {
                                            e = e7;
                                            str = str2;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech13", "genuval4", "java/lang/Exception", ProfileManager.VERSION);
                                            EnsureManager.ensureNotReachHere(e);
                                            str2 = str;
                                        }
                                    }
                                    str = str2;
                                } catch (Exception e8) {
                                    e = e8;
                                }
                            case -213673268:
                                if (str3.equals("buy_now_slice_template_config_opt")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "buy_now_slice_template_config_opt", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case -81772976:
                                if (str3.equals("buy_now_entrance_simplify")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "buy_now_entrance_simplify", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case -12246072:
                                if (str3.equals("iesec_live_enable_pass_through_deprecated")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "iesec_live_enable_pass_through_deprecated", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case 211734738:
                                if (str3.equals("ab_buy_now_precreate_slice_view")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "ab_buy_now_precreate_slice_view", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case 486845800:
                                if (str3.equals("iesec_enable_yata_sku_params_simplify")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "iesec_enable_yata_sku_params_simplify", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case 698449145:
                                if (str3.equals("buy_now_preconnect_url")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "buy_now_preconnect_url", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case 909029763:
                                if (str3.equals("ultimate_buynow_enable_style_merge_opt")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "ultimate_buynow_enable_style_merge_opt", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case 938647667:
                                if (str3.equals("iesec_enable_yata_ultimate_buy_response_cache")) {
                                    linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "iesec_enable_yata_ultimate_buy_response_cache", 31744, 0)));
                                }
                                str = str2;
                                break;
                            case 1508537193:
                                try {
                                    if (str3.equals("iesec_enable_pass_through_deprecated")) {
                                        linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "iesec_enable_pass_through_deprecated", 31744, 0)));
                                    }
                                    str = str2;
                                } catch (Exception e9) {
                                    e = e9;
                                    str = str2;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech13", "genuval4", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                    str2 = str;
                                }
                            case 1758531600:
                                try {
                                    if (str3.equals("iesec_enable_cache_detail_url")) {
                                        linkedHashMap.put(str3, Integer.valueOf(ABManager.getInstance().getIntValue(true, "iesec_enable_cache_detail_url", 31744, 0)));
                                    }
                                    str = str2;
                                } catch (Exception e10) {
                                    e = e10;
                                    str = str2;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ab.ech13", "genuval4", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                    str2 = str;
                                }
                            default:
                                str = str2;
                                break;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        str = str2;
                    }
                    str2 = str;
                }
                return linkedHashMap;
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECGeckoHostService getIECHostGeckoService() {
        return new C0NKW();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECPlayerHostService getIECHostPlayerService() {
        return new C19K3();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECShareHostService getIECHostShareService() {
        return new ECHostShare();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECVideoHostService getIECHostVideoService() {
        return new ECHostVideo();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECLightMissionService getIECLightMissionService() {
        return new IECLightMissionService() { // from class: X.0jkS
            @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
            public final void clearLongLinkTask() {
            }

            @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
            public final void checkLongLinkTask() {
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
                if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
                    iCommerceNationalTaskServiceLJJIIJZLJL.checkLongLinkTask();
                }
            }

            @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
            public final Object getLifeCycleObserver(Activity activity) {
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL;
                Pair<String, String> pairLIZLLL;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if ((activity instanceof AbsActivity) && (iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL()) != null && iCommerceNationalTaskServiceLJJIIJZLJL.LJIL() && (pairLIZLLL = iCommerceNationalTaskServiceLJJIIJZLJL.LIZLLL()) != null) {
                    C21595619Wt c21595619WtLJIIIIZZ = iCommerceNationalTaskServiceLJJIIJZLJL.LJIIIIZZ(pairLIZLLL.getFirst(), pairLIZLLL.getSecond());
                    if (c21595619WtLJIIIIZZ != null) {
                        ((ComponentActivity) activity).getLifecycle().addObserver(c21595619WtLJIIIIZZ);
                    }
                    return c21595619WtLJIIIIZZ;
                }
                return null;
            }

            @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
            public final void dispatchShopPageTouchEvent(MotionEvent motionEvent, Object obj) {
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL;
                if ((obj instanceof C19X2) && (iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL()) != null) {
                    iCommerceNationalTaskServiceLJJIIJZLJL.onDispatchTouchEvent((C19X2) obj, motionEvent);
                }
            }

            @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
            public final void setPageType(Integer num, String str) {
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
                if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
                    iCommerceNationalTaskServiceLJJIIJZLJL.setPageType(num, str);
                }
            }

            @Override // com.bytedance.android.shopping.api.host.IECLightMissionService
            public final void removeObserver(Activity activity, Object obj) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if ((activity instanceof AbsActivity) && (obj instanceof LifecycleObserver)) {
                    ((ComponentActivity) activity).getLifecycle().removeObserver((LifecycleObserver) obj);
                }
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECOrderListHostService getIECOrderListService() {
        return new IECOrderListHostService() { // from class: X.0f4N
            @Override // com.bytedance.android.shopping.api.host.IECOrderListHostService
            public final boolean checkWidgetInstallation(String widgetKey) {
                Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
                AppWidgetKey appWidgetKey = (AppWidgetKey) Enums.getIfPresent(AppWidgetKey.class, widgetKey).orNull();
                if (appWidgetKey == null) {
                    return false;
                }
                InstallStatusUtil.LIZ.getClass();
                return InstallStatusUtil.LJIIIIZZ(appWidgetKey);
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECStoreHostService getIECStoreHostService() {
        return new ECStoreHostService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IEcTurnaroundService getIECTurnaroundService() {
        return new ECTurnaroundService();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final IECWindowHostFeedService getIECWindowHostFeedService() {
        return new IECWindowHostFeedService() { // from class: X.1D27
            @Override // com.bytedance.android.shopping.api.host.IECWindowHostFeedService
            public final void startHangingVideoAwemeFeed(Context context, LifecycleOwner lifecycleOwner, AwemeLoadMoreFetcher awemeFetcher, ProductDetailParam productDetailParam) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(awemeFetcher, "awemeFetcher");
                Intrinsics.checkNotNullParameter(productDetailParam, "productDetailParam");
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                detailFeedParam.setProductId(productDetailParam.LIZ);
                detailFeedParam.setSearchParams(productDetailParam.LIZIZ);
                detailFeedParam.setEntranceInfo(productDetailParam.LIZJ);
                detailFeedParam.setEnterFrom("store_page");
                IDetailFeedListener iDetailFeedListener = new IDetailFeedListener() { // from class: X.0M4I
                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJIIJ(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void onExit() {
                        IDetailFeedListener.DefaultImpls.onExit(this);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJLIIL(Aweme aweme) {
                        IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void O1(DetailDataEvent detailDataEvent) {
                        IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                    }
                };
                WindowFeedsAwemeProvider windowFeedsAwemeProvider = new WindowFeedsAwemeProvider(awemeFetcher);
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.dataExtension(WindowVideoDataExtension.class, windowFeedsAwemeProvider);
                detailFeedRouterBuildRoute.listener(iDetailFeedListener, lifecycleOwner);
                detailFeedRouterBuildRoute.withParam("open_product_id", productDetailParam.LIZ);
                detailFeedRouterBuildRoute.open();
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isMultiMallSupported() {
        return C0NA8.LJFF();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isNightMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void registerExternalBrowserService() {
        ServiceManager.getService(IBaseBrowserService.class);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final float getFontScale() {
        return LargeFontModeService.LIZ().getFontMode().getFontScale();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final long getLaunchTime() {
        ILaunchTimeProviderService iLaunchTimeProviderServiceLIZ = LaunchTimeProviderServiceImpl.LIZ();
        if (iLaunchTimeProviderServiceLIZ != null) {
            return iLaunchTimeProviderServiceLIZ.getLaunchTime();
        }
        return 0L;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Observable<Boolean> getLiveInitObservable() {
        return LiveOuterService.LLLLLLIL().LLILLIZIL(Boolean.FALSE);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Integer getLocationPermissionParam() {
        return Integer.valueOf(C1294110jfi.LIZIZ());
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getSearchSimilarProductPermission() {
        return C1027220cjF.LIZIZ().hasSearchSimilarProductPermission();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    @Deprecated(message = "DON'T use it")
    public final JsonObject getTabKitDeeplinkPrefetchConfig() {
        JsonObject jsonObject = TabKitDeeplinkPrefetchAB.LIZ;
        return (JsonObject) TabKitDeeplinkPrefetchAB.LIZIZ.getValue();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean hasRegisterExternalBrowserService() {
        if (ServiceManager.getService(IExternalBrowserService.class) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isFirstLaunch() {
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        return C1252150ia2.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isPad() {
        return PadCommonServiceImpl.LIZJ().isPad();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isTabMallTabSupported() {
        if (getHomePageMallSource() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void tryInitLynxEnv() {
        EntranceLynxEnvHelper.LIZ.getClass();
        EntranceLynxEnvHelper.LIZIZ();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getBootType() {
        IBootInfo bootInfo;
        IPerfService iPerfServiceLIZ = PerfServiceImpl.LIZ();
        if (iPerfServiceLIZ != null && (bootInfo = iPerfServiceLIZ.getBootInfo()) != null) {
            return bootInfo.getBootType();
        }
        return 1;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getCurrentBcmChain() {
        String currentBcmChain;
        ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
        if (iSearchBusinessService == null || (currentBcmChain = iSearchBusinessService.getCurrentBcmChain()) == null) {
            return "";
        }
        return currentBcmChain;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean isSearchScreenshotBubbleMobOpen() {
        ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
        if (iSearchBusinessService != null) {
            return iSearchBusinessService.isSearchScreenshotBubbleMobOpen();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final InterfaceC528500KhJ mallDeliveryMonitor() {
        final MallDeliveryMonitor mallDeliveryMonitorLJ;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ();
        } else {
            mallDeliveryMonitorLJ = null;
        }
        return new InterfaceC528500KhJ() { // from class: X.0N87
            @Override // X.InterfaceC528500KhJ
            public final Map<String, Object> LIZLLL(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                C0N86 c0n86 = mallDeliveryMonitorLJ;
                if (c0n86 != null) {
                    return c0n86.LIZLLL(uuid);
                }
                return null;
            }

            @Override // X.InterfaceC528500KhJ
            public final void LIZ(String uuid, Map<String, ? extends Object> lynxRecord) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(lynxRecord, "lynxRecord");
                C0N86 c0n86 = mallDeliveryMonitorLJ;
                if (c0n86 != null) {
                    c0n86.LIZ(uuid, lynxRecord);
                }
            }

            @Override // X.InterfaceC528500KhJ
            public final void LIZJ(String uuid, Map actionParams) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                C0N86 c0n86 = mallDeliveryMonitorLJ;
                if (c0n86 != null) {
                    c0n86.LIZJ(uuid, actionParams);
                }
            }

            @Override // X.InterfaceC528500KhJ
            public final void LIZIZ(String uuid, Map map, boolean z) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                C0N86 c0n86 = mallDeliveryMonitorLJ;
                if (c0n86 != null) {
                    c0n86.LIZIZ(uuid, map, z);
                }
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void tryInitLiveSdk() {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_live_init_opt_ab", 31744, 0) <= 0) {
            return;
        }
        LiveOuterService.LLLLLLIL().LLJJL(new C917670ZsY("ad_shop"));
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void download3DMap() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin, "getService(...)");
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin.needUpgradePlugin("com.bytedance.aweme.map.plugin")) {
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZIZ = "com.bytedance.aweme.map.plugin";
            c2219431Bn0.LIZJ = true;
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0jtC
                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str, boolean z) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str, boolean z, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                    C789140Uqj.LIZ(this, str, z, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str, boolean z) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                    C789140Uqj.LIZIZ(this, str, z);
                }
            };
            C2219421Bmz c2219421BmzLIZ = c2219431Bn0.LIZ();
            Intrinsics.checkNotNullExpressionValue(c2219421BmzLIZ, "build(...)");
            iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219421BmzLIZ);
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Boolean getCurrentLivePlayerMute() {
        if (C372501Qa.LIZIZ.LIZ()) {
            ILiveOuterService iLiveOuterServiceLJI = CommerceMainServiceUtil.LIZ().LJI();
            if (iLiveOuterServiceLJI == null) {
                return null;
            }
            return iLiveOuterServiceLJI.isCurrentLivePlayerMute();
        }
        ILive iLiveLIZIZ = CommerceMainServiceUtil.LIZ().LIZIZ();
        if (iLiveLIZIZ == null) {
            return null;
        }
        return iLiveLIZIZ.isCurrentLivePlayerMute();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final List<IECBridgeMethod> getHostJsb() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECBaseBridgeMethod[]{new ECBaseBridgeMethod() { // from class: X.0hb1
            public final String a = "ecFeelGoodTriggerEvent";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                String curUserId;
                String nickname;
                Map<String, String> mapEmptyMap;
                User curUser;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                FeelGoodServiceImpl.LIZIZ().LIZ();
                String strOptString = params.optString("appKey");
                String strOptString2 = params.optString("eventID");
                C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
                String serverDeviceId = TeaAgent.getServerDeviceId();
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                } else {
                    curUserId = null;
                }
                IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                if (iAccountUserServiceUserService2 == null || (curUser = iAccountUserServiceUserService2.getCurUser()) == null || (nickname = curUser.getNickname()) == null) {
                    nickname = "";
                }
                c1214360hb5.LIZIZ = new C1214390hb8(strOptString, serverDeviceId, curUserId, nickname, String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("extraUserInfo");
                if (jSONObjectOptJSONObject == null || (mapEmptyMap = C03DA.LIZIZ(jSONObjectOptJSONObject)) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                c1214360hb5.LIZJ(strOptString2, mapEmptyMap, new InterfaceC1214540hbN() { // from class: X.0hbG
                    @Override // X.InterfaceC1214540hbN
                    public final void onFail() {
                        iReturn.onFailed(0, "网络请求出错");
                    }

                    @Override // X.InterfaceC1214540hbN
                    public final void LIZ(C1214500hbJ entity) {
                        List<String> list;
                        List<String> list2;
                        HashMap<String, JSONObject> map;
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        C1214490hbI c1214490hbI = entity.LIZJ;
                        Boolean boolValueOf = null;
                        if (c1214490hbI != null) {
                            list = c1214490hbI.LIZ;
                            list2 = c1214490hbI.LIZIZ;
                            map = c1214490hbI.LIZJ;
                            boolValueOf = Boolean.valueOf(c1214490hbI.LIZLLL);
                        } else {
                            list = null;
                            list2 = null;
                            map = null;
                        }
                        iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), new C03Y0(entity.LIZ, entity.LIZIZ, new C03BH(list, list2, map, boolValueOf))));
                    }
                });
            }
        }, new ECBaseBridgeMethod() { // from class: X.0haz
            public final String a = "ecShowFeelGood";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                String curUserId;
                String nickname;
                User curUser;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                FeelGoodServiceImpl.LIZIZ().LIZ();
                String strOptString = params.optString("appKey");
                String strOptString2 = params.optString("eventID");
                C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
                String serverDeviceId = TeaAgent.getServerDeviceId();
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                } else {
                    curUserId = null;
                }
                IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                if (iAccountUserServiceUserService2 == null || (curUser = iAccountUserServiceUserService2.getCurUser()) == null || (nickname = curUser.getNickname()) == null) {
                    nickname = "";
                }
                c1214360hb5.LIZIZ = new C1214390hb8(strOptString, serverDeviceId, curUserId, nickname, String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
                if (getContext() == null) {
                    return;
                }
                C1196760h8h c1196760h8h = new C1196760h8h(getContext(), params.optBoolean("needLoading"));
                if (!Intrinsics.areEqual(params.optString("bgColor"), "")) {
                    c1196760h8h.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(params.optString("bgColor"));
                }
                c1214360hb5.LJ(strOptString2, c1196760h8h, new InterfaceC1214530hbM() { // from class: X.0hbH
                    @Override // X.InterfaceC1214530hbM
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZLLL(boolean z) {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LJ(int i, String str) {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i, String str) {
                        List<String> list;
                        List<String> list2;
                        HashMap<String, JSONObject> map;
                        if (z) {
                            if (c1214500hbJ != null) {
                                C1214490hbI c1214490hbI = c1214500hbJ.LIZJ;
                                Boolean boolValueOf = null;
                                if (c1214490hbI != null) {
                                    list = c1214490hbI.LIZ;
                                    list2 = c1214490hbI.LIZIZ;
                                    map = c1214490hbI.LIZJ;
                                    boolValueOf = Boolean.valueOf(c1214490hbI.LIZLLL);
                                } else {
                                    list = null;
                                    list2 = null;
                                    map = null;
                                }
                                iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), new C03Y0(c1214500hbJ.LIZ, c1214500hbJ.LIZIZ, new C03BH(list, list2, map, boolValueOf))));
                                return;
                            }
                            iReturn.onFailed(0, "entity is null");
                            return;
                        }
                        iReturn.onFailed(i, str);
                    }
                });
            }
        }, new ECShoppingGuideQueryDataMethod(), new ECAIGuideRequestBridgeMethod()});
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getOrderSchema() {
        /*
            r6 = this;
            java.lang.String r5 = ""
            X.01Z8 r0 = X.C01Z8.LIZIZ     // Catch: java.lang.Exception -> L1e
            com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy r0 = r0.LIZ     // Catch: java.lang.Exception -> L1e
            com.ss.android.ugc.aweme.global.config.settings.pojo.DouyinOrderSetting r0 = r0.getDouyinOrder()     // Catch: java.lang.Exception -> L1e
            java.lang.String r1 = r0.getSchema()     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto L17
            int r0 = r1.length()     // Catch: java.lang.Exception -> L1e
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 != 0) goto L1d
            return r1
        L1d:
            return r5
        L1e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.hos1.EShoppingHostService"
            java.lang.String r0 = "getOrderSchema"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.EShoppingHostService.getOrderSchema():java.lang.String");
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Boolean hasLivePlayingMute() {
        if (C372501Qa.LIZIZ.LIZ()) {
            ILiveOuterService iLiveOuterServiceLJI = CommerceMainServiceUtil.LIZ().LJI();
            if (iLiveOuterServiceLJI == null) {
                return null;
            }
            return iLiveOuterServiceLJI.hasLivePlayingMute();
        }
        ILive iLiveLIZIZ = CommerceMainServiceUtil.LIZ().LIZIZ();
        if (iLiveLIZIZ == null) {
            return null;
        }
        return iLiveLIZIZ.hasLivePlayingMute();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onConvertPagePause(int i) {
        C787810Uoa.LIZ(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onConvertPageResume(int i) {
        C787810Uoa.LIZIZ(i);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getSearchId(String str) {
        return C1028660clZ.LIZ(str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onEnterConvertPage(int i) {
        C787810Uoa.LIZJ(i, ConvertPageType.GOODS_DETAIL_PAGE);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onLeaveConvertPage(int i) {
        C787810Uoa.LJ(i, ConvertPageType.GOODS_DETAIL_PAGE);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void deliverDismiss(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        DeliveryEventApi deliveryEventApiLIZ = DeliveryEventServiceImpl.LIZ();
        if (deliveryEventApiLIZ != null) {
            deliveryEventApiLIZ.onDismiss(sessionId);
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void deliverShow(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        DeliveryEventApi deliveryEventApiLIZ = DeliveryEventServiceImpl.LIZ();
        if (deliveryEventApiLIZ != null) {
            deliveryEventApiLIZ.onShow(sessionId);
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Map<String, Object> getSettings(List<String> list) {
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).getSettings(list);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void setViewNoZoom(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewNoZoom.noZoom(view);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JSONObject coverSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
        if (iSearchService != null) {
            return iSearchService.coverSearchHistoryData(params);
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final boolean getFullProductFlowFragmentIsResume(Fragment fragment) {
        C1679160tgl c1679160tgl;
        if (fragment instanceof C1679160tgl) {
            c1679160tgl = (C1679160tgl) fragment;
        } else {
            c1679160tgl = null;
        }
        if (c1679160tgl == null || !c1679160tgl.z) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final ECAdInfo getLatestRecommendFeedAdInfo(String str) {
        if (str == null) {
            C0O4D.LIZ.getClass();
        } else {
            C0O4D.LIZ.getClass();
            if (!TextUtils.isEmpty(str)) {
                TextUtils.equals(null, str);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final int getNetErrorCode(Throwable th) {
        if (th instanceof CronetIOException) {
            return ((CronetIOException) th).getStatusCode();
        }
        if (th instanceof HttpResponseException) {
            return ((HttpResponseException) th).getStatusCode();
        }
        return 0;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final JSONObject getSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
        if (iSearchService != null) {
            return iSearchService.getSearchHistoryData(params);
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void scheduleOnBootFinish(final Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Lego lego = Lego.INSTANCE;
        if (lego.isBootFinish()) {
            action.run();
            return;
        }
        Lego.Transaction transaction = lego.transaction();
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.EShoppingHostService.scheduleOnBootFinish.1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoTask.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoTask.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return LegoTask.CC.$default$getResourceType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoTask.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ int getState() {
                return LegoTask.CC.$default$getState(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ boolean serialExecute() {
                return LegoTask.CC.$default$serialExecute(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                action.run();
            }
        });
        transaction.commit();
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getOHRHandResult(String str) {
        InterfaceC595170NFw interfaceC595170NFwLIZJ;
        Integer numValueOf;
        if (str == null) {
            return "unknown";
        }
        switch (str.hashCode()) {
            case -1925790184:
                if (!str.equals("session_preferred")) {
                    return "unknown";
                }
                interfaceC595170NFwLIZJ = C1212510hY6.LIZ.LIZJ(true);
                break;
            case -1164565767:
                if (!str.equals("most_used")) {
                    return "unknown";
                }
                interfaceC595170NFwLIZJ = C1212510hY6.LIZ.mostUsedHand(true);
                break;
            case 254408752:
                if (!str.equals("last_predict")) {
                    return "unknown";
                }
                interfaceC595170NFwLIZJ = C1212510hY6.LIZ.LIZ();
                break;
            case 559346804:
                if (!str.equals("recently_used")) {
                    return "unknown";
                }
                interfaceC595170NFwLIZJ = C1212510hY6.LIZ.getRecentlyUsedHand();
                break;
            default:
                return "unknown";
        }
        if (interfaceC595170NFwLIZJ == null || (numValueOf = Integer.valueOf(interfaceC595170NFwLIZJ.LIZ())) == null) {
            return "unknown";
        }
        if (numValueOf.intValue() == 1) {
            return "left";
        }
        if (numValueOf.intValue() != 2) {
            return "unknown";
        }
        return "right";
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void setSearchSimilarProductSettings(Context context, boolean z) {
        C1027220cjF.LIZIZ().setSearchSimilarProductSettings(context, z);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void notifyMallPageVisibilityChanged(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1027220cjF.LIZIZ().notifyMallPageVisibilityChange(activity, z);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void postAdAlogEvent(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C502780Jgv.LIZ.onLogAdEvent(tag, str);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void reportDeliveryTti(String sessionId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        DeliveryEventApi deliveryEventApiLIZ = DeliveryEventServiceImpl.LIZ();
        if (deliveryEventApiLIZ != null) {
            deliveryEventApiLIZ.reportDeliveryTti(sessionId, map);
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final Fragment getFullProductFlowFragment(Fragment fragment, Object callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IProductFlowCallback callback2 = (IProductFlowCallback) callback;
        Intrinsics.checkNotNullParameter(callback2, "callback");
        C1679160tgl c1679160tgl = new C1679160tgl();
        c1679160tgl.C = callback2;
        c1679160tgl.D = fragment;
        return c1679160tgl;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void setViewGroupNoZoom(ViewGroup view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        NoZoomStrategy noZoomStrategy = NoZoomStrategy.values()[i];
        Intrinsics.checkNotNullParameter(noZoomStrategy, "noZoomStrategy");
        ViewZoomApiKt.LIZIZ(view, noZoomStrategy);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void onPageSuccess(String str, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1565020qif.LIZIZ(str, RouterType.PRODUCT_DETAIL, MapsKt__MapsKt.hashMapOf(TuplesKt.to("custom_page_open_duration", Long.valueOf(data.optLong("duration")))));
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String prefetchMallGul(String schema, String pageName) {
        ECMallSaasPrefetchService eCMallSaasPrefetchServiceLIZIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
        if (iECMallFeedServiceLIZJ != null && (eCMallSaasPrefetchServiceLIZIZ = iECMallFeedServiceLIZJ.LIZIZ()) != null) {
            return eCMallSaasPrefetchServiceLIZIZ.LIZLLL(schema, new C587720Mud(pageName));
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final String getMallOpenSchema(Context context, String schema) {
        String str;
        Object obj;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandlerLIZIZ = C0NGB.LIZIZ(context, schema);
        if (C0OEE.LIZ()) {
            str = "homepage_bottom_tab";
        } else {
            str = "homepage_top_tab";
        }
        String str2 = null;
        if (mallPopupPageStraightOutHandlerLIZIZ != null && (map = mallPopupPageStraightOutHandlerLIZIZ.LIZIZ) != null) {
            obj = map.get("enter_from");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (mallPopupPageStraightOutHandlerLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('.');
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            mallPopupPageStraightOutHandlerLIZIZ.LIZLLL = strRelease;
            mallPopupPageStraightOutHandlerLIZIZ.LJ = "xtab_homepage";
            String strLJI = mallPopupPageStraightOutHandlerLIZIZ.LJI();
            if (strLJI != null) {
                return strLJI;
            }
        }
        return "";
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void openPayLaterLynxDialog(Context context, String str, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).openPayLaterLynxDialog(context, str, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void showVerifyDialog(Activity activity, String riskInfo, final IECBdTuringCallback iECBdTuringCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        C825810WKy c825810WKy = new C825810WKy() { // from class: X.1Fnu
            @Override // X.C825810WKy
            public final void onResult(boolean z, int i) {
                super.onResult(z, i);
                if (z) {
                    IECBdTuringCallback iECBdTuringCallback2 = iECBdTuringCallback;
                    if (iECBdTuringCallback2 != null) {
                        iECBdTuringCallback2.onSuccess();
                    }
                } else {
                    IECBdTuringCallback iECBdTuringCallback3 = iECBdTuringCallback;
                    if (iECBdTuringCallback3 != null) {
                        iECBdTuringCallback3.onError(Integer.valueOf(i), null);
                    }
                }
                IECBdTuringCallback iECBdTuringCallback4 = iECBdTuringCallback;
                if (iECBdTuringCallback4 != null) {
                    iECBdTuringCallback4.onClose();
                }
            }
        };
        ISecApi iSecApiLIZ = SecApiImpl.LIZ();
        if (iSecApiLIZ != null) {
            iSecApiLIZ.popCaptchaV2(activity, riskInfo, c825810WKy);
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String filePath, String extra, String screenShotWithQr) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(screenShotWithQr, "screenShotWithQr");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.productDetailShotFilePathNotify(fragmentActivity, filePath, extra, screenShotWithQr);
        }
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void tryInstallShoppingFakeIcon(String key, int i, Object obj, Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (MarketingFakeIconService.LIZIZ() == null) {
            if (function3 != null) {
                function3.invoke(-3, "IMarketingFakeIconService not registered", null);
                return;
            }
            return;
        }
        MarketingFakeIconService.LIZIZ().tryInstallShoppingFakeIcon(key, i, obj, function3);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void uploadOrderShowInfo(String itemId, String str, String str2, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        OrderShowInfoUploadApi.LIZ.getClass();
        C1384400m1L.LIZ(itemId, str, str2, function0, function1);
    }

    @Override // com.bytedance.android.shopping.api.host.IEShoppingHostService
    public final void postAdEvent(String tag, String label, String str, String creative_id, String str2, Map<String, ? extends Object> map, String str3, String str4) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creative_id, "creative_id");
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, label, creative_id, str2, str3, str4);
        c19818112ZcLIZ.LIZ(map);
        c19818112ZcLIZ.LIZLLL(str, "refer");
        c19818112ZcLIZ.LJIIIZ();
        C502780Jgv.LIZ.onSendAdEvent(creative_id, label);
    }
}
