package com.tt.miniapp.base.path;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PathServiceMonitorUtil {
    public static final PathServiceMonitorUtil INSTANCE = new PathServiceMonitorUtil();

    public final void monitorConvertPathError(BdpAppContext appContext, String type, Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type);
        jSONObject.put("errorMsg", StackUtil.getStackInfoFromThrowable(throwable, 1, 5));
        AppBrandMonitor.statusRate(appContext, null, null, "mp_path_service_error", 1001, jSONObject);
    }

    public final void monitorDirNotExist(BdpAppContext appContext, String dirType, String dirPath) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dirType, "dirType");
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dirType", dirType);
        jSONObject.put("dirPath", dirPath);
        AppBrandMonitor.statusRate(appContext, null, null, "mp_path_service_error", 1000, jSONObject);
    }

    public final void monitorInvalidFilePath(BdpAppContext appContext, String path, DirType dirType) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dirType, "dirType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        jSONObject.put("dirType", dirType.getValue());
        jSONObject.put("stackTrace", StackUtil.getStackInfoFromThrowable(new Throwable(), 1, 5));
        AppBrandMonitor.statusRate(appContext, null, null, "mp_path_service_error", 1002, jSONObject);
    }
}
