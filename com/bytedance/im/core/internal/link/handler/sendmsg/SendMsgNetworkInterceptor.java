package com.bytedance.im.core.internal.link.handler.sendmsg;

import X.InterfaceC20423614p5;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.model.metrics.SendMsgNetDetailMetrics;
import com.bytedance.im.core.model.metrics.SingleRequestStruct;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SendMessageRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class SendMsgNetworkInterceptor extends MultiInstanceBaseObject implements InterfaceC20423614p5 {
    public final SendMsgMetrics a;
    public final SendMsgNetDetailMetrics b;
    public final boolean c;
    public RequestItem d;
    public final ConcurrentHashMap<Integer, SingleRequestStruct> e;

    public static boolean g3(long j) {
        return j == 0;
    }

    @Override // X.InterfaceC20423614p5
    public final void u0() {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLLLL() {
        if (g3(this.b.LIZ)) {
            this.b.LIZ = SystemClock.uptimeMillis();
        } else {
            h3("logHandlerSendTime");
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLZL() {
        if (g3(this.b.LJII)) {
            this.b.LJII = SystemClock.uptimeMillis();
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics = this.b;
            sendMsgNetDetailMetrics.LJI = sendMsgNetDetailMetrics.LJII - this.b.LIZIZ;
            ConcurrentHashMap<Integer, SingleRequestStruct> concurrentHashMap = this.e;
            concurrentHashMap.get(Collections.max(concurrentHashMap.keySet())).LIZ = true;
            return;
        }
        h3("logReceiveHttpStart");
    }

    @Override // X.InterfaceC20423614p5
    public final void LLZLL() {
        if (g3(this.b.LIZIZ)) {
            this.b.LIZIZ = SystemClock.uptimeMillis();
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics = this.b;
            sendMsgNetDetailMetrics.LIZJ = sendMsgNetDetailMetrics.LIZIZ - this.b.LIZ;
            return;
        }
        h3("logHandleWhatSendTime");
    }

    @Override // X.InterfaceC20423614p5
    public final void g1() {
        SendMsgNetDetailMetrics sendMsgNetDetailMetrics = this.b;
        SystemClock.uptimeMillis();
        sendMsgNetDetailMetrics.getClass();
        if (g3(this.b.LJIIIIZZ)) {
            this.b.LJIIIIZZ = SystemClock.uptimeMillis();
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics2 = this.b;
            sendMsgNetDetailMetrics2.LJIIIZ = sendMsgNetDetailMetrics2.LJIIIIZZ - this.b.LJII;
            this.b.LJIIJJI = this.e;
            return;
        }
        h3("logReceiveHttpEnd");
    }

    @Override // X.InterfaceC20423614p5
    public final void LLD(long j) {
        this.b.LJIIL = j;
    }

    @Override // X.InterfaceC20423614p5
    public final void R(long j) {
        this.b.LJIILJJIL = j;
    }

    @Override // X.InterfaceC20423614p5
    public final void LLJI(int i) {
        if (this.e.get(Integer.valueOf((i + 1) * 10)) == null) {
            h3("logSendByHttpFailure is null");
        } else {
            SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLJJIJI(int i) {
        SingleRequestStruct singleRequestStruct = this.e.get(Integer.valueOf(i + 1));
        if (singleRequestStruct == null) {
            h3("logSendByWsBeforeEncode is null");
        } else {
            singleRequestStruct.LIZIZ = SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLLI(long j) {
        if (!g3(this.b.LJIIL)) {
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics = this.b;
            sendMsgNetDetailMetrics.LJIILIIL = j - sendMsgNetDetailMetrics.LJIIL;
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLLLLLZZ(int i) {
        SingleRequestStruct singleRequestStruct = this.e.get(Integer.valueOf(i + 1));
        if (singleRequestStruct == null) {
            h3("logSendByWsAfterEncode is null");
        } else {
            singleRequestStruct.LIZJ = SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLZ(int i) {
        if (this.e.get(Integer.valueOf((i + 1) * 10)) == null) {
            h3("logSendByHttpFailure is null");
        } else {
            SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void Y0(long j) {
        if (!g3(this.b.LJIILJJIL)) {
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics = this.b;
            sendMsgNetDetailMetrics.LJIILL = j - sendMsgNetDetailMetrics.LJIILJJIL;
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void c(int i) {
        SingleRequestStruct singleRequestStruct = this.e.get(Integer.valueOf((i + 1) * 10));
        if (singleRequestStruct == null) {
            h3("logSendByHttpBeforeSend is null");
        } else {
            singleRequestStruct.LIZLLL = SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void f(int i) {
        if (this.e.get(Integer.valueOf(i + 1)) == null) {
            h3("logSendByWsPostRetry is null");
        } else {
            SystemClock.uptimeMillis();
        }
    }

    public final void h3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("throwOrLogStateError:");
        sb.append(str);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
        if (!this.c) {
            loge("SendMsgNetworkIntercept", illegalArgumentException);
            return;
        }
        throw illegalArgumentException;
    }

    public SendMsgNetworkInterceptor(IMSdkContext iMSdkContext, SendMsgMetrics sendMsgMetrics) {
        super(iMSdkContext);
        this.e = new ConcurrentHashMap<>();
        this.a = sendMsgMetrics;
        this.b = sendMsgMetrics.LJIJJ;
        this.c = this.imSdkContext.getOptions().imSdkTraceConfig.enableCrash;
    }

    @Override // X.InterfaceC20423614p5
    public final void R0(long j, TraceStruct traceStruct) {
        SendMsgNetDetailMetrics sendMsgNetDetailMetrics = this.b;
        SystemClock.uptimeMillis();
        sendMsgNetDetailMetrics.getClass();
        if (g3(this.b.LJ)) {
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics2 = this.b;
            sendMsgNetDetailMetrics2.LJI = j - sendMsgNetDetailMetrics2.LIZIZ;
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics3 = this.b;
            sendMsgNetDetailMetrics3.LJIIZILJ = j - sendMsgNetDetailMetrics3.LJIILLIIL;
            this.b.LIZLLL = j;
            this.b.LJ = SystemClock.uptimeMillis();
            SendMsgNetDetailMetrics sendMsgNetDetailMetrics4 = this.b;
            sendMsgNetDetailMetrics4.LJFF = sendMsgNetDetailMetrics4.LJ - this.b.LIZLLL;
            this.b.LJIIJ = (traceStruct.innerStorage.get(Integer.valueOf(ReceiveMsgTraceConstants.LJFF)).longValue() - traceStruct.innerStorage.get(Integer.valueOf(ReceiveMsgTraceConstants.LJ)).longValue()) / 1000000;
            this.b.LJIIJJI = this.e;
            return;
        }
        h3("logReceiveWs");
    }

    @Override // X.InterfaceC20423614p5
    public final void g0(int i, int i2, boolean z, boolean z2) {
        int i3;
        Request request;
        RequestBody requestBody;
        SendMessageRequestBody sendMessageRequestBody;
        if (z) {
            i3 = (i2 + 1) * 10;
        } else {
            if (i > 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logBeforeRealSend,wsRetry is broken:");
                sb.append(i);
                h3(StringBuilderCache.release(sb));
                return;
            }
            i3 = i + 1;
            this.b.LJIILLIIL = SystemClock.uptimeMillis();
        }
        this.e.putIfAbsent(Integer.valueOf(i3), new SingleRequestStruct(i, i2, z, z2, SystemClock.uptimeMillis()));
        try {
            RequestItem requestItem = this.d;
            if (requestItem != null && (request = requestItem.d) != null && (requestBody = request.body) != null && (sendMessageRequestBody = requestBody.send_message_body) != null && sendMessageRequestBody.ext != null) {
                HashMap map = new HashMap(sendMessageRequestBody.ext);
                map.put("im_sdk_client_send_msg_time", String.valueOf(System.currentTimeMillis() + getBridge().getDeltaTimeFromServer()));
                Request.Builder builderNewBuilder = request.newBuilder();
                RequestBody.Builder builderNewBuilder2 = requestBody.newBuilder();
                SendMessageRequestBody.Builder builderNewBuilder3 = sendMessageRequestBody.newBuilder();
                builderNewBuilder3.ext(map);
                builderNewBuilder2.send_message_body(builderNewBuilder3.build());
                builderNewBuilder.body(builderNewBuilder2.build());
                requestItem.d = builderNewBuilder.build();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.sen18.sen36", "lberea1sen", "java/lang/Exception", ProfileManager.VERSION);
            loge("logBeforeRealSend", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
    }
}
