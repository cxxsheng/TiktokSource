package com.bytedance.minigame.webglgame.service.file;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.UnzipEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.pkg.PkgSources;
import java.io.File;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandUnZipHandler {
    public static final CommandUnZipHandler INSTANCE = new CommandUnZipHandler();

    public final long getZipTrueSize(String str) {
        Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(str).entries();
        long size = 0;
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Intrinsics.checkNotNull(zipEntryNextElement);
            size += zipEntryNextElement.getSize();
        }
        return size;
    }

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, UnzipEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.zipFilePath;
        String str2 = request.targetPath;
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        if (!MglPathUtil.LIZIZ(str2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str2));
        if (finalCanonicalFile2 == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isWritable(finalCanonicalFile2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile2.exists()) {
            finalCanonicalFile2.mkdirs();
        }
        ((PkgSources) appContext.getService(PkgSources.class)).syncExtractFile(str);
        if (finalCanonicalFile.exists() && finalCanonicalFile2.exists()) {
            if (!finalCanonicalFile.isFile()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            try {
                IOUtils.unZipFolder(finalCanonicalFile.getAbsolutePath(), finalCanonicalFile2.getAbsolutePath());
                return new BaseResult(ResultType.SUCCESS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com176", "h", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandUnZipHandler", e);
                BaseResult baseResult = new BaseResult(ResultType.FAIL);
                baseResult.setThrowable(e);
                return baseResult;
            }
        }
        return new BaseResult(ResultType.NO_SUCH_FILE);
    }
}
