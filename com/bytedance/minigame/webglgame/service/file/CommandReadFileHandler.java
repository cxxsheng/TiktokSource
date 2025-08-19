package com.bytedance.minigame.webglgame.service.file;

import X.C19819012Zl;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandReadFileHandler {
    public static final CommandReadFileHandler INSTANCE = new CommandReadFileHandler();

    @JvmStatic
    public static final ReadFileEntity.Result handle(BdpAppContext appContext, ReadFileEntity.Request request) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        String str2 = request.encoding;
        if (TextUtils.isEmpty(str)) {
            return new ReadFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new ReadFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new ReadFileEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new ReadFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile.exists()) {
            return new ReadFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        if (!finalCanonicalFile.isFile()) {
            return new ReadFileEntity.Result(ResultType.NOT_FILE);
        }
        if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual("null", str2)) {
            String strLJII = C19819012Zl.LJII(finalCanonicalFile.getAbsolutePath(), str2);
            if (strLJII == null) {
                return new ReadFileEntity.Result(ResultType.FAIL);
            }
            return new ReadFileEntity.Result(ResultType.SUCCESS, strLJII);
        }
        byte[] bArrLJI = C19819012Zl.LJI(finalCanonicalFile.getAbsolutePath());
        if (bArrLJI == null) {
            return new ReadFileEntity.Result(ResultType.FAIL);
        }
        return new ReadFileEntity.Result(ResultType.SUCCESS, bArrLJI);
    }
}
