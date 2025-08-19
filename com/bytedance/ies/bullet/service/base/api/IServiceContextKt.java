package com.bytedance.ies.bullet.service.base.api;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class IServiceContextKt {
    public static final String createSessionID() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        if (BulletEnv.Companion.getInstance().LIZ) {
            BulletLogger.INSTANCE.printCoreReject(string, "create sessionId. just print for local_test, take it easy = ", "XRouter", new Throwable(), LogLevel.W);
            return string;
        }
        BulletLogger.INSTANCE.printCoreLog(string, "create sessionId.", "XRouter", LogLevel.I);
        return string;
    }

    public static final String getOrCreateAnnieXSessionID(Uri url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (IConditionCallKt.annieFlowEnableUrlSessionId()) {
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(url, "__x_session_id");
            if ((queryParameterSafely == null && (bundle == null || (queryParameterSafely = bundle.getString("__x_session_id")) == null)) || queryParameterSafely.length() == 0) {
                String queryParameter = url.getQueryParameter("__bullet_trident_starter_session_id");
                String queryParameter2 = url.getQueryParameter("__bullet_trident_call_id");
                SchemaUtilsKt.removeQueryParameterSafely(url, "__bullet_trident_starter_session_id");
                queryParameterSafely = createSessionID();
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(queryParameter)) {
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    LoggerContext loggerContext = new LoggerContext();
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    loggerContext.pushStage("callId", queryParameter2);
                    loggerContext.pushStage("sessionId", queryParameterSafely);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    loggerContext.pushStage("originSessionId", queryParameter);
                    hybridLogger.i("XRouter", "associated session", null, loggerContext);
                }
                if (!IConditionCallKt.disableAddSessionId() && bundle != null) {
                    bundle.putString("__x_session_id", queryParameterSafely);
                }
            }
            return queryParameterSafely;
        }
        return getOrCreateSessionID(url, bundle);
    }

    public static final String getOrCreateSessionID(Uri url, Bundle bundle) {
        String strCreateSessionID;
        Intrinsics.checkNotNullParameter(url, "url");
        if (bundle == null || (strCreateSessionID = bundle.getString("__x_session_id")) == null || strCreateSessionID.length() == 0) {
            String queryParameter = url.getQueryParameter("__bullet_trident_starter_session_id");
            String queryParameter2 = url.getQueryParameter("__bullet_trident_call_id");
            SchemaUtilsKt.removeQueryParameterSafely(url, "__bullet_trident_starter_session_id");
            strCreateSessionID = createSessionID();
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(queryParameter)) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                LoggerContext loggerContext = new LoggerContext();
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                loggerContext.pushStage("callId", queryParameter2);
                loggerContext.pushStage("sessionId", strCreateSessionID);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                loggerContext.pushStage("originSessionId", queryParameter);
                hybridLogger.i("XRouter", "associated session", null, loggerContext);
            }
            if (!IConditionCallKt.disableAddSessionId() && bundle != null) {
                bundle.putString("__x_session_id", strCreateSessionID);
            }
        }
        return strCreateSessionID;
    }
}
