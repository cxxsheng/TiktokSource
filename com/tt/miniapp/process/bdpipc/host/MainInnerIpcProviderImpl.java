package com.tt.miniapp.process.bdpipc.host;

import X.C483380Iqj;
import X.C483390Iqk;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.KeepLiveManager;
import com.tt.miniapp.audio.background.BgAudioCallExtra;
import com.tt.miniapp.audio.background.BgAudioCommand;
import com.tt.miniapp.audio.background.BgAudioManagerServiceNative;
import com.tt.miniapp.audio.background.BgAudioModel;
import com.tt.miniapp.audio.background.BgAudioPlayStateListener;
import com.tt.miniapp.audio.background.BgAudioState;
import com.tt.miniapp.debug.devtool.BdpDevToolDebugServer;
import com.tt.miniapp.entity.AppJumpListManager;
import com.tt.miniapp.event.remedy.InnerMiniProcessLogHelper;
import com.tt.miniapp.favorite.FavoriteRepository;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineZipCheckUpdateResultListener;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.service.hostevent.HostEventService;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.ClipboardManagerUtil;
import com.tt.miniapp.view.webcore.WebViewWarmUpHelper;
import com.tt.miniapphost.entity.AppRunningEntity;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MainInnerIpcProviderImpl implements MainInnerIpcProvider {
    public static final GroupConfig eventDispatch = new GroupConfig(2);

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void requestPrefetchInfo(String str) {
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public List<String> getFavoriteSetList() {
        if (FavoriteRepository.getInstance().isEmpty()) {
            return new ArrayList();
        }
        return FavoriteRepository.getInstance().getFavorites();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void startKeepLiveActivity() {
        KeepLiveManager.getInst().startKeepLiveActivity(BdpBaseApp.getApplication());
        BdpPool.postMain(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                KeepLiveManager.getInst().finishKeepLiveActivity();
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventFlush() {
        BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        if (bdpEventService == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MainIpcProvider", "logEventV3 failure eventService is null");
                return;
            }
            return;
        }
        bdpEventService.flush();
    }

    /* renamed from: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl$8, reason: invalid class name */
    /* loaded from: classes30.dex */
    public static /* synthetic */ class AnonymousClass8 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand;

        static {
            int[] iArr = new int[BgAudioCommand.values().length];
            $SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand = iArr;
            try {
                iArr[BgAudioCommand.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$8", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand[BgAudioCommand.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$8", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand[BgAudioCommand.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$8", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand[BgAudioCommand.SEEK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$8", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand[BgAudioCommand.SET_AUDIO_MODEL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$8", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    /* renamed from: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String val$appId;
        public final /* synthetic */ IpcBaseCallback val$ipcCallback;
        public final /* synthetic */ boolean val$isTheSameProcessCall;
        public final /* synthetic */ long val$startTime;

        @Override // java.lang.Runnable
        public void run() {
            String uniqueId;
            String appId;
            LaunchInfo bindLaunchInfo;
            AppRunningEntity preAppRunningEntity = AppJumpListManager.getPreAppRunningEntity(this.val$appId);
            String str = null;
            if (preAppRunningEntity != null) {
                appId = preAppRunningEntity.getAppId();
                uniqueId = preAppRunningEntity.getUniqueId();
                if (appId != null && (bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId)) != null) {
                    str = bindLaunchInfo.getProcessMonitor().processIdentity;
                }
            } else {
                uniqueId = null;
                appId = null;
            }
            BdpLogger.i("MainIpcProvider", "request getSnapShot appId:", this.val$appId, "preAppProcessIdentify:", str, "preAppId:", appId, "preAppUniqueId:", uniqueId);
            if (str != null && !TextUtils.isEmpty(str)) {
                BdpLogger.i("MainIpcProvider", "getMiniAppSnapShot preAppProcessIdentify:", str);
                if (appId != null) {
                    InnerMiniAppProcessBridge.getSnapshot(appId, uniqueId, -1, new IpcBaseCallback<String>() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.3.2
                        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                        public void onResponse(int i, String str2, String str3) {
                            if (i == 100) {
                                IpcBaseCallback ipcBaseCallback = AnonymousClass3.this.val$ipcCallback;
                                if (ipcBaseCallback != null) {
                                    ipcBaseCallback.onResponse(i, str2, str3);
                                    return;
                                }
                                return;
                            }
                            if (i != 104) {
                                return;
                            }
                            BdpLogger.e("MainIpcProvider", "onConnectError");
                        }
                    });
                    return;
                }
                return;
            }
            final Activity hostTopActivityButMiniApp = HostActivityManager.getHostTopActivityButMiniApp(BdpBaseApp.getApplication(), this.val$isTheSameProcessCall);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHostActivitySnapShot theSameProcess = ");
            sb.append(this.val$isTheSameProcessCall);
            sb.append(" activity:");
            BdpLogger.i("MainIpcProvider", StringBuilderCache.release(sb), hostTopActivityButMiniApp);
            BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.3.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    final Bitmap snapshot = SnapshotManager.getSnapshot(hostTopActivityButMiniApp, true);
                    BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.3.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(hostTopActivityButMiniApp, SnapshotManager.compressSnapshot(snapshot));
                            if (fileSaveSnapshotFile != null) {
                                AnonymousClass3.this.val$ipcCallback.onResponse(100, null, fileSaveSnapshotFile.getAbsolutePath());
                            } else {
                                AnonymousClass3.this.val$ipcCallback.onResponse(100, "snapshotFile == null", "");
                            }
                            BdpLogger.i("MainIpcProvider", "Get a screenshot of the main process page duration:", Long.valueOf(System.currentTimeMillis() - AnonymousClass3.this.val$startTime), fileSaveSnapshotFile);
                        }
                    });
                }
            });
        }

        public AnonymousClass3(String str, boolean z, IpcBaseCallback ipcBaseCallback, long j) {
            this.val$appId = str;
            this.val$isTheSameProcessCall = z;
            this.val$ipcCallback = ipcBaseCallback;
            this.val$startTime = j;
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Boolean bgAudioNeedKeepAliveCommand(int i) {
        return Boolean.valueOf(BgAudioManagerServiceNative.getInst().needKeepAlive(i));
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void initMiniProcessMonitor(String str) {
        ProcessMonitor processMonitorWithProcessName = ProcessManager.getProcessMonitorWithProcessName(str);
        if (processMonitorWithProcessName != null) {
            processMonitorWithProcessName.startMonitor();
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Boolean isInJumpList(String str) {
        return Boolean.valueOf(AppJumpListManager.isInAppJumpList(str));
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void removeFromFavoriteSet(String str) {
        if (!TextUtils.isEmpty(str)) {
            FavoriteRepository.getInstance().removeFavorite(str);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public String getAudioStateCommand(int i) {
        BgAudioState audioState = BgAudioManagerServiceNative.getInst().getAudioState(i);
        if (audioState == null) {
            return null;
        }
        return audioState.toJSONStr();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public String getPlatformSession(String str) {
        Application application = BdpBaseApp.getApplication();
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("MainIpcProvider", "getPlatformSession appId is empty");
            return null;
        }
        return StorageUtil.getSessionByAppid(application, str);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public String getSidJson(String str) {
        Application application = BdpBaseApp.getApplication();
        if (application == null) {
            BdpLogger.e("MainIpcProvider", "geSid context == null");
            return "{}";
        }
        return StorageUtil.getSidJson(application, str);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void notifyWarmUpWebView(int i) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            return;
        }
        WebViewWarmUpHelper.warmupWebView(hostApplication, true, i).start();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void updateFavoriteSet(List<String> list) {
        if (list == null) {
            FavoriteRepository.getInstance().clear();
        } else {
            FavoriteRepository.getInstance().updateFavorites(list);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void addToFavoriteSet(String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MainIpcProvider", "addToFavoriteSet");
        }
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("MainIpcProvider", "addToFavoriteSet error miniAppId is Empty");
        } else {
            FavoriteRepository.getInstance().addFavorite(str);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Long getPlatformSessionExpiredTime(String str) {
        Application application = BdpBaseApp.getApplication();
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("MainIpcProvider", "getPlatformSessionExpiredTime appId is empty");
            return null;
        }
        return Long.valueOf(StorageUtil.getSessionExpiredTimeByAppid(application, str));
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventV3Async(String str, String str2) {
        lambda$logEventV3Sync$0(str, str2);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void registerBgAudioPlayState(final int i, final IpcBaseCallback<String> ipcBaseCallback) {
        if (i < 0) {
            return;
        }
        ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BgAudioManagerServiceNative.getInst().register(i, new BgAudioPlayStateListener() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.7.1
                    @Override // com.tt.miniapp.audio.background.BgAudioPlayStateListener
                    public void onBgPlayProcessDied(BgAudioModel bgAudioModel, boolean z) {
                    }

                    @Override // com.tt.miniapp.audio.background.BgAudioPlayStateListener
                    public void onProgressChange(int i2, BgAudioModel bgAudioModel) {
                    }

                    @Override // com.tt.miniapp.audio.background.BgAudioPlayStateListener
                    public void onTriggerPlay(BgAudioModel bgAudioModel) {
                    }

                    @Override // com.tt.miniapp.audio.background.BgAudioPlayStateListener
                    public void onPlayStateChange(String str, BgAudioModel bgAudioModel, boolean z, Map<String, Object> map) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        if (map != null) {
                            try {
                                for (Map.Entry<String, Object> entry : map.entrySet()) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$7$1", "onPlayStateChange", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("MainIpcProvider", e);
                            }
                        }
                        jSONObject.put("playState", str);
                        ipcBaseCallback.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                });
            }
        }, ThreadPools.defaults());
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void checkUpdateOfflineZip(List<String> list, @Callback final IpcBaseCallback<Boolean> ipcBaseCallback) {
        if (list != null) {
            OfflineZipManager.INSTANCE.checkUpdateOfflineZipInMainProcess(BdpBaseApp.getApplication(), list, new OnOfflineZipCheckUpdateResultListener() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.6
                @Override // com.tt.miniapp.offlinezip.OnOfflineZipCheckUpdateResultListener
                public void onComplete(boolean z) {
                    IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        ipcBaseCallback2.onResponse(100, null, Boolean.valueOf(z));
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventV3Sync(final String str, final String str2) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(eventDispatch);
        builder.onCPU();
        builder.runnable(new Runnable() { // from class: X.0IvO
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$logEventV3Sync$0(str, str2);
            }
        });
        builder.start();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Integer obtainManagerCommand(int i, String str) {
        return Integer.valueOf(BgAudioManagerServiceNative.getInst().obtainManager(i, BgAudioCallExtra.parseFromJSONStr(str)));
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void removeHostEventListener(String str, String str2) {
        HostEventService hostEventService;
        if (!TextUtils.isEmpty(str) && (hostEventService = (HostEventService) BdpManager.getInst().getService(HostEventService.class)) != null) {
            hostEventService.hostProcessRemoveHostEventListener(str, str2);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void saveSidJson(String str, String str2) {
        Application application = BdpBaseApp.getApplication();
        if (application == null) {
            BdpLogger.e("MainIpcProvider", "saveSid context = null");
        } else {
            StorageUtil.saveSidJson(application, str, str2);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void addHostEventListener(String str, String str2) {
        HostEventService hostEventService;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MainIpcProvider", "in main process addHostListener from child process");
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (hostEventService = (HostEventService) BdpManager.getInst().getService(HostEventService.class)) != null) {
            hostEventService.hostProcessAddHostEventListener(str, str2);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void notifyMiniAppProcessCrash(String str, final String str2) {
        if (ChannelUtil.isLocalTest() && !DebugUtil.LIZIZ(BdpBaseApp.getApplication())) {
            final Activity hostTopActivity = HostActivityManager.getHostTopActivity();
            if (hostTopActivity != null && !hostTopActivity.isFinishing()) {
                BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                        builder.setParams(null);
                        builder.setTitle("miniapp process Crash");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("this message only show in local_test .\nCrash info:\n");
                        sb.append(str2);
                        builder.setContent(StringBuilderCache.release(sb));
                        builder.showCancel(false);
                        builder.setCancelText(null);
                        builder.setCancelColor(null);
                        builder.setConfirmText("Copy");
                        builder.setConfirmColor(null);
                        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(hostTopActivity, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.5.1
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public void onCancelClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onShow() {
                                BdpShowModalCallback.CC.$default$onShow(this);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public void onConfirmClick() {
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                ClipboardManagerUtil.set(str2, hostTopActivity);
                                ToastManager.getGlobalInstance().showToast(hostTopActivity, "copied");
                            }
                        });
                    }
                });
            } else {
                ToastManager.getGlobalInstance().showToast(BdpBaseApp.getApplication(), String.format("Small program process %s Appear crash：%s", str, str2));
            }
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void removeSpData(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            KVUtil.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), str).edit().remove(str2).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: doLogEventV3, reason: merged with bridge method [inline-methods] */
    public void lambda$logEventV3Sync$0(String str, String str2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.mai19", "dolev3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            jSONObject = null;
        }
        if (InnerMiniProcessLogHelper.innerHandleEventLog(str, jSONObject)) {
            return;
        }
        BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        if (bdpEventService == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MainIpcProvider", "logEventV3 failure eventService is null");
                return;
            }
            return;
        }
        bdpEventService.sendEventV3(str, jSONObject);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void getSnapshot(String str, IpcBaseCallback<String> ipcBaseCallback) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Binder.getCallingPid() == Process.myPid()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Process.myPid() =");
        sb.append(Process.myPid());
        BdpLogger.i("MainIpcProvider", "getSnapshot getCallingPid =", Integer.valueOf(Binder.getCallingPid()), StringBuilderCache.release(sb));
        BdpPool.execute(new AnonymousClass3(str, z, ipcBaseCallback, jCurrentTimeMillis));
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void reLaunchApp(final String str, final String str2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MainIpcProvider", "reLaunchApp");
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId = ");
            sb.append(str);
            DebugUtil.outputError("MainIpcProvider", "reLaunchApp callData == null", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.OWN, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String appId = str;
                Intrinsics.checkNotNullParameter(appId, "appId");
                C483380Iqj c483380Iqj = C483390Iqk.LIZ.get(appId);
                if (c483380Iqj != null) {
                    c483380Iqj.LIZ("miniapp_showing", null);
                }
                ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str2, null, null);
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void jumpToAppFromOpenSchema(String str, String str2, boolean z) {
        AppJumpListManager.jumpToApp(str, str2, z);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void sendToRemoteDevTool(String str, String str2, String str3) {
        BdpDevToolDebugServer.INSTANCE.sendToRemoteDevTool(str, str2, str3);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void saveSpData(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && str != null) {
            KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), str).edit().putString(str2, str3).apply();
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public String getSpData(String str, String str2, String str3) {
        String string;
        if (!TextUtils.isEmpty(str2) && str != null) {
            string = KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), str).getString(str2, str3);
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            if (str3 == null) {
                return "";
            }
            return str3;
        }
        return string;
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void restartApp(final String str, final String str2, String str3) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MainIpcProvider", "restartApp");
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId = ");
            sb.append(str);
            DebugUtil.outputError("MainIpcProvider", "restartApp callData == null", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.OWN, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchInfo bindLaunchInfo;
                if (!TextUtils.isEmpty(str) && (bindLaunchInfo = ProcessManager.getBindLaunchInfo(str)) != null) {
                    bindLaunchInfo.forceRelease();
                }
                BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
                bdpStartUpParam.setStartMode("child_shared");
                ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str2, bdpStartUpParam, null);
                KeepLiveManager.getInst().finishKeepLiveActivity();
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void savePlatformSession(String str, String str2, Long l) throws JSONException {
        Application application = BdpBaseApp.getApplication();
        if (application == null) {
            BdpLogger.e("MainIpcProvider", "savePlatformSessionExpiredTime context = null");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId");
            sb.append(str);
            sb.append("platformSession");
            sb.append(str2);
            sb.append("expiredTime");
            sb.append(str);
            BdpLogger.d("MainIpcProvider", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StorageUtil.saveSession(application, str, str2, l.longValue());
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void senBgCommand(int i, String str, String str2) throws NumberFormatException {
        BgAudioCommand bgAudioCommandFromString = BgAudioCommand.fromString(str);
        if (bgAudioCommandFromString == null) {
            return;
        }
        int i2 = AnonymousClass8.$SwitchMap$com$tt$miniapp$audio$background$BgAudioCommand[bgAudioCommandFromString.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("senBgCommand = ");
                            sb.append(str);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("info =");
                            sb2.append(str2);
                            BdpLogger.i("MainIpcProvider", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                            return;
                        }
                        BgAudioModel fromJSONStr = BgAudioModel.parseFromJSONStr(str2);
                        if (fromJSONStr == null) {
                            BdpLogger.e("MainIpcProvider", "BgAudioModel.parseFromJSONStr fail", str2);
                            return;
                        } else {
                            BgAudioManagerServiceNative.getInst().setAudioModel(i, fromJSONStr);
                            return;
                        }
                    }
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    try {
                        int i3 = Integer.parseInt(str2);
                        if (i3 == -1) {
                            return;
                        }
                        BgAudioManagerServiceNative.getInst().seek(i, i3);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.mai19", "senBgCommand", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("MainIpcProvider", "senBgCommand seek error", e);
                        return;
                    }
                }
                BgAudioManagerServiceNative.getInst().stop(i);
                return;
            }
            BgAudioManagerServiceNative.getInst().pause(i);
            return;
        }
        BgAudioManagerServiceNative.getInst().play(i);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void openFloatMiniProgram(String str, String str2, Boolean bool, String str3) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str3)) {
            bundle.putString("launchConfig", str3);
        }
        AppJumpListManager.jumpToAppWithExtra(str, str2, bool.booleanValue(), bundle);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void updateJumpList(String str, String str2, boolean z, boolean z2, boolean z3) {
        AppJumpListManager.updateJumpList(str, str2, z, z2, z3);
        AppJumpListManager.killPreAppIfNeed();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventV1(String str, String str2, String str3, long j, long j2, String str4) {
        JSONObject jSONObject;
        BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        if (bdpEventService == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MainIpcProvider", "logEventV1 failure eventService is null");
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(str4)) {
            try {
                jSONObject = new JSONObject(str4);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.mai19", "lev1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            jSONObject = null;
        }
        bdpEventService.sendEventV1(str, str2, str3, j, j2, jSONObject);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void backAppAsync(boolean z, String str, boolean z2, boolean z3, String str2, boolean z4, IpcBaseCallback<Boolean> ipcBaseCallback) {
        boolean zBackToApp = AppJumpListManager.backToApp(str2, str, z, z4);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(100, null, Boolean.valueOf(zBackToApp));
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void jumpTpApp(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, String str7) {
        AppJumpListManager.jumpToApp(str, str3, str4, str5, z, str6, str2, i, str7);
    }
}
