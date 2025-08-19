package com.bytedance.android.xr.impl.ws;

import X.C1822620xQ9;
import X.C1822760xQN;
import X.C1822770xQO;
import X.C1822800xQR;
import X.C1823230xR8;
import X.C1DF5;
import android.util.Log;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager$handleOnSuccess$1;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.ws.IXrWsMsgDispatcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes31.dex */
public final class XrWsMsgDispatcherImpl implements IXrWsMsgDispatcher {
    public static volatile XrWsMsgDispatcherImpl LIZ;

    public static XrWsMsgDispatcherImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (XrWsMsgDispatcherImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrWsMsgDispatcherImpl();
                }
            }
        }
        return LIZ;
    }

    public static Map LIZJ(Map map) {
        if (map == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.ws.IXrWsMsgDispatcher
    public final void LIZ(C1822760xQN message) {
        Intrinsics.checkNotNullParameter(message, "message");
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        wsServiceManager.getWsChannelBridgeService().getLastConnectedUrl();
        LIZJ(message.LJII);
        wsServiceManager.getWsChannelBridgeService().onSendWs(new C1823230xR8(new C1DF5(message.LIZJ, 0L, message.LIZLLL, message.LJ, message.LJFF, message.LJI, LIZJ(message.LJII))));
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.ws.IXrWsMsgDispatcher
    public final void LIZIZ(C1822760xQN message) throws NumberFormatException {
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(message, "message");
        Map<String, String> map = message.LJII;
        if (map != null && map.get("reply_id") != null) {
            XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
            Map<String, String> map2 = message.LJII;
            INetworkCallBack<ResultData<? extends Object>> iNetworkCallBack = null;
            if (map2 != null) {
                str = map2.get("log_id");
            } else {
                str = null;
            }
            Map<String, String> map3 = message.LJII;
            if (map3 != null) {
                str2 = map3.get("seq_id");
            } else {
                str2 = null;
            }
            Map<String, String> map4 = message.LJII;
            if (map4 != null) {
                str3 = map4.get("reply_id");
            } else {
                str3 = null;
            }
            Map<String, String> map5 = message.LJII;
            if (map5 != null) {
                str4 = map5.get("server_timing");
            } else {
                str4 = null;
            }
            byte[] bArr = message.LJ;
            int i = message.LIZJ;
            int i2 = message.LIZLLL;
            if (bArr != null && str2 != null && str3 != null) {
                try {
                    j = Long.parseLong(str2);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.n.ws.xrw", "hrec1wsres1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleReceiveWsResponse, parse seqIdStr exception=");
                    sb.append(Log.getStackTraceString(e));
                    XrRtcLogger.LIZ.LJFF("XrWsHttpMixManager", StringBuilderCache.release(sb), null);
                    j = 0;
                }
                C1822770xQO c1822770xQO = XrWsHttpMixManager.LIZJ.get(Long.valueOf(j));
                if (c1822770xQO != null) {
                    Map<String, C1822800xQR<? extends Object>> map6 = XrWsHttpMixManager.LIZIZ;
                    C1822800xQR<? extends Object> c1822800xQR = map6.get(str3);
                    if (c1822800xQR != null) {
                        iNetworkCallBack = c1822800xQR.LIZ;
                    }
                    if ((iNetworkCallBack instanceof INetworkCallBack) && iNetworkCallBack != null) {
                        C1822800xQR<? extends Object> c1822800xQR2 = map6.get(str3);
                        if (c1822800xQR2 != null) {
                            z = c1822800xQR2.LIZIZ;
                        } else {
                            z = true;
                        }
                        try {
                            try {
                                ResultData<? extends Object> resultData = (ResultData) ((Gson) XrWsHttpMixManager.LJIIJ.getValue()).fromJson(new String(bArr, Charsets.UTF_8), XrWsHttpMixManager.LIZLLL(i, i2));
                                if (resultData != null) {
                                    int err_no = resultData.getErr_no();
                                    if (err_no == 0 || (err_no >= 9000 && err_no <= 9999)) {
                                        QmiHandler.removeMessages2(xrWsHttpMixManager.LJ(), (int) j);
                                        String str5 = c1822770xQO.LIZIZ;
                                        String strValueOf = String.valueOf(c1822770xQO.LIZ);
                                        Integer num = c1822770xQO.LJIIIZ;
                                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - c1822770xQO.LJIIIIZZ);
                                        int i3 = c1822770xQO.LIZJ;
                                        if (str4 != null) {
                                            numValueOf = Integer.valueOf(Integer.parseInt(str4));
                                        } else {
                                            numValueOf = null;
                                        }
                                        XrWsHttpMixManager.LJI(str5, strValueOf, null, 1, num, i2, iCurrentTimeMillis, 1, i3, str, numValueOf, null);
                                        XrWsHttpMixManager.LJFF(c1822770xQO.LIZIZ, 1, i2, (int) (System.currentTimeMillis() - c1822770xQO.LJII), c1822770xQO.LJFF, c1822770xQO.LIZJ, str, c1822770xQO.LJIIIZ, 1);
                                        if (z) {
                                            C1822620xQ9.LJ(new XrWsHttpMixManager$handleOnSuccess$1(iNetworkCallBack, resultData, null));
                                            return;
                                        } else {
                                            iNetworkCallBack.onSuccess(resultData, null);
                                            return;
                                        }
                                    }
                                    String str6 = c1822770xQO.LIZIZ;
                                    String strValueOf2 = String.valueOf(c1822770xQO.LIZ);
                                    Integer numValueOf3 = Integer.valueOf(resultData.getErr_no());
                                    Integer num2 = c1822770xQO.LJIIIZ;
                                    int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - c1822770xQO.LJIIIIZZ);
                                    int i4 = c1822770xQO.LIZJ;
                                    if (str4 != null) {
                                        numValueOf2 = Integer.valueOf(Integer.parseInt(str4));
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    XrWsHttpMixManager.LJI(str6, strValueOf2, numValueOf3, 0, num2, i2, iCurrentTimeMillis2, 1, i4, str, numValueOf2, null);
                                    if (XrWsHttpMixManager.LIZIZ(j)) {
                                        QmiHandler.removeMessages2(xrWsHttpMixManager.LJ(), (int) j);
                                        Object obj = c1822770xQO.LJI;
                                        if (obj != null) {
                                            XrWsHttpMixManager.LJIIIZ(xrWsHttpMixManager, str3, System.currentTimeMillis(), c1822770xQO.LIZLLL, c1822770xQO.LJ, obj, c1822770xQO.LIZJ + 1, c1822770xQO.LJFF, iNetworkCallBack, c1822770xQO.LJII, c1822770xQO.LJIIIZ, z);
                                            XrWsHttpMixManager.LIZJ.remove(Long.valueOf(j));
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.n.ws.xrw", "hrec1wsres1", "java/lang/Exception", ProfileManager.VERSION);
                                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("handleReceiveWsResponse, method=");
                                sb2.append(i2);
                                sb2.append(", deserialize from json fail, ex=");
                                sb2.append(Log.getStackTraceString(e));
                                XrRtcLogger.LIZ.LJFF("XrWsHttpMixManager", StringBuilderCache.release(sb2), null);
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                }
            }
        } else {
            C1822620xQ9.LJ(new ALambdaS561S0200000_36(this, message, 75));
        }
    }
}
