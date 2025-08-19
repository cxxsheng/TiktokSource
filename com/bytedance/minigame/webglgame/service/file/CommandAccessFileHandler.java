package com.bytedance.minigame.webglgame.service.file;

import X.C472290IXg;
import X.C472300IXh;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.AccessFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandAccessFileHandler {
    public static final CommandAccessFileHandler INSTANCE = new CommandAccessFileHandler();

    @JvmStatic
    public static final BaseResult handle(BdpAppContext appContext, AccessFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        if (TextUtils.isEmpty(str)) {
            return new BaseResult(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.READ_PERMISSION_DENIED);
        }
        C472300IXh c472300IXh = C472290IXg.LIZ;
        if (C472290IXg.LIZIZ.LIZJ == GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS || C472290IXg.LIZIZ.LIZJ == GameEngineVersion.GodotWebGL_3_x) {
            PathService pathService = (PathService) appContext.getService(PathService.class);
            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
            if (finalCanonicalFile == null) {
                return new BaseResult(ResultType.FAIL);
            }
            if (!pathService.isReadable(finalCanonicalFile)) {
                return new BaseResult(ResultType.READ_PERMISSION_DENIED);
            }
            if (!finalCanonicalFile.exists()) {
                return new BaseResult(ResultType.NO_SUCH_FILE);
            }
        }
        return new BaseResult(ResultType.SUCCESS);
    }
}
