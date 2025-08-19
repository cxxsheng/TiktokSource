package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.UnzipEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class CommandUnZipHandler {
    public static final CommandUnZipHandler INSTANCE = new CommandUnZipHandler();

    private final long getZipTrueSize(String str) {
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
    public static final BaseResult handle(BdpAppContext appContext, UnzipEntity$Request request) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.zipFilePath;
        String str2 = request.targetPath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        File zipFile = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(zipFile, "zipFile");
        if (!pathService.isReadable(zipFile)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str2, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File targetFile = new File(pathService.toRealPath(str2)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(targetFile, "targetFile");
        if (!pathService.isWritable(targetFile)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (!targetFile.exists()) {
            targetFile.mkdirs();
        }
        if (pathService.isDirCodeRootPath(str)) {
            ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).syncExtractFile(str);
        }
        if (zipFile.exists() && targetFile.exists()) {
            if (!zipFile.isFile()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            try {
                if (!((FileService) appContext.getService(FileService.class)).allocUserDirSpace(INSTANCE.getZipTrueSize(zipFile.getAbsolutePath()))) {
                    return new BaseResult(ResultType.OVER_SIZE);
                }
                try {
                    IOUtils.unZipFolder(zipFile.getAbsolutePath(), targetFile.getAbsolutePath());
                    return new BaseResult(ResultType.SUCCESS);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com176", "h", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("CommandUnZipHandler", e);
                    BaseResult baseResult = new BaseResult(ResultType.FAIL);
                    baseResult.setThrowable(e);
                    return baseResult;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ba.fil.ha.com176", "h", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandUnZipHandler", e2);
                BaseResult baseResult2 = new BaseResult(ResultType.FAIL);
                baseResult2.setThrowable(e2);
                return baseResult2;
            }
        }
        return new BaseResult(ResultType.NO_SUCH_FILE);
    }
}
