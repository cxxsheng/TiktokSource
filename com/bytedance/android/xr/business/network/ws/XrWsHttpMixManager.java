package com.bytedance.android.xr.business.network.ws;

import X.C1819610xLI;
import X.C1822750xQM;
import X.C1822770xQO;
import X.C1822800xQR;
import android.os.Handler;
import android.os.Message;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager$handleOnError$1;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.interaction.model.OperationResponse;
import com.bytedance.android.xr.interaction.model.ReplyRequest;
import com.bytedance.android.xr.xrsdk_api.base.setting.XrRequestWsSwitch;
import com.bytedance.android.xr.xrsdk_api.business.RtcAckResponse;
import com.bytedance.android.xr.xrsdk_api.model.AckVoipRequest;
import com.bytedance.android.xr.xrsdk_api.model.KeepAliveRequest;
import com.bytedance.android.xr.xrsdk_api.model.KeepAliveResponse;
import com.bytedance.android.xr.xrsdk_api.model.PatchVoipRequestV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xrsdk.api.host.IXrWsAbilityService;
import com.bytedance.android.xrsdk.api.model.ws.OpWsPSM;
import com.bytedance.android.xrsdk.api.model.ws.XRtcWsPSM;
import com.bytedance.android.xrtc.host.XrWsAbilityServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrWsHttpMixManager {
    public static final XrWsHttpMixManager LIZ = new XrWsHttpMixManager();
    public static final Map<String, C1822800xQR<? extends Object>> LIZIZ = Collections.synchronizedMap(new LinkedHashMap());
    public static final Map<Long, C1822770xQO> LIZJ = Collections.synchronizedMap(new LinkedHashMap());
    public static final Map<Integer, String> LIZLLL = MapsKt__MapsKt.emptyMap();
    public static volatile TransmitHandler LJ;
    public static final int LJFF;
    public static final int LJI;
    public static final long LJII;
    public static final long LJIIIIZZ;
    public static final int LJIIIZ;
    public static final Lazy LJIIJ;
    public static final C1822750xQM LJIIJJI;

    public final Handler LJ() {
        TransmitHandler transmitHandler = LJ;
        if (transmitHandler != null) {
            return transmitHandler;
        }
        synchronized (this) {
            TransmitHandler transmitHandler2 = LJ;
            if (transmitHandler2 != null) {
                return transmitHandler2;
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("xrtc_ws_timeout_handler");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler3 = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), LJIIJJI);
            QmiHandler.setName2(transmitHandler3, "XrWsHttpMixManager_getTimeoutHandler_newHandler");
            TransmitHandler transmitHandler4 = transmitHandler3;
            LJ = transmitHandler4;
            return transmitHandler4;
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0xQM] */
    static {
        XrRequestWsSwitch xrRequestWsSwitch = XrRequestWsSwitch.LIZ;
        xrRequestWsSwitch.getClass();
        int iIntValue = ((Number) XrRequestWsSwitch.LIZIZ.getValue()).intValue();
        LJFF = iIntValue;
        xrRequestWsSwitch.getClass();
        int iIntValue2 = ((Number) XrRequestWsSwitch.LIZJ.getValue()).intValue();
        LJI = iIntValue2;
        xrRequestWsSwitch.getClass();
        LJII = ((Number) XrRequestWsSwitch.LIZLLL.getValue()).longValue();
        xrRequestWsSwitch.getClass();
        LJIIIIZZ = ((Number) XrRequestWsSwitch.LJ.getValue()).longValue();
        LJIIIZ = iIntValue + iIntValue2;
        LJIIJ = LazyKt__LazyJVMKt.lazy((XrWsHttpMixManager$GSON$2) new Function0<Gson>() { // from class: com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager$GSON$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                return new Gson();
            }
        });
        LJIIJJI = new Handler.Callback() { // from class: X.0xQM
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static boolean LIZ(Message msg) {
                C1822770xQO c1822770xQO;
                int i;
                INetworkCallBack<ResultData<? extends Object>> iNetworkCallBack;
                boolean z;
                boolean z2;
                boolean z3;
                int i2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object obj = msg.obj;
                if (obj instanceof C1822770xQO) {
                    c1822770xQO = (C1822770xQO) obj;
                } else {
                    c1822770xQO = null;
                }
                int i3 = 0;
                if (c1822770xQO == null || ((i = c1822770xQO.LJ) != XRtcWsPSM.WsRequestMethod.PATCH.getMETHOD() && i != XRtcWsPSM.WsRequestMethod.KEEP_ALIVE.getMETHOD() && i != XRtcWsPSM.WsRequestMethod.PERSONAL_ACK.getMETHOD() && i != OpWsPSM.WsRequestMethod.OPERATION.getMETHOD() && i != OpWsPSM.WsRequestMethod.REPLY.getMETHOD())) {
                    return false;
                }
                XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
                Map<Long, C1822770xQO> map = XrWsHttpMixManager.LIZJ;
                C1822770xQO c1822770xQO2 = map.get(Long.valueOf(c1822770xQO.LIZ));
                Map<String, C1822800xQR<? extends Object>> map2 = XrWsHttpMixManager.LIZIZ;
                C1822800xQR<? extends Object> c1822800xQR = map2.get(c1822770xQO.LIZIZ);
                if (c1822800xQR != null) {
                    iNetworkCallBack = c1822800xQR.LIZ;
                } else {
                    iNetworkCallBack = null;
                }
                if (!(iNetworkCallBack instanceof INetworkCallBack)) {
                    iNetworkCallBack = null;
                }
                C1822800xQR<? extends Object> c1822800xQR2 = map2.get(c1822770xQO.LIZIZ);
                if (c1822800xQR2 != null) {
                    z = c1822800xQR2.LIZIZ;
                } else {
                    z = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleReceiveTimeoutMessage, is message still valid=");
                if (c1822770xQO2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(", callback is valid=");
                if (iNetworkCallBack != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb.append(z3);
                StringBuilderCache.release(sb);
                if (c1822770xQO2 != null && iNetworkCallBack != null) {
                    String str = c1822770xQO2.LIZIZ;
                    String strValueOf = String.valueOf(c1822770xQO2.LIZ);
                    Integer numValueOf = Integer.valueOf(BuildConfig.VERSION_CODE);
                    Integer num = c1822770xQO2.LJIIIZ;
                    int i4 = c1822770xQO.LJ;
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - c1822770xQO2.LJIIIIZZ);
                    boolean z4 = c1822770xQO2.LJFF;
                    int i5 = c1822770xQO2.LIZJ;
                    if (z4 && i5 < XrWsHttpMixManager.LJFF) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    XrWsHttpMixManager.LJI(str, strValueOf, numValueOf, 0, num, i4, iCurrentTimeMillis, i2, i5, null, null, null);
                    if (XrWsHttpMixManager.LIZIZ(c1822770xQO2.LIZ)) {
                        Object obj2 = c1822770xQO.LJI;
                        if (obj2 != null) {
                            XrWsHttpMixManager.LJIIIZ(xrWsHttpMixManager, c1822770xQO2.LIZIZ, System.currentTimeMillis(), c1822770xQO2.LIZLLL, c1822770xQO2.LJ, obj2, c1822770xQO2.LIZJ + 1, c1822770xQO2.LJFF, iNetworkCallBack, c1822770xQO2.LJII, c1822770xQO2.LJIIIZ, z);
                            map.remove(Long.valueOf(c1822770xQO.LIZ));
                        }
                    } else {
                        String str2 = c1822770xQO2.LIZIZ;
                        int i6 = c1822770xQO2.LJ;
                        int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - c1822770xQO2.LJII);
                        boolean z5 = c1822770xQO2.LJFF;
                        int i7 = c1822770xQO2.LIZJ;
                        Integer num2 = c1822770xQO2.LJIIIZ;
                        if (z5 && i7 < XrWsHttpMixManager.LJFF) {
                            i3 = 1;
                        }
                        XrWsHttpMixManager.LJFF(str2, 1, i6, iCurrentTimeMillis2, z5, i7, null, num2, Integer.valueOf(i3));
                        C1824690xTU c1824690xTU = new C1824690xTU(-7, "request_time_out", "请求超时", 0, null, null, 32);
                        if (z) {
                            C1822620xQ9.LJ(new XrWsHttpMixManager$handleOnError$1(iNetworkCallBack, c1824690xTU, null));
                            return true;
                        }
                        iNetworkCallBack.onError(c1824690xTU, null);
                        return true;
                    }
                }
                return true;
            }
        };
    }

    public static Integer LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.n.ws.xrw", "safcastint3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZIZ(long j) {
        C1822770xQO c1822770xQO;
        Map<Long, C1822770xQO> map = LIZJ;
        if (!map.containsKey(Long.valueOf(j)) || (c1822770xQO = map.get(Long.valueOf(j))) == null) {
            return false;
        }
        int i = c1822770xQO.LIZJ + 1;
        if (c1822770xQO.LJFF) {
            if (i < LJIIIZ) {
                return true;
            }
        } else if (i < LJI) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(int i, int i2) {
        IXrWsAbilityService iXrWsAbilityServiceLJII = XrWsAbilityServiceImpl.LJII();
        if (iXrWsAbilityServiceLJII != null) {
            return iXrWsAbilityServiceLJII.LJ(i, i2);
        }
        return false;
    }

    public static Class LIZJ(int i, int i2) {
        if (i == XRtcWsPSM.LIZJ) {
            if (i2 == XRtcWsPSM.WsRequestMethod.KEEP_ALIVE.getMETHOD()) {
                return KeepAliveRequest.class;
            }
            if (i2 == XRtcWsPSM.WsRequestMethod.PATCH.getMETHOD()) {
                return PatchVoipRequestV2.class;
            }
            if (i2 == XRtcWsPSM.WsRequestMethod.PERSONAL_ACK.getMETHOD()) {
                return AckVoipRequest.class;
            }
            return C1819610xLI.class;
        }
        if (i == OpWsPSM.LIZJ) {
            if (i2 == OpWsPSM.WsRequestMethod.OPERATION.getMETHOD()) {
                return OperationRequest.class;
            }
            if (i2 == OpWsPSM.WsRequestMethod.REPLY.getMETHOD()) {
                return ReplyRequest.class;
            }
            return C1819610xLI.class;
        }
        return C1819610xLI.class;
    }

    public static Type LIZLLL(int i, int i2) {
        Type type;
        Type type2;
        if (i == OpWsPSM.LIZJ) {
            if (i2 == OpWsPSM.WsRequestMethod.OPERATION.getMETHOD()) {
                type2 = new TypeToken<ResultData<OperationResponse>>() { // from class: X.0xFw
                }.getType();
            } else if (i2 == OpWsPSM.WsRequestMethod.REPLY.getMETHOD()) {
                type2 = new TypeToken<ResultData<Object>>() { // from class: X.0xFC
                }.getType();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getResponseType, method not supported=");
                sb.append(i2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            Intrinsics.checkNotNull(type2);
            return type2;
        }
        if (i == XRtcWsPSM.LIZJ) {
            if (i2 == XRtcWsPSM.WsRequestMethod.KEEP_ALIVE.getMETHOD()) {
                type = new TypeToken<ResultData<KeepAliveResponse>>() { // from class: X.0xFx
                }.getType();
            } else if (i2 == XRtcWsPSM.WsRequestMethod.PATCH.getMETHOD()) {
                type = new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xFD
                }.getType();
            } else if (i2 == XRtcWsPSM.WsRequestMethod.PERSONAL_ACK.getMETHOD()) {
                type = new TypeToken<ResultData<RtcAckResponse>>() { // from class: X.0xFy
                }.getType();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getResponseType, method not supported=");
                sb2.append(i2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            Intrinsics.checkNotNull(type);
            return type;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getResponseType, method not supported=");
        sb3.append(i2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public final <REQUEST, RESPONSE> void LJIIJ(REQUEST data, int i, int i2, INetworkCallBack<ResultData<RESPONSE>> callback, boolean z) {
        boolean zIsWsConnected;
        Integer numLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IXrWsAbilityService iXrWsAbilityServiceLJII = XrWsAbilityServiceImpl.LJII();
        if (iXrWsAbilityServiceLJII != null) {
            zIsWsConnected = iXrWsAbilityServiceLJII.isWsConnected();
        } else {
            zIsWsConnected = false;
        }
        if (i2 != XRtcWsPSM.WsRequestMethod.PERSONAL_ACK.getMETHOD()) {
            Map<String, C1822800xQR<? extends Object>> REQ_ID_CALLBACK_MAP = LIZIZ;
            Intrinsics.checkNotNullExpressionValue(REQ_ID_CALLBACK_MAP, "REQ_ID_CALLBACK_MAP");
            REQ_ID_CALLBACK_MAP.put(string, new C1822800xQR<>(callback, z));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        IXrWsAbilityService iXrWsAbilityServiceLJII2 = XrWsAbilityServiceImpl.LJII();
        if (iXrWsAbilityServiceLJII2 != null) {
            numLJFF = iXrWsAbilityServiceLJII2.LJFF();
        } else {
            numLJFF = null;
        }
        LJIIIZ(this, string, jCurrentTimeMillis, i, i2, data, 0, zIsWsConnected, callback, jCurrentTimeMillis2, numLJFF, z);
    }

    public static void LJFF(String str, Integer num, int i, int i2, boolean z, int i3, String str2, Integer num2, Integer num3) {
        int i4;
        String str3 = str2;
        if (num3 == null || num3.intValue() != 1) {
            str3 = null;
        }
        if (!z) {
            i4 = 0;
        } else {
            i4 = LJFF;
            if (i3 < i4) {
                i4 = i3 + 1;
            }
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        Integer numValueOf3 = Integer.valueOf(i4);
        Integer numValueOf4 = Integer.valueOf((i3 + 1) - i4);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("request_id", str);
                jSONObject2.put("request_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "ljewshtbizdev1api", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (num != null) {
            jSONObject.put("is_success", num.intValue());
            jSONObject2.put("is_success", num.intValue());
        }
        jSONObject.put("service", 1016);
        jSONObject2.put("service", 1016);
        if (numValueOf != null) {
            jSONObject.put("method", numValueOf.intValue());
            jSONObject2.put("method", numValueOf.intValue());
        }
        String str4 = XrRtcMonitorHelper.LIZIZ.get(numValueOf);
        if (str4 != null) {
            jSONObject.put("api", str4);
            jSONObject2.put("api", str4);
        }
        if (numValueOf2 != null) {
            jSONObject.put("duration", numValueOf2.intValue());
        }
        if (numValueOf3 != null) {
            jSONObject.put("ws_try_cnt", numValueOf3.intValue());
            jSONObject2.put("ws_try_cnt", numValueOf3.intValue());
        }
        if (numValueOf4 != null) {
            jSONObject.put("http_try_cnt", numValueOf4.intValue());
            jSONObject2.put("http_try_cnt", numValueOf4.intValue());
        }
        if (str3 != null) {
            jSONObject.put("log_id", str3);
            jSONObject2.put("log_id", str3);
        }
        if (num2 != null) {
            jSONObject.put("ws_connect_state", num2.intValue());
            jSONObject2.put("ws_connect_state", num2.intValue());
        }
        XrRtcMonitorHelper.LJJJI("jet_ws_http_dev_api", jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJI(String str, String str2, Integer num, int i, Integer num2, int i2, int i3, int i4, int i5, String str3, Integer num3, List list) {
        String str4 = str3;
        if (i4 != 1) {
            str4 = null;
            if (list != null) {
                Iterator it = list.iterator();
                num3 = null;
                String value = null;
                while (it.hasNext()) {
                    XQNameValuePair xQNameValuePair = (XQNameValuePair) it.next();
                    if (Intrinsics.areEqual(xQNameValuePair.getName(), "x-tt-logid")) {
                        value = xQNameValuePair.getValue();
                    } else if (Intrinsics.areEqual(xQNameValuePair.getName(), "x-jet-server-timing")) {
                        try {
                            String value2 = xQNameValuePair.getValue();
                            if (value2 != null) {
                                num3 = Integer.valueOf(Integer.parseInt(value2));
                            } else {
                                num3 = null;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.n.ws.xrw", "hsinreres", "java/lang/Exception", ProfileManager.VERSION);
                            num3 = 0;
                        }
                    }
                }
                str4 = value;
            } else {
                num3 = null;
            }
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        Integer numValueOf3 = Integer.valueOf(i3);
        Integer numValueOf4 = Integer.valueOf(i4);
        Integer numValueOf5 = Integer.valueOf(i5);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (str2 != null) {
            try {
                jSONObject.put("seq_id", str2);
                jSONObject2.put("seq_id", str2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xrr", "ljewshtsindev1api", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str != null) {
            jSONObject.put("request_id", str);
            jSONObject2.put("request_id", str);
        }
        if (num != null) {
            jSONObject.put("error_code", num.intValue());
            jSONObject2.put("error_code", num.intValue());
        }
        if (numValueOf != null) {
            jSONObject.put("is_success", numValueOf.intValue());
            jSONObject2.put("is_success", numValueOf.intValue());
        }
        if (num2 != null) {
            jSONObject.put("ws_connect_state", num2.intValue());
            jSONObject2.put("ws_connect_state", num2.intValue());
        }
        jSONObject.put("service", 1016);
        jSONObject2.put("service", 1016);
        if (numValueOf2 != null) {
            jSONObject.put("method", numValueOf2.intValue());
            jSONObject2.put("method", numValueOf2.intValue());
        }
        String str5 = XrRtcMonitorHelper.LIZIZ.get(numValueOf2);
        if (str5 != null) {
            jSONObject.put("api", str5);
            jSONObject2.put("api", str5);
        }
        if (numValueOf3 != null) {
            jSONObject.put("duration", numValueOf3.intValue());
        }
        if (numValueOf4 != null) {
            jSONObject.put("request_type", numValueOf4.intValue());
            jSONObject2.put("request_type", numValueOf4.intValue());
        }
        if (numValueOf5 != null) {
            jSONObject.put("cur_retry_cnt", numValueOf5.intValue());
            jSONObject2.put("cur_retry_cnt", numValueOf5.intValue());
        }
        if (str4 != null) {
            jSONObject.put("log_id", str4);
            jSONObject2.put("log_id", str4);
        }
        if (num3 != null) {
            jSONObject.put("server_time", num3.intValue());
            jSONObject2.put("server_time", num3.intValue());
        }
        XrRtcMonitorHelper.LJJJI("jet_ws_http_single_dev_api", jSONObject, jSONObject2, jSONObject3);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x019f  */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager$sendHttpRequestImpl$doOnHttpError$1] */
    /* JADX WARN: Type inference failed for: r25v1, types: [com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager$sendHttpRequestImpl$doOnHttpSuccess$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager r20, final java.lang.String r21, final long r22, final int r24, final int r25, final java.lang.Object r26, final int r27, boolean r28, final com.bytedance.android.xferrari.network.INetworkCallBack r29, long r30, java.lang.Integer r32, final boolean r33) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager.LJIIIZ(com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager, java.lang.String, long, int, int, java.lang.Object, int, boolean, com.bytedance.android.xferrari.network.INetworkCallBack, long, java.lang.Integer, boolean):void");
    }
}
