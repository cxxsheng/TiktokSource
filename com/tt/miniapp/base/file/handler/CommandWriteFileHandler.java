package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.WriteFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.file.FileOperateHelper;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.util.ToolUtils;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandWriteFileHandler {
    public static final CommandWriteFileHandler INSTANCE = new CommandWriteFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, WriteFileEntity$Request request) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File file = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(file, "file");
        if (pathService.isWritable(file) && !FileOperateHelper.INSTANCE.isUserDirRootPath(file, pathService, "CommandWriteFileHandler")) {
            File parentFile = file.getParentFile();
            if (parentFile != null && parentFile.exists()) {
                if (file.isDirectory()) {
                    return new ReadFileEntity$Result(ResultType.NOT_FILE);
                }
                Object obj = request.data;
                if (obj == null) {
                    return new BaseResult(ResultType.PARAM_ERROR);
                }
                try {
                    if (obj instanceof byte[]) {
                        return INSTANCE.writeToFile(appContext, file, (byte[]) obj, request.append);
                    }
                    if (obj instanceof String) {
                        byte[] bytes = ToolUtils.getBytes((String) obj, request.encoding);
                        if (bytes == null) {
                            return new BaseResult(ResultType.PARAM_ERROR);
                        }
                        return INSTANCE.writeToFile(appContext, file, bytes, request.append);
                    }
                    return new BaseResult(ResultType.SUCCESS);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com302", "h", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("CommandWriteFileHandler", e);
                    BaseResult baseResult = new BaseResult(ResultType.FAIL);
                    baseResult.setThrowable(e);
                    return baseResult;
                }
            }
            return new BaseResult(ResultType.PARENT_FILE_NOT_EXIST);
        }
        return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
    }

    private final BaseResult writeToFile(BdpAppContext bdpAppContext, File file, byte[] bArr, boolean z) {
        FileService fileService = (FileService) bdpAppContext.getService(FileService.class);
        if (!z ? !(file.length() > bArr.length || fileService.allocUserDirSpace(bArr.length - file.length())) : !fileService.allocUserDirSpace(bArr.length)) {
            return new BaseResult(ResultType.OVER_SIZE);
        }
        if (ToolUtils.writeBytes(file.getAbsolutePath(), bArr, z)) {
            return new BaseResult(ResultType.SUCCESS);
        }
        return new BaseResult(ResultType.FAIL);
    }
}
