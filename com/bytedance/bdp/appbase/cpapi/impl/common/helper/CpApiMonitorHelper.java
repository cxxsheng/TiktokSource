package com.bytedance.bdp.appbase.cpapi.impl.common.helper;

import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.constant.CpApiConstant;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CpApiMonitorHelper {
    public static final CpApiMonitorHelper INSTANCE = new CpApiMonitorHelper();

    public final void monitorInvokeApiFailed(final BdpAppContext bdpAppContext, final String apiName, final String errorMsg) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.0JMr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IAppInfo appInfo;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                if (bdpAppContext2 != null) {
                    BdpAppContextLogger log = bdpAppContext2.getLog();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#monitorInvokeApiFailed apiName=");
                    sb.append(apiName);
                    sb.append(" errorMsg=");
                    sb.append(errorMsg);
                    log.e("CpApiMonitorHelper", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#monitorInvokeApiFailed apiName=");
                    sb2.append(apiName);
                    sb2.append(" errorMsg=");
                    sb2.append(errorMsg);
                    BdpLogger.e("CpApiMonitorHelper", StringBuilderCache.release(sb2));
                }
                BdpAppContext bdpAppContext3 = bdpAppContext;
                if (bdpAppContext3 != null) {
                    appInfo = bdpAppContext3.getAppInfo();
                } else {
                    appInfo = null;
                }
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("eventName", apiName);
                sandboxJsonObject.put("errorMessage", errorMsg);
                BdpAppMonitor.statusRate(appInfo, "mp_invoke_api_failed", 7000, sandboxJsonObject.toJson());
            }
        });
    }

    public final void reportApiException(final BdpAppContext bdpAppContext, final String apiName, final Throwable throwable) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.0JMs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IAppInfo appInfo;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                if (bdpAppContext2 != null) {
                    BdpAppContextLogger log = bdpAppContext2.getLog();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#reportApiException apiName=");
                    sb.append(apiName);
                    log.e("CpApiMonitorHelper", StringBuilderCache.release(sb), throwable);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#reportApiException apiName=");
                    sb2.append(apiName);
                    BdpLogger.e("CpApiMonitorHelper", StringBuilderCache.release(sb2), throwable);
                }
                BdpAppContext bdpAppContext3 = bdpAppContext;
                if (bdpAppContext3 != null) {
                    appInfo = bdpAppContext3.getAppInfo();
                } else {
                    appInfo = null;
                }
                String str = CpApiConstant.CustomException.API_INVOKE_EXCEPTION;
                Throwable th = throwable;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("api", apiName);
                BdpExceptionMonitor.reportCustomException(appInfo, str, th, sandboxJsonObject.toJson(), null, null);
            }
        });
    }
}
