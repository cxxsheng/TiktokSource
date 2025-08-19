package com.ss.android.ugc.aweme.cjpay.hostimpl;

import X.InterfaceC829820Wa9;
import X.InterfaceC833600WgF;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.OnAppBackGroundListener;
import com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.ttcjpaysdk.code.common.api.IActivityStackAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IAppAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IGeckoAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IMainAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPluginAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPolarisAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ISchemeAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IStorageAbility;
import com.bytedance.ttcjpaysdk.code.common.api.RouteAnimation;
import com.bytedance.ttcjpaysdk.code.common.api.SchemeParams;
import com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJCodeCommonHostServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageService;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.search.IByteSyncInitService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CJCodeCommonHostServiceImpl implements CJCodeCommonHostService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(380));

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final void addSplashCustomInterceptor() {
        SplashAdServices.getSplashServiceV2().LJIJJLI();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IActivityStackAbility getActivityStackAbility() {
        return new IActivityStackAbility() { // from class: X.11Gj
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IActivityStackAbility
            public final Activity getTopActivity() {
                return ActivityStack.getTopActivity();
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IAppAbility getAppAbility() {
        return new IAppAbility() { // from class: X.11Gl
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IAppAbility
            public final boolean isAppBackground() {
                return AppMonitor.INSTANCE.isAppBackground();
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IAppAbility
            public final boolean isAppHot() {
                return AppMonitor.INSTANCE.isAppHot();
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IAppAbility
            public final void registerAppBackgroundListener(OnAppBackGroundListener appBackGroundListener) {
                Intrinsics.checkNotNullParameter(appBackGroundListener, "appBackGroundListener");
                ((CJHostService) this.LIZ.a.getValue()).addAppBackGroundListener(appBackGroundListener);
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IAppAbility
            public final void unRegisterAppBackgroundListener(OnAppBackGroundListener appBackGroundListener) {
                Intrinsics.checkNotNullParameter(appBackGroundListener, "appBackGroundListener");
                ((CJHostService) this.LIZ.a.getValue()).removeAppBackGroundListener(appBackGroundListener);
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IByteSyncAbility getByteSyncAbility() {
        return new IByteSyncAbility() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.CJCodeCommonHostServiceImpl.getByteSyncAbility.1
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(377));
            public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(378));
            public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(42));

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility
            public final boolean isConnected() {
                WsChannelBridgeService wsChannelBridgeService = (WsChannelBridgeService) this.LIZ.getValue();
                if (wsChannelBridgeService != null) {
                    return wsChannelBridgeService.isConnected();
                }
                return false;
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility
            public final void connectWs(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
                WsMessageService wsMessageService = (WsMessageService) this.LIZIZ.getValue();
                if (wsMessageService != null) {
                    wsMessageService.connectMessageWS(source);
                }
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility
            public final Object registerWsConnectStateListener(final IByteSyncAbility.WsConnectStateListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                WsStateListener wsStateListener = new WsStateListener() { // from class: X.11Gv
                    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
                    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onReceiveConnectEvent(com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState r4) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "state"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "registerWsConnectStateListener: "
                            r1.append(r0)
                            r1.append(r4)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "CJCodeCommonHostServiceImpl"
                            r2.i(r0, r1)
                            com.bytedance.common.wschannel.event.ConnectEvent r0 = r4.getConnectEvent()
                            if (r0 == 0) goto L4d
                            com.bytedance.common.wschannel.event.ConnectionState r0 = r0.connectionState
                            if (r0 == 0) goto L4d
                            int[] r1 = X.C11K0.LIZ
                            int r0 = r0.ordinal()
                            r1 = r1[r0]
                            r0 = 1
                            if (r1 == r0) goto L4a
                            r0 = 2
                            if (r1 == r0) goto L47
                            r0 = 3
                            if (r1 == r0) goto L44
                            r0 = 4
                            if (r1 != r0) goto L4d
                            com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility$WsConnectState r1 = com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility.WsConnectState.CONNECT_CLOSED
                        L3e:
                            com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility$WsConnectStateListener r0 = r1
                            r0.onReceiveConnectEvent(r1)
                            return
                        L44:
                            com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility$WsConnectState r1 = com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility.WsConnectState.CONNECTED
                            goto L3e
                        L47:
                            com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility$WsConnectState r1 = com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility.WsConnectState.CONNECT_FAILED
                            goto L3e
                        L4a:
                            com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility$WsConnectState r1 = com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility.WsConnectState.CONNECTING
                            goto L3e
                        L4d:
                            com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility$WsConnectState r1 = com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility.WsConnectState.CONNECTION_UNKNOWN
                            goto L3e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19515811Gv.onReceiveConnectEvent(com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState):void");
                    }
                };
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerWsConnectStateListener: ");
                sb.append(wsStateListener);
                aLogServiceLIZJ.i("CJCodeCommonHostServiceImpl", StringBuilderCache.release(sb));
                WsChannelBridgeService wsChannelBridgeService = (WsChannelBridgeService) this.LIZ.getValue();
                if (wsChannelBridgeService != null) {
                    wsChannelBridgeService.registerConnectStateListener(wsStateListener);
                }
                return wsStateListener;
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility
            public final void unRegisterWsConnectStateListener(Object obj) {
                if (obj instanceof WsStateListener) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unRegisterWsConnectStateListener: ");
                    sb.append(obj);
                    aLogServiceLIZJ.i("CJCodeCommonHostServiceImpl", StringBuilderCache.release(sb));
                    WsChannelBridgeService wsChannelBridgeService = (WsChannelBridgeService) this.LIZ.getValue();
                    if (wsChannelBridgeService != null) {
                        wsChannelBridgeService.unRegisterConnectStateListener((WsStateListener) obj);
                    }
                }
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility
            public final void initByteSync(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                CJHelper.LIZJ().i("CJCodeCommonHostServiceImpl", "CJCode initByteSyncSdk");
                WsMessageService wsMessageService = (WsMessageService) this.LIZIZ.getValue();
                if (wsMessageService != null) {
                    if (!wsMessageService.isConnected()) {
                        CJHelper.LIZJ().i("CJCodeCommonHostServiceImpl", "message channel not connected");
                        wsMessageService.getWebSocketTask().run(context);
                    } else {
                        CJHelper.LIZJ().i("CJCodeCommonHostServiceImpl", "message channel connected");
                    }
                } else {
                    CJHelper.LIZJ().e("CJCodeCommonHostServiceImpl", "WsMessageService 获取失败");
                }
                IByteSyncInitService iByteSyncInitService = (IByteSyncInitService) this.LIZJ.getValue();
                if (iByteSyncInitService != null) {
                    CJHelper.LIZJ().i("CJCodeCommonHostServiceImpl", "initByteSyncSdk");
                    iByteSyncInitService.initByteSyncSdk();
                } else {
                    CJHelper.LIZJ().e("CJCodeCommonHostServiceImpl", "IByteSyncInitService 获取失败");
                }
                CJHelper.LIZJ().i("CJCodeCommonHostServiceImpl", "CJCode initByteSyncSdk cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IGeckoAbility getGeckoAbility() {
        return new IGeckoAbility() { // from class: X.11Gk
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IGeckoAbility
            public final int getAccessKeyType() {
                return 0;
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IMainAbility getMainAbility() {
        return new IMainAbility() { // from class: X.11am
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMainAbility
            public final boolean isHomeActivityTop() {
                return AppMonitor.INSTANCE.isHomeActivityTop();
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMainAbility
            public final boolean isMainActivity(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return activity instanceof IMainActivity;
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMainAbility
            public final void goToMainPage(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//main");
                smartRouteBuildRoute.withAnimation(R.anim.slide_in_left, R.anim.slide_out_right);
                smartRouteBuildRoute.open();
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IMiniAppAbility getMiniAppAbility() {
        return new IMiniAppAbility() { // from class: X.11yK
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility
            public final String launchHostProcess(String miniAppScheme) {
                String schema;
                Intrinsics.checkNotNullParameter(miniAppScheme, "miniAppScheme");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(miniAppScheme);
                builder.customField("anchor_host_process_mode", true);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    return schema;
                }
                return miniAppScheme;
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility
            public final String launchHostStack(String miniAppScheme) {
                String schema;
                Intrinsics.checkNotNullParameter(miniAppScheme, "miniAppScheme");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(miniAppScheme);
                builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    return schema;
                }
                return miniAppScheme;
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility
            public final void preloadAppProcess(String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                MiniAppServiceProxy.inst().getService().preloadAppProcess(1, from);
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility
            public final String appendBdpTimeline(String miniAppScheme, JSONObject timeLineData) {
                String schema;
                Intrinsics.checkNotNullParameter(miniAppScheme, "miniAppScheme");
                Intrinsics.checkNotNullParameter(timeLineData, "timeLineData");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(miniAppScheme);
                builder.customField("bdp_timeline", timeLineData);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    return schema;
                }
                return miniAppScheme;
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility
            public final void openMiniApp(Context context, String miniAppScheme, final IMiniAppAbility.OpenCallback callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(miniAppScheme, "miniAppScheme");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                final CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl = this.LIZ;
                service.openMiniApp(context, miniAppScheme, null, new BdpAppStatusListener() { // from class: X.11Is
                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public void onCustomEvent(String event, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(event, "event");
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onAppConfigDataReady(JSONObject jSONObject) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onAppConfigDataReady: appConfigJSON=");
                        sb.append(jSONObject);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onAppCreate(IBdpAppInstance instance) {
                        Intrinsics.checkNotNullParameter(instance, "instance");
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onAppCreate: instance=");
                        sb.append(instance);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onAppExit(int i) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onAppExit: exitCode=");
                        sb.append(i);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final boolean onAppFallback(String str) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onAppFallback: schema=");
                        sb.append(str);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                        return false;
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onLaunchProgress(int i) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onLaunchProgress: process=");
                        sb.append(i);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onMetaReady(JSONObject jSONObject) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onMetaReady: metaJSON=");
                        sb.append(jSONObject);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onPluginInstalled: param=");
                        sb.append(bdpStartUpParam);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                        return bdpStartUpParam;
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onScreenStateChange(int i) {
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onScreenStateChange: state=");
                        sb.append(i);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CJCodeCommonHostServiceImpl cJCodeCommonHostServiceImpl2 = cJCodeCommonHostServiceImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openMiniApp-onLaunchFinish: code=");
                        sb.append(i);
                        sb.append(", msg=");
                        sb.append(msg);
                        cJCodeCommonHostServiceImpl2.LIZ(StringBuilderCache.release(sb));
                        if (i == 0) {
                            callback.onSuccess();
                        } else {
                            callback.onFail(String.valueOf(i), msg);
                        }
                    }
                });
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IPluginAbility getPluginAbility() {
        return new IPluginAbility() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.CJCodeCommonHostServiceImpl.getPluginAbility.1
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(97));

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IPluginAbility
            public final int getPluginStatus(String pkgName) {
                Intrinsics.checkNotNullParameter(pkgName, "pkgName");
                Object value = this.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return ((IPluginService) value).getPluginStatus(pkgName);
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.IPluginAbility
            public final void uninstallPlugin(String pkgName) {
                Intrinsics.checkNotNullParameter(pkgName, "pkgName");
                Object value = this.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((IPluginService) value).uninstallPlugin(pkgName, true);
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IPolarisAbility getPolarisAbility() {
        return new IPolarisAbility() { // from class: X.11Gi
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IPolarisAbility
            public final boolean isExternalTargetSecure(Intent intent, Context context) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C443460HKj.LIZ(intent, context);
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final ISchemeAbility getSchemeAbility() {
        return new ISchemeAbility() { // from class: X.1Cw7
            @Override // com.bytedance.ttcjpaysdk.code.common.api.ISchemeAbility
            public final boolean canOpen(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return SmartRouter.canOpen(url);
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.ISchemeAbility
            public final void openScheme(Context context, SchemeParams params, final ISchemeAbility.OpenResultCallback callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, params.getUrl());
                RouteAnimation routeAnimation = params.LIZ;
                if (routeAnimation != null) {
                    smartRouteBuildRoute.withAnimation(routeAnimation.LIZ, routeAnimation.LIZIZ);
                }
                C2250581Cw9 c2250581Cw9 = new C2250581Cw9() { // from class: X.1Cw8
                    @Override // X.C2250581Cw9, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        super.onSuccess();
                        callback.onResult(true);
                    }

                    @Override // X.C2250581Cw9, com.bytedance.router.OpenResultCallback
                    public final void onFail(String str, String str2) {
                        super.onFail(str, str2);
                        callback.onResult(false);
                    }
                };
                smartRouteBuildRoute.withCallback(c2250581Cw9);
                smartRouteBuildRoute.withStatusCallback(c2250581Cw9);
                smartRouteBuildRoute.open();
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IStorageAbility getStorageAbility() {
        return new IStorageAbility() { // from class: X.11Gm
            @Override // com.bytedance.ttcjpaysdk.code.common.api.IStorageAbility
            public final boolean setStorageItem(String str, Object obj, Long l, String str2, String str3) {
                return NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext()).setStorageItem(str, obj, l, str2, str3);
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final IUIHostAbility getUIAbility() {
        return new IUIHostAbility() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.CJCodeCommonHostServiceImpl.getUIAbility.1
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(379));

            @Override // com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility
            public final IUIHostAbility.ILoadingToast getLoadingToast(final Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new IUIHostAbility.ILoadingToast() { // from class: X.11Ki
                    public PopupToast LIZ;

                    @Override // com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility.ILoadingToast
                    public final void hide() {
                        PopupToast popupToast = this.LIZ;
                        if (popupToast != null) {
                            popupToast.hidePopupToast();
                        }
                        this.LIZ = null;
                    }

                    @Override // com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility.ILoadingToast
                    public final void show() {
                        PopupToast popupToast = this.LIZ;
                        if (popupToast == null) {
                            this.LIZ = DuxToast.showDoubleBallLoadingToast(context, "");
                        } else {
                            popupToast.showToast();
                        }
                    }
                };
            }

            @Override // com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility
            public final void showToast(Context context, String text) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(text, "text");
                ICJHostUIService iCJHostUIService = (ICJHostUIService) this.LIZ.getValue();
                if (iCJHostUIService != null) {
                    iCJHostUIService.showToast(context, text);
                }
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final boolean isUserAgreePrivacyPolicy() {
        return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final void removeSplashCustomInterceptor() {
        SplashAdServices.getSplashServiceV2().LJIIL();
    }

    public final void LIZ(String str) {
        CJHelper.LIZJ().i("CJCodeCommonHostServiceImpl", str);
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final void refreshHomeSideBar(String businessId, String scene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJ(businessId, scene);
        }
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final void hostShowPrivacyPolicyDialog(Activity activity, final DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        if (PrivacyDialogBusinessService.LIZJ().enable()) {
            PrivacyDialogBusinessService.LIZJ().LIZ(activity, new InterfaceC833600WgF() { // from class: X.0WHF
                @Override // X.InterfaceC833600WgF
                public final void LIZ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZIZ(Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZJ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZLLL(boolean z, Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJFF(Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJI(Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJII() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJIIIZ(Activity activity2, int i) {
                }

                @Override // X.InterfaceC833600WgF
                public final void onReject() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJIIIIZZ(String type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                }

                @Override // X.InterfaceC833600WgF
                public final void onDismiss(DialogInterface dialogInterface) {
                    dismissListener.onDismiss(dialogInterface);
                }
            });
            return;
        }
        Dialog dialogShowPrivacyPolicyDialog = MainServiceImpl.createIMainServicebyMonsterPlugin(false).showPrivacyPolicyDialog(activity, false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowPrivacyPolicyDialog, dismissListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowPrivacyPolicyDialog);
    }
}
