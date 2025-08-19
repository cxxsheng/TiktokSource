package com.bytedance.im.core.internal.queue;

import X.InterfaceC20395514kY;
import X.InterfaceC20423614p5;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMSdkOptionsRetryConfig;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.exp.ImOptionsConfigAB;
import com.bytedance.im.core.exp.ImSdkRequestZtAB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.BaseRequestManager;
import com.bytedance.im.core.internal.queue.NetRequestMonitorHelper;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.queue.Urls;
import com.bytedance.im.core.internal.utils.PBLogUtils;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.NetworkMetricCollect;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ResponseWrapper;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.module.http.HttpRequest;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseRequestManager extends MultiInstanceBaseObject implements InterfaceC20395514kY, IHandle {
    public IImHandler a;
    public IImHandler b;
    public final ConcurrentLinkedQueue<RequestItem> c;
    public final boolean d;
    public final PthreadHandlerThreadV2 e;

    @Override // X.InterfaceC20395514kY
    public final void H1(IImHandler iImHandler) {
    }

    public abstract String i3();

    public abstract void m3(RequestItem requestItem);

    public void g3() {
        this.c.clear();
    }

    @Override // X.InterfaceC20395514kY
    public final void release() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.e;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
        }
    }

    public String h3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20395514kY
    public final void clear() {
        g3();
        IImHandler iImHandler = this.a;
        if (iImHandler != null) {
            iImHandler.removeMessages(101);
            this.a.removeMessages(103);
            this.a.removeMessages(105);
        }
        IImHandler iImHandler2 = this.b;
        if (iImHandler2 != null) {
            iImHandler2.removeMessages(102);
        }
    }

    public final IImHandler j3() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = getHostUtils().getHandler(this.e.getLooper(), this, true);
                }
            }
        }
        return this.b;
    }

    public final IImHandler k3() {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = getHostUtils().getHandler(this.e.getLooper(), this, true);
                }
            }
        }
        return this.a;
    }

    public final void t3(RequestItem requestItem) {
        if (requestItem == null) {
            return;
        }
        InterfaceC20423614p5 interfaceC20423614p5 = requestItem.A;
        if (interfaceC20423614p5 != null) {
            interfaceC20423614p5.LLZL();
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 102;
        messageObtain.obj = requestItem;
        messageObtain.arg1 = 2;
        j3().sendMessage(messageObtain);
    }

    public BaseRequestManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.c = new ConcurrentLinkedQueue<>();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(i3());
        this.e = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        boolean z = this.imSdkContext.getOptions().imSdkTraceConfig.logCmdUsage;
        this.d = z;
        String strH3 = h3();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseRequestManager logCmd:");
        sb.append(z);
        logd(strH3, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20395514kY
    public final void LLLLJ(List<Long> list) {
        if (list != null && !list.isEmpty() && !this.c.isEmpty()) {
            for (Long l : list) {
                Iterator<RequestItem> it = this.c.iterator();
                while (it.hasNext()) {
                    if (l.longValue() == it.next().a) {
                        break;
                    }
                }
            }
        }
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(Message message) {
        try {
            r3(message);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.bas39", "hms", "java/lang/Exception", ProfileManager.VERSION);
            loge("Exception when handle msg " + e);
        }
    }

    public void l3(RequestItem requestItem) {
        if (ImSdkRequestZtAB.LIZ(this.imSdkContext).LIZ()) {
            int iH3 = requestItem.h3();
            Request request = requestItem.d;
            if (request != null) {
                Request.Builder builderNewBuilder = request.newBuilder();
                IMBaseHandler.i3(this.imSdkContext, iH3, builderNewBuilder, null);
                Request requestBuild = builderNewBuilder.build();
                if (requestBuild != null) {
                    requestItem.d = requestBuild;
                }
            }
        }
    }

    public void n3(RequestItem requestItem) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" handleTimeOut");
        sb.append(requestItem);
        logi(StringBuilderCache.release(sb));
        if (requestItem != null) {
            requestItem.q3(-1002, "request time out");
            getIMHandlerCenter().handleResponse(requestItem);
        }
    }

    public void p3(RequestItem requestItem) {
        InterfaceC20423614p5 interfaceC20423614p5 = requestItem.A;
        if (interfaceC20423614p5 != null) {
            interfaceC20423614p5.LLD(SystemClock.uptimeMillis());
        }
        u3(103, requestItem);
        u3(105, requestItem);
        this.c.remove(requestItem);
        if (interfaceC20423614p5 != null) {
            interfaceC20423614p5.LLLI(SystemClock.uptimeMillis());
        }
        getIMHandlerCenter().handleResponse(requestItem);
    }

    @Override // X.InterfaceC20395514kY
    public final void L(RequestItem requestItem) {
        if (requestItem.d != null && requestItem.d.cmd.intValue() > IMCMD.IMCMD_NOT_USED.getValue()) {
            InterfaceC20423614p5 interfaceC20423614p5 = requestItem.A;
            if (interfaceC20423614p5 != null) {
                interfaceC20423614p5.LLLLL();
            }
            NetworkMetricCollect.LIZ.getClass();
            NetworkMetricCollect.LIZ(requestItem.h3()).LIZ++;
            Message messageObtain = Message.obtain();
            messageObtain.what = 101;
            messageObtain.obj = requestItem;
            k3().sendMessage(messageObtain);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" send abort, item invalid:");
        sb.append(requestItem);
        logi(StringBuilderCache.release(sb));
    }

    public final void o3(RequestItem requestItem) {
        Object[] objArr;
        Request request = requestItem.d;
        IMSdkContext iMSdkContext = this.imSdkContext;
        Integer num = request.cmd;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PBLogUtils_NetWorkLogPrefix: Start Send Request By WS: cmd:");
        sb.append(IMCMD.fromValue(request.cmd.intValue()));
        sb.append(", sequenceId=");
        sb.append(requestItem.a);
        PBLogUtils.LIZ(iMSdkContext, num, request, StringBuilderCache.release(sb));
        if (requestItem.d != null && requestItem.h3() == IMCMD.SEND_MESSAGE.getValue() && requestItem.k <= 0 && requestItem.l <= 0 && (objArr = requestItem.c) != null && objArr.length > 1) {
            Object objK3 = requestItem.k3(1);
            if ((objK3 instanceof Boolean) && ((Boolean) objK3).booleanValue()) {
                getReportManager().h3(ClientMetricType.COUNTER, "send_msg_by_ws", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r3(android.os.Message r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.queue.BaseRequestManager.r3(android.os.Message):void");
    }

    public final void s3(RequestItem requestItem) {
        boolean z;
        boolean z2;
        String str;
        if (requestItem.k <= 0 && requestItem.l <= 0) {
            requestItem.j = SystemClock.uptimeMillis();
            if (this.d) {
                getBridge().logRequest(requestItem.h3());
            }
        }
        requestItem.f7850m = SystemClock.uptimeMillis();
        if (!getCommonUtil().g3(Integer.valueOf(requestItem.h3()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(h3());
            sb.append(" realSend ");
            sb.append(requestItem);
            logi(StringBuilderCache.release(sb));
        }
        requestItem.o = false;
        int i = getOptions().netType;
        boolean zIsWsConnected = getBridge().isWsConnected();
        if (!requestItem.o3()) {
            if (i != 2 && zIsWsConnected) {
                if (i == 0 && requestItem.k >= requestItem.m3(requestItem.h3())) {
                    requestItem.o = true;
                } else {
                    z = false;
                }
            } else {
                requestItem.o = true;
            }
            z = true;
        } else {
            z = true;
        }
        InterfaceC20423614p5 interfaceC20423614p5 = requestItem.A;
        if (interfaceC20423614p5 != null) {
            interfaceC20423614p5.g0(requestItem.k, requestItem.l, z, zIsWsConnected);
        }
        MobData mobData = getLongLinkMobManager().a.get(Long.valueOf(requestItem.a));
        if (mobData != null) {
            mobData.LJ++;
            if (mobData.LIZJ == 0) {
                mobData.LIZJ = System.currentTimeMillis();
            }
            if (!z) {
                str = "ws";
            } else {
                str = "http";
            }
            mobData.LIZLLL = str;
        }
        if (z) {
            v3(requestItem);
            return;
        }
        String strLIZJ = Urls.LIZJ(this.imSdkContext, requestItem.h3());
        if (getBridge().dropWSRequest(strLIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(h3());
            sb2.append(" drop ws request ");
            sb2.append(strLIZJ);
            logi(StringBuilderCache.release(sb2));
            requestItem.q3(-3002, "drop ws request");
            getIMHandlerCenter().handleResponse(requestItem);
            return;
        }
        try {
            this.c.add(requestItem);
            Request request = requestItem.d;
            o3(requestItem);
            InterfaceC20423614p5 interfaceC20423614p52 = requestItem.A;
            int i2 = requestItem.k;
            if (interfaceC20423614p52 != null) {
                interfaceC20423614p52.LLJJIJI(i2);
            }
            Pair<String, byte[]> pairLIZIZ = SSEncodeAndDecode.LIZIZ(this.imSdkContext, request);
            if (interfaceC20423614p52 != null) {
                interfaceC20423614p52.LLLLLLZZ(i2);
            }
            requestItem.v = System.currentTimeMillis();
            IClientBridge bridge = getBridge();
            String strJ3 = requestItem.j3();
            int iIntValue = request.cmd.intValue();
            long jLongValue = request.sequence_id.longValue();
            String str2 = (String) pairLIZIZ.first;
            byte[] bArr = (byte[]) pairLIZIZ.second;
            if (requestItem.k <= 0 && requestItem.l <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            bridge.send(strJ3, iIntValue, jLongValue, str2, bArr, z2);
            requestItem.k++;
            if (requestItem.m3(request.cmd.intValue()) > 0) {
                if (interfaceC20423614p52 != null) {
                    interfaceC20423614p52.f(i2);
                }
                q3(103, requestItem, requestItem.n3(request.cmd.intValue()));
            }
            int iLJI = ImOptionsConfigAB.LIZ(this.imSdkContext).LJI();
            if (iLJI > 0) {
                u3(105, requestItem);
                q3(105, requestItem, iLJI);
            }
        } catch (CoderException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.bas39", "senbws", "com/bytedance/im/core/internal/queue/CoderException", ProfileManager.VERSION);
            if (e.getErrorCode() == -2004) {
                requestItem.b = true;
                requestItem.k = 0;
                requestItem.o = true;
                u3(103, requestItem);
                v3(requestItem);
            } else {
                requestItem.h = e.getErrorCode();
                p3(requestItem);
                if (!getCommonUtil().g3(Integer.valueOf(requestItem.h3()))) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sendByWs cmd:");
                    sb3.append(requestItem.h3());
                    loge(StringBuilderCache.release(sb3), e);
                }
                IMSdkContext iMSdkContext = this.imSdkContext;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(requestItem.h3());
                sb4.append("");
                IMMonitor.LJ(iMSdkContext, "im_pb_encode_error", StringBuilderCache.release(sb4));
            }
            IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(this.imSdkContext);
            iMEventMonitorBuilderLIZIZ.LIZ = "network";
            iMEventMonitorBuilderLIZIZ.LIZIZ = "ws";
            iMEventMonitorBuilderLIZIZ.LIZJ.put("message_uuid", requestItem.j3());
            iMEventMonitorBuilderLIZIZ.LIZJ.put("duration", Long.valueOf(SystemClock.uptimeMillis() - requestItem.j));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("error", e);
            iMEventMonitorBuilderLIZIZ.LIZJ.put("error_stack", IMMonitor.LIZ(e));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("cmd", Integer.valueOf(requestItem.h3()));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("success", 0);
            iMEventMonitorBuilderLIZIZ.LIZ();
        }
        getImSdkExceptionMonitor().h3(requestItem.h3());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v3(com.bytedance.im.core.internal.queue.RequestItem r14) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.queue.BaseRequestManager.v3(com.bytedance.im.core.internal.queue.RequestItem):void");
    }

    public final void u3(int i, RequestItem requestItem) {
        if (k3() != null && requestItem != null) {
            k3().removeMessages(i, requestItem);
        }
    }

    @Override // X.InterfaceC20395514kY
    public final void z(Response response, TraceStruct traceStruct) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 102;
        messageObtain.obj = ResponseWrapper.LIZ(response, traceStruct, SystemClock.uptimeMillis());
        messageObtain.arg1 = 1;
        j3().sendMessage(messageObtain);
    }

    public final void q3(int i, RequestItem requestItem, long j) {
        if (k3() != null && requestItem != null) {
            if (j < 0) {
                j = 0;
            }
            Message messageObtainMessage = k3().obtainMessage(i);
            messageObtainMessage.obj = requestItem;
            k3().sendMessageDelayed(messageObtainMessage, j);
        }
    }

    /* renamed from: com.bytedance.im.core.internal.queue.BaseRequestManager$1, reason: invalid class name */
    public class AnonymousClass1 implements HttpCallback {
        public final /* synthetic */ Integer LIZ;
        public final /* synthetic */ RequestItem LIZIZ;
        public final /* synthetic */ InterfaceC20423614p5 LIZJ;
        public final /* synthetic */ HttpRequest LIZLLL;

        /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[Catch: Exception -> 0x0069, TryCatch #0 {Exception -> 0x0069, blocks: (B:7:0x0011, B:9:0x0015, B:11:0x0021, B:13:0x0027, B:15:0x002d, B:18:0x003a, B:20:0x0046, B:21:0x0053, B:17:0x0035), top: B:38:0x0011 }] */
        @Override // com.bytedance.im.core.module.http.HttpCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onResponse(com.bytedance.im.core.module.http.HttpResponse r10, java.lang.String r11, java.lang.String r12, int r13) {
            /*
                Method dump skipped, instructions count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.queue.BaseRequestManager.AnonymousClass1.onResponse(com.bytedance.im.core.module.http.HttpResponse, java.lang.String, java.lang.String, int):void");
        }

        @Override // com.bytedance.im.core.module.http.HttpCallback
        public final void onFailure(final Exception exc, String str, String str2, final int i) {
            String message;
            int iLIZIZ;
            RequestItem requestItem;
            int i2;
            int iLIZLLL;
            Map<String, Integer> httpRetryIntervalMap;
            BaseRequestManager.this.getIMPerfMonitor().H3(this.LIZ.intValue(), exc, false);
            RequestItem requestItem2 = this.LIZIZ;
            if (exc == null) {
                message = "";
            } else {
                message = exc.getMessage();
            }
            requestItem2.q3(-1000, message);
            InterfaceC20423614p5 interfaceC20423614p5 = this.LIZJ;
            if (interfaceC20423614p5 != null) {
                interfaceC20423614p5.LLZ(this.LIZIZ.l);
            }
            RequestItem requestItem3 = this.LIZIZ;
            int iIntValue = this.LIZ.intValue();
            requestItem3.getClass();
            try {
                IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig = requestItem3.getIMClient().getOptions().retryConfig;
                if (iMSdkOptionsRetryConfig != null && iMSdkOptionsRetryConfig.getEnable()) {
                    ArrayList<Integer> statusCodeList = iMSdkOptionsRetryConfig.getStatusCodeList();
                    if (statusCodeList == null || !statusCodeList.contains(Integer.valueOf(requestItem3.h))) {
                        Map<String, String> cmdMap = iMSdkOptionsRetryConfig.getCmdMap();
                        iLIZIZ = ImOptionsConfigAB.LIZ(requestItem3.imSdkContext).LIZIZ();
                        if (requestItem3.isPigeon()) {
                            Map<String, Integer> httpRetryNumMap = iMSdkOptionsRetryConfig.getHttpRetryNumMap();
                            iLIZIZ = ImOptionsConfigAB.LIZ(requestItem3.imSdkContext).LIZIZ();
                            if (httpRetryNumMap != null && httpRetryNumMap.get(String.valueOf(iIntValue)) != null) {
                                try {
                                    iLIZIZ = httpRetryNumMap.get(String.valueOf(iIntValue)).intValue();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "ghtmaxretcouopt", "java/lang/Exception", ProfileManager.VERSION);
                                    requestItem3.loge("exception when convert", e);
                                }
                            }
                        }
                        if (cmdMap != null) {
                            String str3 = cmdMap.get(String.valueOf(iIntValue));
                            if (str3 == null) {
                                str3 = ProfileManager.VERSION;
                            }
                            Map<String, Integer> retryNumHttpMap = iMSdkOptionsRetryConfig.getRetryNumHttpMap();
                            if (retryNumHttpMap != null && retryNumHttpMap.get(str3) != null) {
                                iLIZIZ = retryNumHttpMap.get(str3).intValue();
                            }
                        }
                    } else {
                        iLIZIZ = 0;
                    }
                } else {
                    iLIZIZ = ImOptionsConfigAB.LIZ(requestItem3.imSdkContext).LIZIZ();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.qu.req", "ghtmaxretcouopt", "java/lang/Exception", ProfileManager.VERSION);
                requestItem3.logi("getHttpMaxRetryCountOpt exception");
                iLIZIZ = ImOptionsConfigAB.LIZ(requestItem3.imSdkContext).LIZIZ();
            }
            IMBaseHandler iMBaseHandler = this.LIZIZ.g;
            if ((iMBaseHandler == null || iMBaseHandler.r3()) && iLIZIZ > 0 && (i2 = (requestItem = this.LIZIZ).l) < iLIZIZ) {
                requestItem.e = null;
                requestItem.h = 0;
                requestItem.k = 0;
                requestItem.l++;
                InterfaceC20423614p5 interfaceC20423614p52 = this.LIZJ;
                if (interfaceC20423614p52 != null) {
                    interfaceC20423614p52.LLJI(i2);
                }
                BaseRequestManager baseRequestManager = BaseRequestManager.this;
                RequestItem requestItem4 = this.LIZIZ;
                int iIntValue2 = this.LIZ.intValue();
                requestItem4.getClass();
                try {
                    IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig2 = requestItem4.getIMClient().getOptions().retryConfig;
                    if (iMSdkOptionsRetryConfig2 != null && iMSdkOptionsRetryConfig2.getEnable()) {
                        ArrayList<Integer> statusCodeList2 = iMSdkOptionsRetryConfig2.getStatusCodeList();
                        if (statusCodeList2 == null || !statusCodeList2.contains(Integer.valueOf(requestItem4.h))) {
                            Map<String, String> cmdMap2 = iMSdkOptionsRetryConfig2.getCmdMap();
                            iLIZLLL = ImOptionsConfigAB.LIZ(requestItem4.imSdkContext).LIZLLL();
                            if (requestItem4.isPigeon() && (httpRetryIntervalMap = iMSdkOptionsRetryConfig2.getHttpRetryIntervalMap()) != null && httpRetryIntervalMap.get(String.valueOf(iIntValue2)) != null) {
                                try {
                                    iLIZLLL = httpRetryIntervalMap.get(String.valueOf(iIntValue2)).intValue();
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.i.co.in.qu.req", "ghtretint6opt", "java/lang/Exception", ProfileManager.VERSION);
                                    requestItem4.loge("exception when convert interval ", e3);
                                }
                            }
                            if (cmdMap2 != null) {
                                String str4 = cmdMap2.get(String.valueOf(iIntValue2));
                                if (str4 == null) {
                                    str4 = ProfileManager.VERSION;
                                }
                                Map<String, Integer> intervalMap = iMSdkOptionsRetryConfig2.getIntervalMap();
                                if (intervalMap != null && intervalMap.get(str4) != null) {
                                    iLIZLLL = intervalMap.get(str4).intValue();
                                }
                            }
                        } else {
                            iLIZLLL = 0;
                        }
                    } else {
                        iLIZLLL = ImOptionsConfigAB.LIZ(requestItem4.imSdkContext).LIZLLL();
                    }
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.i.co.in.qu.req", "ghtretint6opt", "java/lang/Exception", ProfileManager.VERSION);
                    requestItem4.logi("getHttpRetryIntervalOpt exception");
                    iLIZLLL = ImOptionsConfigAB.LIZ(requestItem4.imSdkContext).LIZLLL();
                }
                baseRequestManager.q3(103, requestItem4, iLIZLLL);
            } else {
                BaseRequestManager.this.t3(this.LIZIZ);
            }
            if (!BaseRequestManager.this.getCommonUtil().g3(Integer.valueOf(this.LIZIZ.h3()))) {
                BaseRequestManager baseRequestManager2 = BaseRequestManager.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendByHttp cmd:");
                sb.append(this.LIZIZ.h3());
                sb.append(" url:");
                sb.append(this.LIZLLL.getUrl());
                baseRequestManager2.loge(StringBuilderCache.release(sb), exc);
            }
            final long jUptimeMillis = SystemClock.uptimeMillis();
            IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(BaseRequestManager.this.imSdkContext);
            iMEventMonitorBuilderLIZIZ.LIZ = "network";
            iMEventMonitorBuilderLIZIZ.LIZIZ = "http";
            iMEventMonitorBuilderLIZIZ.LIZJ.put("message_uuid", this.LIZIZ.j3());
            iMEventMonitorBuilderLIZIZ.LIZJ.put("duration", Long.valueOf(jUptimeMillis - this.LIZIZ.j));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("error", exc);
            iMEventMonitorBuilderLIZIZ.LIZJ.put("error_stack", IMMonitor.LIZ(exc));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("cmd", Integer.valueOf(this.LIZIZ.h3()));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("url", this.LIZLLL.getUrl());
            iMEventMonitorBuilderLIZIZ.LIZJ.put("success", 0);
            iMEventMonitorBuilderLIZIZ.LIZ();
            BaseRequestManager baseRequestManager3 = BaseRequestManager.this;
            final RequestItem requestItem5 = this.LIZIZ;
            MergePigeonHelper.LIZ(baseRequestManager3, new Runnable() { // from class: X.14p3
                @Override // java.lang.Runnable
                public final void run() {
                    BaseRequestManager.AnonymousClass1 anonymousClass1 = this.a;
                    RequestItem requestItem6 = requestItem5;
                    long j = jUptimeMillis;
                    Exception e5 = exc;
                    int i3 = i;
                    anonymousClass1.getClass();
                    NetRequestMonitorHelper netRequestMonitorHelper = NetRequestMonitorHelper.LIZ;
                    IMSdkContext imSdkContext = BaseRequestManager.this.imSdkContext;
                    long j2 = j - requestItem6.j;
                    netRequestMonitorHelper.getClass();
                    Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
                    Intrinsics.checkNotNullParameter(e5, "e");
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
                    teaEventMonitorBuilder.LIZ = "imsdk_network_request";
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(requestItem6.h3()), "imsdk_cmd");
                    teaEventMonitorBuilder.LIZ(Urls.LIZJ(imSdkContext, requestItem6.h3()), "url_path");
                    teaEventMonitorBuilder.LIZ(0, "imsdk_result");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(requestItem6.a), "seq_id");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "duration");
                    teaEventMonitorBuilder.LIZ("net_request_failed", "error_msg");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "error_code");
                    teaEventMonitorBuilder.LIZ(IMMonitor.LIZ(e5), "error_stack");
                    teaEventMonitorBuilder.LIZ("http", "net_type");
                    teaEventMonitorBuilder.LIZ(requestItem6.d.retry_count, "retry_times");
                    Intrinsics.checkNotNull(teaEventMonitorBuilder);
                    NetRequestMonitorHelper.LIZ(imSdkContext, teaEventMonitorBuilder, requestItem6);
                    teaEventMonitorBuilder.LIZLLL();
                }
            });
        }

        public AnonymousClass1(Integer num, RequestItem requestItem, InterfaceC20423614p5 interfaceC20423614p5, HttpRequest httpRequest) {
            this.LIZ = num;
            this.LIZIZ = requestItem;
            this.LIZJ = interfaceC20423614p5;
            this.LIZLLL = httpRequest;
        }
    }
}
