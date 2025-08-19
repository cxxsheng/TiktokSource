package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadDirEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandReadDirHandler {
    public static final CommandReadDirHandler INSTANCE = new CommandReadDirHandler();

    @JvmStatic
    public static final ReadDirEntity$Result handle(BdpAppContext appContext, ReadDirEntity$Request request) throws IOException {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.dirPath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new ReadDirEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        File dirFile = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(dirFile, "dirFile");
        if (!pathService.isReadable(dirFile)) {
            return new ReadDirEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (dirFile.isFile()) {
            return new ReadDirEntity$Result(ResultType.NOT_DIRECTORY);
        }
        if (dirFile.exists()) {
            String[] list = dirFile.list();
            ResultType resultType = ResultType.SUCCESS;
            if (list == null || (listEmptyList = ArraysKt___ArraysKt.toList(list)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new ReadDirEntity$Result(resultType, listEmptyList);
        }
        if (((AbsPkgSource) appContext.getService(AbsPkgSource.class)).syncCheckDirectoryOfPkg(str)) {
            Set<String> setSyncGetPkgFileList = ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).syncGetPkgFileList(str);
            if (setSyncGetPkgFileList.isEmpty()) {
                return new ReadDirEntity$Result(ResultType.NOT_DIRECTORY);
            }
            return new ReadDirEntity$Result(ResultType.SUCCESS, CollectionsKt___CollectionsKt.toList(setSyncGetPkgFileList));
        }
        return new ReadDirEntity$Result(ResultType.NO_SUCH_FILE);
    }
}
