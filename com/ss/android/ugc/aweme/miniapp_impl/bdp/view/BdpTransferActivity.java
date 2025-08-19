package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import X.C0LKR;
import X.C0VMG;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C895903Vi;
import Y.AConsumerS107S0100000_20;
import Y.ARunnableS87S0300000_35;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class BdpTransferActivity extends FragmentActivity {
    public static final AtomicInteger e = new AtomicInteger(0);
    public int a;
    public boolean b = true;
    public final a c = new a();
    public final b d = new b();

    /* loaded from: classes43.dex */
    public class a implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            BdpLogger.i("BdpTransferActivity", "AutoFinishRunnable");
            if (!BdpTransferActivity.this.isFinishing()) {
                BdpTransferActivity.this.finish();
            }
        }

        public a() {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.a == 11) {
            TTCJPayUtils.getInstance().setObserver(null);
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.v.bdp28", "com_ss_android_ugc_aweme_miniapp_impl_bdp_view_BdpTransferActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.bd.v.bdp28", "com_ss_android_ugc_aweme_miniapp_impl_bdp_view_BdpTransferActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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
        int i = this.a;
        if (i == 9) {
            Intent intent = new Intent();
            AtomicInteger atomicInteger = e;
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
            return;
        }
        if (i != 12) {
            return;
        }
        finish();
    }

    @Subscribe
    public void onEvent(C895903Vi c895903Vi) {
        if (c895903Vi != null && TextUtils.equals(c895903Vi.LIZ, "notification") && TextUtils.equals((CharSequence) c895903Vi.LIZIZ.opt("eventName"), "poi_comment_page_back")) {
            e.incrementAndGet();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("proxy_type", 0);
        this.a = intExtra;
        if (intExtra == 0) {
            IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
            if (iAccountServiceLIZLLL != null && iAccountServiceLIZLLL.bindService() != null) {
                ((C0VMG) iAccountServiceLIZLLL.bindService()).LIZIZ(this, "applet_authorize", null, new j(this));
            }
        } else if (intExtra == 1) {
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
                AConsumerS107S0100000_20 aConsumerS107S0100000_20 = new AConsumerS107S0100000_20(this, 41);
                ClientKey clientKey = ClientKey.MicroApp;
                if (stringExtra == null) {
                    stringExtra = "";
                }
                ImService_extension.addGroupConfirmDialog(iIMService, this, 8, json, map2, bundle2, aConsumerS107S0100000_20, new OfgAppIdToken(clientKey, stringExtra));
            } catch (OfgException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.v.bdp28", "jocha3grpro3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e2);
            }
        } else if (intExtra == 3) {
            try {
                String stringExtra2 = getIntent().getStringExtra("appId");
                UserService_extension.showLogin(this, "miniapp", "click_mp", null, new l(this, stringExtra2), new OfgAppIdToken(ClientKey.MicroApp, stringExtra2));
            } catch (OfgException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.bd.v.bdp28", "logpro3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e3);
                Intent intent = new Intent();
                intent.putExtra(BgAudioManagerClient.API_CALLBACK_ERRMSG, "permission denied");
                setResult(2, intent);
                finish();
            }
        } else if (intExtra == 2) {
            String stringExtra3 = getIntent().getStringExtra("schema");
            if (!TextUtils.isEmpty(stringExtra3)) {
                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                routerOpenConfig.setUiLifecycleListener(new m(this));
                BulletSdk.INSTANCE.open(this, Uri.parse(stringExtra3), routerOpenConfig, "default_bid");
            }
        } else if (intExtra == 9) {
            EventBusWrapper.register(this);
            try {
                RouterService_extension.open(SmartRouter.buildRoute(this, getIntent().getStringExtra("schema")), 1, new OnActivityResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.g
                    @Override // com.bytedance.router.OnActivityResultCallback
                    public final void onActivityResult(int i, int i2, Intent intent2) {
                    }
                }, new OfgAppIdToken(ClientKey.MicroApp, getIntent().getStringExtra("appId")));
            } catch (OfgException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.min.bd.v.bdp28", "ratawordpro3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rateAwemeOrderProxy:RouterService#open occurred ofg exception! err=");
                sb.append(e4);
                BdpLogger.i("BdpTransferActivity", StringBuilderCache.release(sb));
            }
        } else if (intExtra == 10) {
            String stringExtra4 = getIntent().getStringExtra("conversationId");
            IIMService iIMService2 = IMProxy.get();
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
            businessExtra.setEnterFromEnum(25);
            IExternalConversationService conversationService = iIMService2.getConversationService();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = stringExtra4;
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
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(attributes);
            }
            Intent intent2 = getIntent();
            String stringExtra5 = intent2.getStringExtra("sdkInfo");
            int intExtra2 = intent2.getIntExtra("service", 0);
            String stringExtra6 = intent2.getStringExtra("subway");
            String stringExtra7 = intent2.getStringExtra("ext");
            String stringExtra8 = intent2.getStringExtra("referer");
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
            tTCJPayUtils.setObserver(this.d);
            tTCJPayUtils.pay(stringExtra5, intExtra2, stringExtra6, stringExtra8, stringExtra7, new n(this));
        } else if (intExtra == 12) {
            Intent intent3 = getIntent();
            String stringExtra9 = intent3.getStringExtra("eventName");
            String stringExtra10 = intent3.getStringExtra("containerId");
            String stringExtra11 = intent3.getStringExtra("eventParams");
            if (!TextUtils.isEmpty(stringExtra10)) {
                ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).setContainerIdContext(stringExtra10, this);
            }
            try {
                ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).sendLynxEvent(Boolean.FALSE, this, stringExtra9, stringExtra10, new JSONObject(stringExtra11), new LynxModalCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.c
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
                    public final void onResponse(Integer num, String str) {
                    }
                });
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.min.bd.v.bdp28", "donot12", "java/lang/Exception", ProfileManager.VERSION);
            }
            JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_payment_config");
            int iOptInt = 3000;
            if (miniAppSettings != null) {
                iOptInt = miniAppSettings.optInt("bdp_lxmodal_payment_timeout2", 3000);
            }
            BdpPool.postMain(iOptInt, this.c);
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
    }

    /* loaded from: classes14.dex */
    public class b implements TTCJPayObserver {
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
            Map<String, String> map2 = map;
            if (str != null) {
                if (map2 == null) {
                    map2 = new HashMap<>();
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map2, "com.ss.android.ugc.aweme.miniapp_impl.bdp.view.BdpTransferActivity", "com.ss.android.ugc.aweme.miniapp_impl.bdp.view.BdpTransferActivity$2", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void W3(Activity activity, Intent intent, int i, BdpActivityResultRequest.Callback callback) {
        intent.setClass(activity, BdpTransferActivity.class);
        intent.putExtra("proxy_type", i);
        BdpPool.postMain(new ARunnableS87S0300000_35(new BdpActivityResultRequest(activity), intent, callback, 3));
    }

    public static void doNothing(Activity activity, String str, String str2, JSONObject jSONObject) {
        Intent intent = new Intent();
        intent.setFlags(536870912);
        intent.putExtra("eventName", str);
        intent.putExtra("containerId", str2);
        intent.putExtra("eventParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        W3(activity, intent, 12, new e());
    }
}
