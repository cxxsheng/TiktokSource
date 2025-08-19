package com.bytedance.ug.sdk.luckydog.base.keep;

import O.O;
import X.AnonymousClass1515;
import X.C0JY9;
import X.C1146870fqE;
import X.C1159340gAL;
import X.C1161960gEZ;
import X.C1162230gF0;
import X.C204944151f;
import X.C205009153s;
import X.C828710WWc;
import X.InterfaceC1158190g8U;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.service.IContainerService;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogTabStatusObserver;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig;
import com.bytedance.ug.sdk.luckydog.api.device.DeviceDialogManager;
import com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.AppSdkStatusManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SchemaUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.luckydog.api.window.ColdPopupModel;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.api.window.WindowData;
import com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi;
import com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi;
import com.bytedance.ug.sdk.luckydog.base.container.LuckyDogContainerService;
import com.bytedance.ug.sdk.luckydog.base.container.backtopage.PageRouteContext;
import com.bytedance.ug.sdk.luckydog.base.keep.ConfigUpdateManager;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.base.pagecollect.PageMemCollectManager;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.PageReleaseManager;
import com.bytedance.ug.sdk.luckydog.base.utils.RootUtils;
import com.bytedance.ug.sdk.luckydog.base.window.CancelDataModel;
import com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig;
import com.bytedance.ug.sdk.luckydog.base.window.LuckyDogWindowManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogSDKImpl implements ILuckyDogSDKApi {
    public final AtomicBoolean mIsInitDidData = new AtomicBoolean(false);
    public volatile AtomicBoolean mDogPluginInit = new AtomicBoolean(false);

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public String getSDKVersionName() {
        return "8.87.0-rc.5";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public boolean isSDKPluginInited() {
        return this.mDogPluginInit.get();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public List<Class<? extends XBridgeMethod>> getXBridge() {
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "getXBridge()", 1, "");
        return C1161960gEZ.LIZ();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void showLowUpdateDialog() {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.showLowUpdateDialog();
        }
    }

    private void initLuckyDogContainer() {
        ILuckyDogContainerService iLuckyDogContainerService = new ILuckyDogContainerService() { // from class: X.152W
            public volatile boolean a;
            public volatile ILuckyDogContainerService b;

            @Override // com.bytedance.ug.sdk.service.IUgService
            public final String name() {
                return "LuckyDogContainerServiceProxy";
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final float getDeviceScore() throws JSONException {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ = LIZ();
                if (iLuckyDogContainerServiceLIZ != null) {
                    return iLuckyDogContainerServiceLIZ.getDeviceScore();
                }
                return 0.0f;
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void onDogStaticSettingUpdate() throws JSONException {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ = LIZ();
                if (iLuckyDogContainerServiceLIZ != null) {
                    iLuckyDogContainerServiceLIZ.onDogStaticSettingUpdate();
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void onFeedLoadFinish() throws JSONException {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ = LIZ();
                if (iLuckyDogContainerServiceLIZ != null) {
                    iLuckyDogContainerServiceLIZ.onFeedLoadFinish();
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void onUpdateDogCommonPrams() throws JSONException {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ = LIZ();
                if (iLuckyDogContainerServiceLIZ != null) {
                    iLuckyDogContainerServiceLIZ.onUpdateDogCommonPrams();
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void initContainer() {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (isEnable() && (iLuckyDogContainerServiceLIZ = LIZ()) != null) {
                    iLuckyDogContainerServiceLIZ.initContainer();
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void initSettings() {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (isEnable() && (iLuckyDogContainerServiceLIZ = LIZ()) != null) {
                    iLuckyDogContainerServiceLIZ.initSettings();
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final boolean isEnable() {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (!LuckyDogApiConfigManager.INSTANCE.enableContainer() || (iLuckyDogContainerServiceLIZ = LIZ()) == null) {
                    return false;
                }
                return iLuckyDogContainerServiceLIZ.isEnable();
            }

            public final ILuckyDogContainerService LIZ() throws JSONException {
                if (this.b != null) {
                    return this.b;
                }
                ILuckyDogContainerService iLuckyDogContainerService2 = this.b;
                synchronized (C152W.class) {
                    if (this.b == null) {
                        ILuckyDogContainerService iLuckyDogContainerService3 = null;
                        try {
                            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.lucky.container.LuckyDogContainerServiceImpl").newInstance();
                            if (!(objNewInstance instanceof ILuckyDogContainerService)) {
                                objNewInstance = null;
                            }
                            iLuckyDogContainerService3 = (ILuckyDogContainerService) objNewInstance;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.con.LuckyDogContainerServiceProxy", "getImpl", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        this.b = iLuckyDogContainerService3;
                    }
                }
                this.a = true;
                if (this.b != null) {
                    LuckyDogEventHelper.sendLuckyDogPluginLoadedEvent("LuckyDogContainerServiceImpl");
                }
                return this.b;
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final String getGeckoOfflinePath(String str) throws JSONException {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ = LIZ();
                if (iLuckyDogContainerServiceLIZ != null) {
                    return iLuckyDogContainerServiceLIZ.getGeckoOfflinePath(str);
                }
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final String getRedirectSchema(String str) throws JSONException {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ = LIZ();
                if (iLuckyDogContainerServiceLIZ != null) {
                    return iLuckyDogContainerServiceLIZ.getRedirectSchema(str);
                }
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final ILuckyLynxView getLuckyLynxView(Context context) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (!isEnable() || (iLuckyDogContainerServiceLIZ = LIZ()) == null) {
                    return null;
                }
                return iLuckyDogContainerServiceLIZ.getLuckyLynxView(context);
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final boolean isContainerSchema(String str) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (!isEnable() || (iLuckyDogContainerServiceLIZ = LIZ()) == null) {
                    return false;
                }
                return iLuckyDogContainerServiceLIZ.isContainerSchema(str);
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void onAppSettingsUpdate(JSONObject jSONObject) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (isEnable() && (iLuckyDogContainerServiceLIZ = LIZ()) != null) {
                    iLuckyDogContainerServiceLIZ.onAppSettingsUpdate(jSONObject);
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void onDeviceIdUpdate(String str) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (isEnable() && (iLuckyDogContainerServiceLIZ = LIZ()) != null) {
                    iLuckyDogContainerServiceLIZ.onDeviceIdUpdate(str);
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void onGeckoUpdate(JSONObject jSONObject) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (isEnable() && (iLuckyDogContainerServiceLIZ = LIZ()) != null) {
                    iLuckyDogContainerServiceLIZ.onGeckoUpdate(jSONObject);
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final void sendEventToLynxView(String str, JSONObject jSONObject) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (isEnable() && (iLuckyDogContainerServiceLIZ = LIZ()) != null) {
                    iLuckyDogContainerServiceLIZ.sendEventToLynxView(str, jSONObject);
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService
            public final boolean openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
                ILuckyDogContainerService iLuckyDogContainerServiceLIZ;
                if (!isEnable() || (iLuckyDogContainerServiceLIZ = LIZ()) == null) {
                    return false;
                }
                return iLuckyDogContainerServiceLIZ.openSchema(context, str, iOpenSchemaCallback);
            }
        };
        iLuckyDogContainerService.initContainer();
        iLuckyDogContainerService.initSettings();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is luckyDog container enable : ");
        sb.append(iLuckyDogContainerService.isEnable());
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        UgServiceMgr.set(ILuckyDogContainerService.class, iLuckyDogContainerService);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void refreshTabView() {
        if (this.mDogPluginInit.get() && AppSdkStatusManager.getInstance().getLuckyDogSdkEnable()) {
            ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
            if (iLuckyBusinessApiLIZ != null) {
                iLuckyBusinessApiLIZ.refreshTabView();
                return;
            }
            return;
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "refreshTabView is called, but sdk hadn't init");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void removeAllTabStatusObserver() {
        if (this.mDogPluginInit.get() && AppSdkStatusManager.getInstance().getLuckyDogSdkEnable()) {
            ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
            if (iLuckyBusinessApiLIZ != null) {
                iLuckyBusinessApiLIZ.removeAllTabStatusObserver();
                return;
            }
            return;
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "removeAllTabStatusObserver is called, but sdk hadn't init");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void tryShowNotification() {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ;
        LuckyDogLogger.i("LuckyDogSDKImpl", "tryShowNotification is called");
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "tryShowNotification()", 1, "");
        if (checkSDKInitOrEnable(true) && checkForbidden() && (iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ()) != null) {
            iLuckyDogWindowConfigLIZJ.tryShowNotification();
        }
    }

    private boolean checkForbidden() {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (!luckyDogApiConfigManager.isForbidden()) {
            return true;
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "checkForbidden() is false");
        if (luckyDogApiConfigManager.isDebug()) {
            C1146870fqE.LIZ.getClass();
            if (LuckyDogSDKConfigManager.LIZIZ() != null) {
                String methodName = new Throwable().getStackTrace()[1].getMethodName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(methodName);
                sb.append("被调用，但命中反作弊或青少年模式");
                C1159340gAL.onCheckErrorEvent("LuckyDogSDKImpl", "checkForbidden()", -1, StringBuilderCache.release(sb));
                return false;
            }
            return false;
        }
        return false;
    }

    private void handlePending() {
        LuckyDogLogger.i("LuckyDogSDKImpl", "handlePending() called");
        String pendingSchema = LuckyDogSDKApiManager.getInstance().getPendingSchema();
        if (!TextUtils.isEmpty(pendingSchema)) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "handlePending() openSchema()");
            C1146870fqE.LIZ.getClass();
            openSchema(LuckyDogSDKConfigManager.LIZIZ(), pendingSchema, LuckyDogSDKApiManager.getInstance().getOpenSchemaCallback());
            LuckyDogSDKApiManager.getInstance().setPendingSchema("");
            LuckyDogSDKApiManager.getInstance().setOpenSchemaCallback(null);
        }
        ILuckyDogTabStatusObserver pendingTabObserver = LuckyDogSDKApiManager.getInstance().getPendingTabObserver();
        if (pendingTabObserver != null) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "handlePending() 添加pendingTabObserver");
            addTabStatusObserver(pendingTabObserver);
            LuckyDogSDKApiManager.getInstance().setPendingTabObserver(null);
        }
        boolean z = false;
        if (LuckyDogSDKApiManager.getInstance().isPendingLowUpdate()) {
            LuckyDogSDKApiManager.getInstance().setPendingLowUpdate(false);
            showLowUpdateDialog();
        }
        if (LuckyDogSDKApiManager.getInstance().getPendingAppSettings() != null) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "handlePending() getPendingAppSettings 更新");
            updateSettings(LuckyDogSDKApiManager.getInstance().getPendingAppSettings());
            LuckyDogSDKApiManager.getInstance().clearPendingAppSettings();
        }
        int pendingTokenSuccess = LuckyDogSDKApiManager.getInstance().getPendingTokenSuccess();
        if (pendingTokenSuccess != -1) {
            LuckyDogSDKApiManager.getInstance().clearPendingTokenSuccess();
            if (pendingTokenSuccess == 1) {
                z = true;
            }
            onTokenSuccess(z);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void dialogEnqueueShow(PopupModel popupModel) {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.dialogEnqueueShow(popupModel);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void handleFeedbackData(JSONObject jSONObject) {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.handleFeedback(jSONObject);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void showPopupDialog(PopupModel popupModel) {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.showPopupDialog(popupModel);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public ILuckyLynxView getLuckyLynxView(Context context) {
        ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
        if (iLuckyDogContainerService == null) {
            return null;
        }
        return iLuckyDogContainerService.getLuckyLynxView(context);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void addTabStatusObserver(ILuckyDogTabStatusObserver iLuckyDogTabStatusObserver) {
        if (this.mDogPluginInit.get() && AppSdkStatusManager.getInstance().getLuckyDogSdkEnable()) {
            ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
            if (iLuckyBusinessApiLIZ != null) {
                iLuckyBusinessApiLIZ.addTabStatusObserver(iLuckyDogTabStatusObserver);
                return;
            }
            return;
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "addTabStatusObserver is called, but sdk hadn't init, 设置pendingObserver");
        LuckyDogSDKApiManager.getInstance().setPendingTabObserver(iLuckyDogTabStatusObserver);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onDeviceIdUpdate(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeviceIdUpdate is called, did = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        if (!checkSDKInitOrEnable(true)) {
            return;
        }
        onDeviceIdUpdateInner(str);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onHostRouteFail(String str) {
        String strLIZ;
        PageMemCollectManager.g.getClass();
        LuckyDogLogger.i("PageMemCollectManager", "onHostRouteFail...");
        if (TextUtils.isEmpty(str)) {
            strLIZ = PageMemCollectManager.b.LIZLLL;
        } else {
            strLIZ = C828710WWc.LIZ(str);
        }
        if (PageMemCollectManager.d.LIZJ(strLIZ)) {
            PageMemCollectManager.LJIJJLI("onHostRouteFail");
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onHostRouteStart(String str) {
        PageMemCollectManager.g.getClass();
        LuckyDogLogger.i("PageMemCollectManager", "onHostRouteStart....");
        if (!TextUtils.isEmpty(str)) {
            String strLIZ = C828710WWc.LIZ(str);
            C205009153s c205009153s = PageMemCollectManager.d;
            if (c205009153s.LIZJ(strLIZ)) {
                PageMemCollectManager.LJJ(str, "routeScene");
                if (c205009153s.LIZ(strLIZ).LJIIJ == 1) {
                    PageMemCollectManager.LJJI(strLIZ);
                }
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onHostRouteSuccess(String str) {
        String strLIZ;
        PageMemCollectManager.g.getClass();
        LuckyDogLogger.i("PageMemCollectManager", "onHostRouteSuccess...");
        if (TextUtils.isEmpty(str)) {
            strLIZ = PageMemCollectManager.b.LIZLLL;
        } else {
            strLIZ = C828710WWc.LIZ(str);
        }
        C205009153s c205009153s = PageMemCollectManager.d;
        if (c205009153s.LIZJ(strLIZ) && c205009153s.LIZ(strLIZ).LJIIJJI == 1) {
            PageMemCollectManager.LJJI(strLIZ);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onSyncDataUpdate(WindowData windowData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSyncDataUpdate() is called, data is ");
        sb.append(windowData);
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "onSyncDataUpdate()", 1, "");
        if (checkSDKInitOrEnable(true) && checkForbidden()) {
            LuckyDogWindowManager.onShowData(windowData);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onTokenSuccess(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTokenSuccess() on call; isFirst = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "onTokenSuccess()", 1, "");
        ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
        if (iLuckyBusinessApiLIZ != null) {
            iLuckyBusinessApiLIZ.onTokenSuccess(z);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void removeShakeListener(String str) {
        if (this.mDogPluginInit.get() && AppSdkStatusManager.getInstance().getLuckyDogSdkEnable()) {
            ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
            if (iLuckyBusinessApiLIZ != null) {
                iLuckyBusinessApiLIZ.removeShakeListener(str);
                return;
            }
            return;
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "removeShakeListener is called, but sdk hadn't init");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void tryShowDialog(boolean z) {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowDialog is called, isDelayShow is ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "tryShowDialog()", 1, "");
        if (checkSDKInitOrEnable(true) && checkForbidden() && (iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ()) != null) {
            iLuckyDogWindowConfigLIZJ.tryShowDialog(z);
        }
    }

    private boolean checkSDKInitOrEnable(boolean z) {
        if (this.mDogPluginInit.get() && AppSdkStatusManager.getInstance().getLuckyDogSdkEnable()) {
            return true;
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "checkSDKInitOrEnable(), mSdkInit or mSdkEnable is false!");
        if (z && LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            C1146870fqE.LIZ.getClass();
            if (LuckyDogSDKConfigManager.LIZIZ() != null) {
                String methodName = new Throwable().getStackTrace()[1].getMethodName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckyDog没初始化或开关关闭时，调用了");
                sb.append(methodName);
                C1159340gAL.onCheckErrorEvent("LuckyDogSDKImpl", "checkSDKInitOrEnable()", -1, StringBuilderCache.release(sb));
                return false;
            }
            return false;
        }
        return false;
    }

    private void onSettingsCancelPopup(ILuckyDogSettingsService iLuckyDogSettingsService) {
        CancelDataModel cancelDataModel = (CancelDataModel) iLuckyDogSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.cancel_data", CancelDataModel.class);
        if (cancelDataModel != null && cancelDataModel.LIZ() != null && !cancelDataModel.LIZ().isEmpty()) {
            ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
            if (iLuckyDogWindowConfigLIZJ != null) {
                iLuckyDogWindowConfigLIZJ.onProcessPopupDialog(null, null, cancelDataModel, "personal_settings_cancel");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSettingsCancelPopup cancel， ids = ");
            sb.append(cancelDataModel.LIZ());
            LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        }
    }

    public synchronized void onDeviceIdUpdateInner(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeviceIdUpdateInner() called with: did = [");
        sb.append(str);
        sb.append("]");
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "onDeviceIdUpdateInner()", 1, "");
        if (this.mIsInitDidData.get()) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "onDeviceIdUpdateInner() called, misInitDidData is true, return");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "onDeviceIdUpdateInner() called, did is empty, return");
            return;
        }
        this.mIsInitDidData.set(true);
        ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
        if (iLuckyDogContainerService != null) {
            iLuckyDogContainerService.onDeviceIdUpdate(str);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void updateSettings(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        LuckyDogLogger.i("LuckyDogSDKImpl", "updateSettings is called");
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "updateSettings()", 1, "");
        ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
        if (iLuckyDogContainerService != null) {
            iLuckyDogContainerService.onAppSettingsUpdate(jSONObject);
        }
        if (jSONObject == null) {
            LuckyDogLogger.e("PageRouteContext", "configWithSettings() appSettings is null");
        } else {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject3 == null || (jSONObject2 = jSONObjectOptJSONObject3.optJSONObject("back_to_page_config")) == null) {
                jSONObject2 = new JSONObject();
            }
            PageRouteContext.LIZIZ(jSONObject2);
            try {
                SharePrefHelper.getInstance().setPref("key_page_route_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.con.bac21.PageRouteContext", "configWithAppSettings", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        KProperty[] kPropertyArr = PageReleaseManager.a;
        if (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyDog")) == null || (jSONObject3 = jSONObjectOptJSONObject2.optJSONObject("page_release_config")) == null) {
            jSONObject3 = new JSONObject();
        }
        PageReleaseManager pageReleaseManager = PageReleaseManager.j;
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKConfigManager, "LuckyDogSDKConfigManager.getInstance()");
        luckyDogSDKConfigManager.getClass();
        Application application = LuckyDogApiConfigManager.INSTANCE.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "LuckyDogSDKConfigManager.getInstance().application");
        pageReleaseManager.LJJ(application, jSONObject3);
        try {
            SharePrefHelper.getInstance().setPref("key_page_release_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ba.pagerelease.PageReleaseManager", "initWithAppSettings", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        KProperty[] kPropertyArr2 = PageMemCollectManager.a;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog")) == null || (jSONObject4 = jSONObjectOptJSONObject.optJSONObject("page_mem_collect_config")) == null) {
            jSONObject4 = new JSONObject();
        }
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initWithAppSettings config:");
            sb.append(jSONObject4);
            LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
        }
        PageMemCollectManager.g.getClass();
        PageMemCollectManager.LJIJJ(jSONObject4);
        SharePrefHelper.getInstance().setPref("key_page_collect_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void registerTimeTask(String str, int i) {
        ILuckyDogAdapterApi iLuckyDogAdapterApiLIZIZ = AnonymousClass1515.LIZIZ();
        if (iLuckyDogAdapterApiLIZIZ != null) {
            iLuckyDogAdapterApiLIZIZ.registerTimeTask(str, i, new C0JY9() { // from class: com.bytedance.ug.sdk.luckydog.base.keep.LuckyDogSDKImpl.2
                @Override // X.C0JY9
                public void onTimeUpdate(int i2, int i3, Map<String, Integer> map) {
                    LuckyDogTaskManager.INSTANCE.updateDuration(i2, i3, map, false);
                }
            });
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void registerBridgeV3(WebView webView, Lifecycle lifecycle) {
        if (webView != null) {
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0gEr
                @BridgeMethod("luckycatGetUnionInfo")
                public final void getUnionInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("activity_id") String str) throws JSONException {
                    if (iBridgeContext != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            DeviceDialogManager.FromAppUnionInfo fromAppUnionInfo = DeviceDialogManager.getInstance().getFromAppUnionInfo(str);
                            if (fromAppUnionInfo != null) {
                                jSONObject.put("from_app_id", fromAppUnionInfo.fromAppId);
                                jSONObject.put("from_act_hash", fromAppUnionInfo.fromActHash);
                                jSONObject.put("current_app_id", fromAppUnionInfo.curAppId);
                                jSONObject.put("current_act_hash", fromAppUnionInfo.curActHash);
                                LuckyDogLogger.i("LuckycatGetUnionInfoModule", O.C("getUnionInfo() 返回冲突信息 fromAid = ", fromAppUnionInfo.fromAppId));
                            } else {
                                LuckyDogLogger.i("LuckycatGetUnionInfoModule", "LuckycatGetUnionInfo() 没有冲突信息");
                            }
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject, "success"));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.con.br.LuckycatGetUnionInfoModule", "getUnionInfo", "org/json/JSONException", ProfileManager.VERSION);
                            LuckyDogLogger.i("LuckycatGetUnionInfoModule", e.getLocalizedMessage());
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "failed"));
                        }
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0gEb
                @BridgeMethod("luckycatDeleteUnionInfo")
                public final void deleteUnionInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("activity_id") String str) {
                    if (iBridgeContext != null) {
                        DeviceDialogManager.getInstance().deleteFromAppUnionInfo(str);
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0gEg
                @BridgeMethod("luckycatStartVibrate")
                public final void startVibrate(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("duration") long j) {
                    if (iBridgeContext != null) {
                        if (C1162070gEk.LIZ.LIZ(j)) {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                        } else {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "failed"));
                        }
                    }
                }
            }, webView);
            JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
            jsBridgeManager.registerJsBridgeWithWebView(new Object() { // from class: X.0gEj
                @BridgeMethod("luckycatStopVibrate")
                public final void stopVibrate(@BridgeContext IBridgeContext iBridgeContext) {
                    if (iBridgeContext != null) {
                        C1162070gEk.LIZ.LIZIZ();
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                    }
                }
            }, webView);
            jsBridgeManager.registerJsEvent("luckycatSubscribeSettingsData", "protected");
            ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
            if (iLuckyDogWindowConfigLIZJ != null) {
                iLuckyDogWindowConfigLIZJ.registerBridgeV3(webView, lifecycle);
            }
            ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
            if (iLuckyBusinessApiLIZ != null) {
                iLuckyBusinessApiLIZ.registerBridgeV3(webView, lifecycle);
            }
        }
        C1159340gAL.onCheckStaticEvent("LuckyDogSDKImpl", "registerBridgeV3()", 1, "");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public synchronized void onDogPluginReady(LuckyDogConfig luckyDogConfig, ILuckyDogSDKInitCallback iLuckyDogSDKInitCallback) {
        LuckyDogLogger.i("LuckyDogSDKImpl", "onDogPluginReady() called");
        if (this.mDogPluginInit.get()) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "SDK已经初始化过了，此次初始化操作忽略");
            return;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        Application application = luckyDogApiConfigManager.getApplication();
        C1146870fqE.LIZ.LIZJ(application, luckyDogConfig);
        if (luckyDogApiConfigManager.getAppId() == 2329) {
            LuckyDogTaskManager.INSTANCE.init();
        }
        IContainerService iContainerService = (IContainerService) UgServiceMgr.get(IContainerService.class);
        if (iContainerService != null) {
            iContainerService.registerXBridges(C1161960gEZ.LIZ());
        }
        RootUtils.LIZ();
        ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
        if (iLuckyBusinessApiLIZ != null) {
            iLuckyBusinessApiLIZ.innerInit();
        }
        String deviceId = luckyDogApiConfigManager.getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "onConfigUpdate from ConfigUpdateManager");
            ConfigUpdateManager.getInstance().init(new ConfigUpdateManager.ICallback() { // from class: com.bytedance.ug.sdk.luckydog.base.keep.LuckyDogSDKImpl.1
                @Override // com.bytedance.ug.sdk.luckydog.base.keep.ConfigUpdateManager.ICallback
                public void onConfigUpdate(String str) {
                    LuckyDogSDKImpl.this.onDeviceIdUpdateInner(str);
                }
            });
        } else {
            LuckyDogLogger.i("LuckyDogSDKImpl", "onConfigUpdate from self");
            onDeviceIdUpdateInner(deviceId);
        }
        C204944151f.LIZLLL();
        luckyDogApiConfigManager.onSecurityEvent(luckyDogApiConfigManager.getAppId(), "luckydog_init");
        LuckyDogEventHelper.onConsumeTimeEvent("onDogPluginReady", System.currentTimeMillis() - LuckyDogSDKApiManager.getInstance().getRegisterTimestamp());
        this.mDogPluginInit.set(true);
        LuckyDogLogger.i("LuckyDogSDKImpl", "onDogPluginReady() dogPluginInit设置为true");
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.notifyDogPluginInitListener();
            iLuckyDogService.cleanDogPluginInitListener();
        }
        final ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iLuckyDogSettingsService != null) {
            ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.STATIC;
            iLuckyDogSettingsService.registerUpdateSettingFinishHandler(channel, new IUpdateSettingFinishListener() { // from class: X.152Z
                @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener
                public final void onUpdateSettingFinish(ILuckyDogCommonSettingsService.Channel channel2, boolean z) {
                    this.LIZ.lambda$onDogPluginReady$0(iLuckyDogSettingsService, channel2, z);
                }
            });
            if (iLuckyDogSettingsService.firstSettingHasRequestBack(channel)) {
                onSettingsCancelPopup(iLuckyDogSettingsService);
            }
        }
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.checkShowColdPopup();
        }
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ2 = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ2 != null) {
            iLuckyDogWindowConfigLIZJ2.checkShowFlexibleDialog();
        }
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ3 = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ3 != null) {
            iLuckyDogWindowConfigLIZJ3.checkShowNotification();
        }
        initLuckyDogContainer();
        UgServiceMgr.set(ILuckyDogContainerLifeCycleService.class, new LuckyDogContainerService());
        UgServiceMgr.set(InterfaceC1158190g8U.class, new InterfaceC1158190g8U() { // from class: X.152X
            @Override // com.bytedance.ug.sdk.service.IUgService
            public final String name() {
                return "LuckyPageReleaseService";
            }

            @Override // X.InterfaceC1158190g8U
            public final boolean LJJIIJ(String str) {
                PageReleaseManager.j.getClass();
                Boolean bool = PageReleaseManager.d.get(str);
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.InterfaceC1158190g8U
            public final void LJJIIZ(String str, InterfaceC205015153y interfaceC205015153y) {
                PageReleaseManager.j.getClass();
                PageReleaseManager.e.put(str, interfaceC205015153y);
            }
        });
        if (application != null) {
            KProperty[] kPropertyArr = PageReleaseManager.a;
            String cache = SharePrefHelper.getInstance().getPref("key_page_release_config", "");
            Intrinsics.checkExpressionValueIsNotNull(cache, "cache");
            if (cache.length() > 0) {
                PageReleaseManager.j.LJJ(application, new JSONObject(cache));
            }
            PageMemCollectManager.LJIL(application);
        }
        String cache2 = SharePrefHelper.getInstance().getPref("key_page_route_config", "");
        Intrinsics.checkExpressionValueIsNotNull(cache2, "cache");
        if (cache2.length() > 0) {
            PageRouteContext.LIZIZ(new JSONObject(cache2));
        }
        handlePending();
        LuckyDogLogger.i("LuckyDogSDKImpl", "Dog Plugin 初始化完毕");
        if (iLuckyDogSDKInitCallback != null) {
            iLuckyDogSDKInitCallback.onInitFinish(luckyDogConfig);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api_version_code = ");
        sb.append(LuckyDogUtils.getLuckyDogApiVersionName());
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sdk_version_code = ");
        sb2.append(LuckyDogUtils.getLuckyDogSdkVersionName());
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDogPluginReady$0(ILuckyDogSettingsService iLuckyDogSettingsService, ILuckyDogCommonSettingsService.Channel channel, boolean z) {
        if (z) {
            onSettingsCancelPopup(iLuckyDogSettingsService);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void backToPage(String str, int i, String str2) throws JSONException {
        C1162230gF0 c1162230gF0 = new C1162230gF0(str, i, str2);
        PageRouteContext.LJ.getClass();
        PageRouteContext.LIZ(c1162230gF0);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public void onProcessPopupDialog(ColdPopupModel coldPopupModel, PopupModel popupModel, String str) {
        ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
        if (iLuckyDogWindowConfigLIZJ != null) {
            iLuckyDogWindowConfigLIZJ.onProcessPopupDialog(coldPopupModel, popupModel, null, str);
        }
    }

    private boolean openSchemaWithContainer(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
        ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
        if (iLuckyDogContainerService == null) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "openSchemaWithContainer(), service 为空，return false");
            return false;
        }
        return iLuckyDogContainerService.openSchema(context, str, iOpenSchemaCallback);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public boolean addShakeListener(String str, int i, IShakeListener iShakeListener) {
        if (this.mDogPluginInit.get() && AppSdkStatusManager.getInstance().getLuckyDogSdkEnable()) {
            ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
            if (iLuckyBusinessApiLIZ == null) {
                return false;
            }
            return iLuckyBusinessApiLIZ.addShakeListener(str, i, iShakeListener);
        }
        LuckyDogLogger.i("LuckyDogSDKImpl", "addShakeListener is called, but sdk hadn't init");
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi
    public boolean openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSchema(), schema = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogSDKImpl", StringBuilderCache.release(sb));
        if (SchemaUtils.isLuckyDogContainerSchema(str)) {
            LuckyDogLogger.i("LuckyDogSDKImpl", "openSchema(), 为dog的容器schema, 执行openSchemaWithContainer");
            openSchemaWithContainer(context, str, iOpenSchemaCallback);
            return true;
        }
        return false;
    }
}
