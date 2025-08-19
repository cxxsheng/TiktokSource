package com.bytedance.minigame.nativegame.pipeline;

import X.AbstractC481060Imz;
import X.C0HG2;
import X.C472260IXd;
import X.C472300IXh;
import X.C472330IXk;
import X.C472370IXo;
import X.C473420Iaf;
import X.C473750IbC;
import X.C480980Imr;
import X.C481050Imy;
import X.C485620IuL;
import X.C491680J9v;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils;
import com.bytedance.minigame.common.UnityGameFileLockHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.nativegame.download.StarkDownloadListenerProxy;
import com.bytedance.minigame.nativegame.download.StarkDownloadProxy;
import com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback;
import com.bytedance.minigame.nativegame.downloader.StarkDownloader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SinglePackagePipeline extends AbsStarkPipeline {
    public final String TAG;

    @Override // com.bytedance.minigame.nativegame.pipeline.AbsStarkPipeline
    public void onDestroy() {
    }

    private final boolean isIl2cpp(String str) {
        return new File(str, "libil2cpp.so").exists();
    }

    private final boolean checkLibExisted(String str) {
        if (getGameEngineInfo().LIZIZ == GameEngine.Unreal4) {
            return new File(str, "libUE4.so").exists();
        }
        File file = new File(str, "libunity.so");
        File file2 = new File(str, "libmain.so");
        if (file.exists() && file2.exists()) {
            return true;
        }
        return false;
    }

    private final void startPreparePackage(final MiniAppFileDao miniAppFileDao) throws JSONException {
        SchemaInfo.VersionType versionType;
        String strName;
        boolean z;
        String schema;
        SchemaInfo.VersionType versionType2;
        StarkPipelineResult schedulerCallback = getSchedulerCallback();
        if (schedulerCallback != null) {
            schedulerCallback.dispatchPreparingStartUpAssets();
        }
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        if (!checkDeviceReady(hostApplication)) {
            return;
        }
        final StarkLocations starkLocationsGenerateStarkLocationsBeforeDownload = StarkLauncherHelper.generateStarkLocationsBeforeDownload(miniAppFileDao, getGameEngineInfo());
        if (C472330IXk.LJ(miniAppFileDao) && !C472330IXk.LIZ(miniAppFileDao)) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application hostApplication2 = HostAppInfoUtil.getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication2, "getHostApplication()");
            toastUtils.showToast(hostApplication2, "本地游戏apk不存在", 5);
            StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
            if (schedulerCallback2 != null) {
                schedulerCallback2.dispatchPrepareStartUpAssetsError("Can't find local file", LaunchSchedulerListener.UCResult.OpenGameError);
                return;
            }
            return;
        }
        String str = this.TAG;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfo: ");
        sb.append(miniAppFileDao.metaInfo.appId);
        sb.append(" version=");
        sb.append(miniAppFileDao.metaInfo.version);
        sb.append(", versiontype=");
        SchemaInfo schemaInfo = miniAppFileDao.schema;
        if (schemaInfo != null) {
            versionType = schemaInfo.getVersionType();
        } else {
            versionType = null;
        }
        sb.append(versionType);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d(str, objArr);
        File file = new File(starkLocationsGenerateStarkLocationsBeforeDownload.apkPath);
        String str2 = "";
        if (!C472330IXk.LIZ(miniAppFileDao)) {
            String path = file.getPath();
            String md5 = miniAppFileDao.metaInfo.getPkgList().get(0).getMd5();
            if (md5 == null) {
                md5 = "";
            }
            if (!C0HG2.LIZ(path, md5)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
        StarkPipelineResult schedulerCallback3 = getSchedulerCallback();
        if (schedulerCallback3 != null) {
            schedulerCallback3.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_START, starkLocationsGenerateStarkLocationsBeforeDownload);
        }
        if (!file.exists()) {
            String str3 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("single package need download loadType: ");
            sb2.append(getLoadType());
            BdpLogger.i(str3, StringBuilderCache.release(sb2));
            starkLocationsGenerateStarkLocationsBeforeDownload.putDownloadInfo(1, 0, true);
            StarkPipelineResult schedulerCallback4 = getSchedulerCallback();
            if (schedulerCallback4 != null) {
                schedulerCallback4.dispatchPackageDownloadStart();
            }
            String parent = file.getParent();
            Intrinsics.checkNotNullExpressionValue(parent, "downloadedFile.parent");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("temp_");
            sb3.append(System.nanoTime());
            String strLIZIZ = C480980Imr.LIZIZ(parent, StringBuilderCache.release(sb3));
            C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
            if (c473420IafLIZ != null) {
                c473420IafLIZ.LJFF("pkg_download_start");
            }
            C473750IbC.LIZLLL(miniAppFileDao.schema, miniAppFileDao.metaInfo, getLoadType(), "no_subpkg", "0", getGameEngineInfo().LIZ);
            Object objLIZ = C472370IXo.LIZ("enable_service_download", Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                   …_SERVICE_DOWNLOAD, false)");
            if (((Boolean) objLIZ).booleanValue()) {
                final String str4 = miniAppFileDao.metaInfo.getPkgList().get(0).getPaths().get(0);
                Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
                GameEngineVersion gameEngineVersion = getGameEngineInfo().LIZJ;
                MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
                String str5 = miniAppMetaInfo.appId;
                String str6 = miniAppMetaInfo.version;
                String strName2 = miniAppMetaInfo.getVersionType().name();
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "downloadedFile.name");
                final String strLIZIZ2 = C481050Imy.LIZIZ(gameEngineVersion, str5, str6, strName2, strLIZIZ, name);
                String str7 = miniAppFileDao.metaInfo.appId;
                if (str7 == null) {
                    StarkPipelineResult schedulerCallback5 = getSchedulerCallback();
                    if (schedulerCallback5 != null) {
                        schedulerCallback5.dispatchPackageDownloadError("", "appId equal with null");
                        return;
                    }
                    return;
                }
                SchemaInfo schemaInfo2 = miniAppFileDao.schema;
                if (schemaInfo2 == null || (versionType2 = schemaInfo2.getVersionType()) == null || (strName = versionType2.name()) == null) {
                    strName = "current";
                }
                Bundle bundleLJI = C485620IuL.LJI();
                if (bundleLJI != null) {
                    z = bundleLJI.getBoolean("isLogin", false);
                } else {
                    z = false;
                }
                Application hostApplication3 = HostAppInfoUtil.getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication3, "getHostApplication()");
                SchemaInfo schemaInfo3 = miniAppFileDao.schema;
                if (schemaInfo3 != null && (schema = schemaInfo3.toSchema()) != null) {
                    str2 = schema;
                }
                MiniAppMetaInfo miniAppMetaInfo2 = miniAppFileDao.metaInfo;
                setStarkDownloadProxy(new StarkDownloadProxy(hostApplication3, str7, strName, str2, miniAppMetaInfo2.appName, miniAppMetaInfo2.icon, z));
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                StarkDownloadProxy starkDownloadProxy = getStarkDownloadProxy();
                if (starkDownloadProxy != null) {
                    String str8 = miniAppFileDao.metaInfo.getPkgList().get(0).getPaths().get(0);
                    String name2 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "downloadedFile.name");
                    starkDownloadProxy.startDownload(str8, strLIZIZ, name2, miniAppFileDao.metaInfo.getPkgList().get(0).getMd5(), new StarkDownloadListenerProxy() { // from class: com.bytedance.minigame.nativegame.pipeline.SinglePackagePipeline.startPreparePackage.1
                        @Override // com.bytedance.minigame.nativegame.download.StarkDownloadListenerProxy
                        public void onServiceCreated() {
                            StarkPipelineResult schedulerCallback6;
                            if (!booleanRef.element && (schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback()) != null) {
                                schedulerCallback6.dispatchBackGroundButtonShow();
                            }
                        }

                        @Override // com.bytedance.minigame.nativegame.download.StarkDownloadListenerProxy
                        public void onSuccess(int i, long j) throws JSONException, IOException {
                            long jLIZJ;
                            String str9 = SinglePackagePipeline.this.TAG;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("download onSuccess URL:");
                            sb4.append(str4);
                            sb4.append(";fliePath");
                            sb4.append(strLIZIZ2);
                            sb4.append(';');
                            BdpLogger.i(str9, StringBuilderCache.release(sb4));
                            C473420Iaf c473420IafLIZ2 = C473420Iaf.LJIIIZ.LIZ();
                            if (c473420IafLIZ2 != null) {
                                c473420IafLIZ2.LJFF("pkg_download_success");
                            }
                            MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                            SchemaInfo schemaInfo4 = miniAppFileDao2.schema;
                            MiniAppMetaInfo miniAppMetaInfo3 = miniAppFileDao2.metaInfo;
                            String loadType = SinglePackagePipeline.this.getLoadType();
                            String str10 = str4;
                            if (c473420IafLIZ2 != null) {
                                jLIZJ = c473420IafLIZ2.LIZJ();
                            } else {
                                jLIZJ = 0;
                            }
                            C473750IbC.LIZJ(schemaInfo4, miniAppMetaInfo3, loadType, "success", str10, jLIZJ, "success", SinglePackagePipeline.this.getGameEngineInfo().LIZ);
                            miniAppFileDao.LJFF(System.currentTimeMillis());
                            StarkPipelineResult schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback();
                            if (schedulerCallback6 != null) {
                                schedulerCallback6.dispatchPackageDownloadSuccess(str4, strLIZIZ2);
                            }
                            StarkPipelineResult schedulerCallback7 = SinglePackagePipeline.this.getSchedulerCallback();
                            if (schedulerCallback7 != null) {
                                schedulerCallback7.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_END, starkLocationsGenerateStarkLocationsBeforeDownload);
                            }
                            SinglePackagePipeline singlePackagePipeline = SinglePackagePipeline.this;
                            MiniAppFileDao miniAppFileDao3 = miniAppFileDao;
                            StarkLocations starkLocations = starkLocationsGenerateStarkLocationsBeforeDownload;
                            Intrinsics.checkNotNullExpressionValue(starkLocations, "starkLocations");
                            singlePackagePipeline.tryOpenGameWithLock(true, miniAppFileDao3, starkLocations, strLIZIZ2);
                        }

                        @Override // com.bytedance.minigame.nativegame.download.StarkDownloadListenerProxy
                        public void onProgress(int i, long j, long j2) {
                            StarkPipelineResult schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback();
                            if (schedulerCallback6 != null) {
                                schedulerCallback6.dispatchPackageDownloadProgress("", i, j, j2);
                            }
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (!booleanRef2.element && i > 75) {
                                booleanRef2.element = true;
                                StarkPipelineResult schedulerCallback7 = SinglePackagePipeline.this.getSchedulerCallback();
                                if (schedulerCallback7 != null) {
                                    schedulerCallback7.dispatchBackGroundButtonHide();
                                }
                            }
                        }

                        @Override // com.bytedance.minigame.nativegame.download.StarkDownloadListenerProxy
                        public void onFailed(String errMsg, int i, long j) throws JSONException {
                            long jLIZJ;
                            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                            String str9 = SinglePackagePipeline.this.TAG;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("download onFailed URL:");
                            sb4.append(str4);
                            sb4.append(";mErrMsg");
                            sb4.append(errMsg);
                            sb4.append(';');
                            BdpLogger.e(str9, StringBuilderCache.release(sb4));
                            C473420Iaf c473420IafLIZ2 = C473420Iaf.LJIIIZ.LIZ();
                            if (c473420IafLIZ2 != null) {
                                c473420IafLIZ2.LJFF("pkg_download_fail");
                            }
                            MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                            SchemaInfo schemaInfo4 = miniAppFileDao2.schema;
                            MiniAppMetaInfo miniAppMetaInfo3 = miniAppFileDao2.metaInfo;
                            String loadType = SinglePackagePipeline.this.getLoadType();
                            String str10 = str4;
                            if (c473420IafLIZ2 != null) {
                                jLIZJ = c473420IafLIZ2.LIZJ();
                            } else {
                                jLIZJ = 0;
                            }
                            C473750IbC.LIZJ(schemaInfo4, miniAppMetaInfo3, loadType, "fail", str10, jLIZJ, "fail", SinglePackagePipeline.this.getGameEngineInfo().LIZ);
                            String str11 = SinglePackagePipeline.this.TAG;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("download onFailed mErrMsg");
                            sb5.append(errMsg);
                            sb5.append(';');
                            BdpLogger.e(str11, StringBuilderCache.release(sb5));
                            StarkPipelineResult schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback();
                            if (schedulerCallback6 != null) {
                                schedulerCallback6.dispatchPackageDownloadError("", errMsg);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            new StarkDownloader().startDownload(miniAppFileDao.metaInfo.getPkgList().get(0).getPaths().get(0), strLIZIZ, file.getName(), miniAppFileDao.metaInfo.getPkgList().get(0).getMd5(), new StarkDownloadCallback() { // from class: com.bytedance.minigame.nativegame.pipeline.SinglePackagePipeline.startPreparePackage.2
                @Override // com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback
                public void onFailed(String url, String errMsg) throws JSONException {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    String str9 = SinglePackagePipeline.this.TAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("download onFailed URL:");
                    sb4.append(url);
                    sb4.append(";mErrMsg");
                    sb4.append(errMsg);
                    sb4.append(';');
                    BdpLogger.e(str9, StringBuilderCache.release(sb4));
                    C473420Iaf c473420IafLIZ2 = C473420Iaf.LJIIIZ.LIZ();
                    if (c473420IafLIZ2 != null) {
                        c473420IafLIZ2.LJFF("pkg_download_fail");
                        MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                        SinglePackagePipeline singlePackagePipeline = SinglePackagePipeline.this;
                        C473750IbC.LIZJ(miniAppFileDao2.schema, miniAppFileDao2.metaInfo, singlePackagePipeline.getLoadType(), "fail", url, c473420IafLIZ2.LIZJ(), "fail", singlePackagePipeline.getGameEngineInfo().LIZ);
                    }
                    StarkPipelineResult schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback();
                    if (schedulerCallback6 != null) {
                        schedulerCallback6.dispatchPackageDownloadError(url, errMsg);
                    }
                }

                @Override // com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback
                public void onSuccess(String url, String filePath) throws JSONException, IOException {
                    long jLIZJ;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    String str9 = SinglePackagePipeline.this.TAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("download onSuccess URL:");
                    sb4.append(url);
                    sb4.append(";fliePath");
                    sb4.append(filePath);
                    sb4.append(';');
                    BdpLogger.i(str9, StringBuilderCache.release(sb4));
                    C473420Iaf c473420IafLIZ2 = C473420Iaf.LJIIIZ.LIZ();
                    if (c473420IafLIZ2 != null) {
                        c473420IafLIZ2.LJFF("pkg_download_success");
                    }
                    MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                    SchemaInfo schemaInfo4 = miniAppFileDao2.schema;
                    MiniAppMetaInfo miniAppMetaInfo3 = miniAppFileDao2.metaInfo;
                    String loadType = SinglePackagePipeline.this.getLoadType();
                    if (c473420IafLIZ2 != null) {
                        jLIZJ = c473420IafLIZ2.LIZJ();
                    } else {
                        jLIZJ = 0;
                    }
                    C473750IbC.LIZJ(schemaInfo4, miniAppMetaInfo3, loadType, "success", url, jLIZJ, "success", SinglePackagePipeline.this.getGameEngineInfo().LIZ);
                    miniAppFileDao.LJFF(System.currentTimeMillis());
                    StarkPipelineResult schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback();
                    if (schedulerCallback6 != null) {
                        schedulerCallback6.dispatchPackageDownloadSuccess(url, filePath);
                    }
                    StarkPipelineResult schedulerCallback7 = SinglePackagePipeline.this.getSchedulerCallback();
                    if (schedulerCallback7 != null) {
                        schedulerCallback7.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_END, starkLocationsGenerateStarkLocationsBeforeDownload);
                    }
                    SinglePackagePipeline singlePackagePipeline = SinglePackagePipeline.this;
                    MiniAppFileDao miniAppFileDao3 = miniAppFileDao;
                    StarkLocations starkLocations = starkLocationsGenerateStarkLocationsBeforeDownload;
                    Intrinsics.checkNotNullExpressionValue(starkLocations, "starkLocations");
                    singlePackagePipeline.tryOpenGameWithLock(true, miniAppFileDao3, starkLocations, filePath);
                }

                @Override // com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback
                public void onProgress(String url, int i, long j, long j2) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    StarkPipelineResult schedulerCallback6 = SinglePackagePipeline.this.getSchedulerCallback();
                    if (schedulerCallback6 != null) {
                        schedulerCallback6.dispatchPackageDownloadProgress(url, i, j, j2);
                    }
                }
            });
            return;
        }
        String str9 = this.TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("single package use local loadType: ");
        sb4.append(getLoadType());
        BdpLogger.i(str9, StringBuilderCache.release(sb4));
        StarkPipelineResult schedulerCallback6 = getSchedulerCallback();
        if (schedulerCallback6 != null) {
            schedulerCallback6.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_END, starkLocationsGenerateStarkLocationsBeforeDownload);
        }
        starkLocationsGenerateStarkLocationsBeforeDownload.putDownloadInfo(0, 1, false);
        tryOpenGame(false, miniAppFileDao, starkLocationsGenerateStarkLocationsBeforeDownload);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePackagePipeline(C472300IXh gameEngineInfo, String loadType) {
        super(gameEngineInfo, loadType);
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.TAG = "SinglePackagePipeline";
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.AbsStarkPipeline
    public void startPipeline(MiniAppFileDao fileDao, StarkPipelineResult callback) throws JSONException {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.startPipeline(fileDao, callback);
        BdpLogger.i(this.TAG, "Start SinglePackagePipeline");
        startPreparePackage(fileDao);
    }

    private final void openGame(MiniAppFileDao miniAppFileDao, StarkLocations starkLocations) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pkg ");
        sb.append(getLoadType());
        sb.append(" finish");
        BdpLogger.i(str, StringBuilderCache.release(sb));
        try {
            StarkPipelineResult schedulerCallback = getSchedulerCallback();
            if (schedulerCallback != null) {
                schedulerCallback.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.StartingGame, starkLocations);
            }
            StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
            if (schedulerCallback2 != null) {
                schedulerCallback2.dispatchPrepareStartUpAssetsReady(starkLocations);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.pip1.sin14", "opga", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            UcMonitor.LIZJ(miniAppFileDao.schema, miniAppFileDao.metaInfo, "OpenGameError", new JSONObject(), new JSONObject(), new JSONObject());
            StarkPipelineResult schedulerCallback3 = getSchedulerCallback();
            if (schedulerCallback3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error opening game:");
                sb2.append(Log.getStackTraceString(e));
                schedulerCallback3.dispatchPrepareStartUpAssetsError(StringBuilderCache.release(sb2), LaunchSchedulerListener.UCResult.OpenGameError);
            }
        }
    }

    private final void clearPath(MiniAppFileDao miniAppFileDao, File file, File file2) throws JSONException {
        if (file.exists()) {
            BdpLogger.d(StarkLauncherHelper.TAG, "il2cppPath deleted");
            if (!C491680J9v.LIZLLL(file)) {
                String str = StarkLauncherHelper.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete dir failed : ");
                sb.append(file);
                BdpLogger.e(str, StringBuilderCache.release(sb));
                UcMonitor.LJI(miniAppFileDao.schema, miniAppFileDao.metaInfo, "delete_lib_dir_failed", "il2cppPath", "");
            }
        }
        if (file2.exists()) {
            BdpLogger.d(StarkLauncherHelper.TAG, "clear lib dir");
            if (!C491680J9v.LIZLLL(file2)) {
                UcMonitor.LJI(miniAppFileDao.schema, miniAppFileDao.metaInfo, "delete_lib_dir_failed", "unzipToFolder", "");
                String str2 = StarkLauncherHelper.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("delete dir failed : ");
                sb2.append(file2);
                BdpLogger.e(str2, StringBuilderCache.release(sb2));
            }
        }
    }

    public final LaunchSchedulerListener.UCResult getReadyBeforeGameStart(boolean z, MiniAppFileDao fileDao, StarkLocations locations) throws JSONException {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(locations, "locations");
        if (!C472330IXk.LIZ(fileDao) && !C0HG2.LIZ(locations.apkPath, fileDao.metaInfo.getPkgList().get(0).getMd5())) {
            UcMonitor.LIZJ(fileDao.schema, fileDao.metaInfo, "MD5Failed", null, null, null);
            return LaunchSchedulerListener.UCResult.MD5Failed;
        }
        LaunchSchedulerListener.UCResult uCResult = setupIfNeeded(fileDao, locations, z);
        if (uCResult != LaunchSchedulerListener.UCResult.SetupSuccess) {
            File file = new File(locations.apkPath);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            return uCResult;
        }
        C472260IXd.LJ(fileDao);
        return LaunchSchedulerListener.UCResult.Success;
    }

    public final void tryOpenGame(boolean z, MiniAppFileDao miniAppFileDao, StarkLocations starkLocations) throws JSONException {
        StarkPipelineResult schedulerCallback = getSchedulerCallback();
        if (schedulerCallback != null) {
            schedulerCallback.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.UNZIPPING_START, starkLocations);
        }
        LaunchSchedulerListener.UCResult readyBeforeGameStart = getReadyBeforeGameStart(z, miniAppFileDao, starkLocations);
        StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
        if (schedulerCallback2 != null) {
            schedulerCallback2.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.UNZIPPING_END, starkLocations);
        }
        StarkPipelineResult schedulerCallback3 = getSchedulerCallback();
        if (schedulerCallback3 != null) {
            schedulerCallback3.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.LINK_START, starkLocations);
        }
        StarkPipelineResult schedulerCallback4 = getSchedulerCallback();
        if (schedulerCallback4 != null) {
            schedulerCallback4.dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType.LINK_END, starkLocations);
        }
        if (readyBeforeGameStart == LaunchSchedulerListener.UCResult.Success) {
            openGame(miniAppFileDao, starkLocations);
            return;
        }
        StarkPipelineResult schedulerCallback5 = getSchedulerCallback();
        if (schedulerCallback5 == null) {
            return;
        }
        schedulerCallback5.dispatchPrepareStartUpAssetsError("getReadyBeforeGameStart failed", readyBeforeGameStart);
    }

    private final LaunchSchedulerListener.UCResult setupIfNeeded(MiniAppFileDao miniAppFileDao, StarkLocations starkLocations, boolean z) throws JSONException {
        File file = new File(starkLocations.extFilePath, "il2cpp");
        String libraryPath = starkLocations.libraryPath;
        if (getGameEngineInfo().LIZIZ == GameEngine.UnityInstantGame) {
            BdpLogger.w(this.TAG, "Walk into test path in IG");
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            String str = starkLocations.libraryPath;
            Intrinsics.checkNotNullExpressionValue(str, "locations.libraryPath");
            String[] strArrLJ = C481050Imy.LJ(str);
            if (strArrLJ != null && strArrLJ.length > 0) {
                libraryPath = strArrLJ[0];
            }
        }
        File file2 = new File(libraryPath);
        if (!z) {
            Intrinsics.checkNotNullExpressionValue(libraryPath, "libraryPath");
            if (checkLibExisted(libraryPath) && ((!isIl2cpp(libraryPath) || file.exists()) && !C472330IXk.LIZ(miniAppFileDao))) {
                return LaunchSchedulerListener.UCResult.SetupSuccess;
            }
        }
        String str2 = StarkLauncherHelper.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Setup for file ");
        sb.append(starkLocations.apkPath);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        try {
            clearPath(miniAppFileDao, file, file2);
            BdpLogger.d(this.TAG, "start unzip .so");
            LaunchSchedulerListener.UCResult result = ZipUtils.unzip_libraries(getGameEngineInfo().LIZJ, miniAppFileDao.schema, miniAppFileDao.metaInfo, starkLocations.apkPath, libraryPath);
            if (result != LaunchSchedulerListener.UCResult.UnzipSuccess) {
                BdpLogger.d(this.TAG, "unzip Failed, clear path");
                clearPath(miniAppFileDao, file, file2);
                Intrinsics.checkNotNullExpressionValue(result, "result");
                return result;
            }
            return LaunchSchedulerListener.UCResult.SetupSuccess;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.pip1.sin14", "set3ifnee1", "java/lang/Exception", ProfileManager.VERSION);
            UcMonitor.LIZJ(miniAppFileDao.schema, miniAppFileDao.metaInfo, "SetupFailed", null, null, null);
            BdpLogger.d(this.TAG, "unzip Exception, clear path");
            clearPath(miniAppFileDao, file, file2);
            return LaunchSchedulerListener.UCResult.SetupFailed;
        }
    }

    public final void tryOpenGameWithLock(final boolean z, final MiniAppFileDao miniAppFileDao, final StarkLocations starkLocations, final String str) throws IOException {
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        GameEngineVersion gameEngineVersion = getGameEngineInfo().LIZJ;
        MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
        UnityGameFileLockHelper.lockToRun(C481050Imy.LJIILIIL(gameEngineVersion, miniAppMetaInfo.appId, miniAppMetaInfo.version, miniAppMetaInfo.getVersionType().name()), miniAppFileDao.metaInfo.appId, new Runnable() { // from class: com.bytedance.minigame.nativegame.pipeline.SinglePackagePipeline.tryOpenGameWithLock.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!C491680J9v.LJII(starkLocations.apkPath) && C491680J9v.LJII(str)) {
                    if (!new File(str).renameTo(new File(starkLocations.apkPath))) {
                        BdpLogger.i(this.TAG, "reName fail so delete downloadFile");
                        C491680J9v.LJ(str);
                    }
                } else if (C491680J9v.LJII(str)) {
                    BdpLogger.i(this.TAG, "apkFile exist so delete downloadFile");
                    C491680J9v.LJ(str);
                }
                String str2 = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reName file: ");
                sb.append(str);
                sb.append(" to ");
                sb.append(starkLocations.apkPath);
                sb.append(" cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                this.tryOpenGame(z, miniAppFileDao, starkLocations);
            }
        });
    }
}
