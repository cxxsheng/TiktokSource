package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router;

import X.C1HMO;
import X.C2359861HJd;
import X.C543870LEo;
import X.InterfaceC1270330j3M;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.model.BdpAddress;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressListActivity;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.qrcode.data.TargetFragment;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class a extends C1HMO {
    public BdpActivityResultRequest a;

    /* loaded from: classes40.dex */
    public class d extends C543870LEo {
        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onClose(IBulletUIComponent iBulletUIComponent) {
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean openWebBrowser(Context context, String str, boolean z) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean supportCustomerService() {
        return true;
    }

    public class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ BdpActivityResultRequest a;
        public final /* synthetic */ Intent b;
        public final /* synthetic */ BdpScanCodeCallback c;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.startForResult(this.b, new C0316a());
        }

        /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router.a$b$a, reason: collision with other inner class name */
        public class C0316a implements BdpActivityResultRequest.Callback {
            public C0316a() {
            }

            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                BdpScanCodeCallback bdpScanCodeCallback = b.this.c;
                if (bdpScanCodeCallback != null) {
                    if (i2 == -1) {
                        b.this.c.onSuccess(intent.getStringExtra("scan_code_result"), intent.getStringExtra("scan_code_type"));
                        return;
                    }
                    bdpScanCodeCallback.onFail("");
                }
            }
        }

        public b(BdpActivityResultRequest bdpActivityResultRequest, Intent intent, BdpScanCodeCallback bdpScanCodeCallback) {
            this.a = bdpActivityResultRequest;
            this.b = intent;
            this.c = bdpScanCodeCallback;
        }
    }

    public class c implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Intent a;
        public final /* synthetic */ BdpGetAddressCallback b;

        @Override // java.lang.Runnable
        public final void run() {
            a.this.a.startForResult(this.a, new C0317a());
        }

        /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router.a$c$a, reason: collision with other inner class name */
        public class C0317a implements BdpActivityResultRequest.Callback {
            public C0317a() {
            }

            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == 10002 && intent != null) {
                    AddressInfo addressInfo = (AddressInfo) intent.getSerializableExtra("ChooseAddressExtra");
                    if (addressInfo != null) {
                        BdpAddress bdpAddress = new BdpAddress();
                        bdpAddress.setUserName(addressInfo.getName());
                        bdpAddress.setTelNumber(addressInfo.getTelephone());
                        bdpAddress.setProvinceName(addressInfo.getProvince());
                        bdpAddress.setCityName(addressInfo.getCity());
                        bdpAddress.setCountyName(addressInfo.getDistrict());
                        bdpAddress.setDistrict(addressInfo.getDistrict());
                        bdpAddress.setDetailInfo(addressInfo.getAddress());
                        bdpAddress.setPostalCode(String.valueOf(addressInfo.getProvinceCode()));
                        bdpAddress.setCityCode(String.valueOf(addressInfo.getCityCode()));
                        bdpAddress.setDistrictCode(String.valueOf(addressInfo.getDistrictCode()));
                        BdpGetAddressCallback bdpGetAddressCallback = c.this.b;
                        if (bdpGetAddressCallback != null) {
                            bdpGetAddressCallback.onSuccess(bdpAddress);
                            return;
                        }
                        return;
                    }
                    BdpGetAddressCallback bdpGetAddressCallback2 = c.this.b;
                    if (bdpGetAddressCallback2 == null) {
                        return;
                    }
                    bdpGetAddressCallback2.onFail("no valid address");
                    return;
                }
                BdpGetAddressCallback bdpGetAddressCallback3 = c.this.b;
                if (bdpGetAddressCallback3 == null) {
                    return;
                }
                bdpGetAddressCallback3.onCancel();
            }
        }

        public c(Intent intent, BdpGetAddressCallback bdpGetAddressCallback) {
            this.a = intent;
            this.b = bdpGetAddressCallback;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router.a$a, reason: collision with other inner class name */
    /* loaded from: classes30.dex */
    public class RunnableC0315a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ JSONObject a;

        @Override // java.lang.Runnable
        public final void run() {
            ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).logEventV3("enter_personal_detail", this.a);
        }

        public RunnableC0315a(JSONObject jSONObject) {
            this.a = jSONObject;
        }
    }

    public class e implements InterfaceC1270330j3M {
        public final /* synthetic */ BdpOpenMarketCallback LIZ;

        public e(BdpOpenMarketCallback bdpOpenMarketCallback) {
            this.LIZ = bdpOpenMarketCallback;
        }

        @Override // X.InterfaceC1270330j3M
        public final void openMarketFail(String str) {
            this.LIZ.onFail(str);
        }

        @Override // X.InterfaceC1270330j3M
        public final void startActivity(Context context, Intent intent) {
            this.LIZ.startActivity(context, intent);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final void openChooseAddress(Activity activity, BdpGetAddressCallback bdpGetAddressCallback) {
        openChooseAddress(activity, "", bdpGetAddressCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean openCustomerService(Context context, String str) {
        jumpToWebView(context, str, "", false);
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final void jumpToBackupPage(Application application, String str) {
        if (str.contains("lynxview_popup")) {
            Intent intent = new Intent();
            if (application != null) {
                intent.setFlags(268435456);
                intent.setClass(application, BackupPageActivity.class);
                intent.putExtra("schema", str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
                return;
            }
            return;
        }
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setUiLifecycleListener(new d());
        BulletSdk.INSTANCE.open(application, Uri.parse(str), routerOpenConfig, "default_bid");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final void openScanCode(Activity activity, BdpScanCodeCallback bdpScanCodeCallback) {
        Intent intent = new Intent(activity, QrCodeScanImpl.LJIIL().LJFF());
        intent.putExtra("is_from_user_qr_code_card", false);
        intent.putExtra("is_kill_self_after_scan", true);
        intent.putExtra("target_fragment", TargetFragment.SCAN);
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new b(new BdpActivityResultRequest(activity), intent, bdpScanCodeCallback));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean openVideoView(Activity activity, String str) {
        SmartRouter.buildRoute(activity, new Uri.Builder().scheme("aweme").authority("detail").appendQueryParameter("id", str).build().toString()).open();
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean openSchema(Context context, String str) {
        try {
            RouterService_extension.open(SmartRouter.buildRoute(context, str), new OfgAppIdToken(ClientKey.MicroApp, ""));
            return true;
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.ro.bdp23", "opsc", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openSchema:RouterService#open occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BdpCustomRouterServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final void openMarket(Context context, String str, BdpOpenMarketCallback bdpOpenMarketCallback) {
        DeepLinkServiceImpl.LIZ().jumpMarketByZLink(context, str, new e(bdpOpenMarketCallback));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final void openChooseAddress(Activity activity, String str, BdpGetAddressCallback bdpGetAddressCallback) {
        if (bdpGetAddressCallback != null) {
            bdpGetAddressCallback.isSupport(true);
        }
        this.a = new BdpActivityResultRequest(activity);
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new c(new Intent(activity, (Class<?>) AddressListActivity.class), bdpGetAddressCallback));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean openSchema(Activity activity, String str, String str2) {
        if (OpenSchemaMiddleActivity.h.contains(Uri.parse(str).getHost())) {
            Intent intent = new Intent(activity, (Class<?>) OpenSchemaMiddleActivity.class);
            intent.putExtra("schema", str);
            intent.putExtra("appId", str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return true;
        }
        return C2359861HJd.LIZIZ(activity, str, str2);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final void jumpToWebView(Context context, String str, String str2, boolean z) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webview?url=");
        sb.append(Uri.encode(str));
        sb.append("&title=");
        sb.append(Uri.encode(str2));
        sb.append("&hide_bar=");
        if (z) {
            obj = ProfileManager.VERSION;
        } else {
            obj = 0;
        }
        sb.append(obj);
        try {
            RouterService_extension.open(SmartRouter.buildRoute(context, StringBuilderCache.release(sb)), new OfgAppIdToken(ClientKey.MicroGame, ""));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.ro.bdp23", "jutwev", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RouterService_extension open error:");
            sb2.append(MiniGameAppInfoUtil.getInstance().getAppId());
            BdpLogger.e("BdpCustomRouterServiceImpl", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService
    public final boolean openProfile(Activity activity, String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("to_user_id", str);
            jSONObject.put("enter_from", "mp_ranklist");
            BdpPool.execute(new RunnableC0315a(jSONObject));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.ro.bdp23", "oppro", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//user/profile");
        smartRouteBuildRoute.withParam("uid", str);
        smartRouteBuildRoute.withParam("sec_user_id", str2);
        smartRouteBuildRoute.withParam("enter_from", "mp_ranklist");
        smartRouteBuildRoute.withParam("enter_method", "follow_button");
        smartRouteBuildRoute.withParam("is_notify_miniapp_follow_status", false);
        smartRouteBuildRoute.withParam("is_have_intents", true);
        try {
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, str3));
            return true;
        } catch (OfgException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.bd.se.ro.bdp23", "oppro", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openProfile:RouterService#open occurred ofg exception! err=");
            sb.append(e3);
            BdpLogger.i("BdpCustomRouterServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
    }
}
