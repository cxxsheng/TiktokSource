package com.bytedance.minigame.webglgame.service.file;

import X.C1782790wNu;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.RenameFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandRenameFileHandler {
    public static final CommandRenameFileHandler INSTANCE = new CommandRenameFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, RenameFileEntity.Request request) {
        File parentFile;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.oldPath;
        String str2 = request.newPath;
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
        if (pathService.isWritable(finalCanonicalFile) && !C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandRenameFileHandler")) {
            File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str2));
            if (finalCanonicalFile2 == null) {
                return new BaseResult(ResultType.FAIL);
            }
            if (pathService.isWritable(finalCanonicalFile2) && !C1782790wNu.LIZ(finalCanonicalFile2, pathService, "CommandRenameFileHandler")) {
                if (finalCanonicalFile.exists() && (parentFile = finalCanonicalFile2.getParentFile()) != null && parentFile.exists()) {
                    if (finalCanonicalFile.isFile() && finalCanonicalFile2.isDirectory()) {
                        return new BaseResult(ResultType.NOT_FILE);
                    }
                    if (finalCanonicalFile.isDirectory() && !finalCanonicalFile2.isDirectory()) {
                        return new BaseResult(ResultType.NOT_DIRECTORY);
                    }
                    if (!finalCanonicalFile.renameTo(finalCanonicalFile2)) {
                        return new BaseResult(ResultType.FAIL);
                    }
                    return new BaseResult(ResultType.SUCCESS);
                }
                return new BaseResult(ResultType.NO_SUCH_FILE);
            }
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        return new BaseResult(ResultType.READ_PERMISSION_DENIED);
    }
}
