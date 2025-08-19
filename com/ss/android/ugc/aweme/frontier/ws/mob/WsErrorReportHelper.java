package com.ss.android.ugc.aweme.frontier.ws.mob;

import bolts.Task;
import com.ss.android.ugc.aweme.frontier.ws.mob.TeaEventReporter;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WsErrorReportHelper {
    public static final WsErrorReportHelper INSTANCE = new WsErrorReportHelper();

    public final void reportConnectParamError(final boolean z, final Object obj) {
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.mob.WsErrorReportHelper.reportConnectParamError.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                Object obj2;
                TeaEventReporter.Builder builder = new TeaEventReporter.Builder("frontier_ws_error_report");
                builder.appendParam("event_type", "connect_session_token_error");
                builder.appendParam("is_token", Boolean.valueOf(z));
                if (z && (obj2 = obj) != null) {
                    builder.appendParam("token_header", obj2);
                }
                builder.build().report();
            }
        });
    }

    public final void reportWsChannelMsgError(final boolean z, final boolean z2, final String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.mob.WsErrorReportHelper.reportWsChannelMsgError.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                TeaEventReporter.Builder builder = new TeaEventReporter.Builder("frontier_ws_error_report");
                builder.appendParam("event_type", "ws_channel_msg_error");
                builder.appendParam("is_private_protocol", Boolean.valueOf(z));
                builder.appendParam("is_ack", Boolean.valueOf(z2));
                builder.appendParam("detail", detail);
                builder.build().report();
            }
        });
    }
}
