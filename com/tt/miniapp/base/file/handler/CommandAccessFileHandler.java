package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.AccessFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class CommandAccessFileHandler {
    public static final CommandAccessFileHandler INSTANCE = new CommandAccessFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, AccessFileEntity$Request request) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        File file = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(file, "file");
        if (!pathService.isReadable(file)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        if (!file.exists() && !((AbsPkgSource) appContext.getService(AbsPkgSource.class)).syncCheckDirectoryOfPkg(str)) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        return new BaseResult(ResultType.SUCCESS);
    }
}
