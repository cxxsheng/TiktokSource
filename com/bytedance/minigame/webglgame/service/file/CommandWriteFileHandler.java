package com.bytedance.minigame.webglgame.service.file;

import X.C1782790wNu;
import X.C19819012Zl;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteFileEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandWriteFileHandler {
    public static final CommandWriteFileHandler INSTANCE = new CommandWriteFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, WriteFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        if (TextUtils.isEmpty(str)) {
            return new BaseResult(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isWritable(finalCanonicalFile)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandWriteFileHandler")) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File parentFile = finalCanonicalFile.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            appContext.getService(FileService.class);
            Object obj = request.data;
            if (obj == null) {
                return new BaseResult(ResultType.PARAM_ERROR);
            }
            try {
                if (obj instanceof byte[]) {
                    return INSTANCE.writeToFile(appContext, finalCanonicalFile, (byte[]) obj, request.append);
                }
                if (obj instanceof String) {
                    byte[] bArrLIZJ = C19819012Zl.LIZJ((String) obj, request.encoding);
                    if (bArrLIZJ == null) {
                        return new BaseResult(ResultType.PARAM_ERROR);
                    }
                    return INSTANCE.writeToFile(appContext, finalCanonicalFile, bArrLIZJ, request.append);
                }
                return new BaseResult(ResultType.SUCCESS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com302", "h", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandWriteFileHandler", e);
                BaseResult baseResult = new BaseResult(ResultType.FAIL);
                baseResult.setThrowable(e);
                return baseResult;
            }
        }
        return new BaseResult(ResultType.NO_SUCH_FILE);
    }

    private final BaseResult writeToFile(BdpAppContext bdpAppContext, File file, byte[] bArr, boolean z) throws IOException {
        FileService fileService = (FileService) bdpAppContext.getService(FileService.class);
        if (!z ? !(file.length() > bArr.length || fileService.allocUserDirSpace(bArr.length - file.length())) : !fileService.allocUserDirSpace(bArr.length)) {
            return new BaseResult(ResultType.OVER_SIZE);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file.getAbsolutePath(), z);
        DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
        dataOutputStream.write(bArr, 0, bArr.length);
        dataOutputStream.close();
        fileOutputStream.close();
        return new BaseResult(ResultType.SUCCESS);
    }
}
