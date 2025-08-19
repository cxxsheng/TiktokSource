package com.tt.miniapp;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.preload.MiniAppPreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.tt.miniapp.PreTaskDefine;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchSettings;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapphost.entity.OatVerifyEntity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AppPkgPreloadHandler {
    public static int preloadPackagePriority;
    public static final AppPkgPreloadHandler INSTANCE = new AppPkgPreloadHandler();
    public static final String TAG = "AppPkgPreloadHandler";
    public static final Lazy libraPreloadConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(484));
    public static final Lazy cachePkgEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(483));
    public static final Lazy mainProcessCachePkgEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(485));

    @JvmStatic
    public static /* synthetic */ void getCachePkgEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibraPreloadConfig$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMainProcessCachePkgEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreloadPackagePriority$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTAG$annotations() {
    }

    public static final boolean getCachePkgEnable() {
        return ((Boolean) cachePkgEnable$delegate.getValue()).booleanValue();
    }

    public static final JSONObject getLibraPreloadConfig() {
        return (JSONObject) libraPreloadConfig$delegate.getValue();
    }

    public static final boolean getMainProcessCachePkgEnable() {
        return ((Boolean) mainProcessCachePkgEnable$delegate.getValue()).booleanValue();
    }

    public final void preloadLiveInteractRuntime(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS842S0100000_11(schemaInfo, 499));
    }

    @JvmStatic
    public static final Boolean checkLibraSceneEnable(SchemaInfo schemaInfo) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject libraPreloadConfig = getLibraPreloadConfig();
        if (libraPreloadConfig == null) {
            return null;
        }
        String scene = schemaInfo.getScene();
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog != null) {
            strOptString = bdpLog.optString("entrance_form");
        } else {
            strOptString = null;
        }
        JSONObject bdpLog2 = schemaInfo.getBdpLog();
        if (bdpLog2 != null) {
            strOptString2 = bdpLog2.optString("enter_from_merge");
        } else {
            strOptString2 = null;
        }
        JSONObject bdpLog3 = schemaInfo.getBdpLog();
        if (bdpLog3 != null) {
            strOptString3 = bdpLog3.optString("enter_position");
        } else {
            strOptString3 = null;
        }
        JSONArray jSONArrayOptJSONArray = libraPreloadConfig.optJSONArray(Scene.SCENE_SERVICE);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            if (scene.length() == 0) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String sceneI = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(sceneI, "sceneI");
                if (sceneI.length() <= 0 || !Intrinsics.areEqual(sceneI, scene)) {
                }
            }
            return null;
        }
        JSONArray jSONArrayOptJSONArray2 = libraPreloadConfig.optJSONArray("entrance_form");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            if (strOptString == null || strOptString.length() == 0) {
                return null;
            }
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String entranceFromI = jSONArrayOptJSONArray2.optString(i2);
                Intrinsics.checkNotNullExpressionValue(entranceFromI, "entranceFromI");
                if (entranceFromI.length() <= 0 || !Intrinsics.areEqual(entranceFromI, strOptString)) {
                }
            }
            return null;
        }
        JSONArray jSONArrayOptJSONArray3 = libraPreloadConfig.optJSONArray("enter_from_merge");
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
            if (strOptString2 == null || strOptString2.length() == 0) {
                return null;
            }
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String enterFromMergeI = jSONArrayOptJSONArray3.optString(i3);
                Intrinsics.checkNotNullExpressionValue(enterFromMergeI, "enterFromMergeI");
                if (enterFromMergeI.length() <= 0 || !Intrinsics.areEqual(enterFromMergeI, strOptString2)) {
                }
            }
            return null;
        }
        JSONArray jSONArrayOptJSONArray4 = libraPreloadConfig.optJSONArray("enter_position");
        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
            if (strOptString3 == null || strOptString3.length() == 0) {
                return null;
            }
            int length4 = jSONArrayOptJSONArray4.length();
            for (int i4 = 0; i4 < length4; i4++) {
                String enterPositionI = jSONArrayOptJSONArray4.optString(i4);
                Intrinsics.checkNotNullExpressionValue(enterPositionI, "enterPositionI");
                if (enterPositionI.length() <= 0 || !Intrinsics.areEqual(enterPositionI, strOptString3)) {
                }
            }
            return null;
        }
        return Boolean.valueOf(libraPreloadConfig.optBoolean("ENABLE_CACHE_PKG", true));
    }

    private final void preloadPackageInMainProcess(PreloadTask preloadTask, MiniAppFileDao miniAppFileDao) {
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS842S0100000_11(preloadTask, LivePhotoEditExperiments.DEFAULT));
    }

    @JvmStatic
    public static final void prefetchControl(PreloadTask preloadTask, MiniAppFileDao miniAppFileDao) {
        if (!PrefetchSettings.INSTANCE.isEnable(preloadTask.schemaInfo.getAppId())) {
            return;
        }
        List<MiniAppPkgInfo> pkgInfoDependByPageUrl = MiniAppSources.getPkgInfoDependByPageUrl("", miniAppFileDao);
        if (!pkgInfoDependByPageUrl.isEmpty()) {
            PreTTRequestManager.INSTANCE.prefetchOnPreloadPkg(preloadTask.context, preloadTask.schemaInfo, miniAppFileDao.createPkgReader(pkgInfoDependByPageUrl.get(0)), miniAppFileDao.metaInfo.getInnertype(), miniAppFileDao.metaInfo.version);
        }
    }

    private final void preloadPackageInChildProcess(PreloadTask preloadTask, MiniAppFileDao miniAppFileDao) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain<N> map = chainCreate.map(new ALambdaS948S0100000_11(preloadTask, 493));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(preloadTask, 494);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.AppPkgPreloadHandler$preloadPackageInChildProcess$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @JvmStatic
    public static final void preloadPkgCache(PreloadTask preloadTask, MiniAppFileDao miniAppFileDao) {
        boolean cachePkgEnable;
        String str;
        ProcessType processType;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTaskId:");
        sb.append(preloadTask.taskId);
        sb.append(" preloadPkgCache enable:");
        sb.append(getCachePkgEnable());
        sb.append(" taskPriority:");
        sb.append(preloadTask.priority);
        sb.append(" curPriority:");
        sb.append(preloadPackagePriority);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        Boolean boolCheckLibraSceneEnable = checkLibraSceneEnable(preloadTask.schemaInfo);
        if (boolCheckLibraSceneEnable != null) {
            cachePkgEnable = boolCheckLibraSceneEnable.booleanValue();
        } else {
            cachePkgEnable = getCachePkgEnable();
        }
        if (!cachePkgEnable || (preloadTask.groupPriority > preloadPackagePriority && !preloadTask.schemaInfo.getAnnieEnablePrefetch())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadTaskId:");
            sb2.append(preloadTask.taskId);
            sb2.append(" preloadPkgCache not preloadPackage ");
            BdpLogger.i(str2, StringBuilderCache.release(sb2));
            if (!cachePkgEnable) {
                str = "disable";
            } else {
                str = "priority_low";
            }
            PreloadRecordUtil.setCancelReason(preloadTask.schemaInfo.getAppId(), str);
            return;
        }
        LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(miniAppFileDao.metaInfo.appId);
        StartUpModeHelper startUpModeHelper = StartUpModeHelper.INSTANCE;
        SchemaInfo schemaInfo = preloadTask.schemaInfo;
        startUpModeHelper.getClass();
        StartModeConfig startModeConfigLIZ = StartUpModeHelper.LIZ(schemaInfo, 2);
        Object[] objArr = new Object[1];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preloadTaskId:");
        sb3.append(preloadTask.taskId);
        sb3.append(" preloadPkgCache preloadProcessType:");
        sb3.append(startModeConfigLIZ.processMode);
        sb3.append(" activeProcessType:");
        if (bindLaunchInfo != null) {
            processType = bindLaunchInfo.getProcessType();
        } else {
            processType = null;
        }
        sb3.append(processType);
        objArr[0] = StringBuilderCache.release(sb3);
        BdpLogger.i(str2, objArr);
        OatVerifyEntity oatVerifyEntity = startModeConfigLIZ.LIZJ;
        if (oatVerifyEntity != null && oatVerifyEntity.getSwitchToHost()) {
            BdpLogger.i(str2, "#preloadApp, oat result is switchToHost, preload package on main and child process");
            AppPkgPreloadHandler appPkgPreloadHandler = INSTANCE;
            appPkgPreloadHandler.preloadPackageInMainProcess(preloadTask, miniAppFileDao);
            appPkgPreloadHandler.preloadPackageInChildProcess(preloadTask, miniAppFileDao);
            return;
        }
        if (Intrinsics.areEqual("child_shared", startModeConfigLIZ.processMode)) {
            INSTANCE.preloadPackageInChildProcess(preloadTask, miniAppFileDao);
        } else {
            if (!getMainProcessCachePkgEnable() || !Intrinsics.areEqual("host", startModeConfigLIZ.processMode)) {
                return;
            }
            INSTANCE.preloadPackageInMainProcess(preloadTask, miniAppFileDao);
        }
    }

    @JvmStatic
    public static final void preloadPkg(List<? extends BdpAppPreloadEntity> list, ExtraParams extraParams, final BdpAppPreloadListener bdpAppPreloadListener) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        PreloadTask.PreloadStateListener preloadStateListener = new PreloadTask.PreloadStateListener() { // from class: com.tt.miniapp.AppPkgPreloadHandler$preloadPkg$stateListener$1
            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadPause(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                String str = AppPkgPreloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" onPreloadPause");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadPause("no_reason");
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadResume(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                String str = AppPkgPreloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" onPreloadResume");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadResume();
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadStart(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                String str = AppPkgPreloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" onPreloadStart");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadStart();
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadProgress(PreloadTask preloadTask, int i) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadProgress(i);
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadCancel(PreloadTask preloadTask, String reason) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(reason, "reason");
                String str = AppPkgPreloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" onPreloadCancel, reason=");
                sb.append(reason);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadFinish(-2, reason, null);
                }
                PreloadRecordUtil.setCancelReason(preloadTask.schemaInfo.getAppId(), reason);
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadFail(PreloadTask preloadTask, String errMsg) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                String str = AppPkgPreloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" onPreloadFail");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadFinish(-1, errMsg, null);
                }
                PreloadRecordUtil.setCancelReason(preloadTask.schemaInfo.getAppId(), "pkg_fail");
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public void onPreloadFinish(PreloadTask preloadTask, MiniAppFileDao fileDao) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                String str = AppPkgPreloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" onPreloadFinish");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadFinish(0, "", null);
                }
                PreloadRecordUtil.triggerSourcesPreload(preloadTask.schemaInfo.getAppId(), PreloadRecordUtil.PreloadSources.PkgSuc);
                TriggerType triggerType = preloadTask.triggerType;
                TriggerType triggerType2 = TriggerType.silence;
                if (triggerType != triggerType2) {
                    AppPkgPreloadHandler.preloadPkgCache(preloadTask, fileDao);
                }
                Context context = preloadTask.context;
                MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
                MiniAppPkgCleaner.clearCacheWhenPreloadSuccess(context, miniAppMetaInfo.appId, miniAppMetaInfo.versionCode);
                if (preloadTask.triggerType != triggerType2) {
                    AppPkgPreloadHandler.prefetchControl(preloadTask, fileDao);
                }
            }
        };
        String strIsTaskForbid = PreloadDegradeStrategy.isTaskForbid(extraParams, PreTaskDefine.META_PKG.INSTANCE);
        if (strIsTaskForbid != null) {
            if (list != null && !list.isEmpty() && list.get(0).getSchemaInfo() != null) {
                PreloadRecordUtil.setCancelReason(list.get(0).getSchemaInfo().getAppId(), strIsTaskForbid);
            }
            if (bdpAppPreloadListener != null) {
                bdpAppPreloadListener.onPreloadFinish(-1, strIsTaskForbid, null);
                return;
            }
            return;
        }
        MiniAppPreloadManager.startPreloadMiniApp(list, extraParams, preloadStateListener);
    }
}
