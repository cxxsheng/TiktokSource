package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20413014nN;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.RequestZTInfo;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.customer_box.handler.CSBMsgInitHandler;
import com.bytedance.im.core.exp.ImSdkRequestInboxTypeMapSettings;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.ClearDeletedConvListHandler;
import com.bytedance.im.core.internal.queue.LongLinkMobManager;
import com.bytedance.im.core.internal.queue.MobData;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.queue.Urls;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ConversationAddParticipantsResponseBody;
import com.bytedance.im.core.proto.CreateConversationV2ResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Refer;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.SetConversationCoreInfoResponseBody;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class IMBaseHandler<T> extends MultiInstanceBaseObject {
    public final int a;
    public final IRequestListener<T> b;
    public int c;

    public boolean r3() {
        return !(this instanceof ClearDeletedConvListHandler);
    }

    public boolean s3() {
        return this instanceof CSBMsgInitHandler;
    }

    public IMHandlerDBConfig t3() {
        return null;
    }

    public ExecutorType u3() {
        return null;
    }

    public int v3() {
        return -1;
    }

    public int w3() {
        return -1;
    }

    public abstract void x3(RequestItem requestItem, Runnable runnable);

    public void y3(RequestItem requestItem) {
    }

    public abstract boolean z3(RequestItem requestItem);

    public static class SeqIdManager {
        public static SeqIdManager LIZIZ;
        public long LIZ;

        public SeqIdManager() {
            if (this.LIZ == 0) {
                this.LIZ = new Random().nextInt(1000000);
            }
        }

        public static SeqIdManager LIZ() {
            if (LIZIZ == null) {
                synchronized (SeqIdManager.class) {
                    if (LIZIZ == null) {
                        LIZIZ = new SeqIdManager();
                    }
                }
            }
            return LIZIZ;
        }
    }

    public final void k3(final RequestItem requestItem) {
        getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14eM
            @Override // java.lang.Runnable
            public final void run() {
                IMBaseHandler iMBaseHandler = this.a;
                RequestItem requestItem2 = requestItem;
                iMBaseHandler.getClass();
                iMBaseHandler.l3(IMError.LIZ(requestItem2));
            }
        });
    }

    public final void m3(Response response) {
        int iIntValue = response.status_code.intValue();
        String str = response.error_desc;
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZIZ = iIntValue;
        iMError.LIZJ = str;
        l3(iMError);
    }

    public final void n3(final T t2) {
        if (this.b != null) {
            getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14mk
                @Override // java.lang.Runnable
                public final void run() {
                    IMBaseHandler iMBaseHandler = this.a;
                    iMBaseHandler.b.onSuccess(t2);
                }
            });
        }
    }

    public final void q3(RequestItem requestItem) {
        if (s3()) {
            if (this.a == IMCMD.GET_CMD_MESSAGE.getValue() || this.a == IMCMD.GET_USER_MESSAGE.getValue()) {
                requestItem.w = this.c;
            }
        }
    }

    public final void l3(IMError iMError) {
        IRequestListener<T> iRequestListener = this.b;
        if (iRequestListener != null) {
            iRequestListener.onFailure(iMError);
        }
        ConversationListModel conversationListModel = getConversationListModel();
        int i = this.a;
        ObserverUtils observerUtils = conversationListModel.getObserverUtils();
        if (iMError == null) {
            observerUtils.getClass();
            return;
        }
        Set<InterfaceC20413014nN> set = observerUtils.g;
        if (set == null) {
            return;
        }
        Iterator it = ((CopyOnWriteArraySet) set).iterator();
        while (it.hasNext()) {
            InterfaceC20413014nN interfaceC20413014nN = (InterfaceC20413014nN) it.next();
            if (interfaceC20413014nN != null) {
                interfaceC20413014nN.LIZ(i, iMError);
            }
        }
    }

    public final void g3(RequestItem requestItem) {
        int iH3 = requestItem.h3();
        List<Integer> wsPerformanceList = getIMClient().getWsPerformanceList();
        if (getHostUtils().isNetMonitorOpen() || (wsPerformanceList != null && wsPerformanceList.contains(Integer.valueOf(iH3)))) {
            MobData mobData = new MobData(Urls.LIZJ(this.imSdkContext, requestItem.h3()));
            mobData.LIZIZ = requestItem.m3(iH3);
            if (getHostUtils().isNetMonitorOpen()) {
                IHostUtils hostUtils = getHostUtils();
                mobData.LJFF = hostUtils.getBizTag();
                mobData.LJI = hostUtils.getSceneTag();
                mobData.LJII = hostUtils.getCurrentActivity();
            }
            LongLinkMobManager longLinkMobManager = getLongLinkMobManager();
            long jLongValue = requestItem.d.sequence_id.longValue();
            longLinkMobManager.getClass();
            longLinkMobManager.a.put(Long.valueOf(jLongValue), mobData);
        }
    }

    public final void D3(SendRequestParams sendRequestParams) {
        IIMModuleTag iIMModuleTag = null;
        Request requestJ3 = j3(sendRequestParams.LIZIZ, this.a, sendRequestParams.LIZ, null);
        RequestItem requestItem = new RequestItem(this.imSdkContext, requestJ3.sequence_id.longValue(), this);
        requestItem.z = sendRequestParams.LIZJ;
        y3(requestItem);
        requestItem.d = requestJ3;
        requestItem.c = null;
        requestItem.b = s3();
        requestItem.q = v3();
        requestItem.r = w3();
        q3(requestItem);
        g3(requestItem);
        getIMRequestQueueManager().L(requestItem);
        long j = requestItem.a;
        TraceLogParams.LIZLLL.getClass();
        TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        if (traceLogParams != null) {
            iIMModuleTag = traceLogParams.LIZ;
        }
        if (iIMModuleTag == null) {
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMBaseHandler_handleMsg:sendRequest,seqId=");
            sb.append(j);
            sb.append(",cmd=");
            sb.append(this.a);
            startTrace(imsdkModuleTag, StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMBaseHandler_handleMsg:sendRequest,seqId=");
        sb2.append(j);
        sb2.append(",cmd=");
        sb2.append(this.a);
        startTrace(iIMModuleTag, StringBuilderCache.release(sb2));
    }

    public void h3(RequestItem item) {
        Object obj;
        long pageTime;
        String str;
        Integer num;
        String str2;
        ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody;
        ResponseBody responseBody;
        ResponseBody responseBody2;
        SetConversationCoreInfoResponseBody setConversationCoreInfoResponseBody;
        ResponseBody responseBody3;
        String str3;
        ResponseBody responseBody4;
        CreateConversationV2ResponseBody createConversationV2ResponseBody;
        String str4;
        ResponseBody responseBody5;
        ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody2;
        ResponseBody responseBody6;
        LongLinkMobManager longLinkMobManager = getLongLinkMobManager();
        boolean zZ3 = z3(item);
        longLinkMobManager.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        MobData mobData = longLinkMobManager.a.get(Long.valueOf(item.a));
        if (mobData != null && item.e != null) {
            longLinkMobManager.a.remove(Long.valueOf(item.a));
            boolean zIsWsConnected = longLinkMobManager.getIMClient().getBridge().isWsConnected();
            String str5 = ProfileManager.VERSION;
            if (!zIsWsConnected) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            if (!longLinkMobManager.getIMClient().getBridge().isNetAvailable()) {
                str5 = "0";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String bizTag = mobData.LJFF;
            String currentActivity = "";
            if (bizTag == null) {
                bizTag = "";
            }
            String sceneTag = mobData.LJI;
            if (sceneTag == null) {
                sceneTag = "";
            }
            String str6 = mobData.LJII;
            if (str6 != null) {
                currentActivity = str6;
            }
            if (longLinkMobManager.getIMClient().getBridge().getHostUtils().isNetPageMonitorOpen()) {
                bizTag = longLinkMobManager.getBridge().getHostUtils().getBizTag();
                sceneTag = longLinkMobManager.getBridge().getHostUtils().getSceneTag();
                currentActivity = longLinkMobManager.getBridge().getHostUtils().getCurrentActivity();
                pageTime = longLinkMobManager.getBridge().getHostUtils().getPageTime();
            } else {
                pageTime = -1;
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(longLinkMobManager.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_ws_request_performance";
            teaEventMonitorBuilder.LIZ(String.valueOf(zZ3), "is_success");
            teaEventMonitorBuilder.LIZ(mobData.LIZ, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            teaEventMonitorBuilder.LIZ(Integer.valueOf(mobData.LIZIZ), "ws_try_count");
            teaEventMonitorBuilder.LIZ(Long.valueOf(jCurrentTimeMillis - mobData.LIZJ), "delay_duration");
            teaEventMonitorBuilder.LIZ(mobData.LIZLLL, "last_method");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(mobData.LJ), "retry_cnt");
            teaEventMonitorBuilder.LIZ(obj, "ws_connected");
            teaEventMonitorBuilder.LIZ(str5, "net_connected");
            Response response = item.e;
            String str7 = null;
            if (response != null) {
                str = response.log_id;
            } else {
                str = null;
            }
            teaEventMonitorBuilder.LIZ(str, "log_id");
            Response response2 = item.e;
            if (response2 != null) {
                num = response2.status_code;
            } else {
                num = null;
            }
            teaEventMonitorBuilder.LIZ(num, "status_code");
            Response response3 = item.e;
            if (response3 != null) {
                str2 = response3.error_desc;
            } else {
                str2 = null;
            }
            teaEventMonitorBuilder.LIZ(str2, "error_desc");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(item.h), "error_code");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(item.getStatus()), "res_status");
            teaEventMonitorBuilder.LIZ(Long.valueOf(item.getCheckCode()), "res_check_code");
            teaEventMonitorBuilder.LIZ(bizTag, "biz_tag");
            teaEventMonitorBuilder.LIZ(sceneTag, "scene_tag");
            teaEventMonitorBuilder.LIZ(Long.valueOf(pageTime), "page_time");
            teaEventMonitorBuilder.LIZ(currentActivity, "activity_name");
            Response response4 = item.e;
            if (response4 != null && (responseBody6 = response4.body) != null) {
                conversationAddParticipantsResponseBody = responseBody6.conversation_add_participants_body;
            } else {
                conversationAddParticipantsResponseBody = null;
            }
            if (conversationAddParticipantsResponseBody != null) {
                Response response5 = item.e;
                if (response5 != null && (responseBody5 = response5.body) != null && (conversationAddParticipantsResponseBody2 = responseBody5.conversation_add_participants_body) != null) {
                    str4 = conversationAddParticipantsResponseBody2.check_message;
                } else {
                    str4 = null;
                }
                Integer numG3 = longLinkMobManager.g3(str4);
                if (numG3 != null) {
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(numG3.intValue()), "res_check_msg_status_code");
                }
            }
            Response response6 = item.e;
            if (response6 != null && (responseBody3 = response6.body) != null && responseBody3.create_conversation_v2_body != null) {
                Response response7 = item.e;
                if (response7 != null && (responseBody4 = response7.body) != null && (createConversationV2ResponseBody = responseBody4.create_conversation_v2_body) != null) {
                    str3 = createConversationV2ResponseBody.check_message;
                } else {
                    str3 = null;
                }
                Integer numG32 = longLinkMobManager.g3(str3);
                if (numG32 != null) {
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(numG32.intValue()), "res_check_msg_status_code");
                }
            }
            Response response8 = item.e;
            if (response8 != null && (responseBody = response8.body) != null && responseBody.set_conversation_core_info_body != null) {
                Response response9 = item.e;
                if (response9 != null && (responseBody2 = response9.body) != null && (setConversationCoreInfoResponseBody = responseBody2.set_conversation_core_info_body) != null) {
                    str7 = setConversationCoreInfoResponseBody.check_message;
                }
                Integer numG33 = longLinkMobManager.g3(str7);
                if (numG33 != null) {
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(numG33.intValue()), "res_check_msg_status_code");
                }
            }
            teaEventMonitorBuilder.LIZLLL();
        }
    }

    public IMBaseHandler(int i, IMSdkContext iMSdkContext) {
        this(i, iMSdkContext, null);
    }

    public final long C3(RequestBody requestBody, Object... objArr) {
        return B3(0, requestBody, objArr);
    }

    public final long A3(Request request, Object... objArr) {
        RequestItem requestItem = new RequestItem(this.imSdkContext, request.sequence_id.longValue(), this);
        y3(requestItem);
        requestItem.d = request;
        requestItem.c = objArr;
        requestItem.b = s3();
        requestItem.q = v3();
        requestItem.r = w3();
        q3(requestItem);
        g3(requestItem);
        getIMRequestQueueManager().L(requestItem);
        return requestItem.a;
    }

    public final void E3(int i, int i2) {
        if (getTaskCheckerManager().a.LIZJ(Integer.valueOf(i))) {
            getTaskCheckerManager().a.LIZLLL(Integer.valueOf(i));
            getBridge().onGlobalPulling(i, i2);
        }
    }

    public final void p3(T t2, RequestItem requestItem) {
        IRequestListener<T> iRequestListener = this.b;
        if (iRequestListener != null) {
            try {
                if ((iRequestListener instanceof IRequestListener2) && requestItem != null) {
                    ((IRequestListener2) iRequestListener).onSuccessWithInfo(t2, IMError.LIZ(requestItem));
                } else {
                    iRequestListener.onSuccess(t2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.imb6", "cal1res", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }

    public IMBaseHandler(int i, IMSdkContext iMSdkContext, IRequestListener<T> iRequestListener) {
        super(iMSdkContext);
        new SeqIdManager();
        this.c = 1;
        this.a = i;
        this.b = iRequestListener;
    }

    public final void o3(T t2, long j, boolean z) {
        IRequestListener<T> iRequestListener = this.b;
        if (iRequestListener != null) {
            if (iRequestListener instanceof IPageRequestListener) {
                ((IPageRequestListener) iRequestListener).onResult(t2, j, z);
            } else {
                iRequestListener.onSuccess(t2);
            }
        }
    }

    public final long B3(int i, RequestBody requestBody, Object... objArr) {
        Integer num;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ImSdkRequestInboxTypeMapSettings.LIZ(context).LIZJ()) {
            IMSdkContext context2 = this.imSdkContext;
            int i2 = this.a;
            Intrinsics.checkNotNullParameter(context2, "context");
            Map<Integer, Integer> map = ImSdkRequestInboxTypeMapSettings.LIZ(context2).LIZ().get(Integer.valueOf(i2));
            if (map != null && (num = map.get(Integer.valueOf(i))) != null) {
                i = num.intValue();
            }
        }
        return A3(j3(i, this.a, requestBody, null), objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i3(com.bytedance.im.core.mi.IMSdkContext r3, int r4, com.bytedance.im.core.proto.Request.Builder r5, com.bytedance.im.core.client.RequestZTInfo r6) {
        /*
            if (r6 != 0) goto L31
            com.bytedance.im.core.abtest.RequestZTConfig r2 = com.bytedance.im.core.exp.ImSdkRequestZtAB.LIZ(r3)
            boolean r0 = r2.LIZ()
            if (r0 == 0) goto L60
            kotlin.Lazy r0 = r2.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L31
            kotlin.Lazy r0 = r2.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L60
        L31:
            if (r6 != 0) goto Lc3
            java.lang.String r2 = com.bytedance.im.core.internal.queue.Urls.LIZJ(r3, r4)
            java.lang.String r1 = "/"
            boolean r0 = r2.startsWith(r1)
            if (r0 != 0) goto L4d
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L4d:
            com.bytedance.im.core.client.IMClient r0 = r3.LJIIIZ
            com.bytedance.im.core.dependency.IClientBridge r1 = r0.getBridge()
            java.lang.String r0 = ""
            com.bytedance.im.core.client.RequestZTInfo r6 = r1.getZTInfo(r0, r2)
            if (r6 != 0) goto Lc3
            java.lang.String r0 = "fallback to online auth type, requestZTInfo is null"
            com.bytedance.im.core.internal.utils.IMLogInternal.LJ(r3, r0)
        L60:
            com.bytedance.im.core.client.IMOptions r0 = r3.getOptions()
            int r1 = r0.authType
            com.bytedance.im.core.proto.AuthType r2 = com.bytedance.im.core.proto.AuthType.CERT_AUTH
            int r0 = r2.getValue()
            if (r1 != r0) goto La6
            com.bytedance.im.core.client.IMOptions r0 = r3.getOptions()
            boolean r0 = r0.enableTrustedCertAuth
            if (r0 == 0) goto La6
            com.bytedance.im.core.dependency.IClientBridge r0 = r3.getBridge()
            com.bytedance.im.core.client.TrustedCertAuth r1 = r0.getTrustedCertAuth()
            r5.auth_type(r2)
            if (r1 == 0) goto L98
            java.lang.String r0 = r1.getSdkCert()
            r5.sdk_cert(r0)
            java.lang.String r0 = r1.getTsSign()
            r5.ts_sign(r0)
            java.lang.String r0 = r1.getIterVersion()
            r5.iter_version(r0)
        L98:
            com.bytedance.im.core.client.IMClient r0 = r3.LJIIIZ
            com.bytedance.im.core.dependency.IClientBridge r0 = r0.getBridge()
            java.lang.String r0 = r0.getToken()
            r5.token(r0)
            return
        La6:
            com.bytedance.im.core.client.IMClient r0 = r3.LJIIIZ
            com.bytedance.im.core.dependency.IClientBridge r0 = r0.getBridge()
            java.lang.String r0 = r0.getToken()
            r5.token(r0)
            com.bytedance.im.core.client.IMClient r0 = r3.LJIIIZ
            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
            int r0 = r0.authType
            com.bytedance.im.core.proto.AuthType r0 = com.bytedance.im.core.proto.AuthType.fromValue(r0)
            r5.auth_type(r0)
            return
        Lc3:
            com.bytedance.im.core.proto.AuthType r0 = com.bytedance.im.core.proto.AuthType.PASSPORT_CERT_AUTH
            r5.auth_type(r0)
            java.lang.String r0 = r6.getToken()
            r5.token(r0)
            java.lang.String r0 = r6.getClientCert()
            r5.client_cert(r0)
            java.lang.String r0 = r6.getClientData()
            r5.client_data(r0)
            java.lang.String r0 = r6.getReePublicKey()
            r5.ree_public_key(r0)
            java.lang.String r0 = r6.getIterVersion()
            r5.iter_version(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.IMBaseHandler.i3(com.bytedance.im.core.mi.IMSdkContext, int, com.bytedance.im.core.proto.Request$Builder, com.bytedance.im.core.client.RequestZTInfo):void");
    }

    public final Request j3(int i, int i2, RequestBody requestBody, RequestZTInfo requestZTInfo) {
        long j;
        Map<String, String> requestCommonHeader = getBridge().getRequestCommonHeader();
        if (requestCommonHeader == null) {
            requestCommonHeader = new HashMap<>();
        }
        requestCommonHeader.put("flow-tag", "new");
        Request.Builder builder = new Request.Builder();
        SeqIdManager seqIdManagerLIZ = SeqIdManager.LIZ();
        synchronized (seqIdManagerLIZ) {
            if (seqIdManagerLIZ.LIZ <= 0) {
                seqIdManagerLIZ.LIZ = 1L;
            }
            j = seqIdManagerLIZ.LIZ;
            seqIdManagerLIZ.LIZ = 1 + j;
        }
        builder.sequence_id(Long.valueOf(j));
        builder.sdk_version("5.0.3.0-rc.11-SNAPSHOT");
        builder.refer(Refer.ANDROID);
        builder.device_id(getIMClient().getBridge().getDeviceId());
        builder.inbox_type(Integer.valueOf(i));
        builder.build_number("5030");
        builder.channel(getIMClient().getOptions().channel);
        builder.device_platform("android");
        builder.device_type(Build.MODEL);
        builder.os_version(Build.VERSION.RELEASE);
        builder.version_code(String.valueOf(getIMClient().getOptions().versionCode));
        builder.cmd(Integer.valueOf(i2));
        builder.body(requestBody);
        builder.headers(requestCommonHeader);
        builder.access(getBridge().getAccess());
        builder.biz(getBridge().getBizName());
        i3(this.imSdkContext, i2, builder, requestZTInfo);
        return builder.build();
    }
}
