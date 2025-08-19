package com.bytedance.minigame.webglgame.service.file;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandReadDirHandler {
    public static final CommandReadDirHandler INSTANCE = new CommandReadDirHandler();

    @JvmStatic
    public static final ReadDirEntity.Result handle(BdpAppContext appContext, ReadDirEntity.Request request) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.dirPath;
        if (TextUtils.isEmpty(str)) {
            return new ReadDirEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new ReadDirEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new ReadDirEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new ReadDirEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (finalCanonicalFile.isFile()) {
            return new ReadDirEntity.Result(ResultType.NOT_DIRECTORY);
        }
        if (finalCanonicalFile.exists()) {
            String[] list = finalCanonicalFile.list();
            ResultType resultType = ResultType.SUCCESS;
            if (list == null || (listEmptyList = ArraysKt___ArraysKt.toList(list)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new ReadDirEntity.Result(resultType, listEmptyList);
        }
        return new ReadDirEntity.Result(ResultType.NO_SUCH_FILE);
    }
}
