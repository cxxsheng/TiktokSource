package com.bytedance.minigame.webglgame.service.file;

import X.C1782790wNu;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandDeleteFileHandler {
    public static final CommandDeleteFileHandler INSTANCE = new CommandDeleteFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, DeleteFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (pathService.isWritable(finalCanonicalFile) && !C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandDeleteFileHandler")) {
            if (!finalCanonicalFile.exists()) {
                return new BaseResult(ResultType.NO_SUCH_FILE);
            }
            if (!finalCanonicalFile.isFile()) {
                return new BaseResult(ResultType.NOT_FILE);
            }
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(finalCanonicalFile)) {
                    return new BaseResult(ResultType.SUCCESS);
                }
                return new BaseResult(ResultType.FAIL);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com247", "h", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandDeleteFileHandler", e);
                BaseResult baseResult = new BaseResult(ResultType.FAIL);
                baseResult.setThrowable(e);
                return baseResult;
            }
        }
        return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
    }
}
