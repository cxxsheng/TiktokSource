package com.bytedance.minigame.webglgame.service.file;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.MkDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandMakeDirHandler {
    public static final CommandMakeDirHandler INSTANCE = new CommandMakeDirHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, MkDirEntity.Request request) {
        File parentFile;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.dirPath;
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
        if (finalCanonicalFile.exists()) {
            return new BaseResult(ResultType.ALREADY_EXIST);
        }
        if (!request.recursive && ((parentFile = finalCanonicalFile.getParentFile()) == null || !parentFile.exists())) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        try {
            if (!finalCanonicalFile.mkdirs()) {
                return new BaseResult(ResultType.FAIL);
            }
            return new BaseResult(ResultType.SUCCESS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com285", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandMakeDirHandler", e);
            BaseResult baseResult = new BaseResult(ResultType.FAIL);
            baseResult.setThrowable(e);
            return baseResult;
        }
    }
}
