package com.bytedance.minigame.webglgame.service.file;

import X.C1782790wNu;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandDeleteDirHandler {
    public static final CommandDeleteDirHandler INSTANCE = new CommandDeleteDirHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, DeleteDirEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            String str = request.dirPath;
            if (!MglPathUtil.LIZIZ(str)) {
                return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
            }
            PathService pathService = (PathService) appContext.getService(PathService.class);
            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
            if (finalCanonicalFile == null) {
                return new BaseResult(ResultType.FAIL);
            }
            if (pathService.isWritable(finalCanonicalFile) && !C1782790wNu.LIZ(finalCanonicalFile, pathService, "CommandDeleteDirHandler")) {
                if (finalCanonicalFile.isFile()) {
                    return new BaseResult(ResultType.NOT_DIRECTORY);
                }
                if (!finalCanonicalFile.exists()) {
                    return new BaseResult(ResultType.NO_SUCH_FILE);
                }
                if (!request.recursive) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(finalCanonicalFile)) {
                        return new BaseResult(ResultType.DIR_NOT_EMPTY);
                    }
                } else {
                    IOUtils.delete(finalCanonicalFile);
                }
                return new BaseResult(ResultType.SUCCESS);
            }
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com226", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandDeleteDirHandler", e);
            return new BaseResult(ResultType.FAIL);
        }
    }
}
