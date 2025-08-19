package com.tt.miniapp.base.file.handler;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.DeleteFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class CommandDeleteFileHandler {
    public static final CommandDeleteFileHandler INSTANCE = new CommandDeleteFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, DeleteFileEntity$Request request) throws IOException {
        boolean zIsPathEqualsOrStartsWithPrefix;
        String appId;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File targetFile = new File(pathService.toRealPath(str)).getCanonicalFile();
        try {
            appId = appContext.getAppInfo().getAppId();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com247", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (appId != null) {
            String tempDirPath = PathUtil.getAppTempDir(appContext.getApplicationContext(), appId).getCanonicalPath();
            String canonicalPath = targetFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "targetFile.canonicalPath");
            Intrinsics.checkNotNullExpressionValue(tempDirPath, "tempDirPath");
            zIsPathEqualsOrStartsWithPrefix = PathUtil.isPathEqualsOrStartsWithPrefix(canonicalPath, tempDirPath);
        } else {
            zIsPathEqualsOrStartsWithPrefix = false;
        }
        Intrinsics.checkNotNullExpressionValue(targetFile, "targetFile");
        if (!pathService.isWritable(targetFile) && !zIsPathEqualsOrStartsWithPrefix) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (!targetFile.exists()) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        if (!targetFile.isFile()) {
            return new BaseResult(ResultType.NOT_FILE);
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(targetFile)) {
                return new BaseResult(ResultType.SUCCESS);
            }
            BdpLogger.e("CommandDeleteFileHandler", "native delete fail");
            new FileInputStream(targetFile).close();
            new FileOutputStream(targetFile).close();
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(targetFile)) {
                BdpLogger.i("CommandDeleteFileHandler", "native delete success after closing stream");
                return new BaseResult(ResultType.SUCCESS);
            }
            BdpLogger.e("CommandDeleteFileHandler", "native delete fail after closing stream");
            return new BaseResult(ResultType.FAIL);
        } catch (FileNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.ba.fil.ha.com247", "h", "java/io/FileNotFoundException", ProfileManager.VERSION);
            return new BaseResult(ResultType.NO_SUCH_FILE);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.tt.m.ba.fil.ha.com247", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandDeleteFileHandler", e3);
            BaseResult baseResult = new BaseResult(ResultType.FAIL);
            baseResult.setThrowable(e3);
            return baseResult;
        }
    }
}
