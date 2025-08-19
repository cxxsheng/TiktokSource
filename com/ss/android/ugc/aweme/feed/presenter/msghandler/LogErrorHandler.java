package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1020890cZ2;
import X.C1240930iHw;
import X.C2178201A6l;
import X.C799102xW;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.consumption.MonitorError;
import com.ss.android.ugc.aweme.feed.api.FeedFetchErrorException;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.settings.FeedErrorMonitorSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes17.dex */
public final class LogErrorHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        logError(c1020750cYoRequest, c1020630cYcLIZIZ);
        c1020630cYcLIZIZ.i = null;
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void logError(C1020750cYo<FeedItemList> c1020750cYo, C1020630cYc c1020630cYc) {
        String errorType;
        int code;
        String errorMsg;
        String simpleName;
        try {
            Exception exc = c1020750cYo.LIZIZ;
            if (exc != null) {
                if (exc instanceof ApiServerException) {
                    code = ((ApiServerException) exc).getErrorCode();
                    errorMsg = ((ApiServerException) exc).getErrorMsg();
                    Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
                    errorType = "error_type_server";
                } else if (exc instanceof FeedFetchErrorException) {
                    errorType = ((FeedFetchErrorException) exc).errorType;
                    Intrinsics.checkNotNullExpressionValue(errorType, "errorType");
                    code = ((FeedFetchErrorException) exc).errorCode;
                    errorMsg = ((FeedFetchErrorException) exc).errorMsg;
                    Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                } else if (exc instanceof IllegalArgumentException) {
                    errorType = "error_type_handle";
                    MonitorError monitorError = MonitorError.DATA_PROCESSING_ERROR;
                    code = monitorError.getCode();
                    errorMsg = monitorError.getMessage();
                } else {
                    errorType = "error_type_net";
                    if (exc instanceof HttpResponseException) {
                        code = ((HttpResponseException) exc).getStatusCode();
                        errorMsg = MonitorError.RESPONSE_HTTP_CODE_ERROR.getMessage();
                    } else if (exc instanceof CronetIOException) {
                        errorType = "error_type_cronet";
                        code = ((CronetIOException) exc).getStatusCode();
                        if (code == 0) {
                            code = ((CronetIOException) exc).getCronetInternalErrorCode();
                        }
                        errorMsg = MonitorError.RESPONSE_HTTP_CODE_ERROR.getMessage();
                    } else if (exc instanceof NetworkNotAvailabeException) {
                        MonitorError monitorError2 = MonitorError.NETWORK_NOT_AVAILABLE;
                        code = monitorError2.getCode();
                        errorMsg = monitorError2.getMessage();
                    } else if (exc instanceof ConnectTimeoutException) {
                        MonitorError monitorError3 = MonitorError.CONNECT_TIMEOUT_EXCEPTION;
                        code = monitorError3.getCode();
                        errorMsg = monitorError3.getMessage();
                    } else {
                        errorType = "error_type_unknown";
                        code = -C2178201A6l.LIZIZ(exc, null);
                        errorMsg = StringExtKt.LIZ(CameraPositionSearchWaitTime.DEFAULT, exc.getMessage());
                        Exception exc2 = c1020750cYo.LIZIZ;
                        if (exc2 != null) {
                            simpleName = exc2.getClass().getSimpleName();
                        } else {
                            simpleName = "";
                        }
                        C799102xW c799102xW = FeedErrorMonitorSettings.LIZ;
                        List<String> listLIZ = ((C799102xW) FeedErrorMonitorSettings.LIZIZ.getValue()).LIZ();
                        if (listLIZ != null && listLIZ.contains(simpleName)) {
                            C1240930iHw.LIZIZ.LJ("feedErrorMonitor_".concat(simpleName), c1020750cYo.LIZIZ);
                        }
                    }
                }
                C1020890cZ2.LIZIZ(code, errorType, errorMsg, c1020750cYo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.log39", "ler", "java/lang/Exception", ProfileManager.VERSION);
            C1240930iHw.LIZIZ.error("LogErrorHandler", " log error exception ", e);
        }
    }
}
