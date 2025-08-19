package com.bytedance.minigame.nativegame.pipeline;

import X.AbstractC481060Imz;
import X.C01ZG;
import X.C0HG2;
import X.C472260IXd;
import X.C472300IXh;
import X.C472370IXo;
import X.C473420Iaf;
import X.C481050Imy;
import X.C482310Ip0;
import X.C482810Ipo;
import X.C491680J9v;
import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.nativegame.decompress.DeflaterUtils;
import com.bytedance.minigame.nativegame.download.FileInfo;
import com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager;
import com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback;
import com.bytedance.minigame.nativegame.downloader.StarkDownloader;
import com.bytedance.minigame.nativegame.downloader.config.SBundleInfo;
import com.bytedance.minigame.nativegame.downloader.config.SFileInfo;
import com.bytedance.minigame.nativegame.downloader.config.SItemInfo;
import com.bytedance.minigame.nativegame.downloader.config.SPackageInfo;
import com.bytedance.minigame.nativegame.util.UNZIPUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.paths.ParentDir;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MultiPackagePipeline extends AbsStarkPipeline {
    public final String TAG;
    public List<SBundleInfo> m_downloadList;
    public StarkLocations m_locations;
    public SPackageInfo m_packagesInfo;
    public long m_totalSize;

    @Override // com.bytedance.minigame.nativegame.pipeline.AbsStarkPipeline
    public void onDestroy() {
    }

    private final String getEngineFolder() {
        SPackageInfo sPackageInfo = this.m_packagesInfo;
        SPackageInfo sPackageInfo2 = null;
        if (sPackageInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            sPackageInfo = null;
        }
        if (sPackageInfo.bundles != null) {
            SPackageInfo sPackageInfo3 = this.m_packagesInfo;
            if (sPackageInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            } else {
                sPackageInfo2 = sPackageInfo3;
            }
            List<SBundleInfo> list = sPackageInfo2.bundles;
            Intrinsics.checkNotNull(list);
            for (SBundleInfo sBundleInfo : list) {
                String engine_folder = sBundleInfo.getEngine_folder();
                if (!TextUtils.isEmpty(engine_folder)) {
                    List<SFileInfo> unzip_files = sBundleInfo.getUnzip_files();
                    if (unzip_files != null) {
                        for (SItemInfo sItemInfo : unzip_files) {
                            if (TextUtils.isEmpty(sItemInfo.getEngine_folder())) {
                                sItemInfo.setEngine_folder(engine_folder);
                            }
                        }
                    }
                    return engine_folder;
                }
            }
            return "";
        }
        return "";
    }

    private final String getMainResourcePath() {
        SPackageInfo sPackageInfo = this.m_packagesInfo;
        SPackageInfo sPackageInfo2 = null;
        if (sPackageInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            sPackageInfo = null;
        }
        if (sPackageInfo.bundles != null) {
            SPackageInfo sPackageInfo3 = this.m_packagesInfo;
            if (sPackageInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            } else {
                sPackageInfo2 = sPackageInfo3;
            }
            List<SBundleInfo> list = sPackageInfo2.bundles;
            Intrinsics.checkNotNull(list);
            for (SBundleInfo sBundleInfo : list) {
                if (sBundleInfo.isMainResource()) {
                    if (isBundleV2()) {
                        if (sBundleInfo.getUnzip_files() != null) {
                            List<SFileInfo> unzip_files = sBundleInfo.getUnzip_files();
                            Intrinsics.checkNotNull(unzip_files);
                            if (unzip_files.size() > 0) {
                                List<SFileInfo> unzip_files2 = sBundleInfo.getUnzip_files();
                                Intrinsics.checkNotNull(unzip_files2);
                                Iterator<SFileInfo> it = unzip_files2.iterator();
                                if (it.hasNext()) {
                                    return it.next().targetPath();
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        return sBundleInfo.targetPath();
                    }
                }
            }
            return "";
        }
        return "";
    }

    private final boolean isBundleV2() {
        if (getGameEngineInfo().LIZIZ == GameEngine.UnityInstantGame) {
            return false;
        }
        Boolean enableBundlesV2 = (Boolean) C472370IXo.LIZ("enable_bundlesV2", Boolean.TRUE);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableBundlesV2 = ");
        sb.append(enableBundlesV2);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        String bundlesV2 = (String) C472370IXo.LIZ("bundlesV2", "");
        Intrinsics.checkNotNullExpressionValue(enableBundlesV2, "enableBundlesV2");
        if (!enableBundlesV2.booleanValue()) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(bundlesV2, "bundlesV2");
        if (bundlesV2.length() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean linkFiles() {
        SPackageInfo sPackageInfo = this.m_packagesInfo;
        SPackageInfo sPackageInfo2 = null;
        if (sPackageInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            sPackageInfo = null;
        }
        boolean z = true;
        if (sPackageInfo.bundles != null) {
            SPackageInfo sPackageInfo3 = this.m_packagesInfo;
            if (sPackageInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            } else {
                sPackageInfo2 = sPackageInfo3;
            }
            List<SBundleInfo> list = sPackageInfo2.bundles;
            Intrinsics.checkNotNull(list);
            z = true;
            for (SBundleInfo sBundleInfo : list) {
                if (sBundleInfo.isAbiValid()) {
                    if (sBundleInfo.getKeep_after_unzip() && !sBundleInfo.linkExists()) {
                        if (z && sBundleInfo.createLink()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (sBundleInfo.getUnzip_files() != null) {
                        List<SFileInfo> unzip_files = sBundleInfo.getUnzip_files();
                        Intrinsics.checkNotNull(unzip_files);
                        if (unzip_files.size() > 0) {
                            List<SFileInfo> unzip_files2 = sBundleInfo.getUnzip_files();
                            Intrinsics.checkNotNull(unzip_files2);
                            for (SFileInfo sFileInfo : unzip_files2) {
                                if (sFileInfo != null && !sFileInfo.linkExists()) {
                                    if (z && sFileInfo.createLink()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return z;
    }

    public final void openGame(MiniAppFileDao miniAppFileDao) {
        try {
            StarkPipelineResult schedulerCallback = getSchedulerCallback();
            StarkLocations starkLocations = null;
            if (schedulerCallback != null) {
                LaunchSchedulerListener.PrepareMessageType prepareMessageType = LaunchSchedulerListener.PrepareMessageType.StartingGame;
                StarkLocations starkLocations2 = this.m_locations;
                if (starkLocations2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                    starkLocations2 = null;
                }
                schedulerCallback.dispatchPreparingMessage(prepareMessageType, starkLocations2);
            }
            StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
            if (schedulerCallback2 != null) {
                StarkLocations starkLocations3 = this.m_locations;
                if (starkLocations3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                } else {
                    starkLocations = starkLocations3;
                }
                schedulerCallback2.dispatchPrepareStartUpAssetsReady(starkLocations);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.pip1.mul23", "opga", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            UcMonitor.LIZJ(miniAppFileDao.schema, miniAppFileDao.metaInfo, "OpenGameError", new JSONObject(), new JSONObject(), new JSONObject());
            StarkPipelineResult schedulerCallback3 = getSchedulerCallback();
            if (schedulerCallback3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error opening game:");
                sb.append(Log.getStackTraceString(e));
                schedulerCallback3.dispatchPrepareStartUpAssetsError(StringBuilderCache.release(sb), LaunchSchedulerListener.UCResult.OpenGameError);
            }
        }
    }

    private final void fetchBundlesInfoAndContinue(final MiniAppFileDao miniAppFileDao) throws Throwable {
        StarkPipelineResult schedulerCallback;
        if (isBundleV2()) {
            String bundlesV2 = (String) C472370IXo.LIZ("bundlesV2", "");
            Intrinsics.checkNotNullExpressionValue(bundlesV2, "bundlesV2");
            if (bundlesV2.length() > 0) {
                BdpLogger.i(this.TAG, "Start bundles V2 pipeline");
                fetchBundlesV2InfoAndContinue(miniAppFileDao, bundlesV2);
                return;
            }
        }
        try {
            JSONObject jSONObject = (JSONObject) C472370IXo.LIZ("bundles", new JSONObject());
            String strOptString = jSONObject.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "downloadInfoJson.optString(\"url\")");
            String strOptString2 = jSONObject.optString("md5");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "downloadInfoJson.optString(\"md5\")");
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            GameEngineVersion gameEngineVersion = getGameEngineInfo().LIZJ;
            MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
            final File file = new File(C481050Imy.LJIILIIL(gameEngineVersion, miniAppMetaInfo.appId, miniAppMetaInfo.version, miniAppMetaInfo.getVersionType().name()), "bundles");
            if (file.exists() && !C0HG2.LIZ(file.getPath(), strOptString2)) {
                BdpLogger.w(this.TAG, "config failed outdated");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.exists()) {
                if (TextUtils.isEmpty(strOptString) && (schedulerCallback = getSchedulerCallback()) != null) {
                    schedulerCallback.dispatchPrepareStartUpAssetsError("json config download linked null", LaunchSchedulerListener.UCResult.JsonConfigLinkInvalid);
                }
                new StarkDownloader().startDownload(strOptString, file.getParent(), "bundles", strOptString2, new StarkDownloadCallback() { // from class: com.bytedance.minigame.nativegame.pipeline.MultiPackagePipeline.fetchBundlesInfoAndContinue.1
                    @Override // com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback
                    public void onFailed(String url, String errMsg) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        BdpLogger.e(MultiPackagePipeline.this.TAG, "Download bundle config failed");
                        StarkPipelineResult schedulerCallback2 = MultiPackagePipeline.this.getSchedulerCallback();
                        if (schedulerCallback2 != null) {
                            schedulerCallback2.dispatchPrepareStartUpAssetsError("json config download failed", LaunchSchedulerListener.UCResult.JsonConfigDownloadFailed);
                        }
                    }

                    @Override // com.bytedance.minigame.nativegame.downloader.StarkDownloadCallback
                    public void onSuccess(String url, String filePath) throws Throwable {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                        String str = MultiPackagePipeline.this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Download bundle config success: ");
                        sb.append(url);
                        sb.append(", ");
                        sb.append(filePath);
                        BdpLogger.i(str, StringBuilderCache.release(sb));
                        if (file.exists()) {
                            String content = C491680J9v.LJIIIIZZ(file.getPath());
                            String str2 = MultiPackagePipeline.this.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("configFile path: ");
                            sb2.append(file.getPath());
                            sb2.append(" content: ");
                            sb2.append(content);
                            BdpLogger.i(str2, StringBuilderCache.release(sb2));
                            MultiPackagePipeline multiPackagePipeline = MultiPackagePipeline.this;
                            MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                            Intrinsics.checkNotNullExpressionValue(content, "content");
                            multiPackagePipeline.startPreparePackage(miniAppFileDao2, content);
                            return;
                        }
                        StarkPipelineResult schedulerCallback2 = MultiPackagePipeline.this.getSchedulerCallback();
                        if (schedulerCallback2 == null) {
                            return;
                        }
                        schedulerCallback2.dispatchPrepareStartUpAssetsError("json config download failed", LaunchSchedulerListener.UCResult.JsonConfigDownloadFailed);
                    }
                });
                return;
            }
            String content = C491680J9v.LJIIIIZZ(file.getPath());
            Intrinsics.checkNotNullExpressionValue(content, "content");
            startPreparePackage(miniAppFileDao, content);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.pip1.mul23", "fetbun1iandcon20", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e.toString());
            StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
            if (schedulerCallback2 != null) {
                schedulerCallback2.dispatchPrepareStartUpAssetsError("download info invalid", LaunchSchedulerListener.UCResult.JsonConfigInvalid);
            }
        }
    }

    private final void fetchBundlesV2InfoAndContinue(MiniAppFileDao miniAppFileDao, String str) throws ExecutionException, InterruptedException, IOException {
        String unzipBundleStr = DeflaterUtils.unzipString(str);
        Intrinsics.checkNotNullExpressionValue(unzipBundleStr, "unzipBundleStr");
        startPreparePackage(miniAppFileDao, unzipBundleStr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPackagePipeline(C472300IXh gameEngineInfo, String loadType) {
        super(gameEngineInfo, loadType);
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.TAG = "MultiPackagePipeline";
    }

    private final void downLoadMultiFiles(final MiniAppFileDao miniAppFileDao, final long j) {
        final C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("pkg_download_start");
        }
        BdpLogger.i(this.TAG, "downLoadMultiFiles");
        SPackageInfo sPackageInfo = this.m_packagesInfo;
        StarkLocations starkLocations = null;
        if (sPackageInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            sPackageInfo = null;
        }
        StarkLocations starkLocations2 = this.m_locations;
        if (starkLocations2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("m_locations");
        } else {
            starkLocations = starkLocations2;
        }
        new MultiPackageFileDownloadManager(sPackageInfo, starkLocations, miniAppFileDao, getGameEngineInfo().LIZJ).startDownload(getLoadType(), new MultiPackageFileDownloadManager.MultiFileDownloadListener() { // from class: com.bytedance.minigame.nativegame.pipeline.MultiPackagePipeline.downLoadMultiFiles.1
            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onDownloadStart(FileInfo fileInfo) {
                Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onUnZipStart() {
                StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                if (schedulerCallback != null) {
                    LaunchSchedulerListener.PrepareMessageType prepareMessageType = LaunchSchedulerListener.PrepareMessageType.UNZIPPING_START;
                    StarkLocations starkLocations3 = this.m_locations;
                    if (starkLocations3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                        starkLocations3 = null;
                    }
                    schedulerCallback.dispatchPreparingMessage(prepareMessageType, starkLocations3);
                }
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onDownloadCancel(FileInfo fileInfo) {
                Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
                StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                if (schedulerCallback != null) {
                    schedulerCallback.dispatchPackageDownloadError(fileInfo.getDownloadUrl(), "onDownloadCancel");
                }
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onUnZipFailed(LaunchSchedulerListener.UCResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                if (schedulerCallback != null) {
                    schedulerCallback.dispatchPrepareStartUpAssetsError("unzip failed", result);
                }
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onUnZipSuccess(int i, long j2) {
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("game pkg load finish type: ");
                sb.append(this.getLoadType());
                BdpLogger.i(str, StringBuilderCache.release(sb));
                StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                StarkLocations starkLocations3 = null;
                if (schedulerCallback != null) {
                    LaunchSchedulerListener.PrepareMessageType prepareMessageType = LaunchSchedulerListener.PrepareMessageType.UNZIPPING_END;
                    StarkLocations starkLocations4 = this.m_locations;
                    if (starkLocations4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                        starkLocations4 = null;
                    }
                    schedulerCallback.dispatchPreparingMessage(prepareMessageType, starkLocations4);
                }
                if (!C482810Ipo.LJFF() && Intrinsics.areEqual(this.getLoadType(), "preload")) {
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("game pkg load end because: ");
                    sb2.append(this.getLoadType());
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                    return;
                }
                StarkPipelineResult schedulerCallback2 = this.getSchedulerCallback();
                if (schedulerCallback2 != null) {
                    LaunchSchedulerListener.PrepareMessageType prepareMessageType2 = LaunchSchedulerListener.PrepareMessageType.LINK_START;
                    StarkLocations starkLocations5 = this.m_locations;
                    if (starkLocations5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                        starkLocations5 = null;
                    }
                    schedulerCallback2.dispatchPreparingMessage(prepareMessageType2, starkLocations5);
                }
                boolean zLinkFiles = this.linkFiles();
                StarkPipelineResult schedulerCallback3 = this.getSchedulerCallback();
                if (schedulerCallback3 != null) {
                    LaunchSchedulerListener.PrepareMessageType prepareMessageType3 = LaunchSchedulerListener.PrepareMessageType.LINK_END;
                    StarkLocations starkLocations6 = this.m_locations;
                    if (starkLocations6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                        starkLocations6 = null;
                    }
                    schedulerCallback3.dispatchPreparingMessage(prepareMessageType3, starkLocations6);
                }
                if (!zLinkFiles) {
                    StarkPipelineResult schedulerCallback4 = this.getSchedulerCallback();
                    if (schedulerCallback4 != null) {
                        schedulerCallback4.dispatchPrepareStartUpAssetsError("soft link failed", LaunchSchedulerListener.UCResult.SoftLinkFailed);
                        return;
                    }
                    return;
                }
                C472260IXd.LJ(miniAppFileDao);
                C482310Ip0.LJJJJJ(miniAppFileDao, SystemClock.elapsedRealtime() - j, i, 1, this.getLoadType());
                StarkLocations starkLocations7 = this.m_locations;
                if (starkLocations7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                } else {
                    starkLocations3 = starkLocations7;
                }
                starkLocations3.putDownloadSize(j2);
                this.openGame(miniAppFileDao);
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onDownloadProgress(int i, long j2, long j3) {
                StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                if (schedulerCallback != null) {
                    schedulerCallback.dispatchPackageDownloadProgress("", i, j2, this.m_totalSize);
                }
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onDownloadFailed(FileInfo fileInfo, String str, Throwable th) {
                Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
                C473420Iaf c473420Iaf = c473420IafLIZ;
                if (c473420Iaf != null) {
                    c473420Iaf.LJFF("pkg_download_fail");
                }
                StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                if (schedulerCallback != null) {
                    String downloadUrl = fileInfo.getDownloadUrl();
                    if (str == null) {
                        str = "";
                    }
                    schedulerCallback.dispatchPackageDownloadError(downloadUrl, str);
                }
            }

            @Override // com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.MultiFileDownloadListener
            public void onDownloadSuccess(FileInfo mFilesInfo, String filePath, boolean z) {
                Intrinsics.checkNotNullParameter(mFilesInfo, "mFilesInfo");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                if (z) {
                    C473420Iaf c473420Iaf = c473420IafLIZ;
                    if (c473420Iaf != null) {
                        c473420Iaf.LJFF("pkg_download_success");
                    }
                    StarkPipelineResult schedulerCallback = this.getSchedulerCallback();
                    if (schedulerCallback != null) {
                        LaunchSchedulerListener.PrepareMessageType prepareMessageType = LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_END;
                        StarkLocations starkLocations3 = this.m_locations;
                        if (starkLocations3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                            starkLocations3 = null;
                        }
                        schedulerCallback.dispatchPreparingMessage(prepareMessageType, starkLocations3);
                    }
                }
                miniAppFileDao.LJFF(System.currentTimeMillis());
                StarkPipelineResult schedulerCallback2 = this.getSchedulerCallback();
                if (schedulerCallback2 != null) {
                    schedulerCallback2.dispatchPackageDownloadSuccess(mFilesInfo.getDownloadUrl(), filePath);
                }
            }
        });
    }

    private final void setupFiles(MiniAppFileDao miniAppFileDao, long j) throws ExecutionException, InterruptedException, IOException {
        StarkPipelineResult schedulerCallback = getSchedulerCallback();
        List<SBundleInfo> list = null;
        if (schedulerCallback != null) {
            LaunchSchedulerListener.PrepareMessageType prepareMessageType = LaunchSchedulerListener.PrepareMessageType.UNZIPPING_START;
            StarkLocations starkLocations = this.m_locations;
            if (starkLocations == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                starkLocations = null;
            }
            schedulerCallback.dispatchPreparingMessage(prepareMessageType, starkLocations);
        }
        UNZIPUtil uNZIPUtil = UNZIPUtil.INSTANCE;
        SPackageInfo sPackageInfo = this.m_packagesInfo;
        if (sPackageInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
            sPackageInfo = null;
        }
        LaunchSchedulerListener.UCResult uCResultUnzipFiles = uNZIPUtil.unzipFiles(miniAppFileDao, sPackageInfo.bundles);
        StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
        if (schedulerCallback2 != null) {
            LaunchSchedulerListener.PrepareMessageType prepareMessageType2 = LaunchSchedulerListener.PrepareMessageType.UNZIPPING_END;
            StarkLocations starkLocations2 = this.m_locations;
            if (starkLocations2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                starkLocations2 = null;
            }
            schedulerCallback2.dispatchPreparingMessage(prepareMessageType2, starkLocations2);
        }
        if (uCResultUnzipFiles != LaunchSchedulerListener.UCResult.UnzipSuccess) {
            StarkPipelineResult schedulerCallback3 = getSchedulerCallback();
            if (schedulerCallback3 != null) {
                schedulerCallback3.dispatchPrepareStartUpAssetsError("unzip failed", uCResultUnzipFiles);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(getLoadType(), "preload")) {
            BdpLogger.i(this.TAG, "game pkg preload finish");
            return;
        }
        BdpLogger.i(this.TAG, "game pkg load finish");
        StarkPipelineResult schedulerCallback4 = getSchedulerCallback();
        if (schedulerCallback4 != null) {
            LaunchSchedulerListener.PrepareMessageType prepareMessageType3 = LaunchSchedulerListener.PrepareMessageType.LINK_START;
            StarkLocations starkLocations3 = this.m_locations;
            if (starkLocations3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                starkLocations3 = null;
            }
            schedulerCallback4.dispatchPreparingMessage(prepareMessageType3, starkLocations3);
        }
        boolean zLinkFiles = linkFiles();
        StarkPipelineResult schedulerCallback5 = getSchedulerCallback();
        if (schedulerCallback5 != null) {
            LaunchSchedulerListener.PrepareMessageType prepareMessageType4 = LaunchSchedulerListener.PrepareMessageType.LINK_END;
            StarkLocations starkLocations4 = this.m_locations;
            if (starkLocations4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                starkLocations4 = null;
            }
            schedulerCallback5.dispatchPreparingMessage(prepareMessageType4, starkLocations4);
        }
        if (!zLinkFiles) {
            StarkPipelineResult schedulerCallback6 = getSchedulerCallback();
            if (schedulerCallback6 != null) {
                schedulerCallback6.dispatchPrepareStartUpAssetsError("soft link failed", LaunchSchedulerListener.UCResult.SoftLinkFailed);
                return;
            }
            return;
        }
        C472260IXd.LJ(miniAppFileDao);
        if (j > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            List<SBundleInfo> list2 = this.m_downloadList;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_downloadList");
            } else {
                list = list2;
            }
            C482310Ip0.LJJJJJ(miniAppFileDao, jElapsedRealtime, list.size(), 0, getLoadType());
        }
        openGame(miniAppFileDao);
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.AbsStarkPipeline
    public void startPipeline(MiniAppFileDao fileDao, StarkPipelineResult callback) throws Throwable {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.startPipeline(fileDao, callback);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start MultiPackagePipeline ");
        sb.append(getLoadType());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        StarkPipelineResult schedulerCallback = getSchedulerCallback();
        if (schedulerCallback != null) {
            schedulerCallback.dispatchPreparingStartUpAssets();
        }
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        if (!checkDeviceReady(hostApplication)) {
            return;
        }
        if (getGameEngineInfo().LIZIZ == GameEngine.UnityInstantGame) {
            String min = (String) C472370IXo.LIZ("ig_min_v", "3.11.0");
            Intrinsics.checkNotNullExpressionValue(min, "min");
            if (!C01ZG.LIZ(min)) {
                StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
                if (schedulerCallback2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("IG min version ");
                    sb2.append(min);
                    sb2.append(" >= ");
                    sb2.append("6.12.0");
                    sb2.append(", stop continue");
                    schedulerCallback2.dispatchPrepareStartUpAssetsError(StringBuilderCache.release(sb2), LaunchSchedulerListener.UCResult.PluginNeedsUpdate);
                    return;
                }
                return;
            }
        }
        fetchBundlesInfoAndContinue(fileDao);
    }

    public final void startPreparePackage(MiniAppFileDao miniAppFileDao, String str) throws ExecutionException, InterruptedException, IOException {
        try {
            Object objFromJson = new Gson().fromJson(str, SPackageInfo.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(\n         …:class.java\n            )");
            SPackageInfo sPackageInfo = (SPackageInfo) objFromJson;
            this.m_packagesInfo = sPackageInfo;
            StarkLocations starkLocations = null;
            if (sPackageInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
                sPackageInfo = null;
            }
            GameEngineVersion gameEngineVersion = getGameEngineInfo().LIZJ;
            GameInfo gameInfo = new GameInfo();
            gameInfo.setAppid(miniAppFileDao.metaInfo.appId);
            gameInfo.setVersion(miniAppFileDao.metaInfo.version);
            gameInfo.setVersionType(miniAppFileDao.metaInfo.getVersionType().name());
            gameInfo.setAccessTime(System.currentTimeMillis());
            gameInfo.setEngine(getGameEngineInfo().LIZ);
            sPackageInfo.bindGameVersion(gameEngineVersion, gameInfo);
            if (getGameEngineInfo().LIZIZ == GameEngine.None) {
                StarkPipelineResult schedulerCallback = getSchedulerCallback();
                if (schedulerCallback != null) {
                    schedulerCallback.dispatchPrepareStartUpAssetsError("game engine code incorrect ", LaunchSchedulerListener.UCResult.EngineCodeInvalid);
                    return;
                }
                return;
            }
            String engineFolder = getEngineFolder();
            StarkLocations starkLocationsGenerateStarkLocationsBeforeDownload = StarkLauncherHelper.generateStarkLocationsBeforeDownload(miniAppFileDao, getGameEngineInfo().LIZJ, getMainResourcePath(), engineFolder);
            Intrinsics.checkNotNullExpressionValue(starkLocationsGenerateStarkLocationsBeforeDownload, "generateStarkLocationsBe…ngineFolder\n            )");
            this.m_locations = starkLocationsGenerateStarkLocationsBeforeDownload;
            if (getGameEngineInfo().LIZJ == GameEngineVersion.UnityInstantGame_0_1_5a) {
                StarkLocations starkLocations2 = this.m_locations;
                if (starkLocations2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                    starkLocations2 = null;
                }
                starkLocations2.engineFolder = engineFolder;
            }
            SPackageInfo sPackageInfo2 = this.m_packagesInfo;
            if (sPackageInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
                sPackageInfo2 = null;
            }
            if (sPackageInfo2.bundles != null) {
                SPackageInfo sPackageInfo3 = this.m_packagesInfo;
                if (sPackageInfo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
                    sPackageInfo3 = null;
                }
                List<SBundleInfo> list = sPackageInfo3.bundles;
                Intrinsics.checkNotNull(list);
                this.m_downloadList = new ArrayList(list.size());
                SPackageInfo sPackageInfo4 = this.m_packagesInfo;
                if (sPackageInfo4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
                    sPackageInfo4 = null;
                }
                List<SBundleInfo> list2 = sPackageInfo4.bundles;
                Intrinsics.checkNotNull(list2);
                int i = 0;
                boolean z = false;
                for (SBundleInfo sBundleInfo : list2) {
                    if (sBundleInfo.shouldDownloadByUseFile()) {
                        if (sBundleInfo.is_main_resource() || sBundleInfo.getParent_dir_type() != ParentDir.LIBRARY) {
                            z = true;
                        }
                        List<SBundleInfo> list3 = this.m_downloadList;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("m_downloadList");
                            list3 = null;
                        }
                        list3.add(sBundleInfo);
                        i++;
                    }
                }
                SPackageInfo sPackageInfo5 = this.m_packagesInfo;
                if (sPackageInfo5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_packagesInfo");
                    sPackageInfo5 = null;
                }
                List<SBundleInfo> list4 = sPackageInfo5.bundles;
                Intrinsics.checkNotNull(list4);
                int size = list4.size() - i;
                StarkLocations starkLocations3 = this.m_locations;
                if (starkLocations3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                    starkLocations3 = null;
                }
                starkLocations3.putDownloadInfo(i, size, z);
                StarkPipelineResult schedulerCallback2 = getSchedulerCallback();
                if (schedulerCallback2 != null) {
                    LaunchSchedulerListener.PrepareMessageType prepareMessageType = LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_START;
                    StarkLocations starkLocations4 = this.m_locations;
                    if (starkLocations4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                        starkLocations4 = null;
                    }
                    schedulerCallback2.dispatchPreparingMessage(prepareMessageType, starkLocations4);
                }
                String str2 = this.TAG;
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need download count -->");
                List<SBundleInfo> list5 = this.m_downloadList;
                if (list5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_downloadList");
                    list5 = null;
                }
                sb.append(list5.size());
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i(str2, objArr);
                List<SBundleInfo> list6 = this.m_downloadList;
                if (list6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("m_downloadList");
                    list6 = null;
                }
                if (list6.size() > 0) {
                    String str3 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("use net file to launch loadType: ");
                    sb2.append(getLoadType());
                    BdpLogger.i(str3, StringBuilderCache.release(sb2));
                    StarkPipelineResult schedulerCallback3 = getSchedulerCallback();
                    if (schedulerCallback3 != null) {
                        schedulerCallback3.dispatchPackageDownloadStart();
                    }
                    downLoadMultiFiles(miniAppFileDao, SystemClock.elapsedRealtime());
                    return;
                }
                StarkPipelineResult schedulerCallback4 = getSchedulerCallback();
                if (schedulerCallback4 != null) {
                    LaunchSchedulerListener.PrepareMessageType prepareMessageType2 = LaunchSchedulerListener.PrepareMessageType.DOWNLOAD_END;
                    StarkLocations starkLocations5 = this.m_locations;
                    if (starkLocations5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("m_locations");
                    } else {
                        starkLocations = starkLocations5;
                    }
                    schedulerCallback4.dispatchPreparingMessage(prepareMessageType2, starkLocations);
                }
                String str4 = this.TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("use local file to launch loadType: ");
                sb3.append(getLoadType());
                BdpLogger.i(str4, StringBuilderCache.release(sb3));
                setupFiles(miniAppFileDao, 0L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.pip1.mul23", "stpre2pac", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e.toString());
            StarkPipelineResult schedulerCallback5 = getSchedulerCallback();
            if (schedulerCallback5 != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("json config invalid:");
                sb4.append(e);
                schedulerCallback5.dispatchPrepareStartUpAssetsError(StringBuilderCache.release(sb4), LaunchSchedulerListener.UCResult.JsonConfigInvalid);
            }
        }
    }
}
