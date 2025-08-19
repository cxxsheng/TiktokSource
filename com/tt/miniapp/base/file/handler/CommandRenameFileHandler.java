package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.RenameFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.tt.miniapp.base.file.FileOperateHelper;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandRenameFileHandler {
    public static final CommandRenameFileHandler INSTANCE = new CommandRenameFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, RenameFileEntity$Request request) throws IOException {
        File parentFile;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.oldPath;
        String str2 = request.newPath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File oldFile = new File(pathService.toRealPath(str)).getCanonicalFile();
        if (StringsKt__StringsJVMKt.startsWith$default(str2, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str2)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File newFile = new File(pathService.toRealPath(str2)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(oldFile, "oldFile");
        if (pathService.isWritable(oldFile)) {
            FileOperateHelper fileOperateHelper = FileOperateHelper.INSTANCE;
            if (!fileOperateHelper.isUserDirRootPath(oldFile, pathService, "CommandRenameFileHandler")) {
                Intrinsics.checkNotNullExpressionValue(newFile, "newFile");
                if (pathService.isWritable(newFile) && !fileOperateHelper.isUserDirRootPath(newFile, pathService, "CommandRenameFileHandler")) {
                    if (oldFile.exists() && (parentFile = newFile.getParentFile()) != null && parentFile.exists()) {
                        if (oldFile.isFile() && newFile.isDirectory()) {
                            return new BaseResult(ResultType.NOT_FILE);
                        }
                        if (oldFile.isDirectory() && !newFile.isDirectory()) {
                            return new BaseResult(ResultType.NOT_DIRECTORY);
                        }
                        if (!oldFile.renameTo(newFile)) {
                            return new BaseResult(ResultType.FAIL);
                        }
                        return new BaseResult(ResultType.SUCCESS);
                    }
                    return new BaseResult(ResultType.NO_SUCH_FILE);
                }
                return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
            }
        }
        return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
    }
}
