package com.bytedance.im.core.internal.queue;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class NetRequestMonitorHelper {
    public static final NetRequestMonitorHelper LIZ = new NetRequestMonitorHelper();

    public static void LIZ(IMSdkContext imSdkContext, TeaEventMonitorBuilder builder, RequestItem item) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            JSONObject jSONObject = new JSONObject(GsonUtil.getGson().toJson(item.d.body));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next = itKeys2.next();
                        if (Intrinsics.areEqual(next, "conversation_id")) {
                            builder.LIZ(jSONObjectOptJSONObject.opt(next), "conversation_id");
                        }
                        if (Intrinsics.areEqual(next, "client_message_id")) {
                            builder.LIZ(jSONObjectOptJSONObject.opt(next), UserBox.TYPE);
                        }
                    }
                }
            }
            if (item.e != null) {
                builder.LIZ(item.e.log_id, "log_id");
                builder.LIZ(item.e.status_code, "status");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.net39", "aexi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMMonitor.LIZLLL(imSdkContext, e);
        }
    }

    public static void LIZIZ(IMSdkContext imSdkContext, RequestItem item, long j, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(item, "item");
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
        teaEventMonitorBuilder.LIZ = "imsdk_network_request";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(item.h3()), "imsdk_cmd");
        teaEventMonitorBuilder.LIZ(Urls.LIZJ(imSdkContext, item.h3()), "url_path");
        teaEventMonitorBuilder.LIZ(1, "imsdk_result");
        teaEventMonitorBuilder.LIZ(Long.valueOf(item.a), "seq_id");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "duration");
        if (z) {
            str = "ws";
        } else {
            str = "http";
        }
        teaEventMonitorBuilder.LIZ(str, "net_type");
        teaEventMonitorBuilder.LIZ(item.d.retry_count, "retry_times");
        Intrinsics.checkNotNull(teaEventMonitorBuilder);
        LIZ(imSdkContext, teaEventMonitorBuilder, item);
        teaEventMonitorBuilder.LIZLLL();
    }
}
