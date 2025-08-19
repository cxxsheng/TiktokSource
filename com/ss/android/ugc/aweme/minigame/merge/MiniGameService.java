package com.ss.android.ugc.aweme.minigame.merge;

import O.O;
import X.C0J9U;
import X.C0JMV;
import X.C0JMW;
import X.C12XN;
import X.C1801270wri;
import X.C1810300x6H;
import X.C1810350x6M;
import X.C1810360x6N;
import X.C19I0;
import X.C462360Hxv;
import X.C482810Ipo;
import X.C483280IqZ;
import X.C485380Itx;
import X.C485620IuL;
import X.C486280IvP;
import X.C489060Izt;
import X.C489070Izu;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.byted.mgl.merge.service.api.aweme.OnInvitePanelCallback;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.MicroGameCacheHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.minigame.merge.miniapp.game.social.room.RoomGameHelper;
import com.minigame.merge.miniapp.tmatest.TmaTestActivity;
import com.minigame.merge.option.net.TmaRequest;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.TaskModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.minigame.merge.social.AwemeGroupPermissionCallbackProcessor;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.AwemeOpenSchemaResult;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameMobClickCombinerIpcService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.IMiniGameViewService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.MiniGameViewServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.debug.push.PushRoomDebugServer;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MiniGameService implements IMergeMiniGameService {
    public Application mApplication;
    public IMergeMiniGameMobClickCombinerIpcService mMobClickCombinerIpcService;
    public IMergeMiniGameTTDownloaderIpcService mTTDownloaderIpcService;

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void applicationOnCreate(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void requestServerPermissions(Collection<String> collection, String str, String str2, Function1<MglServerPermissionModel, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void requestSubscribeServerPermissions(Collection<MglServerPermissionAuthModel> collection, String str, String str2, String str3, Function1<Boolean, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void showAuthorizeDialog(Activity activity, MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig, String str, String str2, Map<String, Object> map, boolean z, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void showAuthorizeDialog(Activity activity, Collection<String> collection, String str, String str2, Map<String, Object> map, boolean z, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
    }

    public static MiniGameService inst() {
        return C1810350x6M.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public Class<?> getMiniAppProxyActivityClass() {
        return MainProcessProxyActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public IMergeMiniGameMobClickCombinerIpcService getMobClickCombinerIpcService() {
        return this.mMobClickCombinerIpcService;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public IMergeMiniGameTTDownloaderIpcService getTTDownloaderIpcService() {
        return this.mTTDownloaderIpcService;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void initOnMiniProcessStart() {
        initMiniApp("child_process_create");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void reportMicroGameLocalCache() {
        MicroGameCacheHelper.INSTANCE.reportMicroGameLocalCahce();
    }

    public IABTestDepend getABTestDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getABTestDepend();
    }

    public IMiniGameBaseLibDepend getBaseLibDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
    }

    public IConstantDepend getConstantDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getConstantDepend();
    }

    public IMonitorDepend getMonitorDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getMonitorDepend();
    }

    public INetWorkDepend getNetWorkDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getNetWorkDepend();
    }

    public IPopToastDepend getPopToastDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getPopToastDepend();
    }

    public IMiniGameRouterDepend getRouterDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
    }

    public ISettingsDepend getSettingsDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getSettingsDepend();
    }

    public IMergeMiniGameVideoEditorDepend getVideoEditorDepend() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getVideoEditorDepend();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public List<Behavior> getLynxBehaviors() {
        IMiniGameViewService iMiniGameViewServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniGameViewService.class, false);
        if (serviceFromMap != null) {
            iMiniGameViewServiceLIZ = (IMiniGameViewService) serviceFromMap;
        } else {
            iMiniGameViewServiceLIZ = MiniGameViewServiceImpl.LIZ();
        }
        return iMiniGameViewServiceLIZ.getLynxBehaviors();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean initMiniGame() {
        if (C482810Ipo.LJI()) {
            if (MiniGamePreload.sdkInitFromOuter("minigame_init") == null) {
                return true;
            }
            return false;
        }
        return MiniGameInitMgr.INSTANCE.sdkInitFromOutCallInitMiniGame();
    }

    public MiniGameService() {
        this.mTTDownloaderIpcService = new C19I0();
        this.mMobClickCombinerIpcService = new IMergeMiniGameMobClickCombinerIpcService() { // from class: X.0JN3
            public boolean LIZ;

            @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameMobClickCombinerIpcService
            public final boolean isEnabled() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameMobClickCombinerIpcService
            public final void enable(boolean z) {
                this.LIZ = z;
            }

            @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameMobClickCombinerIpcService
            public final void onEventV3(String str, JSONObject jSONObject) {
                C485620IuL.LJII(str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameMobClickCombinerIpcService
            public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (jSONObject == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                BdpPoolUtils.postEventTask(new RunnableC485710IuU(str, str2, str3, j, j2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            }
        };
        this.mApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void tryMoveMiniAppActivityToFront(String str) {
        C486280IvP.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public BdpStartUpParam buildStartUpParam(String str) {
        return new BdpStartUpParam();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public String getJsSdkVersion(Application application) {
        this.mApplication = application;
        return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean checkMiniAppEnable(Context context) {
        if (C483280IqZ.LIZ == null) {
            C483280IqZ.LIZ = new C489060Izt();
        }
        C483280IqZ.LIZ.getClass();
        if (C489060Izt.LIZ(0) != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void notifyFollowAwemeState(int i) {
        C0JMV c0jmv = C0JMW.LIZ;
        boolean zHasFollowedAweme = MiniGameUtils.hasFollowedAweme(i);
        if (c0jmv.LIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("followAwemeState", zHasFollowedAweme);
            c0jmv.LIZ.onResponse(100, null, bundle);
        }
        c0jmv.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void initMiniApp(String str) {
        if (ProcessUtils.isMiniGameProcess() && "child_process_create".equals(str)) {
            BdpLogger.i("MergeMiniGameService", "child_process_create not init mingame sdk");
        } else if (C482810Ipo.LJI()) {
            MiniGamePreload.sdkInitFromOuter(str);
        } else {
            MiniGameInitMgr.INSTANCE.sdkInitFromOuter(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void preloadAppProcess(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadAppProcess:");
        sb.append(i);
        AppBrandLogger.d("MergeMiniGameService", StringBuilderCache.release(sb));
        MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend().preloadBdpAppProcess(i);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void preloadMiniApp(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniApp:");
        sb.append(str);
        AppBrandLogger.d("MergeMiniGameService", StringBuilderCache.release(sb));
        MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend().preloadMiniApp(str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void remoteMobV3(String str, JSONObject jSONObject) {
        C485620IuL.LJII(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public File getMiniGameUserDir(Context context, String str) {
        return PathUtil.getAppUserDir(context, str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean isMinAppAvailable(Context context, String str) {
        return C489070Izu.LIZ(context, str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void getShareInfo(String str, final ShareInfoCallback shareInfoCallback) {
        if (!TextUtils.isEmpty(str)) {
            final String strC = O.C("https://developer.toutiao.com/api/apps/share/decode_token?token=", str);
            inst().getBaseLibDepend().boltsCall(0L, new CallInBackgroundCallback() { // from class: X.0x6J
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback
                public final Object onResult(TaskModel taskModel) {
                    return ShareInfoResp.parse(((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), new TmaRequest(strC)).getStringBody());
                }
            }, new ContinueCallback() { // from class: X.0x6O
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback
                public final Object onResult(TaskModel taskModel) {
                    ShareInfoResp shareInfoResp = (ShareInfoResp) taskModel.getResult();
                    if (shareInfoResp.errNo != 0) {
                        ShareInfoCallback shareInfoCallback2 = shareInfoCallback;
                        if (shareInfoCallback2 != null) {
                            shareInfoCallback2.onError();
                            return null;
                        }
                        return null;
                    }
                    ShareInfoCallback shareInfoCallback3 = shareInfoCallback;
                    if (shareInfoCallback3 == null) {
                        return null;
                    }
                    shareInfoCallback3.onSuccess(shareInfoResp.data);
                    return null;
                }
            }, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean handleTmaTest(Context context, Uri uri) {
        if ("tmatest".equals(uri.getHost())) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.minigame.miniapp.debug.MiniAppDebugHelper");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("prepareForLiveReloadDebug", String.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]), new Object[]{uri.toString()});
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.min37", "htmtes", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("MergeMiniGameService", "debug miniapp error", e);
            }
        }
        if (C483280IqZ.LIZ == null) {
            C483280IqZ.LIZ = new C489060Izt();
        }
        C483280IqZ.LIZ.getClass();
        C485380Itx.LIZ.getClass();
        if (context == null) {
            return false;
        }
        if (Intrinsics.areEqual("pushRoomServer", Uri.parse(Uri.decode(uri.toString())).getQueryParameter("action"))) {
            return PushRoomDebugServer.INSTANCE.handleTmaTest(context, uri);
        }
        try {
            Intent intent = new Intent(context, (Class<?>) TmaTestActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.setData(uri);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return false;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.tma.tma5", "tmtes", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void initWebViewSuffix(ContextWrapper contextWrapper, String str) {
        if (Build.VERSION.SDK_INT >= 28 && contextWrapper.getApplicationInfo().targetSdkVersion >= 28) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Application.getProcessName());
            sb.append("_");
            sb.append(str);
            C1810360x6N.LIZ = StringBuilderCache.release(sb);
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage != null) {
                String strSubstring = currentWebViewPackage.versionName;
                int iIndexOf = strSubstring.indexOf(46);
                if (iIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                File dataDir = contextWrapper.getDataDir();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("app_webview_");
                sb2.append(C1810360x6N.LIZ);
                File file = new File(dataDir, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ver_");
                sb3.append(strSubstring);
                File file2 = new File(file, StringBuilderCache.release(sb3));
                if (!file2.exists()) {
                    if (file.isDirectory()) {
                        File dataDir2 = contextWrapper.getDataDir();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("app_webview_");
                        sb4.append(C1810360x6N.LIZ);
                        sb4.append("-obsolete-");
                        sb4.append(System.currentTimeMillis());
                        final File file3 = new File(dataDir2, StringBuilderCache.release(sb4));
                        file.renameTo(file3);
                        C0J9U.LJFF(new Runnable() { // from class: X.0wOf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IOUtils.delete(file3);
                            }
                        }, ThreadPools.longIO(), true);
                    }
                    try {
                        file.mkdir();
                        file2.createNewFile();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.min1.uti.web62", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            WebView.setDataDirectorySuffix(C1810360x6N.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void preloadMiniApp(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniApp:");
        sb.append(str);
        AppBrandLogger.d("MergeMiniGameService", StringBuilderCache.release(sb));
        MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend().preloadMiniApp(str, i);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean openMiniApp(Context context, String str, ExtraParams extraParams) {
        return openMiniApp(context, str, extraParams, (BdpAppStatusListener) null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams) {
        return openMiniApp(context, MiniGameUtils.buildSchema(microAppInfo), extraParams);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void followDesignateAwemeUser(Activity activity, String str, final FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 17);
        intent.putExtra("sec_uid", str);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0x6K
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback2;
                String string;
                if (bundle != null && (followDesignateAwemeUserCallback2 = followDesignateAwemeUserCallback) != null && (string = bundle.getString("result")) != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1867169789) {
                        if (iHashCode == 3135262 && string.equals("fail")) {
                            followDesignateAwemeUserCallback2.onFailure(bundle.getInt("error_code"));
                            return;
                        }
                        return;
                    }
                    if (!string.equals("success")) {
                        return;
                    }
                    followDesignateAwemeUserCallback2.onSuccess();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10012);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void reuqestAwemeGroupPermission(Activity activity, String str, final BdpAwemeService.AuthResultCallBack authResultCallBack) {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 19);
        intent.putExtra("client_key", str);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0x6F
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                BdpAwemeService.AuthResultCallBack authResultCallBack2;
                if (bundle != null && (authResultCallBack2 = authResultCallBack) != null) {
                    AwemeGroupPermissionCallbackProcessor.INSTANCE.getClass();
                    String string = bundle.getString("result");
                    if (string != null) {
                        int iHashCode = string.hashCode();
                        if (iHashCode != -1867169789) {
                            if (iHashCode == -1335395429 && string.equals("denied")) {
                                authResultCallBack2.onUserDenied(bundle.getBoolean("is_cancel"));
                                return;
                            }
                            return;
                        }
                        if (!string.equals("success")) {
                            return;
                        }
                        authResultCallBack2.onUserAuthorized(bundle.getString("code"));
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10013);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void preloadMiniApp(String str, int i, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniApp:");
        sb.append(str);
        AppBrandLogger.d("MergeMiniGameService", StringBuilderCache.release(sb));
        MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend().preloadMiniApp(str, i, map);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map) {
        boolean z;
        RoomGameHelper.SourceType sourceType = RoomGameHelper.SourceType.valueOf(socialGameSourceType.name());
        final C1810300x6H c1810300x6H = new C1810300x6H(getSocialGameListCallback);
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        final Application context = HostAppInfoUtil.getHostApplication();
        int[] iArr = C1801270wri.LIZ;
        sourceType.ordinal();
        SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(context, "microapp_room_game");
        String string = sharedPreferences.getString(RoomGameHelper.LIZ("cache_room_game_list", "im"), "");
        long j = sharedPreferences.getLong(RoomGameHelper.LIZ("cache_expire_time", "im"), 0L);
        long j2 = sharedPreferences.getLong(RoomGameHelper.LIZ("cache_update_time", "im"), 0L);
        if (string != null) {
            boolean z2 = !TextUtils.isEmpty(string);
            if (System.currentTimeMillis() - j2 < j) {
                z = true;
            } else {
                z = false;
            }
            if (z2 & z) {
                AppBrandLogger.i("RoomGameHelper", "cache game list is available,try fetch game list from cache");
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject gameObj = jSONArray.optJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(gameObj, "gameObj");
                    arrayList.add(RoomGameHelper.LIZIZ(gameObj));
                }
                if (!arrayList.isEmpty()) {
                    c1810300x6H.LIZ(arrayList, 0, "success from cache");
                    return;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        RoomGameHelper.SourceType sourceType2 = RoomGameHelper.SourceType.IM;
        int[] iArr2 = C1801270wri.LIZ;
        sourceType2.ordinal();
        BdpPool.execute(new Runnable() { // from class: X.0wrg
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a = "im";

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                C483410Iqm.LIZ().getClass();
                sb.append("https://i.snssdk.com/tfe/route/ttg_wonderland/social/games");
                sb.append("?source=");
                sb.append(this.a);
                BdpNetRequest.Builder builder = new BdpNetRequest.Builder(StringBuilderCache.release(sb), BdpFromSource.merge);
                builder.addHostCommonParams(true);
                builder.get();
                BdpNetResponse bdpNetResponseExecute = BdpNetworkManager.Companion.with(context).newCall(builder.build()).execute();
                ArrayList arrayList2 = new ArrayList();
                if (bdpNetResponseExecute.isSuccessful()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchRoomGameListOnline success, code = ");
                    sb2.append(bdpNetResponseExecute.getCode());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("message: ");
                    sb3.append(bdpNetResponseExecute.getMessage());
                    AppBrandLogger.i("RoomGameHelper", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
                    JSONObject jSONObject = new JSONObject(bdpNetResponseExecute.stringBody());
                    int iOptInt = jSONObject.optInt("status_code");
                    if (iOptInt != 0) {
                        String strOptString = jSONObject.optString("message");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("fetchRoomGameList fail, statusCode = ");
                        sb4.append(iOptInt);
                        sb4.append(" errMsg = ");
                        sb4.append(strOptString);
                        AppBrandLogger.e("RoomGameHelper", StringBuilderCache.release(sb4));
                        InterfaceC1801260wrh interfaceC1801260wrh = c1810300x6H;
                        if (interfaceC1801260wrh != null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("fetch game list error, ");
                            sb5.append(strOptString);
                            ((C1810300x6H) interfaceC1801260wrh).LIZ(arrayList2, -1, StringBuilderCache.release(sb5));
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        AppBrandLogger.e("RoomGameHelper", "fetchGameList return data null");
                        InterfaceC1801260wrh interfaceC1801260wrh2 = c1810300x6H;
                        if (interfaceC1801260wrh2 != null) {
                            ((C1810300x6H) interfaceC1801260wrh2).LIZ(arrayList2, -2, "game list return null");
                            return;
                        }
                        return;
                    }
                    long jOptLong = jSONObjectOptJSONObject.optLong("expire");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                    if (jSONArrayOptJSONArray == null) {
                        AppBrandLogger.e("RoomGameHelper", "fetchRoomGameList return list null");
                        InterfaceC1801260wrh interfaceC1801260wrh3 = c1810300x6H;
                        if (interfaceC1801260wrh3 != null) {
                            ((C1810300x6H) interfaceC1801260wrh3).LIZ(arrayList2, -3, "game List return null");
                            return;
                        }
                        return;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("gameList = ");
                    sb6.append(jSONArrayOptJSONArray);
                    AppBrandLogger.i("RoomGameHelper", StringBuilderCache.release(sb6));
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject gameObj2 = jSONArrayOptJSONArray.optJSONObject(i2);
                        Intrinsics.checkNotNullExpressionValue(gameObj2, "gameObj");
                        arrayList2.add(RoomGameHelper.LIZIZ(gameObj2));
                    }
                    InterfaceC1801260wrh interfaceC1801260wrh4 = c1810300x6H;
                    if (interfaceC1801260wrh4 != null) {
                        ((C1810300x6H) interfaceC1801260wrh4).LIZ(arrayList2, 0, "success");
                    }
                    if (jSONArrayOptJSONArray.length() > 0) {
                        Context context2 = context;
                        String string2 = jSONArrayOptJSONArray.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "gameList.toString()");
                        String str = this.a;
                        SharedPreferences sharedPreferences2 = BdpAppKVUtil.getInstance().getSharedPreferences(context2, "microapp_room_game");
                        sharedPreferences2.edit().putString(RoomGameHelper.LIZ("cache_room_game_list", str), string2).apply();
                        sharedPreferences2.edit().putLong(RoomGameHelper.LIZ("cache_expire_time", str), jOptLong * 1000).apply();
                        sharedPreferences2.edit().putLong(RoomGameHelper.LIZ("cache_update_time", str), System.currentTimeMillis()).apply();
                        return;
                    }
                    return;
                }
                InterfaceC1801260wrh interfaceC1801260wrh5 = c1810300x6H;
                if (interfaceC1801260wrh5 != null) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("request fail, ");
                    sb7.append(bdpNetResponseExecute.getMessage());
                    ((C1810300x6H) interfaceC1801260wrh5).LIZ(arrayList2, -4, StringBuilderCache.release(sb7));
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("request fail, code = ");
                sb8.append(bdpNetResponseExecute.getCode());
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" message = ");
                sb9.append(bdpNetResponseExecute.getMessage());
                AppBrandLogger.e("RoomGameHelper", StringBuilderCache.release(sb8), StringBuilderCache.release(sb9));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean openMiniApp(Context context, String str, final AwemeOpenSchemaResult awemeOpenSchemaResult, ExtraParams extraParams) {
        AbsBdpAppStatusListener absBdpAppStatusListener;
        if (awemeOpenSchemaResult != null) {
            absBdpAppStatusListener = new AbsBdpAppStatusListener() { // from class: X.1HJp
                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i, String str2, Bundle bundle) {
                    if (i == 0) {
                        awemeOpenSchemaResult.onSuccess();
                    } else {
                        awemeOpenSchemaResult.onFail(i, str2);
                    }
                }
            };
        } else {
            absBdpAppStatusListener = null;
        }
        return openMiniApp(context, str, extraParams, absBdpAppStatusListener);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void openProfileCard(Activity activity, String str, String str2, final OnProfileCardOpenCallback onProfileCardOpenCallback) {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 18);
        intent.putExtra("sec_uid", str);
        intent.putExtra("launch_from", str2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0x6L
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                OnProfileCardOpenCallback onProfileCardOpenCallback2;
                String string;
                if (bundle != null && (onProfileCardOpenCallback2 = onProfileCardOpenCallback) != null && (string = bundle.getString("result")) != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != 3529469) {
                        if (iHashCode == 94756344 && string.equals("close")) {
                            onProfileCardOpenCallback2.onClose();
                            return;
                        }
                        return;
                    }
                    if (!string.equals("show")) {
                        return;
                    }
                    onProfileCardOpenCallback2.onShow();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10011);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, final OnInvitePanelCallback onInvitePanelCallback) {
        if (ProcessUtils.isMainProcess(activity)) {
            onInvitePanelCallback.onShow();
            onInvitePanelCallback.onClose(1);
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 11);
        intent.putExtra("social_game_info", map);
        intent.putExtra("social_panel_config_info", map2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0x6G
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                OnInvitePanelCallback onInvitePanelCallback2;
                String string;
                JSONObject jSONObject;
                if (bundle == null || (onInvitePanelCallback2 = onInvitePanelCallback) == null || (string = bundle.getString("result")) == null) {
                    return;
                }
                switch (string.hashCode()) {
                    case 3529469:
                        if (string.equals("show")) {
                            onInvitePanelCallback2.onShow();
                            break;
                        }
                        break;
                    case 94756344:
                        if (string.equals("close")) {
                            onInvitePanelCallback2.onClose(bundle.getInt("closeType"));
                            break;
                        }
                        break;
                    case 96784904:
                        if (string.equals("error")) {
                            onInvitePanelCallback2.onError(bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
                            break;
                        }
                        break;
                    case 342056122:
                        if (string.equals("inviteSuccess")) {
                            String string2 = bundle.getString("invite_result");
                            if (!TextUtils.isEmpty(string2)) {
                                try {
                                    jSONObject = new JSONObject(string2);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.so.inv13", "del3cal1", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            } else {
                                jSONObject = null;
                            }
                            onInvitePanelCallback2.onInviteSuccess(jSONObject);
                            break;
                        }
                        break;
                    case 1197657543:
                        if (string.equals("inviteFail")) {
                            onInvitePanelCallback2.onInviteFail(bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
                            break;
                        }
                        break;
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10010);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public boolean openMiniApp(Context context, String str, ExtraParams extraParams, BdpAppStatusListener bdpAppStatusListener) {
        IMiniGameBaseLibDepend baseLibDepend;
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        if (schemaInfo == null) {
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onLaunchFinish(ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus(), "schemaInfo is null", null);
            }
            C462360Hxv.LIZ(str, "schemaInfo == null");
            return false;
        }
        if (!TextUtils.isEmpty(schemaInfo.getAppId()) && !"null".equals(schemaInfo.getAppId())) {
            if (schemaInfo.getInspect() != null && schemaInfo.getInspect().has("gtoken") && (baseLibDepend = inst().getBaseLibDepend()) != null && context != null && !baseLibDepend.checkAndUpgradeV8Plugin(context)) {
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onLaunchFinish(ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus(), "v8 plugin unavailable", null);
                }
                C462360Hxv.LIZ(str, "v8 plugin unavailable");
                return false;
            }
            ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str, buildStartUpParam(str), bdpAppStatusListener);
            MiniAppLaunchSpUtil.updateLastGameLaunchTime(schemaInfo, this.mApplication);
            return true;
        }
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus(), "appid is null", null);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService
    public void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject) {
        C12XN.LIZIZ(context, str, str2, "embeded_ad", j, jSONObject);
    }
}
