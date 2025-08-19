package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.StatFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.StatFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.msg.file.Stats;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CommandStatHandler {
    public static final CommandStatHandler INSTANCE = new CommandStatHandler();

    @JvmStatic
    public static final StatFileEntity$Result handle(BdpAppContext appContext, StatFileEntity$Request request) throws IOException {
        String[] list;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.path;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new StatFileEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        File targetFile = new File(pathService.toRealPath(str)).getCanonicalFile();
        if (!pathService.isDirCodeRootPath(str)) {
            Intrinsics.checkNotNullExpressionValue(targetFile, "targetFile");
            if (pathService.isReadable(targetFile)) {
                if (!targetFile.exists()) {
                    return new StatFileEntity$Result(ResultType.NO_SUCH_FILE);
                }
                try {
                    if (request.recursive && targetFile.isDirectory() && (list = targetFile.list()) != null && list.length != 0) {
                        JSONArray jSONArray = new JSONArray();
                        URI rootPath = targetFile.toURI();
                        CommandStatHandler commandStatHandler = INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(rootPath, "rootPath");
                        commandStatHandler.getSubFileStats(jSONArray, targetFile, rootPath);
                        return new StatFileEntity$Result(ResultType.SUCCESS, jSONArray, false);
                    }
                    Stats fileStats = Stats.getFileStats(targetFile.getAbsolutePath());
                    if (fileStats == null) {
                        return new StatFileEntity$Result(ResultType.FAIL);
                    }
                    ResultType resultType = ResultType.SUCCESS;
                    JSONObject json = fileStats.toJson();
                    Intrinsics.checkNotNullExpressionValue(json, "stat.toJson()");
                    return new StatFileEntity$Result(resultType, json);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com298", "h", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("CommandStatHandler", e);
                    StatFileEntity$Result statFileEntity$Result = new StatFileEntity$Result(ResultType.FAIL);
                    statFileEntity$Result.setThrowable(e);
                    return statFileEntity$Result;
                }
            }
        }
        return new StatFileEntity$Result(ResultType.READ_PERMISSION_DENIED);
    }

    private final void getSubFileStats(JSONArray jSONArray, File file, URI uri) throws JSONException {
        File[] fileArrListFiles;
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('/');
        sb.append(uri.relativize(file.toURI()).getPath());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb));
        jSONObject.put("stat", Stats.getFileStats(file.getAbsolutePath()).toJson());
        jSONArray.put(jSONObject);
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null && list.length != 0 && (fileArrListFiles = file.listFiles()) != null) {
                for (File it : fileArrListFiles) {
                    CommandStatHandler commandStatHandler = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    commandStatHandler.getSubFileStats(jSONArray, it, uri);
                }
            }
        }
    }
}
