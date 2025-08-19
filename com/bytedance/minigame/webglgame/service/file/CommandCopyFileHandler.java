package com.bytedance.minigame.webglgame.service.file;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.CopyFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandCopyFileHandler {
    public static final CommandCopyFileHandler INSTANCE = new CommandCopyFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, CopyFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.srcPath;
        String str2 = request.destPath;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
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
            if (!finalCanonicalFile.exists()) {
                return new BaseResult(ResultType.NO_SUCH_FILE);
            }
            if (!finalCanonicalFile.isFile()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            File parentFile = finalCanonicalFile2.getParentFile();
            if (parentFile != null && parentFile.exists()) {
                try {
                    if (IOUtils.copyFile(finalCanonicalFile, finalCanonicalFile2, false) == 0) {
                        return new BaseResult(ResultType.SUCCESS);
                    }
                    return new BaseResult(ResultType.FAIL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com160", "h", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("CommandCopyFileHandler", e);
                    BaseResult baseResult = new BaseResult(ResultType.FAIL);
                    baseResult.setThrowable(e);
                    return baseResult;
                }
            }
            return new BaseResult(ResultType.PARENT_FILE_NOT_EXIST);
        }
        return new BaseResult(ResultType.PARAM_ERROR);
    }
}
