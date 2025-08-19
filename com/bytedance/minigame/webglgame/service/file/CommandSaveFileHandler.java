package com.bytedance.minigame.webglgame.service.file;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandSaveFileHandler {
    public static final CommandSaveFileHandler INSTANCE = new CommandSaveFileHandler();

    @JvmStatic
    public static final SaveFileEntity.Result handle(BdpAppContext appContext, SaveFileEntity.Request request) throws IOException {
        File finalCanonicalFile;
        boolean z;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.tempFilePath;
        if (TextUtils.isEmpty(str)) {
            return new SaveFileEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new SaveFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        String realPath = pathService.toRealPath(str);
        File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(realPath);
        if (finalCanonicalFile2 == null) {
            return new SaveFileEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile2)) {
            return new SaveFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (finalCanonicalFile2.isDirectory()) {
            return new SaveFileEntity.Result(ResultType.NOT_FILE);
        }
        if (!finalCanonicalFile2.exists()) {
            return new SaveFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (TextUtils.isEmpty(request.filePath)) {
            File currentContextUserDir = pathService.getCurrentContextUserDir();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(IOUtils.getFileExtension(realPath));
            finalCanonicalFile = new File(currentContextUserDir, StringBuilderCache.release(sb));
        } else {
            if (!MglPathUtil.LIZIZ(request.filePath)) {
                return new SaveFileEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
            }
            finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(request.filePath));
            if (finalCanonicalFile == null) {
                return new SaveFileEntity.Result(ResultType.FAIL);
            }
        }
        if (!pathService.isWritable(finalCanonicalFile)) {
            return new SaveFileEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
        }
        File parentFile = finalCanonicalFile.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            SaveFileEntity.Result result = new SaveFileEntity.Result(ResultType.PARENT_FILE_NOT_EXIST);
            try {
                File parentFile2 = finalCanonicalFile.getParentFile();
                Intrinsics.checkNotNull(parentFile2);
                String canonicalPath = parentFile2.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "destFile.parentFile!!.canonicalPath");
                result.setErrorPath(pathService.toSchemePath(canonicalPath));
                return result;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com125", "h", "java/lang/Exception", ProfileManager.VERSION);
                String parent = finalCanonicalFile.getParent();
                Intrinsics.checkNotNull(parent);
                result.setErrorPath(pathService.toSchemePath(parent));
                return result;
            }
        }
        if (TextUtils.equals(request.filePath, str)) {
            BdpLogger.d("SaveFileOperateHandler", "TextUtils.equals(tempPath, targetFilePath)");
            ResultType resultType = ResultType.SUCCESS;
            String canonicalPath2 = finalCanonicalFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "destFile.canonicalPath");
            return new SaveFileEntity.Result(resultType, pathService.toSchemePath(canonicalPath2));
        }
        try {
            if (IOUtils.copyFile(finalCanonicalFile2, finalCanonicalFile, false) != 0) {
                return new SaveFileEntity.Result(ResultType.FAIL);
            }
            ResultType resultType2 = ResultType.SUCCESS;
            String canonicalPath3 = finalCanonicalFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath3, "destFile.canonicalPath");
            return new SaveFileEntity.Result(resultType2, pathService.toSchemePath(canonicalPath3));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.web4.se.fil.com125", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SaveFileOperateHandler", e2);
            SaveFileEntity.Result result2 = new SaveFileEntity.Result(ResultType.FAIL);
            result2.setThrowable(e2);
            return result2;
        }
    }
}
