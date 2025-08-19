package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.C2422609Un;
import X.InterfaceC1495410ouO;
import X.InterfaceC1499280p0d;
import X.InterfaceC531440Km3;
import Y.ACallableS125S0200000_31;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.bullet.container.popup.ui.draggable.DraggableDialog;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.monitor.memorywarning.MemoryWarningNotice;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.receiver.BulletReceiverCenter;
import com.bytedance.ies.bullet.service.receiver.headset.HeadSetType;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.BackPressConfig;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostFrameworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostHeadSetDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLocationPermissionDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostMediaDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostMemoryWaringDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostPureNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionGrantCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.PermissionState;
import com.bytedance.ies.xbridge.base.runtime.depend.PopupConfig;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.impl.BulletMonitorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanStartParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XBridgeServiceInitializer {
    public static final XBridgeServiceInitializer LIZ = new XBridgeServiceInitializer();

    @JvmStatic
    public static final void initialize() {
        InterfaceC1499280p0d logService;
        XBaseRuntime.Companion companion = XBaseRuntime.Companion;
        if (companion.getINSTANCE() == null) {
            companion.getClass();
            XBaseRuntime xBaseRuntime = new XBaseRuntime();
            xBaseRuntime.LJ = new IHostContextDepend() { // from class: X.02YZ
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getLanguage() {
                    return "zh";
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final boolean isDebuggable() {
                    return false;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final int getAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getAppName() {
                    return AppContextManager.INSTANCE.getAppName();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getChannel() {
                    return AppContextManager.INSTANCE.getChannel();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getSkinType() {
                    return SkinHelper.getSkinType();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final long getVersionCode() {
                    return AppContextManager.INSTANCE.getBussinessVersionCode();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getVersionName() {
                    return AppContextManager.INSTANCE.getBussinessVersionName();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final Application getApplication() {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    return (Application) applicationContext;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final Context getApplicationContext() {
                    Context applicationContext = getApplication().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplication().applicationContext");
                    return applicationContext;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getBoeChannel() {
                    String boeLane = LocalTest.get().getBoeLane();
                    Intrinsics.checkNotNullExpressionValue(boeLane, "getBoeLane(...)");
                    return boeLane;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getDeviceId() {
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                    return deviceId;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getPPEChannel() {
                    String ppeLane = LocalTest.get().getPpeLane();
                    Intrinsics.checkNotNullExpressionValue(ppeLane, "getPpeLane(...)");
                    return ppeLane;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getPackageName() {
                    String packageName = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    return packageName;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getSkinName() {
                    String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
                    Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
                    return strCurrentSkinName;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getUpdateVersion() {
                    return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final boolean isBoeEnable() {
                    return LocalTest.get().enableBoe();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final boolean isPPEEnable() {
                    return LocalTest.get().enablePpe();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final boolean isTeenMode() {
                    return ComplianceServiceProvider.teenModeService().isTeenModeON();
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final String getCurrentTelcomCarrier() {
                    C02YY c02yyCarrierService;
                    IAccountService iAccountService = AccountProxyService.get();
                    if (iAccountService != null && (c02yyCarrierService = iAccountService.carrierService()) != null) {
                        return ((TelecomCarrierService) c02yyCarrierService).LIZIZ();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                public final boolean isBaseMode() {
                    try {
                        return ComplianceServiceProvider.businessService().isGuestMode();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.ru.xh", "isbasmod1", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x01b2 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0066 A[SYNTHETIC] */
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.List<X.C648402Yd> getSettings(java.util.List<X.C648302Yc> r15) {
                    /*
                        Method dump skipped, instructions count: 476
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C02YZ.getSettings(java.util.List):java.util.List");
                }
            };
            xBaseRuntime.LJII = new XHostUserDependImpl();
            xBaseRuntime.LJI = new XHostRouterDependImpl() { // from class: X.0pPT
                @Override // com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostRouterDependImpl, com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend
                public final boolean openSchema(XContextProviderFactory xContextProviderFactory, String schema, Map<String, ? extends Object> extraParams, XBridgePlatformType platformType, Context context) {
                    Map map;
                    Map map2;
                    String str;
                    Map<String, ? extends Object> map3;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                    Intrinsics.checkNotNullParameter(platformType, "platformType");
                    Object obj = extraParams.get(MiPushMessage.KEY_EXTRA);
                    View viewObtainView = null;
                    if ((obj instanceof Map) && (map = (Map) obj) != null) {
                        Object obj2 = map.get("btm_params");
                        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                            Object obj3 = map2.get("btm");
                            if ((obj3 instanceof String) && (str = (String) obj3) != null && str.length() != 0) {
                                Object obj4 = map2.get("bcm");
                                if (obj4 instanceof Map) {
                                    map3 = (Map) obj4;
                                } else {
                                    map3 = null;
                                }
                                BtmSDK btmSDK = BtmSDK.INSTANCE;
                                BtmModel btmModel = new BtmModel();
                                btmModel.setBtm(str);
                                if (xContextProviderFactory != null) {
                                    viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(xContextProviderFactory);
                                }
                                PageFinder pageFinderVia = PageFinder.via(viewObtainView);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                btmModel.setPageFinder(pageFinderVia);
                                btmModel.setBcm(BcmParams.Companion.fromMap(map3));
                                btmModel.setUseTopPageWhenNotFindPage(true);
                                String strCreateJumpSourceBtmTokenForJSB = btmSDK.createJumpSourceBtmTokenForJSB(btmModel);
                                if (strCreateJumpSourceBtmTokenForJSB != null && strCreateJumpSourceBtmTokenForJSB.length() != 0) {
                                    Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                                    builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmTokenForJSB);
                                    schema = builderBuildUpon.build().toString();
                                    Intrinsics.checkNotNullExpressionValue(schema, "toString(...)");
                                }
                            }
                        }
                    }
                    return super.openSchema(xContextProviderFactory, schema, extraParams, platformType, context);
                }
            };
            xBaseRuntime.LIZLLL = new IHostOpenDepend() { // from class: X.0p1n
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend
                public final void unRegisterGeckoUpdateListener(String containerId) {
                    Intrinsics.checkNotNullParameter(containerId, "containerId");
                    synchronized (C1500030p1q.LIZ) {
                        Map<String, GeckoUpdateListener> map = C1500030p1q.LIZIZ;
                        if (map.containsKey(containerId)) {
                            GeckoGlobalManager.unregisterGeckoUpdateListener((GeckoUpdateListener) ((LinkedHashMap) map).get(containerId));
                        }
                    }
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend
                public final void registerGeckoUpdateListener(String str, final InterfaceC531520KmB listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    if (str != null) {
                        synchronized (C1500030p1q.LIZ) {
                            Map<String, GeckoUpdateListener> map = C1500030p1q.LIZIZ;
                            if (!map.containsKey(str)) {
                                GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: X.0p1p
                                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                                    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                                        Intrinsics.checkNotNullParameter(updatePackage, "updatePackage");
                                        InterfaceC531520KmB interfaceC531520KmB = listener;
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("channel", updatePackage.getChannel());
                                        linkedHashMap.put("version", String.valueOf(j));
                                        interfaceC531520KmB.LIZ(linkedHashMap);
                                    }
                                };
                                GeckoGlobalManager.registerGeckoUpdateListener(geckoUpdateListener);
                                map.put(str, geckoUpdateListener);
                            } else {
                                GeckoGlobalManager.registerGeckoUpdateListener((GeckoUpdateListener) ((LinkedHashMap) map).get(str));
                            }
                        }
                    }
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend
                public final Unit getGeckoInfo(String accessKey, String channel, InterfaceC1499850p1Y getGeckoInfoCallback) {
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(getGeckoInfoCallback, "getGeckoInfoCallback");
                    Triple<Boolean, Long, Long> tripleLIZ = C1557440qWR.LIZ(accessKey, channel);
                    Boolean first = tripleLIZ.getFirst();
                    if (!first.booleanValue()) {
                        Intrinsics.checkNotNull(first);
                        getGeckoInfoCallback.LIZ(new C1499840p1X(first.booleanValue()));
                    } else {
                        Long second = tripleLIZ.getSecond();
                        String string = tripleLIZ.getThird().toString();
                        Intrinsics.checkNotNull(first);
                        C1499840p1X c1499840p1X = new C1499840p1X(first.booleanValue());
                        c1499840p1X.LIZIZ = second;
                        c1499840p1X.LIZJ = string;
                        getGeckoInfoCallback.LIZ(c1499840p1X);
                    }
                    return Unit.INSTANCE;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend
                public final void scanCode(XContextProviderFactory xContextProviderFactory, boolean z, final InterfaceC1499570p16 scanResultCallback) {
                    Intrinsics.checkNotNullParameter(scanResultCallback, "scanResultCallback");
                    Context context = (Context) C1152650fzY.LIZ(xContextProviderFactory, Context.class);
                    if (context == null) {
                        scanResultCallback.onFailure();
                        return;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "h5");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostOpenDependImpl", "com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostOpenDependImpl", "scanCode", "(Lcom/bytedance/ies/xbridge/model/context/XContextProviderFactory;ZLcom/bytedance/ies/xbridge/base/runtime/depend/IHostOpenDepend$IScanResultCallback;)V", "0");
                    IPerceptionScanCallback iPerceptionScanCallback = new IPerceptionScanCallback() { // from class: X.0p15
                        @Override // com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback
                        public final void onScanFinish(PerceptionScanResult perceptionScanResult) {
                            Intrinsics.checkNotNullParameter(perceptionScanResult, "perceptionScanResult");
                            scanResultCallback.onSuccess(perceptionScanResult.getText());
                        }
                    };
                    PerceptionScanStartParam perceptionScanStartParam = new PerceptionScanStartParam(false, 4, z);
                    perceptionScanStartParam.setScene("XHostOpenDependImpl");
                    perceptionScanStartParam.setDisableAutoJump(false);
                    Context actContext = XBridgeMethodHelper.INSTANCE.getActContext(context);
                    if (actContext != null) {
                        QrCodeScanImpl.LJIIL().LJIIIIZZ(actContext, perceptionScanStartParam, iPerceptionScanCallback);
                    }
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend
                public final Unit updateGecko(String accessKey, String channel, InterfaceC1019140cWD updateGeckoCallback, boolean z) {
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(updateGeckoCallback, "updateGeckoCallback");
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(accessKey);
                    if (geckoClientFromRegister == null) {
                        return null;
                    }
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setLazyUpdate(true);
                    optionCheckUpdateParams.setListener(new C1019130cWC(updateGeckoCallback, channel));
                    optionCheckUpdateParams.setEnableDownloadAutoRetry(z);
                    optionCheckUpdateParams.setChannelUpdatePriority(3);
                    Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(accessKey, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(channel))));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateGecko channelMap:");
                    sb.append(mapMapOf);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    geckoClientFromRegister.checkUpdateMulti((String) null, mapMapOf, optionCheckUpdateParams);
                    return Unit.INSTANCE;
                }
            };
            xBaseRuntime.LJFF = new XHostStyleUIDependImpl();
            xBaseRuntime.LIZ = new IHostFrameworkDepend() { // from class: X.0pMg
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostFrameworkDepend
                public final String getContainerID(XContextProviderFactory xContextProviderFactory) {
                    String str;
                    String sessionId;
                    IBulletContainer iBulletContainer = (IBulletContainer) C1152650fzY.LIZ(xContextProviderFactory, IBulletContainer.class);
                    if (iBulletContainer != null && (sessionId = iBulletContainer.getSessionId()) != null) {
                        return sessionId;
                    }
                    Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
                    MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
                    if (!(!((ArrayList) monitorSessionManagerLIZ.LIZIZ).isEmpty()) || (str = (String) CollectionsKt___CollectionsKt.last((List) monitorSessionManagerLIZ.LIZIZ)) == null) {
                        return "";
                    }
                    return str;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostFrameworkDepend
                public final void addObserverEvent(XContextProviderFactory xContextProviderFactory, String actionType, List<String> eventName, List<? extends JSONObject> params) {
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    IBulletContainer iBulletContainer = (IBulletContainer) C1152650fzY.LIZ(xContextProviderFactory, IBulletContainer.class);
                    if (iBulletContainer != null) {
                        iBulletContainer.addEventObserver(actionType, eventName, params);
                    }
                }
            };
            xBaseRuntime.LIZIZ = new IHostLogDepend() { // from class: X.0qKZ
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend
                public final InterfaceC1499280p0d getLogService() {
                    return new InterfaceC1499280p0d() { // from class: X.0our
                        @Override // X.InterfaceC1499280p0d
                        public final void LIZ(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            ALog.i("BDXBridgeKit", msg);
                        }

                        @Override // X.InterfaceC1499280p0d
                        public final void error(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            ALog.e("BDXBridgeKit", msg);
                        }
                    };
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend
                public final void putCommonParams(Map<String, String> params, boolean z) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    NetUtil.putCommonParams(params, z);
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend
                public final Unit reportJSBFetchError(XContextProviderFactory xContextProviderFactory, Map<String, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    BulletMonitorService.createIBulletMonitorServicebyMonsterPlugin(false).reportXRequestError(xContextProviderFactory, params);
                    return null;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend
                public final void onEventV3Map(String eventName, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostLogDependImpl", "com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostLogDependImpl", "onEventV3Map", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend
                public final Unit reportJSBError(XContextProviderFactory xContextProviderFactory, Map<String, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Task.callInBackground(new ACallableS125S0200000_31(xContextProviderFactory, params, 19));
                    return null;
                }

                /* JADX WARN: Removed duplicated region for block: B:44:0x0141 A[Catch: Exception -> 0x0147, TRY_LEAVE, TryCatch #0 {Exception -> 0x0147, blocks: (B:21:0x0076, B:23:0x0088, B:24:0x008d, B:27:0x009a, B:29:0x00a8, B:30:0x00af, B:31:0x00d6, B:33:0x00df, B:36:0x00ea, B:38:0x011f, B:40:0x0125, B:42:0x0129, B:43:0x0138, B:44:0x0141), top: B:49:0x0076 }] */
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleReportADLog(com.bytedance.ies.xbridge.model.context.XContextProviderFactory r14, java.lang.String r15, X.C1550110qKc r16, com.bytedance.ies.xbridge.base.runtime.depend.IReportADLogResultCallback r17, com.bytedance.ies.xbridge.XBridgePlatformType r18) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 356
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1550080qKZ.handleReportADLog(com.bytedance.ies.xbridge.model.context.XContextProviderFactory, java.lang.String, X.0qKc, com.bytedance.ies.xbridge.base.runtime.depend.IReportADLogResultCallback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
                }
            };
            xBaseRuntime.LIZJ = new IHostMediaDepend() { // from class: X.0KWP
                /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostMediaDepend
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleJsInvoke(android.content.Context r13, X.C0KWH r14, com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback r15) {
                    /*
                        Method dump skipped, instructions count: 747
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0KWP.handleJsInvoke(android.content.Context, X.0KWH, com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback):void");
                }
            };
            xBaseRuntime.LJIIIIZZ = new IHostNetworkDepend() { // from class: X.0pcx
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
                public final Map<String, Object> getAPIParams() {
                    String str = C1551980qNd.LIZ;
                    HashMap map = new HashMap();
                    NetUtil.putCommonParams(map, true);
                    return map;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
                public final XIRetrofit createRetrofit(String baseUrl, boolean z) {
                    final IRetrofit iRetrofitCreate;
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                    if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iRetrofitCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(baseUrl)) != null) {
                        return new XIRetrofit(iRetrofitCreate) { // from class: X.0pcy
                            public final IRetrofit LIZ;

                            {
                                Intrinsics.checkNotNullParameter(iRetrofitCreate, "retrofit");
                                this.LIZ = iRetrofitCreate;
                            }

                            @Override // com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit
                            public final <T> T create(Class<T> service) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                return (T) this.LIZ.create(service);
                            }
                        };
                    }
                    return null;
                }
            };
            xBaseRuntime.LJIIIZ = new IHostPureNetworkDepend() { // from class: X.0pcs
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
                public final Map<String, Object> getAPIParams() {
                    return null;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
                public final XIRetrofit createRetrofit(String baseUrl, boolean z) {
                    IBuilder iBuilderCreateBuilder;
                    IBuilder iBuilderNeedInterceptor;
                    IBuilder iBuilderNeedCommonParams;
                    final IRetrofit iRetrofitBuild;
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                    if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(baseUrl)) != null && (iBuilderNeedInterceptor = iBuilderCreateBuilder.needInterceptor(false)) != null && (iBuilderNeedCommonParams = iBuilderNeedInterceptor.needCommonParams(false)) != null && (iRetrofitBuild = iBuilderNeedCommonParams.build()) != null) {
                        return new XIRetrofit(iRetrofitBuild) { // from class: X.0pct
                            public final IRetrofit LIZ;

                            {
                                Intrinsics.checkNotNullParameter(iRetrofitBuild, "retrofit");
                                this.LIZ = iRetrofitBuild;
                            }

                            @Override // com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit
                            public final <T> T create(Class<T> service) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                return (T) this.LIZ.create(service);
                            }
                        };
                    }
                    return null;
                }
            };
            xBaseRuntime.LJIIJ = new IHostPermissionDepend() { // from class: X.0KS9
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend
                public final boolean isPermissionAllGranted(Context context, String... permission) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(permission, "permission");
                    return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(permission, permission.length));
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend
                public final void requestPermission(Activity activity, String[] permission, final OnPermissionCallback callback) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(permission, "permission");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request permission:");
                    sb.append(permission);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-xbridge_general_request_permission"));
                    ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0Jdx
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                        public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Intrinsics.checkNotNullParameter(continuation, "continuation");
                            Map<String, PermissionState> map = linkedHashMap;
                            Iterator<T> it = deniedList.iterator();
                            while (it.hasNext()) {
                                map.put(it.next(), PermissionState.REJECTED);
                            }
                            Boolean bool = Boolean.FALSE;
                            Result.m1866constructorimpl(bool);
                            continuation.resumeWith(bool);
                        }
                    });
                    ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(permission, permission.length));
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0JeA
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Map<String, PermissionState> map = linkedHashMap;
                            Iterator<T> it = grantedList.iterator();
                            while (it.hasNext()) {
                                map.put(it.next(), PermissionState.GRANTED);
                            }
                            Map<String, PermissionState> map2 = linkedHashMap;
                            for (Object obj : deniedList) {
                                if (!map2.containsKey(obj)) {
                                    map2.put(obj, PermissionState.DENIED);
                                }
                            }
                            callback.onResult(z, linkedHashMap);
                        }
                    });
                }
            };
            xBaseRuntime.LJIIJJI = new IHostLocationPermissionDepend() { // from class: X.0pND
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostLocationPermissionDepend
                public final void requestPermission(Activity activity, final OnPermissionGrantCallback callback) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification(activity, TokenCert.Companion.with("bpea-hybrid_requestPermission_xbridge_request_location_permission"), new C0L2B() { // from class: X.0pNE
                        @Override // X.C0L2B
                        public final void onPermissionDenied() {
                            callback.onNotGranted();
                        }

                        @Override // X.C0L2B
                        public final void onPermissionGranted() {
                            callback.onAllGranted();
                        }
                    });
                }
            };
            xBaseRuntime.LJIIL = new IHostExternalStorageDepend() { // from class: X.0pNF
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend
                public final Object readStorageValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("host read storage key:");
                    sb.append(key);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    return C807920Vfv.LIZ.LIZ(key, "");
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend
                public final boolean removeStorageValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("host remove-storage key:");
                    sb.append(key);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    C807920Vfv.LIZ.LIZ.erase(key);
                    return true;
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend
                public final boolean setStorageValue(String key, Object obj) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("host set-storage key:");
                    sb.append(key);
                    sb.append(" value:");
                    sb.append(obj);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    return C807920Vfv.LIZ.LIZIZ(key, obj);
                }
            };
            xBaseRuntime.LJIILIIL = new InterfaceC531440Km3() { // from class: X.0p0B
                public C1499010p0C LIZ;

                @Override // X.InterfaceC531440Km3
                public final void LIZJ(Activity activity) {
                    C1499010p0C c1499010p0C;
                    if ((activity instanceof AbsBulletContainerActivity) && (c1499010p0C = this.LIZ) != null) {
                        ((AbsBulletContainerActivity) activity).getActivityWrapper().LJ(c1499010p0C);
                    }
                }

                @Override // X.InterfaceC531440Km3
                public final void LIZ(Activity activity, BackPressConfig backPressConfig) {
                    boolean z;
                    if (activity instanceof AbsBulletContainerActivity) {
                        AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) activity;
                        Integer disableBackPress = backPressConfig.getDisableBackPress();
                        if (disableBackPress != null && disableBackPress.intValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        absBulletContainerActivity.setCanBack(!z);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v5, types: [X.0p0C] */
                @Override // X.InterfaceC531440Km3
                public final void LIZIZ(Activity activity, final C530390KkM status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    if (activity instanceof AbsBulletContainerActivity) {
                        if (this.LIZ == null) {
                            this.LIZ = new BaseBulletActivityDelegate() { // from class: X.0p0C
                                @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                                public final void onStart(Activity activity2) {
                                    Intrinsics.checkNotNullParameter(activity2, "activity");
                                    status.onShow();
                                }

                                @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                                public final void onStop(Activity activity2) {
                                    Intrinsics.checkNotNullParameter(activity2, "activity");
                                    status.onHide();
                                }
                            };
                        }
                        if (this.LIZ != null) {
                            IBulletActivityWrapper activityWrapper = ((AbsBulletContainerActivity) activity).getActivityWrapper();
                            C1499010p0C c1499010p0C = this.LIZ;
                            Intrinsics.checkNotNull(c1499010p0C);
                            activityWrapper.LJI(c1499010p0C);
                        }
                    }
                }

                @Override // X.InterfaceC531440Km3
                public final void LIZLLL(Activity activity, PopupConfig popupConfig) {
                    DialogFragment dialogFragment;
                    Integer disableMaskClickClose;
                    boolean z;
                    boolean z2;
                    if (activity instanceof FragmentActivity) {
                        Fragment fragmentFindFragmentByTag = ((FragmentActivity) activity).getSupportFragmentManager().findFragmentByTag("BulletPopUp");
                        if ((fragmentFindFragmentByTag instanceof AbsPopupFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                            if (dialogFragment.getDialog() instanceof DraggableDialog) {
                                Integer enablePullDownClose = popupConfig.getEnablePullDownClose();
                                if (enablePullDownClose != null && enablePullDownClose.intValue() == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Integer disableMaskClickClose2 = popupConfig.getDisableMaskClickClose();
                                if (disableMaskClickClose2 != null && disableMaskClickClose2.intValue() == 1) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                Dialog dialog = dialogFragment.getDialog();
                                Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.ies.bullet.container.popup.ui.draggable.DraggableDialog");
                                DraggableDialog draggableDialog = (DraggableDialog) dialog;
                                draggableDialog.setCanceledOnTouchOutside(z2);
                                if (z) {
                                    draggableDialog.setCancelable(false);
                                    draggableDialog.setCancelable(z);
                                } else {
                                    draggableDialog.setCancelable(true);
                                    draggableDialog.setCancelable(z);
                                }
                            }
                            if ((dialogFragment.getDialog() instanceof AbsPopupDialog) && (disableMaskClickClose = popupConfig.getDisableMaskClickClose()) != null) {
                                Dialog dialog2 = dialogFragment.getDialog();
                                Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog");
                                ((AbsPopupDialog) dialog2).setCallbackIfMaskCancel(new ALambdaS850S0100000_19(disableMaskClickClose, 591));
                            }
                        }
                    }
                }
            };
            xBaseRuntime.LJIILJJIL = new InterfaceC1495410ouO() { // from class: X.0iZ3
                public static final TokenCert LIZ;
                public static final TokenCert LIZIZ;

                static {
                    TokenCert.Companion companion2 = TokenCert.Companion;
                    LIZ = companion2.with("bpea-xbridge_aweme_clipboard");
                    LIZIZ = companion2.with("bpea-xbridge_aweme_sensor");
                }

                @Override // X.InterfaceC1495410ouO
                public final Sensor LIZ(SensorManager sensorManager) {
                    Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
                    return SensorEntry.Companion.getDefaultSensor(sensorManager, 15, LIZIZ);
                }

                @Override // X.InterfaceC1495410ouO
                public final boolean LIZIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    if (clipboardManager != null && ClipboardEntry.Companion.hasPrimaryClip(clipboardManager, LIZ)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1495410ouO
                public final void LIZJ(Context context, ClipData clipData) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(clipData, "clipData");
                    TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) context.getSystemService("clipboard"), LIZ, clipData);
                }
            };
            xBaseRuntime.LJIILL = new IHostHeadSetDepend() { // from class: X.0H4r
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostHeadSetDepend
                public final void unRegisterHeadSetListener(String containerId) {
                    Intrinsics.checkNotNullParameter(containerId, "containerId");
                    BulletReceiverCenter.INSTANCE.getClass();
                    BulletReceiverCenter.LIZIZ(containerId);
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostHeadSetDepend
                public final void registerHeadSetListener(String str, final InterfaceC439390H4s listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    if (str != null) {
                        BulletReceiverCenter bulletReceiverCenter = BulletReceiverCenter.INSTANCE;
                        InterfaceC439340H4n interfaceC439340H4n = new InterfaceC439340H4n() { // from class: X.0H4q
                            @Override // X.InterfaceC439340H4n
                            public final void LIZ(boolean z, HeadSetType type) {
                                Intrinsics.checkNotNullParameter(type, "type");
                                listener.LIZ(type.getValue(), z);
                            }
                        };
                        bulletReceiverCenter.getClass();
                        BulletReceiverCenter.LIZ(str, interfaceC439340H4n);
                    }
                }
            };
            xBaseRuntime.LJIILLIIL = new IHostMemoryWaringDepend() { // from class: X.0pb2
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostMemoryWaringDepend
                public final void unRegisterMemoryWaringListener(String str) {
                    if (str != null) {
                        MemoryWarningNotice.INSTANCE.getClass();
                        Map<String, InterfaceC1521880pb5> map = MemoryWarningNotice.LIZ;
                        synchronized (map) {
                            map.remove(str);
                        }
                    }
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostMemoryWaringDepend
                public final void registerMemoryWaringListener(String str, final InterfaceC531340Klt listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    if (str != null) {
                        MemoryWarningNotice memoryWarningNotice = MemoryWarningNotice.INSTANCE;
                        InterfaceC1521880pb5 interfaceC1521880pb5 = new InterfaceC1521880pb5() { // from class: X.0pb3
                            @Override // X.InterfaceC1521880pb5
                            public final void onTrimMemory(int i) {
                                listener.onTrimMemory(i);
                            }
                        };
                        memoryWarningNotice.getClass();
                        MemoryWarningNotice.LIZ(str, interfaceC1521880pb5);
                    }
                }
            };
            xBaseRuntime.LJIIZILJ = new XHostCalendarDependImpl();
            synchronized (xBaseRuntime) {
                if (XBaseRuntime.LJIJ == null) {
                    XBaseRuntime.LJIJ = xBaseRuntime;
                    IHostLogDepend iHostLogDepend = xBaseRuntime.LIZIZ;
                    if (iHostLogDepend != null) {
                        logService = iHostLogDepend.getLogService();
                    } else {
                        logService = null;
                    }
                    C2422609Un.LIZ.put(InterfaceC1499280p0d.class, logService);
                }
            }
        }
    }
}
