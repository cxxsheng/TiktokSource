package com.tt.miniapp.base.file.handler;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.DeleteDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.file.FileOperateHelper;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandDeleteDirHandler {
    public static final CommandDeleteDirHandler INSTANCE = new CommandDeleteDirHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, DeleteDirEntity$Request request) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            String str = request.dirPath;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
                return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
            }
            PathService pathService = (PathService) appContext.getService(PathService.class);
            File dirFile = new File(pathService.toRealPath(str)).getCanonicalFile();
            if (pathService.isWritable(str)) {
                FileOperateHelper fileOperateHelper = FileOperateHelper.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(dirFile, "dirFile");
                if (!fileOperateHelper.isUserDirRootPath(dirFile, pathService, "CommandDeleteDirHandler")) {
                    if (!dirFile.exists()) {
                        return new BaseResult(ResultType.NO_SUCH_FILE);
                    }
                    if (!dirFile.isDirectory()) {
                        return new BaseResult(ResultType.NOT_DIRECTORY);
                    }
                    if (!request.recursive) {
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(dirFile)) {
                            return new BaseResult(ResultType.DIR_NOT_EMPTY);
                        }
                    } else {
                        File file = new File(PathUtil.getUserDir(appContext.getApplicationContext()), "deleteTemp");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(dirFile.getName());
                        sb.append('_');
                        sb.append(System.currentTimeMillis());
                        sb.append("_removing");
                        if (dirFile.renameTo(new File(file, StringBuilderCache.release(sb)).getCanonicalFile())) {
                            BdpLogger.i("CommandDeleteDirHandler", "rename success, start async delete");
                            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS878S0100000_47(file, 286));
                        } else {
                            BdpLogger.i("CommandDeleteDirHandler", "rename fail, start delete");
                            IOUtils.delete(dirFile);
                            IOUtils.delete(file);
                        }
                    }
                    return new BaseResult(ResultType.SUCCESS);
                }
            }
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com226", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandDeleteDirHandler", e);
            return new BaseResult(ResultType.FAIL);
        }
    }
}
