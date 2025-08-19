package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view;

import X.C0LKR;
import X.C0VMG;
import X.C0WOG;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2250801CwV;
import X.C496700JTd;
import X.C543870LEo;
import X.C895903Vi;
import Y.AConsumerS135S0100000_48;
import Y.ARunnableS18S2100000_48;
import Y.ARunnableS87S0300000_35;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.UserInfoFlavor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.GroupInviteDialogCloseEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class BdpTransferActivity extends FragmentActivity {
    public static final AtomicInteger g = new AtomicInteger(0);
    public int a;
    public Map<String, String> c;
    public C496700JTd d;
    public FrameLayout e;
    public boolean b = true;
    public final C0WOG f = new TTCJPayObserver() { // from class: X.0WOG
        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public final void onMonitor(String str, int i, JSONObject jSONObject) {
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public final void onPayCallback(TTCJPayResult tTCJPayResult) {
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public final void onWebViewInit(WeakReference<WebView> weakReference) {
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public void onEvent(String str, Map<String, String> map) {
            if (str != null) {
                if (map != null) {
                    ((HashMap) this.LIZ.c).putAll(map);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, this.LIZ.c, "com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity", "com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish at ");
        sb.append(System.currentTimeMillis());
        BdpLogger.i("BdpTransferActivity", StringBuilderCache.release(sb));
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.bd.v.bdp28", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_BdpTransferActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min3.me.bd.v.bdp28", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_BdpTransferActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy at ");
        sb.append(System.currentTimeMillis());
        BdpLogger.i("BdpTransferActivity", StringBuilderCache.release(sb));
        if (this.a == 11) {
            TTCJPayUtils.getInstance().setObserver(null);
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        boolean z;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.b) {
            this.b = false;
            return;
        }
        if (this.a != 9) {
            return;
        }
        Intent intent = new Intent();
        AtomicInteger atomicInteger = g;
        synchronized (atomicInteger) {
            if (atomicInteger.get() > 0) {
                atomicInteger.getAndDecrement();
                z = true;
            } else {
                z = false;
            }
        }
        intent.putExtra("isFinished", z);
        setResult(0, intent);
        EventBusWrapper.unregister(this);
        finish();
    }

    @Subscribe
    public void onEvent(GroupInviteDialogCloseEvent groupInviteDialogCloseEvent) {
        BdpLogger.i("BdpTransferActivity", "GroupInviteDialogCloseEvent finish activity");
        finish();
    }

    @Subscribe
    public void onEvent(C895903Vi c895903Vi) {
        if (c895903Vi != null && TextUtils.equals(c895903Vi.LIZ, "notification") && TextUtils.equals((CharSequence) c895903Vi.LIZIZ.opt("eventName"), "poi_comment_page_back")) {
            g.incrementAndGet();
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (getClass().getSimpleName().equals("LivePlayActivity") || getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.v.bdp28", "INVOKESPECIAL_com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_BdpTransferActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        BdpLogger.i("BdpTransferActivity", "onConfigurationChanged");
        C496700JTd c496700JTd = this.d;
        if (c496700JTd != null && configuration.orientation == 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.e, c496700JTd);
            this.d = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 3846);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 512, 512);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 134217728);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
        FrameLayout frameLayout = new FrameLayout(this);
        this.e = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.e);
        int intExtra = getIntent().getIntExtra("proxy_type", 0);
        this.a = intExtra;
        if (intExtra == 0) {
            IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
            if (iAccountServiceLIZLLL != null && iAccountServiceLIZLLL.bindService() != null) {
                ((C0VMG) iAccountServiceLIZLLL.bindService()).LIZIZ(this, "applet_authorize", null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.1CwS
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) {
                        if (i == 7) {
                            if (i2 == 1) {
                                this.a.setResult(0);
                            } else {
                                this.a.setResult(2);
                            }
                        }
                        this.a.finish();
                    }
                });
            }
        } else {
            String str = "";
            if (intExtra == 1) {
                String stringExtra = getIntent().getStringExtra("appId");
                HashMap map = new HashMap();
                map.put("entity_id", stringExtra);
                HashMap map2 = new HashMap();
                map2.put("mp_id", stringExtra);
                Bundle bundle2 = new Bundle();
                bundle2.putString("reflowtime", getIntent().getStringExtra("enterFrom"));
                try {
                    IIMService iIMService = IMProxy.get();
                    String json = GsonUtil.toJson(map);
                    AConsumerS135S0100000_48 aConsumerS135S0100000_48 = new AConsumerS135S0100000_48(this, 52);
                    ClientKey clientKey = ClientKey.MicroApp;
                    if (stringExtra != null) {
                        str = stringExtra;
                    }
                    ImService_extension.addGroupConfirmDialog(iIMService, this, 8, json, map2, bundle2, aConsumerS135S0100000_48, new OfgAppIdToken(clientKey, str));
                } catch (OfgException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.v.bdp28", "jocha3grpro3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            } else if (intExtra == 3) {
                try {
                    final String stringExtra2 = getIntent().getStringExtra("appId");
                    UserService_extension.showLogin(this, "miniapp", "click_mp", null, new AccountProxyService.OnLoginCallback() { // from class: X.1CwX
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            Intent intent = new Intent();
                            intent.putExtra("data", UserInfoFlavor.toBundle(((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(stringExtra2)));
                            this.b.setResult(0, intent);
                            this.b.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultCancelled(Bundle bundle3) {
                            this.b.setResult(1);
                            this.b.finish();
                        }
                    }, new OfgAppIdToken(ClientKey.MicroApp, stringExtra2));
                } catch (OfgException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.bd.v.bdp28", "logpro3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e2);
                    Intent intent = new Intent();
                    intent.putExtra(BgAudioManagerClient.API_CALLBACK_ERRMSG, "permission denied");
                    setResult(2, intent);
                    finish();
                }
            } else if (intExtra == 2) {
                if (getResources().getConfiguration().orientation == 2) {
                    ActivityUtil.setFullScreen(this);
                    if (Build.VERSION.SDK_INT >= 28) {
                        WindowManager.LayoutParams attributes = getWindow().getAttributes();
                        attributes.layoutInDisplayCutoutMode = 1;
                        getWindow().setAttributes(attributes);
                    }
                }
                String stringExtra3 = getIntent().getStringExtra("schema");
                String stringExtra4 = getIntent().getStringExtra("appId");
                if (getIntent().getBooleanExtra("openInPost", false)) {
                    BdpPool.runOnMain(new ARunnableS18S2100000_48(this, stringExtra3, stringExtra4, 1));
                } else {
                    W3(stringExtra3, stringExtra4);
                }
            } else if (intExtra == 9) {
                EventBusWrapper.register(this);
                try {
                    RouterService_extension.open(SmartRouter.buildRoute(this, getIntent().getStringExtra("schema")), 1, new OnActivityResultCallback() { // from class: X.1CwT
                        @Override // com.bytedance.router.OnActivityResultCallback
                        public final void onActivityResult(int i, int i2, Intent intent2) {
                        }
                    }, new OfgAppIdToken(ClientKey.MicroApp, getIntent().getStringExtra("appId")));
                } catch (OfgException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min3.me.bd.v.bdp28", "ratawordpro3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rateAwemeOrderProxy:RouterService#open occurred ofg exception! err=");
                    sb.append(e3);
                    BdpLogger.i("BdpTransferActivity", StringBuilderCache.release(sb));
                }
            } else if (intExtra == 10) {
                String stringExtra5 = getIntent().getStringExtra("conversationId");
                IIMService iIMService2 = IMProxy.get();
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
                businessExtra.setEnterFromEnum(25);
                IExternalConversationService conversationService = iIMService2.getConversationService();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                c0lkr.LIZLLL = stringExtra5;
                c0lkr.LJIIIIZZ = businessExtra;
                conversationService.LJIILL(this, c0lkr.LIZ(), null);
                finish();
            } else if (intExtra == 11) {
                getWindow().setSoftInputMode(3);
                int i = Build.VERSION.SDK_INT;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
                getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 9216);
                if (i >= 28) {
                    WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
                    attributes2.layoutInDisplayCutoutMode = 1;
                    getWindow().setAttributes(attributes2);
                }
                Intent intent2 = getIntent();
                String stringExtra6 = intent2.getStringExtra("sdkInfo");
                int intExtra2 = intent2.getIntExtra("service", 0);
                String stringExtra7 = intent2.getStringExtra("subway");
                String stringExtra8 = intent2.getStringExtra("ext");
                String stringExtra9 = intent2.getStringExtra("referer");
                String stringExtra10 = intent2.getStringExtra("event_ext");
                this.c = new HashMap();
                if (!TextUtils.isEmpty(stringExtra10)) {
                    try {
                        JSONObject jSONObject = new JSONObject(stringExtra10);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            ((HashMap) this.c).put(next, String.valueOf(jSONObject.opt(next)));
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.min3.me.bd.v.bdp28", "requestLynxPayment", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BdpTransferActivity", "parse event ext error", e4);
                    }
                }
                intent2.getBooleanExtra("isMiniAppProcess", true);
                TTCJPayUtils tTCJPayUtils = TTCJPayUtils.getInstance();
                tTCJPayUtils.setContext(this);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                tTCJPayUtils.setAid(String.valueOf(appContextManager.getAppId()));
                tTCJPayUtils.setDid(DeviceRegisterManager.getDeviceId());
                HashMap map3 = new HashMap();
                map3.put("channel", appContextManager.getChannel());
                map3.put("iid", DeviceRegisterManager.getInstallId());
                tTCJPayUtils.setRiskInfoParams(map3);
                tTCJPayUtils.setObserver(this.f);
                tTCJPayUtils.pay(stringExtra6, intExtra2, stringExtra7, stringExtra9, stringExtra8, new IH5PayCallback() { // from class: X.12fj
                    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
                    public final void onResult(int i2, String str2) {
                        Intent intent3 = new Intent();
                        intent3.putExtra("code", i2);
                        intent3.putExtra("msg", str2);
                        this.LIZ.setResult(0, intent3);
                        TTCJPayUtils.getInstance().closeSDK();
                        this.LIZ.finish();
                    }
                });
            } else if (intExtra == 12) {
                String stringExtra11 = getIntent().getStringExtra("schema");
                String stringExtra12 = getIntent().getStringExtra("appId");
                if (!TextUtils.isEmpty(stringExtra11)) {
                    EventCenter.registerJsEventSubscriber("waitDouPayStatus", new JsEventSubscriber() { // from class: X.1CwR
                        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                        public void onReceiveJsEvent(Js2NativeEvent js2NativeEvent) {
                            BdpLogger.i("BdpTransferActivity", "pay finish, destroy activity");
                            EventCenter.unregisterJsEventSubscriber("waitDouPayStatus", this);
                            this.a.finish();
                        }
                    });
                    try {
                        String queryParameter = Uri.parse(stringExtra11).getQueryParameter("container_event_extra_id");
                        if (queryParameter != null) {
                            ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(stringExtra12, queryParameter, "mg_android_bdp_transfer_activity_oncreate", System.currentTimeMillis());
                        }
                        RouterService_extension.open(SmartRouter.buildRoute(this, stringExtra11.replace("sslocal", "aweme")), new OfgAppIdToken(ClientKey.MicroApp, ""));
                    } catch (OfgException e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.min3.me.bd.v.bdp28", "openWebcastCoinPayViewProxy", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                        BdpLogger.e("BdpTransferActivity", "open failed");
                        finish();
                    }
                }
            } else if (intExtra == 13) {
                String stringExtra13 = getIntent().getStringExtra("schema");
                if (!TextUtils.isEmpty(stringExtra13)) {
                    EventBusWrapper.register(this);
                    try {
                        RouterService_extension.open(SmartRouter.buildRoute(this, stringExtra13.replace("sslocal", "aweme")), new OfgAppIdToken(ClientKey.MicroApp, ""));
                    } catch (OfgException e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.min3.me.bd.v.bdp28", "openGroupInviteDialogProxy", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                        BdpLogger.e("BdpTransferActivity", "open failed");
                        finish();
                    }
                }
            } else if (intExtra == 15) {
                String stringExtra14 = getIntent().getStringExtra("appId");
                if (TextUtils.isEmpty(stringExtra14)) {
                    finish();
                } else {
                    String stringExtra15 = getIntent().getStringExtra("schema");
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(Constants.APP_ID, stringExtra14);
                        jSONObject2.put("schema", stringExtra15);
                        jSONObject2.put("in_game", true);
                        jSONObject2.put("is_landscape", getIntent().getBooleanExtra("isLandScape", false));
                        ((IOpenPlatformOuterService) ServiceManager.LJIIJ(IOpenPlatformOuterService.class)).openMiniGameAnchorPanel(this, jSONObject2);
                    } catch (JSONException e7) {
                        CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.min3.me.bd.v.bdp28", "openLiveAnchorPanelProxy", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                    }
                }
            }
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void W3(String str, final String str2) {
        final C2250801CwV c2250801CwV;
        if (str.contains("game_cashier")) {
            c2250801CwV = new C2250801CwV(this);
            EventCenter.registerJsEventSubscriber("changeOrientation", c2250801CwV);
        } else {
            c2250801CwV = null;
        }
        if (!TextUtils.isEmpty(str)) {
            final String queryParameter = Uri.parse(str).getQueryParameter("container_event_extra_id");
            if (queryParameter != null) {
                ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(str2, queryParameter, "mg_android_bdp_transfer_activity_oncreate", System.currentTimeMillis());
            }
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fdE
                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent iBulletUIComponent) {
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent iBulletUIComponent) {
                    BdpLogger.i("BdpTransferActivity", "onLynxViewClose");
                    JsEventSubscriber jsEventSubscriber = c2250801CwV;
                    if (jsEventSubscriber != null) {
                        EventCenter.unregisterJsEventSubscriber("changeOrientation", jsEventSubscriber);
                    }
                    this.d.finish();
                    EventCenter.enqueueEvent(new Event("onLynxViewPopupClose", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject())));
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent iBulletUIComponent) {
                    if (queryParameter != null) {
                        ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(str2, queryParameter, "mg_android_bullet_sdk_load_success", System.currentTimeMillis());
                    }
                    this.d.setResult(0);
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable th) {
                    BdpLogger.i("BdpTransferActivity", "onLynxViewClose");
                    JsEventSubscriber jsEventSubscriber = c2250801CwV;
                    if (jsEventSubscriber != null) {
                        EventCenter.unregisterJsEventSubscriber("changeOrientation", jsEventSubscriber);
                    }
                    Intent intent = new Intent();
                    intent.putExtra(BgAudioManagerClient.API_CALLBACK_ERRMSG, th.getMessage());
                    this.d.setResult(2, intent);
                    this.d.finish();
                    EventCenter.enqueueEvent(new Event("onLynxViewPopupClose", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject())));
                }
            });
            BulletSdk.INSTANCE.open(this, Uri.parse(str), routerOpenConfig, "default_bid");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(BgAudioManagerClient.API_CALLBACK_ERRMSG, "empty schema");
        setResult(2, intent);
    }

    public static void X3(Activity activity, Intent intent, int i, BdpActivityResultRequest.Callback callback) {
        intent.setClass(activity, BdpTransferActivity.class);
        intent.putExtra("proxy_type", i);
        BdpPool.postMain(new ARunnableS87S0300000_35(new BdpActivityResultRequest(activity), intent, callback, 4));
    }
}
