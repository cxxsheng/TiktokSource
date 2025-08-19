package com.tt.miniapp.base.file.handler;

import android.system.ErrnoException;
import android.system.Os;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.TruncateEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandTruncateHandler {
    public static final CommandTruncateHandler INSTANCE = new CommandTruncateHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, TruncateEntity$Request request) throws IOException, ErrnoException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File file = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(file, "file");
        if (!pathService.isWritable(file)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (!file.exists()) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        if (!file.isFile()) {
            return new ReadFileEntity$Result(ResultType.NOT_FILE);
        }
        try {
            if (file.length() < request.length && !((FileService) appContext.getService(FileService.class)).allocUserDirSpace(request.length - file.length())) {
                return new BaseResult(ResultType.OVER_SIZE);
            }
            long j = request.length;
            if (j < 0) {
                j = 0;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            Os.ftruncate(fileOutputStream.getFD(), j);
            fileOutputStream.close();
            return new BaseResult(ResultType.SUCCESS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com260", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandTruncateHandler", e);
            BaseResult baseResult = new BaseResult(ResultType.FAIL);
            baseResult.setThrowable(e);
            return baseResult;
        }
    }
}
