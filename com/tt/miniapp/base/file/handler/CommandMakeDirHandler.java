package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.MkDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandMakeDirHandler {
    public static final CommandMakeDirHandler INSTANCE = new CommandMakeDirHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, MkDirEntity$Request request) throws IOException {
        File parentFile;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.dirPath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File dirFile = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(dirFile, "dirFile");
        if (!pathService.isWritable(dirFile)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (dirFile.exists()) {
            return new BaseResult(ResultType.ALREADY_EXIST);
        }
        if (!request.recursive && ((parentFile = dirFile.getParentFile()) == null || !parentFile.exists())) {
            return new BaseResult(ResultType.PARENT_FILE_NOT_EXIST);
        }
        try {
            if (!dirFile.mkdirs()) {
                return new BaseResult(ResultType.FAIL);
            }
            return new BaseResult(ResultType.SUCCESS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com285", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandMakeDirHandler", e);
            BaseResult baseResult = new BaseResult(ResultType.FAIL);
            baseResult.setThrowable(e);
            return baseResult;
        }
    }
}
