package com.tt.miniapp.base.file.handler;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandSaveFileHandler {
    public static final CommandSaveFileHandler INSTANCE = new CommandSaveFileHandler();

    @JvmStatic
    public static final SaveFileEntity.Result handle(BdpAppContext appContext, SaveFileEntity.Request request) throws IOException {
        File destFile;
        boolean z;
        String schemePath;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.tempFilePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        String schemePath2 = null;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal ttfilePath, tempFilePath: ");
            sb.append(str);
            BdpLogger.e("SaveFileOperateHandler", StringBuilderCache.release(sb));
            return new SaveFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        String realPath = pathService.toRealPath(str);
        File sourceFile = new File(realPath).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(sourceFile, "sourceFile");
        if (!pathService.isReadable(sourceFile)) {
            return new SaveFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!sourceFile.exists()) {
            return new SaveFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (sourceFile.isDirectory()) {
            return new SaveFileEntity.Result(ResultType.NOT_FILE);
        }
        String str2 = request.filePath;
        if (TextUtils.isEmpty(str2)) {
            File currentContextUserDir = pathService.getCurrentContextUserDir();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append(IOUtils.getFileExtension(realPath));
            destFile = new File(currentContextUserDir, StringBuilderCache.release(sb2));
        } else {
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str2)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("illegal ttfilePath, filePath: ");
                sb3.append(str2);
                BdpLogger.e("SaveFileOperateHandler", StringBuilderCache.release(sb3));
                return new SaveFileEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
            }
            destFile = new File(pathService.toRealPath(str2)).getCanonicalFile();
        }
        Intrinsics.checkNotNullExpressionValue(destFile, "destFile");
        if (!pathService.isWritable(destFile)) {
            return new SaveFileEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
        }
        File parentFile = destFile.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            SaveFileEntity.Result result = new SaveFileEntity.Result(ResultType.PARENT_FILE_NOT_EXIST);
            try {
                File parentFile2 = destFile.getParentFile();
                if (parentFile2 != null) {
                    String canonicalPath = parentFile2.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
                    schemePath = pathService.toSchemePath(canonicalPath);
                } else {
                    schemePath = null;
                }
                result.setErrorPath(schemePath);
                return result;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com125", "h", "java/lang/Exception", ProfileManager.VERSION);
                String parent = destFile.getParent();
                if (parent != null) {
                    schemePath2 = pathService.toSchemePath(parent);
                }
                result.setErrorPath(schemePath2);
                return result;
            }
        }
        if (!((FileService) appContext.getService(FileService.class)).allocUserDirSpace(sourceFile.length())) {
            return new SaveFileEntity.Result(ResultType.OVER_SIZE);
        }
        if (TextUtils.equals(request.filePath, str)) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SaveFileOperateHandler", "TextUtils.equals(tempPath, targetFilePath)");
            }
            ResultType resultType = ResultType.SUCCESS;
            String canonicalPath2 = destFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "destFile.canonicalPath");
            return new SaveFileEntity.Result(resultType, pathService.toSchemePath(canonicalPath2));
        }
        try {
            if (IOUtils.copyFile(sourceFile, destFile, true) != 0) {
                return new SaveFileEntity.Result(ResultType.FAIL);
            }
            ResultType resultType2 = ResultType.SUCCESS;
            String canonicalPath3 = destFile.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath3, "destFile.canonicalPath");
            return new SaveFileEntity.Result(resultType2, pathService.toSchemePath(canonicalPath3));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.ba.fil.ha.com125", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e2);
            SaveFileEntity.Result result2 = new SaveFileEntity.Result(ResultType.FAIL);
            result2.setThrowable(e2);
            return result2;
        }
    }
}
