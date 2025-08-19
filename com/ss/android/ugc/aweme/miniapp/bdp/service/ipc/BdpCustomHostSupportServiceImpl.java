package com.ss.android.ugc.aweme.miniapp.bdp.service.ipc;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugLocalDataHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginType;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppLifeCycleManager;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.callback.CommonCallback;
import com.tt.miniapp.callback.OpenCallback;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS235S1100000_25;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class BdpCustomHostSupportServiceImpl extends BdpHostSupportServiceImpl {
    public static final Companion b = new Companion(0);
    public Disposable a;

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final boolean enableAnchorHandleRequire() {
        return true;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final boolean enableGetUserInfo() {
        return true;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void sendAuthorLiveCastingPageChanged(String str, String str2) {
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final boolean supportAwemeCamera() {
        return true;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final boolean supportOpenPlatformIMContainer() {
        return true;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void closeAnchorBaseActivity() {
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.closeAnchorBaseActivity();
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final String getNetCommonParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        INetWorkDepend netWorkDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getNetWorkDepend();
        if (netWorkDepend != null) {
            netWorkDepend.putCommonParams(map, true);
        }
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.ip.bdp34", "gnet1comp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void updateRecentlyUsedRecord(String str) {
        MiniAppUtils.updateMicroRecord(str);
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void uploadAlog(String str) {
        long j = 1000;
        long jCurrentTimeMillis = (System.currentTimeMillis() / j) - 10800;
        long jCurrentTimeMillis2 = System.currentTimeMillis() / j;
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.uploadAlogHandler(jCurrentTimeMillis, jCurrentTimeMillis2);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void loadMiniAppStartPlugin(BdpHostSupportService.PluginCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        PluginType pluginType = PluginType.START_UP;
        miniAppPluginSelector.getClass();
        MiniAppPluginSelector.LIZIZ(bizType, pluginType).LIZLLL(false, new ALambdaS909S0100000_25(callback, 145), new ALambdaS962S0100000_25(callback, 15), null);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final Pair<String, Boolean> checkHostPluginInstalled(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        b.getClass();
        if (Intrinsics.areEqual(pluginName, "map")) {
            Hive.INSTANCE.getClass();
            boolean zLIZJ = Hive.LIZJ("com.bytedance.aweme.map.plugin");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.bytedance.aweme.map.plugin");
            sb.append(" isInstall: ");
            sb.append(zLIZJ);
            BdpLogger.i("BdpCustomHostSupportServiceImpl", StringBuilderCache.release(sb));
            return new Pair<>("", Boolean.valueOf(zLIZJ));
        }
        return new Pair<>("wrong or disallow pluginName", Boolean.FALSE);
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void handleMiniAppToFavoriteMiniAppList(String str, int i) {
        IBaseLibDepend baseLibDepend;
        if (i != 0) {
            if (i == 1 && (baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend()) != null) {
                baseLibDepend.updateMiniAppFavoriteStatus(str, 2);
                return;
            }
            return;
        }
        IBaseLibDepend baseLibDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend2 == null) {
            return;
        }
        baseLibDepend2.updateMiniAppFavoriteStatus(str, 1);
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logMisc(String str, String str2) {
        try {
            IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
                if (str2 == null) {
                    return;
                }
                baseLibDepend.appLogMisc(hostApplication, str, new JSONObject(str2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.ip.bdp34", "lmis4", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final OpenCallback openCertificatePage(Context context, CommonCallback<Object> callback) {
        final Disposable disposableOpenCertificatePage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IOpenPlatformGameService openPlatformGameService = LiveOuterService.LLLLLLIL().getOpenPlatformGameService();
        if (openPlatformGameService != null) {
            disposableOpenCertificatePage = openPlatformGameService.openCertificatePage(context, new ALambdaS842S0100000_11(callback, (CommonCallback<Object>) 482));
        } else {
            disposableOpenCertificatePage = null;
        }
        return new OpenCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl.openCertificatePage.1
            @Override // com.tt.miniapp.callback.OpenCallback
            public final boolean isOpenSuccess() {
                return true;
            }

            @Override // com.tt.miniapp.callback.OpenCallback
            public final void disconnect() {
                Disposable disposable = disposableOpenCertificatePage;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        };
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void onMiniAppLifeCycleChange(String str, String str2) {
        if (str2 != null) {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("miniAppId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (Intrinsics.areEqual(str, "open")) {
                MiniAppLifeCycleManager.INSTANCE.setCurrentForegroundMiniAppId(strOptString);
                return;
            }
            if (!Intrinsics.areEqual(str, "close")) {
                return;
            }
            MiniAppLifeCycleManager miniAppLifeCycleManager = MiniAppLifeCycleManager.INSTANCE;
            if (TextUtils.equals(miniAppLifeCycleManager.getCurrentForegroundMiniAppId(), strOptString)) {
                miniAppLifeCycleManager.setCurrentForegroundMiniAppId(null);
            }
            miniAppLifeCycleManager.setLastTimeReceiveMiniAppLifecycleClose(System.currentTimeMillis());
            String string = JSONObjectProtectorUtils.getString(jSONObject, "miniAppStopReason");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextUtils.equals(string, "click_close_btn");
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void tryInstallHostPlugin(String pluginName, BdpHostSupportService.PluginCallback callback) {
        String str;
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        b.getClass();
        if (Intrinsics.areEqual(pluginName, "map")) {
            str = "com.bytedance.aweme.map.plugin";
        } else {
            str = null;
        }
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid pluginName: ");
            sb.append(pluginName);
            callback.onResult(StringBuilderCache.release(sb), false);
            return;
        }
        MiniAppPluginSelector.LIZ.getClass();
        MiniAppPluginController miniAppPluginControllerLIZJ = MiniAppPluginSelector.LIZJ(str);
        if (miniAppPluginControllerLIZJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("No plugin named: ");
            sb2.append(str);
            sb2.append(" found, declare it in MiniAppPluginController first");
            callback.onResult(StringBuilderCache.release(sb2), false);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tryInstallHostPlugin ");
        sb3.append(str);
        BdpLogger.i("BdpCustomHostSupportServiceImpl", StringBuilderCache.release(sb3));
        miniAppPluginControllerLIZJ.LIZLLL(false, new ALambdaS150S1100000_25(str, callback, 8), new ALambdaS235S1100000_25(str, callback, 0), null);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final Dialog showGameDialog(Context context, String id, JSONObject params) {
        IOpenPlatformGameService openPlatformGameService;
        IOpenPlatformGameService openPlatformGameService2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(id, "feedback")) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (openPlatformGameService2 = iLiveOuterServiceLLLLLLIL.getOpenPlatformGameService()) != null) {
                return openPlatformGameService2.openOuterGameFeedback(context, params.optBoolean("is_landscape", false));
            }
            return null;
        }
        if (Intrinsics.areEqual(id, "report")) {
            String strOptString = params.optString("from_app_name", "");
            String strOptString2 = params.optString("from_app_id", "");
            String strOptString3 = params.optString("developer_info", "");
            boolean zOptBoolean = params.optBoolean("is_landscape", false);
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null && (openPlatformGameService = iLiveOuterServiceLLLLLLIL2.getOpenPlatformGameService()) != null) {
                Intrinsics.checkNotNull(strOptString3);
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString);
                return openPlatformGameService.openOuterGameReport(context, strOptString3, strOptString2, strOptString, zOptBoolean);
            }
            return null;
        }
        return null;
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final Boolean anchorRequire(String str, String str2, String str3, IpcBaseCallback<Bundle> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.addMiniAppAnchorEvent(str2, str, str3, new ALambdaS948S0100000_11(callback, (IpcBaseCallback<String>) 488));
        }
        return Boolean.TRUE;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void executeLocalTest(final Context context, String id, JSONObject params, final CommonCallback<Object> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute local test, id=");
        sb.append(id);
        sb.append(", params=");
        sb.append(params);
        BdpLogger.i("BdpCustomHostSupportServiceImpl", StringBuilderCache.release(sb));
        final String strOptString = params.optString("from_app_id", "");
        if (Intrinsics.areEqual(id, "cashier")) {
            TimonTransmit.android_view_View_post(((Activity) context).findViewById(R.id.content), new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl.executeLocalTest.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpCustomHostSupportServiceImpl bdpCustomHostSupportServiceImpl = BdpCustomHostSupportServiceImpl.this;
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    String data$default = InteractDebugLocalDataHelper.getData$default(InteractDebugLocalDataHelper.INSTANCE, "schema", null, 2, null);
                    String str = strOptString;
                    Intrinsics.checkNotNull(str);
                    bdpCustomHostSupportServiceImpl.openCashier((Activity) context2, data$default, str, callback);
                }
            });
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final OpenCallback openCashier(Activity activity, String schema, String appId, CommonCallback<Object> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<LiveSubscriberJsEvent> observableRegisterJsEventSubscriber = ((ILiveBrowserService) ServiceManager.LJIIJ(ILiveBrowserService.class)).registerJsEventSubscriber("waitDouPayStatus");
        final ALambdaS234S0300000_11 aLambdaS234S0300000_11 = new ALambdaS234S0300000_11(this, (BdpCustomHostSupportServiceImpl) activity, (Activity) callback, (CommonCallback<Object>) 17);
        this.a = observableRegisterJsEventSubscriber.subscribe(new Consumer(aLambdaS234S0300000_11) { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS234S0300000_11, "function");
                this.a = aLambdaS234S0300000_11;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
        BdpRouterService bdpRouterService = (BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (!bdpRouterService.openSchema(activity, schema, appId)) {
            Disposable disposable2 = this.a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            booleanRef.element = false;
            callback.onFail(3, null, null);
        }
        return new OpenCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl.openCashier.2
            @Override // com.tt.miniapp.callback.OpenCallback
            public final boolean isOpenSuccess() {
                return booleanRef.element;
            }

            @Override // com.tt.miniapp.callback.OpenCallback
            public final void disconnect() {
                Disposable disposable3 = this.a;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
            }
        };
    }
}
