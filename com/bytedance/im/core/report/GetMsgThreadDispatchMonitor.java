package com.bytedance.im.core.report;

import X.InterfaceC1715070ucg;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class GetMsgThreadDispatchMonitor extends MultiInstanceBaseObject implements InterfaceC1715070ucg {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMsgThreadDispatchMonitor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC1715070ucg
    public final void LLILLJJLI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Bundle data = msg.getData();
        long j = data.getLong("GetMsgThreadDispatchMonitor.time", -1L);
        if (j < 0) {
            return;
        }
        g3(data.getBoolean("GetMsgThreadDispatchMonitor.optimized", false) ? 1 : 0, jUptimeMillis - j, "handleMsgNotify");
    }

    @Override // X.InterfaceC1715070ucg
    public final void g2(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (j > -1) {
            Bundle data = msg.getData();
            data.putLong("GetMsgThreadDispatchMonitor.time", j);
            data.putBoolean("GetMsgThreadDispatchMonitor.optimized", true);
        }
    }

    public final void g3(final int i, final long j, final String str) {
        try {
            execute2("GetMsgThreadDispatchMonitor_report", new ITaskRunnable() { // from class: com.bytedance.im.core.report.GetMsgThreadDispatchMonitor$report$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("cost", j);
                        jSONObject.put("method", str);
                        jSONObject.put("optimized", i);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.GetMsgThreadDispatchMonitor$report$1", "oru", "org/json/JSONException", ProfileManager.VERSION);
                        this.loge("receive msg thread dispatch monitor", e);
                    }
                    IMSdkContext imSdkContext = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
                    IMMonitor.LIZ.getClass();
                    IImMonitor iImMonitor = IMMonitor.LIZIZ;
                    if (iImMonitor != null) {
                        iImMonitor.LJFF(jSONObject, "aweme_im_get_msg_thread_dispatch", 0.01f);
                        return null;
                    }
                    return null;
                }
            }, getExecutorFactory().LLIIIZ());
        } catch (RejectedExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.get116", "r", "java/util/concurrent/RejectedExecutionException", ProfileManager.VERSION);
        }
    }
}
