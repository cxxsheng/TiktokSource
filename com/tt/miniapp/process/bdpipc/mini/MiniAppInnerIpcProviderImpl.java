package com.tt.miniapp.process.bdpipc.mini;

import X.C0IZZ;
import X.C472820IZh;
import X.C482860Ipt;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.language.LocaleUtils;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.PreTaskDefine;
import com.tt.miniapp.PreloadDegradeStrategy;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.BdpTopApiOptPreloader;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.reader.IBdpReaderService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayCenter;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayResult;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.service.hostevent.HostEventMiniAppService;
import com.tt.miniapp.storage.kv.StorageUtils;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.CheckSchemaUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniAppInnerIpcProviderImpl implements MiniAppInnerIpcProvider {
    public static final Object mLock = new Object();

    public static /* synthetic */ List LIZIZ(List list, Flow flow) {
        lambda$preloadPackage$3(list, flow);
        return list;
    }

    public static /* synthetic */ Exception LJFF(PkgReader pkgReader, int i, Exception exc, Flow flow) {
        lambda$preloadPackage$4(pkgReader, i, exc, flow);
        return exc;
    }

    public static /* synthetic */ List lambda$preloadPackage$3(List list, Flow flow) {
        return list;
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void syncTTRequestPrefetchInfo(String str, String str2) {
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void transferPrefetchInfo(Bundle bundle) {
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void notifyUpdateSnapshot() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppInnerIpcProviderImpl", "notifyUpdateSnapshot");
        }
        BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                for (BdpAppContext bdpAppContext : AppContextManager.getAllAppContext()) {
                    if (bdpAppContext instanceof MiniAppContext) {
                        ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).notifyUpdateSnapShot();
                    }
                }
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void deleteSharedPreferences() {
        BdpLogger.i("MiniAppInnerIpcProviderImpl", "Start delete SharedPreferences in subprogress");
        for (String str : MiniAppLocalCacheManager.INSTANCE.getAllInstalledApp()) {
            try {
                StorageUtils.INSTANCE.deleteSharedPreferences(str);
                ((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).deleteSharedPreferences(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Delete SharedPreferences success in subprogress for appId: ");
                sb.append(str);
                BdpLogger.d("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl", "deleteSharedPreferences", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Delete SharedPreferences failed in subprogress for appId: ");
                sb2.append(str);
                BdpLogger.e("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb2), th);
            }
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void preloadLiveInteractRuntime(SchemaInfo schemaInfo) {
        BdpPool.execute(BdpTask.TaskType.OWN, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TMARuntime.JsRuntimeType jsRuntimeType = TMARuntime.JsRuntimeType.LIVEINTERACT;
                PreloadEntryType.Companion companion = PreloadEntryType.Companion;
                JsRuntimeCache.preloadIdleJsc("", jsRuntimeType, companion.from("preload_live_interact_runtime"));
                WebPageCache.preloadIdleWeb("", companion.from("preload_live_interact_runtime"), null);
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void updateAnchorBtnState(String str) {
        final BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null) {
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ((MiniAppViewService) appContextByAppId.getService(MiniAppViewService.class)).getMiniAppView().getAnchorView().update();
                }
            });
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public String getAppXContextCurrentUrl(String str) {
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null) {
            return ((MiniAppViewService) appContextByAppId.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl();
        }
        return null;
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public Bundle getDebugInfo(String str) {
        IAppInfo appInfo;
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str);
        if (appContextByUniqueId == null || (appInfo = appContextByUniqueId.getAppInfo()) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TITLE, appInfo.getAppName());
        bundle.putString("icon", appInfo.getIcon());
        return bundle;
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void notifyLangChangeEvent(String str) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeLanguageTo ");
            sb.append(str);
            BdpLogger.d("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb));
        }
        final Locale localeString2Locale = LocaleUtils.string2Locale(str);
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LocaleManager.getInst().notifyLangChange(BdpBaseApp.getApplication(), localeString2Locale);
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void sendToWebviewDebuggerMessage(final String str, final String str2) {
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpAppContext appContextByUniqueId;
                AppbrandViewWindowBase topNormalViewWindow;
                AppbrandSinglePage currentPage;
                BaseRenderView renderView;
                String str3 = str;
                if (str3 != null) {
                    appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str3);
                } else {
                    appContextByUniqueId = null;
                }
                if (!(appContextByUniqueId instanceof MiniAppContext) || (topNormalViewWindow = ((MiniAppViewService) appContextByUniqueId.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null || (renderView = currentPage.getRenderView()) == null) {
                    return;
                }
                renderView.getDebugger().LIZIZ(str2);
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void sendAudioStatus(String str, AudioStatus audioStatus) {
        try {
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
            if (appContextByAppId != null) {
                ((AudioCrossServiceImpl) appContextByAppId.getService(AudioCrossServiceImpl.class)).sendAudioStatus(audioStatus);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl", "sendAudioStatus", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppInnerIpcProviderImpl", e);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void sendToV8DebuggerMessage(String str, final String str2) {
        BdpAppContext appContextByUniqueId;
        if (str != null && (appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str)) != null) {
            Chain<JsRuntime> chainLoadJsRuntime = ((JsRuntimeService) appContextByUniqueId.getService(JsRuntimeService.class)).loadJsRuntime();
            chainLoadJsRuntime.postOnCPU();
            chainLoadJsRuntime.certain((ICertainCall<JsRuntime, N>) new ICertainCall<JsRuntime, Object>() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.7
                @Override // com.bytedance.bdp.appbase.chain.ICertainCall
                public Object call(JsRuntime jsRuntime, Throwable th, Flow flow) {
                    if (jsRuntime != null && jsRuntime.getDebugger() != null) {
                        jsRuntime.getDebugger().sendMessageToV8(JsonUtils.safeToJsonObj(str2));
                    }
                    return null;
                }
            }).start();
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public String prepareLaunch(final SchemaInfo schemaInfo, final SafeBundle safeBundle) {
        if (schemaInfo == null) {
            BdpLogger.e("MiniAppInnerIpcProviderImpl", "#prepareLaunch (failed: SchemaInfo is null)");
            return "SchemaInfo is null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareLaunch_");
        sb.append(schemaInfo.getAppId());
        String strRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(strRelease);
        chainCreate.trace("MiniAppInnerIpcProviderImpl.prepareLaunch");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onOWN();
        builder.nonCancel();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        Chain<N> map = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Object obj, Flow flow) {
                LaunchInfo bindLaunchInfo;
                BlockALog.startBlock();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!AppContextManager.checkStartupValid(schemaInfo, safeBundle)) {
                    return null;
                }
                SchemaInfo schemaInfo2 = schemaInfo;
                Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
                BdpAppContext bdpAppContextBindAppContext = AppContextManager.bindAppContext(schemaInfo2, C482860Ipt.LIZ(), null);
                if (bdpAppContextBindAppContext == null) {
                    BdpLogger.e("MiniAppInnerIpcProviderImpl", "#prepareLaunch bindAppContext failed");
                    return null;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                LaunchData launchDataCreateLaunchData = LaunchData.createLaunchData(false, safeBundle);
                BdpAppContextLogger log = bdpAppContextBindAppContext.getLog();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#prepareLaunch dur=");
                sb2.append(jCurrentTimeMillis2);
                sb2.append(" routeId=");
                sb2.append(launchDataCreateLaunchData.routeId);
                sb2.append(" appContext_uniqueId=");
                sb2.append(bdpAppContextBindAppContext.getUniqueId());
                sb2.append(" appId=");
                sb2.append(schemaInfo.getAppId());
                log.i("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb2));
                JSONObject jSONObjectLaunchWithBaseInit = MiniAppPreload.launchWithBaseInit();
                MiniAppPreload.afterFirstLaunchPreload(ProcessType.MiniAppX, schemaInfo);
                if (jSONObjectLaunchWithBaseInit != null) {
                    BdpLogger.e("MiniAppInnerIpcProviderImpl", "init miniapp fail");
                    PageTimeline pageTimeline = (PageTimeline) bdpAppContextBindAppContext.getService(PageTimeline.class);
                    String str = launchDataCreateLaunchData.routeId;
                    String appId = schemaInfo.getAppId();
                    ErrorCode.MAIN main = ErrorCode.MAIN.SDK_INIT_ERROR;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("prepareLaunch miniappInit:");
                    sb3.append(jSONObjectLaunchWithBaseInit);
                    pageTimeline.failedAndCollectEnd(str, appId, new ErrorCodeEvent(main, StringBuilderCache.release(sb3), null, null));
                    return null;
                }
                if (!((LaunchScheduler) bdpAppContextBindAppContext.getService(LaunchScheduler.class)).startLaunch(schemaInfo, launchDataCreateLaunchData, "binder") && (bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(schemaInfo.getAppId())) != null && bindLaunchInfo.curStatus().level < LaunchStatus.Ready.INSTANCE.level) {
                    ((PageTimeline) bdpAppContextBindAppContext.getService(PageTimeline.class)).collectEndOfNotReady(launchDataCreateLaunchData.routeId, schemaInfo.getAppId(), "prepareLaunch no double ready!");
                }
                return null;
            }
        });
        map.unlock(strRelease);
        map.start();
        return "suc";
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void showSchemaCheckFailDialog(String str, String str2, boolean z) {
        CheckSchemaUtil.showSchemaCheckFailDialog(str, str2, z);
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void dispatchHostEventToMiniApp(String str, String str2, String str3) {
        dispatchHostEventToMiniApp("", str, str2, str3);
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void notifyLiveCastCommand(String str, String str2, Bundle bundle) {
        LiveCastController.INSTANCE.executeCommand(str, str2, bundle);
    }

    public static /* synthetic */ Chain lambda$preloadPackage$5(final int i, final PkgReader pkgReader, Flow flow) {
        return pkgReader.waitDecoderFinish().map(new ICnCall() { // from class: X.0IqD
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow2) {
                Exception exc = (Exception) obj;
                MiniAppInnerIpcProviderImpl.LJFF(pkgReader, i, exc, flow2);
                return exc;
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void preloadContext(String str, String str2, Bundle bundle) {
        ExtraParams extraParamsCreate;
        Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
        MiniAppContextCreator miniAppContextCreatorLIZ = C482860Ipt.LIZ();
        if (bundle != null) {
            extraParamsCreate = ExtraParams.create(bundle);
        } else {
            extraParamsCreate = null;
        }
        AppContextManager.preloadContext(miniAppContextCreatorLIZ, str, str2, extraParamsCreate);
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public BDPAudioFocusRequest.Result acquireAudioFocusAndListen(String str, String str2, final IpcBaseCallback<String> ipcBaseCallback) {
        try {
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
            if (appContextByAppId == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("acquireAudioFocusAndListen failed, appContext is null ");
                sb.append(str);
                ipcBaseCallback.onResponse(-1, StringBuilderCache.release(sb), null);
                return null;
            }
            return ((MediaService) appContextByAppId.getService(MediaService.class)).acquireAudioFocus(new BDPAudioFocusRequest(BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT, BDPAudioFocusRequest.Usage.USAGE_MEDIA, BDPAudioFocusRequest.Companion.convertToShareMode(str2), new BDPAudioFocusRequest.OnAudioFocusChangedListener() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.11
                @Override // com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.OnAudioFocusChangedListener
                public void onAudioFocusChanged(String str3) {
                    ipcBaseCallback.onResponse(0, "acquireAudioFocusAndListen success", str3);
                }
            }));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl", "acquireAudioFocusAndListen", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("acquireAudioFocusAndListen failed");
            sb2.append(e.getMessage());
            ipcBaseCallback.onResponse(-2, StringBuilderCache.release(sb2), null);
            return null;
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void getSnapShot(final String str, final String str2, final int i, final IpcBaseCallback<String> ipcBaseCallback) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpAppContext appContextByAppId;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                String str3 = str2;
                final Activity currentActivity = null;
                if ((str3 != null && (appContextByAppId = AppContextManager.getAppContextByUniqueId(str3)) != null) || (appContextByAppId = AppContextManager.getAppContextByAppId(str)) != null) {
                    currentActivity = appContextByAppId.getCurrentActivity();
                }
                try {
                    final Bitmap snapshot = SnapshotManager.getSnapshot(currentActivity, i, true);
                    BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            String absolutePath;
                            File fileSaveSnapshotFile;
                            try {
                                fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(currentActivity, SnapshotManager.compressSnapshot(snapshot));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getSnapShot = ");
                                sb.append(e.getMessage());
                                BdpLogger.e("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb));
                            }
                            if (fileSaveSnapshotFile != null) {
                                absolutePath = fileSaveSnapshotFile.getAbsolutePath();
                            } else {
                                absolutePath = null;
                            }
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("MiniAppInnerIpcProviderImpl", "getSnapShot duration:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            }
                            IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                            if (ipcBaseCallback2 != null) {
                                ipcBaseCallback2.onResponse(100, null, absolutePath);
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getSnapShot = ");
                    sb.append(e.getMessage());
                    BdpLogger.e("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb));
                }
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void dispatchHostEventToMiniApp(final String str, final String str2, final String str3, final String str4) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppInnerIpcProviderImpl", "in child process dispatchHostEventToMiniApp from main process");
        }
        BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    if (TextUtils.isEmpty(str4)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(str4);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jSONObject = new JSONObject();
                }
                HostEventMiniAppService hostEventMiniAppService = (HostEventMiniAppService) BdpManager.getInst().getService(HostEventMiniAppService.class);
                if (hostEventMiniAppService == null) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    hostEventMiniAppService.onReceiveMiniAppHostEvent(str3, str2, jSONObject);
                } else {
                    hostEventMiniAppService.onReceiveMiniAppHostEvent(str, str3, str2, jSONObject);
                }
            }
        });
    }

    public static /* synthetic */ List lambda$preloadPackage$0(String str, MiniAppFileDao miniAppFileDao, AppConfig appConfig, Flow flow) {
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(appConfig.getEntryPath())) {
            str = appConfig.getEntryPath();
        }
        flow.put("_page_path_", str);
        appConfig.getPathConfig(str);
        ArrayList arrayList = new ArrayList();
        for (MiniAppPkgInfo miniAppPkgInfo : miniAppFileDao.getPkgInfoDependByPageUrl(str)) {
            arrayList.add(miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo));
        }
        return arrayList;
    }

    public static /* synthetic */ Exception lambda$preloadPackage$4(PkgReader pkgReader, int i, Exception exc, Flow flow) {
        if (exc == null) {
            String str = (String) flow.get("_page_path_");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("-sk.js");
            pkgReader.getFileData(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadPackage preloadTaskId:");
            sb2.append(i);
            sb2.append(" (load success) pkgName=");
            sb2.append(pkgReader.pkgRoot());
            BdpLogger.i("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb2));
            return exc;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#preloadPackage (load error) preloadTaskId:");
        sb3.append(i);
        sb3.append(" pkgName=");
        sb3.append(pkgReader.pkgRoot());
        BdpLogger.e("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb3), exc);
        return exc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object lambda$preloadPackage$8(int i, Exception exc, Throwable th, Flow flow) {
        if (exc == null) {
            exc = th;
        }
        if (exc != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadPackage preloadTaskId:");
            sb.append(i);
            sb.append(" (catch error)");
            BdpLogger.e("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb), exc);
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#preloadPackage preloadTaskId:");
        sb2.append(i);
        sb2.append("success finish");
        BdpLogger.i("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb2));
        return null;
    }

    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public boolean preloadPackage(final SchemaInfo schemaInfo, final int i, final String str, Bundle bundle) {
        if (schemaInfo == null) {
            return false;
        }
        final ExtraParams extraParamsCreate = ExtraParams.create(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadPackage start preloadTaskId:");
        sb.append(i);
        sb.append(" preloadId: ");
        sb.append(str);
        sb.append(" appId,");
        sb.append(schemaInfo.getAppId());
        BdpLogger.i("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb), " path", schemaInfo.getStartPagePath());
        Chain<Object> chainCreate = Chain.create();
        chainCreate.postOnIO();
        chainCreate.lock(mLock);
        chainCreate.join(new IJoinCall() { // from class: X.0IqA
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                return this.LIZ.lambda$preloadPackage$2(schemaInfo, str, i, obj, flow);
            }
        }).asList((ICnCall<N, List<N>>) new ICnCall() { // from class: X.0IqE
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                List list = (List) obj;
                MiniAppInnerIpcProviderImpl.LIZIZ(list, flow);
                return list;
            }
        }).eachJoin(new IJoinCall() { // from class: X.0IqB
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                return MiniAppInnerIpcProviderImpl.lambda$preloadPackage$5(i, (PkgReader) obj, flow);
            }
        }).map(new ICnCall() { // from class: X.0Iq6
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return this.LIZ.lambda$preloadPackage$7(extraParamsCreate, str, schemaInfo, (List) obj, flow);
            }
        }).certain(new ICertainCall() { // from class: X.0IqC
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(Object obj, Throwable th, Flow flow) {
                return MiniAppInnerIpcProviderImpl.lambda$preloadPackage$8(i, (Exception) obj, th, flow);
            }
        }).start();
        return true;
    }

    private void preloadLynxPageIfNeeded(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, String str, PreloadEntryType preloadEntryType) throws NumberFormatException {
        String strLJFF;
        String startPage = schemaInfo.getStartPage();
        BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
        if (bdpAnnieContainerService == null) {
            return;
        }
        if ((!miniAppMetaInfo.LJII().isEmpty()) && ((Boolean) BdpAnnieConfig.LJIIIZ.getValue()).booleanValue()) {
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadLynxPageIfNeeded preloadId:");
                sb.append(str);
                BdpLogger.i("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb));
            }
            bdpAnnieContainerService.preloadLynxRuntime(schemaInfo.getAppId(), "preload", null, str, preloadEntryType);
        }
        if (((Boolean) BdpAnnieConfig.LJIIJJI.getValue()).booleanValue() && !miniAppMetaInfo.LJIIL(startPage) && (!miniAppMetaInfo.LJII().isEmpty())) {
            ArrayList arrayList = new ArrayList(miniAppMetaInfo.LJII().keySet());
            if (!arrayList.isEmpty()) {
                startPage = (String) arrayList.get(0);
            }
        }
        if (startPage == null) {
            return;
        }
        if (miniAppMetaInfo.LJIIL(startPage) && (strLJFF = miniAppMetaInfo.LJFF(startPage)) != null) {
            bdpAnnieContainerService.preloadLynxPage(strLJFF, schemaInfo.getAnnieEnablePrefetch());
        }
        List list = (List) ((HashMap) miniAppMetaInfo.LJJIJL.getValue()).get(AppConfigParser.getPagePath(startPage));
        if (list != null) {
            IBaseBundleVersionInfo currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bdpAnnieContainerService.preloadLynxPage(AppConfigParser.LIZ((String) it.next(), miniAppMetaInfo.appId, currentVersionInfo), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Chain lambda$preloadPackage$2(final SchemaInfo schemaInfo, final String str, final int i, Object obj, Flow flow) {
        String startPage;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (schemaInfo.getStartPage() == null) {
            startPage = "";
        } else {
            startPage = schemaInfo.getStartPage();
        }
        final String pagePath = AppConfigParser.getPagePath(startPage);
        flow.put("_page_path_", pagePath);
        return MiniAppSources.loadFileDaoAndCached(hostApplication, schemaInfo, TriggerType.preload, false).join(new IJoinCall() { // from class: X.0Iq7
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj2, Flow flow2) {
                return this.LIZ.lambda$preloadPackage$1(schemaInfo, str, i, pagePath, (MiniAppFileDao) obj2, flow2);
            }
        });
    }

    public static /* synthetic */ void lambda$preloadPackage$6(MiniAppFileDao miniAppFileDao, AppConfig appConfig, String str, String str2, SchemaInfo schemaInfo) {
        miniAppFileDao.metaInfo.preParse();
        String str3 = miniAppFileDao.metaInfo.icon;
        if (!TextUtils.isEmpty(str3)) {
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(BdpBaseApp.getApplication(), new BdpLoadImageOptions(str3));
        }
        if (appConfig != null && str != null && PreloadVideoMgr.hasVideoComponent(appConfig, str)) {
            PreloadVideoMgr preloadVideoMgr = PreloadVideoMgr.INSTANCE;
            preloadVideoMgr.preloadVideoEngine(BdpBaseApp.getApplication(), str2);
            preloadVideoMgr.preloadVideoView();
        }
        BdpTopApiOptPreloader.preloadClassesBySchemaInfo(null, schemaInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Exception lambda$preloadPackage$7(ExtraParams extraParams, final String str, final SchemaInfo schemaInfo, List list, Flow flow) {
        PreTaskDefine preTaskDefine;
        PreTaskDefine preTaskDefine2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Exception exc = (Exception) it.next();
            if (exc != null) {
                return exc;
            }
        }
        final MiniAppFileDao miniAppFileDao = (MiniAppFileDao) flow.get("_file_dao_");
        final String str2 = (String) flow.get("_page_path_");
        if (ProcessUtils.isMainProcess()) {
            preTaskDefine = PreTaskDefine.MAIN_JSC.INSTANCE;
        } else {
            preTaskDefine = PreTaskDefine.CHILD_JSC.INSTANCE;
        }
        if (PreloadDegradeStrategy.isTaskEnable(extraParams, preTaskDefine)) {
            JsRuntimeCache.preloadAllPdf(str2, miniAppFileDao, str).start();
        }
        if (ProcessUtils.isMainProcess()) {
            preTaskDefine2 = PreTaskDefine.MAIN_WEB.INSTANCE;
        } else {
            preTaskDefine2 = PreTaskDefine.CHILD_WEB.INSTANCE;
        }
        final AppConfig appConfig = miniAppFileDao.getAppConfig();
        if (PreloadDegradeStrategy.isTaskEnable(extraParams, preTaskDefine2)) {
            TTWebViewService.Companion.getClass();
            C472820IZh.LJFF(str2, miniAppFileDao, appConfig).map(new ICnCall<Throwable, Object>() { // from class: com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl.9
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public Object call(Throwable th, Flow flow2) {
                    BdpLogger.i("MiniAppInnerIpcProviderImpl", "start preload RenderView");
                    C0IZZ.LIZIZ(str2, miniAppFileDao, str, null, null);
                    return null;
                }
            }).start();
        }
        BdpPool.execute(new Runnable() { // from class: X.0Iq8
            @Override // java.lang.Runnable
            public final void run() {
                MiniAppInnerIpcProviderImpl.lambda$preloadPackage$6(miniAppFileDao, appConfig, str2, str, schemaInfo);
            }
        });
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x012a: INVOKE (r3 I:com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback), (r0 I:int), (r1 I:java.lang.String), (r2 I:java.lang.Object) INTERFACE call: com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback.onResponse(int, java.lang.String, java.lang.Object):void A[MD:(int, java.lang.String, T):void (m)] (LINE:84345130), block:B:28:0x010a */
    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void reportMiniAppBatchLog(String str, String str2, String str3, Map<String, Object> map, IpcBaseCallback<String> ipcBaseCallback) {
        IpcBaseCallback ipcBaseCallbackOnResponse;
        String str4;
        try {
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
            if (appContextByAppId == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportMiniAppBatchLog failed, appContext is null ");
                sb.append(str);
                ipcBaseCallback.onResponse(-1, StringBuilderCache.release(sb), "");
                return;
            }
            if (!"na_tt_pay_event".equals(str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportMiniAppBatchLog failed, name is not na_tt_pay_event,");
                sb2.append(str2);
                ipcBaseCallback.onResponse(-2, StringBuilderCache.release(sb2), "");
                return;
            }
            String string = map.get("order_id").toString();
            String string2 = map.get("service_type").toString();
            Long lValueOf = Long.valueOf(Long.parseLong(map.get("timestamp").toString()));
            if (!"center_show".equals(str3)) {
                if ("pay_result".equals(str3)) {
                    Integer numValueOf = Integer.valueOf(Integer.parseInt(map.get("err_code").toString()));
                    String string3 = map.get("err_msg").toString();
                    if (numValueOf.intValue() == 0) {
                        str4 = "success";
                    } else {
                        str4 = "fail";
                    }
                    TEPayResult tEPayResult = new TEPayResult(((PageTimeline) appContextByAppId.getService(PageTimeline.class)).getCurRouteId(), string, str4, string2, numValueOf.intValue(), string3);
                    tEPayResult.setTimestamp(lValueOf.longValue());
                    ((PageTimeline) appContextByAppId.getService(PageTimeline.class)).collectCompInfo(tEPayResult, false);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reportMiniAppBatchLog failed, eventName is not center_show or pay_result, ");
                    sb3.append(str3);
                    ipcBaseCallback.onResponse(-3, StringBuilderCache.release(sb3), "");
                    return;
                }
            } else {
                TEPayCenter tEPayCenter = new TEPayCenter(((PageTimeline) appContextByAppId.getService(PageTimeline.class)).getCurRouteId(), string, string2);
                tEPayCenter.setTimestamp(lValueOf.longValue());
                ((PageTimeline) appContextByAppId.getService(PageTimeline.class)).collectCompInfo(tEPayCenter, false);
            }
            ipcBaseCallback.onResponse(1, "success", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl", "reportMiniAppBatchLog", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("reportMiniAppBatchLog failed");
            sb4.append(e.getMessage());
            ipcBaseCallbackOnResponse.onResponse(-4, StringBuilderCache.release(sb4), "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Chain lambda$preloadPackage$1(SchemaInfo schemaInfo, String str, int i, final String str2, final MiniAppFileDao miniAppFileDao, Flow flow) throws NumberFormatException {
        preloadLynxPageIfNeeded(schemaInfo, miniAppFileDao.metaInfo, str, PreloadEntryType.PreloadApp.INSTANCE);
        flow.put("_file_dao_", miniAppFileDao);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadPackage preloadTaskId:");
        sb.append(i);
        sb.append(" load fileDao finish");
        BdpLogger.i("MiniAppInnerIpcProviderImpl", StringBuilderCache.release(sb));
        WebImageCachePool.requestLcpImageWithMeta(miniAppFileDao.metaInfo, true, schemaInfo.getStartPagePath());
        return miniAppFileDao.loadAppConfig(str2).map(new ICnCall() { // from class: X.0Iq9
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow2) {
                return MiniAppInnerIpcProviderImpl.lambda$preloadPackage$0(str2, miniAppFileDao, (AppConfig) obj, flow2);
            }
        });
    }
}
