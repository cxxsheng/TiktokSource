package com.bytedance.minigame.nativegame.util;

import X.C473420Iaf;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils;
import com.bytedance.minigame.nativegame.decompress.DecompressHandler;
import com.bytedance.minigame.nativegame.decompress.decoder.MultiDecodeFilesTask;
import com.bytedance.minigame.nativegame.downloader.config.SBundleInfo;
import com.bytedance.minigame.nativegame.downloader.config.SFileInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UNZIPUtil {
    public static final UNZIPUtil INSTANCE = new UNZIPUtil();

    public final LaunchSchedulerListener.UCResult unzipFiles(MiniAppFileDao fileDao, List<SBundleInfo> list) throws ExecutionException, InterruptedException, IOException {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("unzip_start");
        }
        if (list == null) {
            return LaunchSchedulerListener.UCResult.UnzipException;
        }
        LaunchSchedulerListener.UCResult uCResult = LaunchSchedulerListener.UCResult.UnzipSuccess;
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (SBundleInfo sBundleInfo : list) {
            if (sBundleInfo.isAbiValid()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bundle info: ");
                sb.append(sBundleInfo.getFilename());
                BdpLogger.i("UNZIPUtil", StringBuilderCache.release(sb));
                if (sBundleInfo.getUnzip_files() != null) {
                    List<SFileInfo> unzip_files = sBundleInfo.getUnzip_files();
                    Intrinsics.checkNotNull(unzip_files);
                    if (unzip_files.size() > 0) {
                        List<SFileInfo> unzip_files2 = sBundleInfo.getUnzip_files();
                        Intrinsics.checkNotNull(unzip_files2);
                        ArrayList arrayList2 = new ArrayList(unzip_files2.size());
                        List<SFileInfo> unzip_files3 = sBundleInfo.getUnzip_files();
                        Intrinsics.checkNotNull(unzip_files3);
                        for (SFileInfo sFileInfo : unzip_files3) {
                            if (!sFileInfo.compatIsExists() || linkedHashSet.contains(sFileInfo.getFilename())) {
                                arrayList2.add(sFileInfo);
                                linkedHashSet.add(sFileInfo.getFilename());
                            }
                        }
                        if (arrayList2.size() > 0) {
                            if (DecompressHandler.isXZ(sBundleInfo.getCompression())) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Unzip with XZ ");
                                sb2.append(sBundleInfo.getFilename());
                                BdpLogger.i("UNZIPUtil", StringBuilderCache.release(sb2));
                                C473420Iaf c473420IafLIZ2 = C473420Iaf.LJIIIZ.LIZ();
                                if (c473420IafLIZ2 != null) {
                                    String compression = sBundleInfo.getCompression();
                                    Intrinsics.checkNotNullParameter(compression, "<set-?>");
                                    c473420IafLIZ2.LJIIIIZZ = compression;
                                }
                                Future<MultiDecodeFilesTask.DecodeResult> ret = DecompressHandler.Decompress(sBundleInfo, arrayList2, 2);
                                Intrinsics.checkNotNullExpressionValue(ret, "ret");
                                arrayList.add(ret);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Unzip with zip ");
                                sb3.append(sBundleInfo.getFilename());
                                BdpLogger.i("UNZIPUtil", StringBuilderCache.release(sb3));
                                C473420Iaf c473420IafLIZ3 = C473420Iaf.LJIIIZ.LIZ();
                                if (c473420IafLIZ3 != null) {
                                    c473420IafLIZ3.LJIIIIZZ = "zip";
                                }
                                LaunchSchedulerListener.UCResult recentResult = ZipUtils.unzipFiles(fileDao, sBundleInfo.compatSavePath(), arrayList2);
                                if (recentResult != LaunchSchedulerListener.UCResult.UnzipSuccess) {
                                    Intrinsics.checkNotNullExpressionValue(recentResult, "recentResult");
                                    uCResult = recentResult;
                                }
                            }
                        }
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Future) it.next()).get();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.uti.unz2", "unzfil3", "java/lang/Exception", ProfileManager.VERSION);
                uCResult = LaunchSchedulerListener.UCResult.UnzipException;
                BdpLogger.e("UNZIPUtil", e.toString());
            }
        }
        for (SBundleInfo sBundleInfo2 : list) {
            if (!sBundleInfo2.getKeep_after_unzip()) {
                sBundleInfo2.compatDeleteSaveFile();
            }
        }
        if (arrayList.size() > 0 && uCResult == LaunchSchedulerListener.UCResult.UnzipSuccess) {
            BdpLogger.i("UNZIPUtil", "Unzip success, checking md5");
            for (SBundleInfo sBundleInfo3 : list) {
                if (sBundleInfo3.isAbiValid() && sBundleInfo3.getUnzip_files() != null) {
                    List<SFileInfo> unzip_files4 = sBundleInfo3.getUnzip_files();
                    Intrinsics.checkNotNull(unzip_files4);
                    if (unzip_files4.size() != 0) {
                        List<SFileInfo> unzip_files5 = sBundleInfo3.getUnzip_files();
                        Intrinsics.checkNotNull(unzip_files5);
                        Iterator<SFileInfo> it2 = unzip_files5.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                SFileInfo next = it2.next();
                                if (!next.compatCheckMD5Matches()) {
                                    uCResult = LaunchSchedulerListener.UCResult.UnzipFileBroken;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("Unzip ");
                                    sb4.append(next.getFilename());
                                    sb4.append(" md5 check failed!");
                                    BdpLogger.e("UNZIPUtil", StringBuilderCache.release(sb4));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (uCResult == LaunchSchedulerListener.UCResult.UnzipSuccess) {
            BdpLogger.i("UNZIPUtil", "Unzip file md5 all checked success!");
            C473420Iaf c473420IafLIZ4 = C473420Iaf.LJIIIZ.LIZ();
            if (c473420IafLIZ4 != null) {
                c473420IafLIZ4.LJFF("unzip_end");
            }
        }
        return uCResult;
    }
}
