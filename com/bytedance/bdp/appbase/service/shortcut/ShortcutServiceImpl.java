package com.bytedance.bdp.appbase.service.shortcut;

import X.C0HCX;
import X.C0HFU;
import X.C1804890wxY;
import X.C441290HCa;
import X.C456080Hnn;
import X.C456090Hno;
import X.C457040HpL;
import X.C614702Le;
import X.InterfaceC1658606Ur;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.helper.SettingsHelper;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.bdp.appbase.service.shortcut.AddShortcutExperiment;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutManager;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutServiceImpl;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog2;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService;
import com.bytedance.bdp.serviceapi.hostimpl.shortcut.OnMiniAppWidgetStatusListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ShortcutServiceImpl extends ShortcutService {
    public final int MICRO_APK_SWITCH_OFF;
    public final String TAG;
    public final BdpAppContext a;
    public final int b;
    public final int c;
    public Boolean d;
    public final Lazy e;
    public final Lazy f;

    public final BdpAppContext getContext() {
        return this.a;
    }

    public final MicroApkManager LIZIZ() {
        return (MicroApkManager) this.f.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void doResumeActivity() {
        MicroApkManager microApkManagerLIZIZ = LIZIZ();
        if (!microApkManagerLIZIZ.LJ()) {
            microApkManagerLIZIZ.LIZ(null);
        }
    }

    public final ShortcutManager getMShortcutManager() {
        return (ShortcutManager) this.e.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public boolean isSupported() {
        String shortcutClassName;
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        if (hostInfo != null) {
            shortcutClassName = hostInfo.getShortcutClassName();
        } else {
            shortcutClassName = null;
        }
        return !TextUtils.isEmpty(shortcutClassName);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        Dialog dialog;
        ShortcutManager mShortcutManager = getMShortcutManager();
        Dialog dialog2 = mShortcutManager.LJFF;
        if (dialog2 != null && dialog2.isShowing() && (dialog = mShortcutManager.LJFF) != null) {
            dialog.dismiss();
        }
        C0HFU c0hfu = (C0HFU) mShortcutManager.LJII.getValue();
        synchronized (c0hfu) {
            c0hfu.LIZLLL(3);
            c0hfu.LIZ.clear();
            ((LinkedList) c0hfu.LIZIZ).clear();
        }
        try {
            ThreadMethodProxy.quitSafely(((HandlerThread) mShortcutManager.LJI.getValue()).getLooper());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.sho81", "rel", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(mShortcutManager.LIZIZ, "release with exception", e);
        }
        LIZIZ().LJFF();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public ShortcutEntity getShortcutEntityFromContext() throws JSONException {
        SchemaInfo.Host host;
        String schema;
        IAppInfo appInfo = getAppContext().getAppInfo();
        ShortcutEntity.Builder builder = new ShortcutEntity.Builder();
        String appId = appInfo.getAppId();
        String str = "";
        if (appId == null) {
            appId = "";
        }
        builder.setId(appId);
        builder.setLabel(appInfo.getAppName());
        builder.setIcon(appInfo.getIcon());
        builder.setLaunchClassName(((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getShortcutClassName());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("launch_from", "desktop");
            jSONObject.put("location", "short_cut");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.sho72", "glausch", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
        }
        String sdkInnerSceneByLaunchFrom = SettingsHelper.INSTANCE.getSdkInnerSceneByLaunchFrom(((SettingService) getAppContext().getService(SettingService.class)).getSDKRootSetting(), "desktop");
        SchemaInfo.Builder builder2 = new SchemaInfo.Builder();
        String appId2 = appInfo.getAppId();
        Intrinsics.checkNotNull(appId2);
        builder2.appId(appId2);
        int type = appInfo.getType();
        if (type != 2 && type != 7) {
            host = SchemaInfo.Host.MICROAPP;
        } else {
            host = SchemaInfo.Host.MICROGAME;
        }
        builder2.host(host);
        builder2.bdpLog(jSONObject);
        if (sdkInnerSceneByLaunchFrom == null) {
            sdkInnerSceneByLaunchFrom = "";
        }
        builder2.scene(sdkInnerSceneByLaunchFrom);
        builder2.customField("mp_name", appInfo.getAppName());
        builder2.customField("icon", appInfo.getIcon());
        SchemaInfo schemaInfoBuild = builder2.build();
        if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
            str = schema;
        }
        builder.setLaunchScheme(str);
        ShortcutEntity shortcutEntityBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(shortcutEntityBuild, "Builder().setId(appInfo.…hScheme(appInfo)).build()");
        return shortcutEntityBuild;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void isPangolinEnabled(PangolinEnabledCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Boolean bool = this.d;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            callback.onResult(bool.booleanValue());
        } else {
            this.d = Boolean.FALSE;
            callback.onResult(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.TAG = "ShortcutServiceImpl";
        this.b = 1;
        this.c = 2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 35));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 34));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int checkSwitch(String str) {
        int iContains;
        int i;
        int iOptInt;
        if (StringsKt__StringsJVMKt.equals$default(this.a.getAppInfo().getAppId(), str, false, 2, null) && !TextUtils.isEmpty(str)) {
            JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_stark_mini_apk");
            Set<String> apiWhiteList = ((SandboxAppService) this.a.getService(SandboxAppService.class)).getApiWhiteList();
            if (apiWhiteList != null) {
                boolean zContains = apiWhiteList.contains("_enableMicroApk");
                iContains = apiWhiteList.contains("_enablePangolin");
                i = zContains;
            } else {
                iContains = 0;
                i = 0;
            }
            if (miniAppSettings != null) {
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_stark_mini_apk");
                if (settingJson == null || (iOptInt = settingJson.optInt("micro_apk_switch", -1)) == -1) {
                    iOptInt = miniAppSettings.optInt("micro_apk_switch");
                }
                int i2 = iOptInt & i;
                int iOptInt2 = miniAppSettings.optInt("pangolin_switch") & iContains;
                if (i2 == 1) {
                    if (iOptInt2 == 1) {
                        BdpLogger.i(this.TAG, "switch: PANGOLIN_SWITCH_ON");
                        return this.c;
                    }
                    BdpLogger.i(this.TAG, "switch: MICRO_APK_SWITCH_ON");
                    return this.b;
                }
            }
            BdpLogger.i(this.TAG, "switch: MICRO_APK_SWITCH_OFF");
            return this.MICRO_APK_SWITCH_OFF;
        }
        BdpLogger.i(this.TAG, "switch: MICRO_APK_SWITCH_OFF app id mismatched");
        return this.MICRO_APK_SWITCH_OFF;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void getApkAndRequestInfoAndCheckApkStatus(ApkRequest request, ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        LIZIZ().LIZJ(request, apkInstallStatusCallback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void checkShortcut(final ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        checkMicroApk(new ApkRequest(request.getShortcutEntity().getId(), request.getRequestCaller()), new ApkInstallStatusCallback() { // from class: X.0HFV
            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
            public final void onResult(int i) {
                boolean z;
                if (i != 9 && i != 11) {
                    final ShortcutManager mShortcutManager = this.getMShortcutManager();
                    ShortcutRequest request2 = request;
                    final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    mShortcutManager.getClass();
                    Intrinsics.checkNotNullParameter(request2, "request");
                    BdpAppContext bdpAppContext = mShortcutManager.LIZ;
                    Looper looper = ((HandlerThread) mShortcutManager.LJI.getValue()).getLooper();
                    Intrinsics.checkNotNullExpressionValue(looper, "mHandlerThread.looper");
                    C0HFP c0hfp = new C0HFP(bdpAppContext, request2, looper);
                    c0hfp.LJFF = new C0HFX() { // from class: X.0HFW
                        @Override // X.C0HFX
                        public final void LIZJ(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                            ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                            if (shortcutResultCallback3 != null) {
                                shortcutResultCallback3.onSuccess(shortcutInfo);
                            }
                        }

                        @Override // X.C0HFX
                        public final void LIZ(ResultType resultType) {
                            Intrinsics.checkNotNullParameter(resultType, "resultType");
                            ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                            if (shortcutResultCallback3 != null) {
                                mShortcutManager.getClass();
                                shortcutResultCallback3.onFail(ShortcutManager.LIZ(resultType));
                            }
                        }
                    };
                    c0hfp.LIZLLL(c0hfp.LJIIIZ, 0L);
                    return;
                }
                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback;
                if (shortcutResultCallback3 == null) {
                    return;
                }
                if (i == 11) {
                    z = true;
                } else {
                    z = false;
                }
                shortcutResultCallback3.onSuccess(new ShortcutResultCallback.ShortcutInfo(true, z));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void checkMicroApk(final ApkRequest request, final ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (isSupported()) {
            LIZIZ().LIZJ(request, new ApkInstallStatusCallback() { // from class: X.0Hnl
                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
                public final void onResult(int i) {
                    if (i != 9 && i != 11) {
                        if (this.checkSwitch(request.getAppId()) != this.MICRO_APK_SWITCH_OFF) {
                            ApkInstallStatusCallback apkInstallStatusCallback2 = apkInstallStatusCallback;
                            if (apkInstallStatusCallback2 != null) {
                                apkInstallStatusCallback2.onResult(i);
                                return;
                            }
                            return;
                        }
                        ApkInstallStatusCallback apkInstallStatusCallback3 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback3 == null) {
                            return;
                        }
                        apkInstallStatusCallback3.onResult(1);
                        return;
                    }
                    ApkInstallStatusCallback apkInstallStatusCallback4 = apkInstallStatusCallback;
                    if (apkInstallStatusCallback4 == null) {
                        return;
                    }
                    apkInstallStatusCallback4.onResult(i);
                }
            });
        } else if (apkInstallStatusCallback != null) {
            apkInstallStatusCallback.onResult(8);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void addMicroApk(ApkRequest request, ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!isSupported()) {
            if (apkInstallStatusCallback != null) {
                apkInstallStatusCallback.onResult(8);
                return;
            }
            return;
        }
        MicroApkManager microApkManagerLIZIZ = LIZIZ();
        microApkManagerLIZIZ.getClass();
        C457040HpL c457040HpL = (C457040HpL) microApkManagerLIZIZ.LJIJ.getValue();
        c457040HpL.getClass();
        String identify = request.getAppId();
        synchronized (c457040HpL) {
            ArrayList<ApkInstallStatusCallback> arrayList = c457040HpL.LIZ.get(identify);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                ((LinkedList) c457040HpL.LIZIZ).offer(request);
                LinkedHashMap<String, ArrayList<ApkInstallStatusCallback>> linkedHashMap = c457040HpL.LIZ;
                Intrinsics.checkNotNullExpressionValue(identify, "identify");
                linkedHashMap.put(identify, arrayList);
            }
            if (apkInstallStatusCallback != null) {
                arrayList.add(apkInstallStatusCallback);
            }
        }
        if (c457040HpL.LIZJ() == 0) {
            c457040HpL.LJ();
        }
    }

    public final void checkShortcutStatus(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback) {
        C441290HCa c441290HCaLIZLLL = C0HCX.LIZLLL(this.a.getApplicationContext(), shortcutRequest.getShortcutEntity());
        if (c441290HCaLIZLLL.LIZ && !c441290HCaLIZLLL.LIZIZ) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onSuccess(null);
            }
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application applicationContext = this.a.getApplicationContext();
            String string = this.a.getApplicationContext().getString(R.string.bdpapp_m_added_desktop);
            Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…g.bdpapp_m_added_desktop)");
            toastUtils.showToast(applicationContext, string, 0);
            C1804890wxY.LIZIZ(this.a, C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "shortcut", shortcutRequest.LIZLLL);
            C1804890wxY.LJIIJ(this.a, "", C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "shortcut", shortcutRequest.LIZLLL, shortcutRequest.LJ);
            return;
        }
        if (shortcutResultCallback != null) {
            shortcutResultCallback.onFail(ShortcutResultCallback.ShortcutError.FAIL);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void installShortcut(final ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        boolean z;
        int iIntValue;
        Intrinsics.checkNotNullParameter(request, "request");
        if (checkSwitch(request.getShortcutEntity().getId()) != this.MICRO_APK_SWITCH_OFF) {
            z = true;
        } else {
            z = false;
        }
        if (DebugUtil.isLocalTest()) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application applicationContext = this.a.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local:添加桌面快捷方式类型...");
            sb.append(((Number) AddShortcutExperiment.LIZIZ.getValue()).intValue());
            toastUtils.showToast(applicationContext, StringBuilderCache.release(sb), 0);
        }
        List list = (List) LIZIZ().LJIIJJI.getValue();
        if (list != null && CollectionsKt___CollectionsKt.contains(list, this.a.getAppInfo().getAppId())) {
            iIntValue = 0;
        } else {
            iIntValue = ((Number) AddShortcutExperiment.LIZIZ.getValue()).intValue();
        }
        final ApkRequest apkRequest = new ApkRequest(request.getShortcutEntity().getId(), request.getRequestCaller());
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    if (z) {
                        LIZ(request, new ShortcutResultCallback() { // from class: X.0Hnh
                            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                            public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                                ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                                if (shortcutResultCallback2 != null) {
                                    shortcutResultCallback2.onSuccess(shortcutInfo);
                                }
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                            public final void onFail(ShortcutResultCallback.ShortcutError error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                final ShortcutServiceImpl shortcutServiceImpl = this;
                                final ShortcutRequest shortcutRequest = request;
                                final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                                final ApkRequest apkRequest2 = apkRequest;
                                shortcutServiceImpl.addWidget(shortcutRequest, new ShortcutResultCallback() { // from class: X.0Hng
                                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                    public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                                        ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                        if (shortcutResultCallback3 != null) {
                                            shortcutResultCallback3.onSuccess(shortcutInfo);
                                        }
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                    public final void onFail(ShortcutResultCallback.ShortcutError error2) {
                                        Intrinsics.checkNotNullParameter(error2, "error");
                                        if (error2 != ShortcutResultCallback.ShortcutError.USER_CANCEL) {
                                            shortcutServiceImpl.installMicroApk(shortcutRequest, shortcutResultCallback2, false, apkRequest2);
                                            return;
                                        }
                                        ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                        if (shortcutResultCallback3 == null) {
                                            return;
                                        }
                                        shortcutResultCallback3.onFail(error2);
                                    }
                                }, true);
                            }
                        }, true, apkRequest);
                        return;
                    } else {
                        checkShortcutStatus(request, new ShortcutResultCallback() { // from class: X.0HFm
                            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                            public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                                ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                                if (shortcutResultCallback2 != null) {
                                    shortcutResultCallback2.onSuccess(shortcutInfo);
                                }
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                            public final void onFail(ShortcutResultCallback.ShortcutError error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                final ShortcutServiceImpl shortcutServiceImpl = this;
                                final ShortcutRequest shortcutRequest = request;
                                final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                                shortcutServiceImpl.addWidget(shortcutRequest, new ShortcutResultCallback() { // from class: X.0HFl
                                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                    public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                                        ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                        if (shortcutResultCallback3 != null) {
                                            shortcutResultCallback3.onSuccess(shortcutInfo);
                                        }
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                    public final void onFail(ShortcutResultCallback.ShortcutError error2) {
                                        Intrinsics.checkNotNullParameter(error2, "error");
                                        if (error2 != ShortcutResultCallback.ShortcutError.USER_CANCEL) {
                                            shortcutServiceImpl.addShortcut(shortcutRequest, shortcutResultCallback2, false);
                                            return;
                                        }
                                        ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                        if (shortcutResultCallback3 == null) {
                                            return;
                                        }
                                        shortcutResultCallback3.onFail(error2);
                                    }
                                }, true);
                            }
                        });
                        return;
                    }
                }
                return;
            }
            if (z) {
                installMicroApk(request, shortcutResultCallback, false, apkRequest);
                return;
            } else {
                checkShortcutStatus(request, new ShortcutResultCallback() { // from class: X.0HFk
                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                    public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                        ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                        if (shortcutResultCallback2 != null) {
                            shortcutResultCallback2.onSuccess(shortcutInfo);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                    public final void onFail(ShortcutResultCallback.ShortcutError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        final ShortcutServiceImpl shortcutServiceImpl = this;
                        final ShortcutRequest shortcutRequest = request;
                        final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                        shortcutServiceImpl.addWidget(shortcutRequest, new ShortcutResultCallback() { // from class: X.0HFj
                            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                            public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                if (shortcutResultCallback3 != null) {
                                    shortcutResultCallback3.onSuccess(shortcutInfo);
                                }
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                            public final void onFail(ShortcutResultCallback.ShortcutError error2) {
                                Intrinsics.checkNotNullParameter(error2, "error");
                                if (error2 != ShortcutResultCallback.ShortcutError.USER_CANCEL) {
                                    shortcutServiceImpl.addShortcut(shortcutRequest, shortcutResultCallback2, false);
                                    return;
                                }
                                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                if (shortcutResultCallback3 == null) {
                                    return;
                                }
                                shortcutResultCallback3.onFail(error2);
                            }
                        }, true);
                    }
                });
                return;
            }
        }
        if (z) {
            installMicroApk(request, shortcutResultCallback, false, apkRequest);
        } else {
            addShortcut(request, shortcutResultCallback, false);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService
    public void addShortcut(ShortcutRequest request, ShortcutResultCallback shortcutResultCallback, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.LJ = z;
        C1804890wxY.LIZIZ(this.a, C1804890wxY.LIZ(request.getRequestCaller()), "shortcut", request.LIZLLL);
        if (!isSupported()) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onFail(ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED);
            }
            C1804890wxY.LJIIIZ(this.a, "fail", ResultType.FEATURE_UNSUPPORTED.getValue(), C1804890wxY.LIZ(request.getRequestCaller()), "shortcut", request.LIZLLL, z);
        }
        ShortcutManager mShortcutManager = getMShortcutManager();
        mShortcutManager.getClass();
        C0HFU c0hfu = (C0HFU) mShortcutManager.LJII.getValue();
        c0hfu.getClass();
        if (!c0hfu.LIZJ()) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(c0hfu.LIZLLL.LIZIZ, "ShortcutInstallQueue has been release");
                return;
            }
            return;
        }
        String identify = C0HCX.LIZJ(request.getShortcutEntity());
        ShortcutManager shortcutManager = c0hfu.LIZLLL;
        synchronized (c0hfu) {
            if (!c0hfu.LIZJ()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(shortcutManager.LIZIZ, "ShortcutInstallQueue has been release");
                }
            } else {
                ArrayList<ShortcutResultCallback> arrayList = c0hfu.LIZ.get(identify);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    ((LinkedList) c0hfu.LIZIZ).offer(request);
                    LinkedHashMap<String, ArrayList<ShortcutResultCallback>> linkedHashMap = c0hfu.LIZ;
                    Intrinsics.checkNotNullExpressionValue(identify, "identify");
                    linkedHashMap.put(identify, arrayList);
                }
                if (shortcutResultCallback != null) {
                    arrayList.add(shortcutResultCallback);
                }
            }
        }
        if (c0hfu.LIZIZ() == 1) {
            return;
        }
        c0hfu.LJ();
    }

    public final void addWidget(final ShortcutRequest shortcutRequest, final ShortcutResultCallback shortcutResultCallback, final boolean z) {
        String str;
        shortcutRequest.LJ = z;
        C1804890wxY.LIZIZ(this.a, C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "widget", false);
        BdpShortcutService bdpShortcutService = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (bdpShortcutService.isWidgetInstalled(appId)) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onSuccess(null);
            }
            if (DebugUtil.isLocalTest()) {
                ToastUtils.INSTANCE.showToast(this.a.getApplicationContext(), "local:widget已安装！", 0);
            }
            C1804890wxY.LJIIIZ(getAppContext(), "success", "", C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "widget", false, z);
            return;
        }
        final boolean z2 = false;
        BdpShortcutService bdpShortcutService2 = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
        int i = shortcutRequest.LIZ;
        if (i != 1) {
            if (i != 2) {
                str = "unknown";
            } else {
                str = "user_setting";
            }
        } else {
            str = "api";
        }
        bdpShortcutService2.checkCanShowDesktopGuide("micro_app", str, new Function1<Boolean, Unit>() { // from class: com.bytedance.bdp.appbase.service.shortcut.ShortcutServiceImpl.addWidget.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                String str2;
                if (bool.booleanValue()) {
                    if (DebugUtil.isLocalTest()) {
                        ToastUtils.INSTANCE.showToast(ShortcutServiceImpl.this.getContext().getApplicationContext(), "local:添加1*1widget...", 0);
                    }
                    BdpShortcutService bdpShortcutService3 = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
                    String appId2 = ShortcutServiceImpl.this.getAppContext().getAppInfo().getAppId();
                    String str3 = "";
                    if (appId2 == null) {
                        appId2 = "";
                    }
                    String icon = ShortcutServiceImpl.this.getAppContext().getAppInfo().getIcon();
                    String appName = ShortcutServiceImpl.this.getAppContext().getAppInfo().getAppName();
                    SchemaInfo.Builder builder = new SchemaInfo.Builder();
                    builder.host(SchemaInfo.Host.MICROAPP);
                    String appId3 = ShortcutServiceImpl.this.getAppContext().getAppInfo().getAppId();
                    if (appId3 != null) {
                        str3 = appId3;
                    }
                    builder.appId(str3);
                    builder.bdpLogLaunchFrom("desktop");
                    builder.bdpLogLocation("widget");
                    builder.scene(bdpShortcutService3.getScene());
                    String strValueOf = String.valueOf(builder.build());
                    int i2 = shortcutRequest.LIZ;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            str2 = "unknown";
                        } else {
                            str2 = "user_setting";
                        }
                    } else {
                        str2 = "api";
                    }
                    final ShortcutServiceImpl shortcutServiceImpl = ShortcutServiceImpl.this;
                    final ShortcutRequest shortcutRequest2 = shortcutRequest;
                    final boolean z3 = z2;
                    final boolean z4 = z;
                    final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    bdpShortcutService3.showDesktopGuide(appId2, icon, appName, strValueOf, "micro_app", str2, new OnMiniAppWidgetStatusListener() { // from class: X.0HFi
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.OnMiniAppWidgetStatusListener
                        public final void onDenied() {
                            C1804890wxY.LJIIIZ(shortcutServiceImpl.getAppContext(), "fail", "user cancel", C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "widget", z3, false);
                            ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                            if (shortcutResultCallback3 != null) {
                                shortcutResultCallback3.onFail(ShortcutResultCallback.ShortcutError.USER_CANCEL);
                            }
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.OnMiniAppWidgetStatusListener
                        public final void onWidgetInstalled() {
                            C1804890wxY.LJIIIZ(shortcutServiceImpl.getAppContext(), "success", "", C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "widget", z3, z4);
                            ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                            if (shortcutResultCallback3 != null) {
                                shortcutResultCallback3.onSuccess(null);
                            }
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.OnMiniAppWidgetStatusListener
                        public final void onFailed(String errMsg) {
                            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                            C1804890wxY.LJIIIZ(shortcutServiceImpl.getAppContext(), "fail", errMsg, C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "widget", z3, z4);
                            ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                            if (shortcutResultCallback3 != null) {
                                shortcutResultCallback3.onFail(ShortcutResultCallback.ShortcutError.FAIL);
                            }
                        }
                    });
                } else {
                    C1804890wxY.LJIIIZ(ShortcutServiceImpl.this.getAppContext(), "fail", ApkInstallStatusCallback.Companion.getStatusValue(8), C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "widget", z2, z);
                    ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback;
                    if (shortcutResultCallback3 != null) {
                        shortcutResultCallback3.onFail(ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZ(final ShortcutRequest shortcutRequest, final ShortcutResultCallback shortcutResultCallback, final boolean z, final ApkRequest apkRequest) {
        ((ShortcutService) this.a.getService(ShortcutService.class)).getApkAndRequestInfoAndCheckApkStatus(apkRequest, new ApkInstallStatusCallback() { // from class: X.0Hni
            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
            public final void onResult(int i) {
                apkRequest.LJII = i;
                if (i != 5 && i != 9 && i != 11) {
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onFail(ShortcutResultCallback.ShortcutError.FAIL);
                        return;
                    }
                    return;
                }
                ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback;
                if (shortcutResultCallback3 != null) {
                    shortcutResultCallback3.onSuccess(null);
                }
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Application applicationContext = this.getContext().getApplicationContext();
                String string = this.getContext().getApplicationContext().getString(R.string.bdpapp_m_added_desktop);
                Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…g.bdpapp_m_added_desktop)");
                toastUtils.showToast(applicationContext, string, 0);
                C1804890wxY.LIZIZ(this.getContext(), C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "apk", false);
                C1804890wxY.LJIIJ(this.getContext(), ApkInstallStatusCallback.Companion.getStatusValue(i), C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "apk", false, z);
            }
        });
    }

    public final void installMicroApk(final ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback, final boolean z, final ApkRequest apkRequest) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(apkRequest, "apkRequest");
        request.LJ = z;
        Intrinsics.checkNotNullExpressionValue(request.LJFF, "request.shortcutAgreementList");
        if (!r1.isEmpty()) {
            Lazy lazy = AddShortcutExperiment.LIZ;
            if (((Boolean) AddShortcutExperiment.LJII.getValue()).booleanValue()) {
                LIZ(request, new ShortcutResultCallback() { // from class: X.0Hnj
                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                    public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                        ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                        if (shortcutResultCallback2 != null) {
                            shortcutResultCallback2.onSuccess(null);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                    public final void onFail(ShortcutResultCallback.ShortcutError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Lazy lazy2 = AddShortcutExperiment.LIZ;
                        if (((Boolean) AddShortcutExperiment.LJIIIIZZ.getValue()).booleanValue()) {
                            final ShortcutServiceImpl shortcutServiceImpl = this;
                            final ShortcutRequest shortcutRequest = request;
                            final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                            final boolean z2 = z;
                            final ApkRequest apkRequest2 = apkRequest;
                            shortcutServiceImpl.checkShortcutStatus(shortcutRequest, new ShortcutResultCallback() { // from class: X.0Hnk
                                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                                    ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                    if (shortcutResultCallback3 != null) {
                                        shortcutResultCallback3.onSuccess(shortcutInfo);
                                    }
                                }

                                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                public final void onFail(ShortcutResultCallback.ShortcutError error2) {
                                    Intrinsics.checkNotNullParameter(error2, "error");
                                    shortcutServiceImpl.showMicroApkDialog(shortcutRequest, shortcutResultCallback2, z2, apkRequest2);
                                }
                            });
                            return;
                        }
                        this.showMicroApkDialog(request, shortcutResultCallback, z, apkRequest);
                    }
                }, z, apkRequest);
                return;
            } else {
                showMicroApkDialog(request, shortcutResultCallback, z, apkRequest);
                return;
            }
        }
        BdpLogger.i(this.TAG, "apk Missing shortcutOptions, downgrade to shortcut");
        request.LIZLLL = true;
        if (((Boolean) AddShortcutExperiment.LJIIIZ.getValue()).booleanValue()) {
            LIZ(request, new ShortcutResultCallback() { // from class: X.0HFn
                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onSuccess(null);
                    }
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public final void onFail(ShortcutResultCallback.ShortcutError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.addShortcut(request, shortcutResultCallback, z);
                }
            }, z, apkRequest);
        } else {
            addShortcut(request, shortcutResultCallback, z);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Hnf] */
    public final void showMicroApkDialog(final ShortcutRequest shortcutRequest, final ShortcutResultCallback shortcutResultCallback, final boolean z, final ApkRequest apkRequest) {
        C1804890wxY.LIZIZ(this.a, C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "apk", false);
        ?? r5 = new InterfaceC1658606Ur() { // from class: X.0Hnf
            @Override // X.InterfaceC1658606Ur
            public final void confirm() {
                final ShortcutServiceImpl shortcutServiceImpl = this;
                ApkRequest apkRequest2 = apkRequest;
                final ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                final ShortcutRequest shortcutRequest2 = shortcutRequest;
                final boolean z2 = z;
                shortcutServiceImpl.addMicroApk(apkRequest2, new ApkInstallStatusCallback() { // from class: X.0Hne
                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
                    public final void onResult(int i) {
                        if (i != 0) {
                            if (i != 5 && i != 9 && i != 11) {
                                if (i == 10 && Build.VERSION.SDK_INT >= 26 && !shortcutServiceImpl.getContext().getApplicationContext().getPackageManager().canRequestPackageInstalls()) {
                                    BasicUiService basicUiService = (BasicUiService) shortcutServiceImpl.getContext().getService(BasicUiService.class);
                                    String string = shortcutServiceImpl.getAppContext().getApplicationContext().getString(R.string.__res_0x7f110cdd);
                                    Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…on_microapp_install_deny)");
                                    basicUiService.showToast(string, 1000L);
                                    ShortcutResultCallback shortcutResultCallback3 = shortcutResultCallback2;
                                    if (shortcutResultCallback3 != null) {
                                        shortcutResultCallback3.onFail(ShortcutResultCallback.ShortcutError.PERMISSION_DENY);
                                    }
                                    C1804890wxY.LJIIIZ(shortcutServiceImpl.getContext(), "fail", ApkInstallStatusCallback.Companion.getStatusValue(0), C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "apk", false, z2);
                                    return;
                                }
                                ShortcutResultCallback shortcutResultCallback4 = shortcutResultCallback2;
                                if (shortcutResultCallback4 != null) {
                                    shortcutResultCallback4.onFail(ShortcutResultCallback.ShortcutError.FAIL);
                                }
                                C1804890wxY.LJIIIZ(shortcutServiceImpl.getContext(), "fail", ApkInstallStatusCallback.Companion.getStatusValue(i), C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "apk", false, z2);
                                return;
                            }
                            ShortcutResultCallback shortcutResultCallback5 = shortcutResultCallback2;
                            if (shortcutResultCallback5 != null) {
                                shortcutResultCallback5.onSuccess(null);
                            }
                            C1804890wxY.LJIIIZ(shortcutServiceImpl.getContext(), "success", ApkInstallStatusCallback.Companion.getStatusValue(i), C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "apk", false, z2);
                            return;
                        }
                        BasicUiService basicUiService2 = (BasicUiService) shortcutServiceImpl.getContext().getService(BasicUiService.class);
                        String string2 = shortcutServiceImpl.getAppContext().getApplicationContext().getString(R.string.__res_0x7f110cdd);
                        Intrinsics.checkNotNullExpressionValue(string2, "appContext.applicationCo…on_microapp_install_deny)");
                        basicUiService2.showToast(string2, 1000L);
                        ShortcutResultCallback shortcutResultCallback6 = shortcutResultCallback2;
                        if (shortcutResultCallback6 != null) {
                            shortcutResultCallback6.onFail(ShortcutResultCallback.ShortcutError.PERMISSION_DENY);
                        }
                        C1804890wxY.LJIIIZ(shortcutServiceImpl.getContext(), "fail", ApkInstallStatusCallback.Companion.getStatusValue(i), C1804890wxY.LIZ(shortcutRequest2.getRequestCaller()), "apk", false, z2);
                    }
                });
            }

            @Override // X.InterfaceC1658606Ur
            public final void cancel() {
                BdpLogger.i(this.TAG, "ShortCutConfirmDialog cancel");
                ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                if (shortcutResultCallback2 != null) {
                    shortcutResultCallback2.onFail(ShortcutResultCallback.ShortcutError.FAIL);
                }
                C1804890wxY.LJIIIZ(this.getContext(), "cancel", ApkInstallStatusCallback.Companion.getStatusValue(3), C1804890wxY.LIZ(shortcutRequest.getRequestCaller()), "apk", false, z);
            }
        };
        if (((Boolean) AddShortcutExperiment.LJI.getValue()).booleanValue()) {
            C456090Hno c456090Hno = MicroApkConfirmDialog2.Companion;
            Activity currentActivity = getAppContext().getCurrentActivity();
            List<C614702Le> list = shortcutRequest.LJFF;
            Intrinsics.checkNotNullExpressionValue(list, "request.shortcutAgreementList");
            BdpAppContext appContext = getAppContext();
            c456090Hno.getClass();
            C456090Hno.LIZ(currentActivity, list, r5, appContext);
            return;
        }
        C456080Hnn c456080Hnn = MicroApkConfirmDialog.Companion;
        Activity currentActivity2 = getAppContext().getCurrentActivity();
        List<C614702Le> list2 = shortcutRequest.LJFF;
        Intrinsics.checkNotNullExpressionValue(list2, "request.shortcutAgreementList");
        BdpAppContext appContext2 = getAppContext();
        c456080Hnn.getClass();
        C456080Hnn.LIZ(currentActivity2, list2, r5, appContext2);
    }
}
