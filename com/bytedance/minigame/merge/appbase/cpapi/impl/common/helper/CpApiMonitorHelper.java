package com.bytedance.minigame.merge.appbase.cpapi.impl.common.helper;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.constant.CpApiConstant;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CpApiMonitorHelper {
    public static final CpApiMonitorHelper INSTANCE = new CpApiMonitorHelper();
    public static final String TAG = "CpApiMonitorHelper";

    public final void reportApiException(BdpAppContext appContext, String apiName, Throwable throwable) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        IAppInfo appInfo = appContext.getAppInfo();
        String str = CpApiConstant.CustomException.API_INVOKE_EXCEPTION;
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("api", apiName);
        BdpExceptionMonitor.reportCustomException(appInfo, str, throwable, sandboxJsonObject.toJson(), null, null);
    }

    public final void monitorInvokeApiFailed(BdpAppContext appContext, String apiName, String errorMsg) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        BdpLogger.e(TAG, "monitorInvokeApiFailed apiName:", apiName, "errorMsg:", errorMsg);
        IAppInfo appInfo = appContext.getAppInfo();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("eventName", apiName);
        sandboxJsonObject.put("errorMessage", errorMsg);
        BdpAppMonitor.statusRate(appInfo, "mp_invoke_api_failed", 7000, sandboxJsonObject.toJson());
    }
}
