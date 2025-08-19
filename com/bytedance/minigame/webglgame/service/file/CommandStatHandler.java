package com.bytedance.minigame.webglgame.service.file;

import X.C2177041A1z;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.StatFileEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CommandStatHandler {
    public static final CommandStatHandler INSTANCE = new CommandStatHandler();

    @JvmStatic
    public static final StatFileEntity.Result handle(BdpAppContext appContext, StatFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.path;
        if (TextUtils.isEmpty(str)) {
            return new StatFileEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new StatFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new StatFileEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new StatFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile.exists()) {
            return new StatFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        try {
            C2177041A1z c2177041A1zLIZ = C2177041A1z.LIZ(finalCanonicalFile.getAbsolutePath());
            if (c2177041A1zLIZ == null) {
                return new StatFileEntity.Result(ResultType.FAIL);
            }
            ResultType resultType = ResultType.SUCCESS;
            JSONObject jSONObjectLIZIZ = c2177041A1zLIZ.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "stats.toJson()");
            return new StatFileEntity.Result(resultType, jSONObjectLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com298", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandStatHandler", e);
            StatFileEntity.Result result = new StatFileEntity.Result(ResultType.FAIL);
            result.setThrowable(e);
            return result;
        }
    }
}
