package com.bytedance.gamecenter.base.order.ws.impl;

import X.C11MQ;
import X.C11MW;
import X.C11NB;
import X.C11O3;
import X.C11O5;
import X.C11OJ;
import X.C11OQ;
import X.C11OV;
import X.C11OY;
import X.C19533711Ns;
import X.C19534111Nw;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.gamecenter.base.order.OrderDownloadRealTriggerImpl;
import com.bytedance.gamecenter.base.order.OrderDownloadTriggerFrom;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.bytedance.gamecenter.base.order.cache.TriggerDownloadRecordCacheImpl;
import com.bytedance.gamecenter.base.order.ws.OrderDownloadByWebSocketManager;
import com.bytedance.gamecenter.base.order.ws.impl.OrderDownloadByWebSocketImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OrderDownloadByWebSocketImpl {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(226));

    public static void LIZ(C19534111Nw c19534111Nw) {
        ((C11OJ) OrderDownloadByWebSocketManager.LIZIZ.getValue()).LIZIZ(c19534111Nw);
    }

    public static void LIZIZ(C19534111Nw c19534111Nw) throws JSONException {
        if (c19534111Nw == null || c19534111Nw.LIZLLL == null) {
            C11O3.LIZJ(1001, c19534111Nw);
            C11MW.LIZ("gameWsPayloadEntity is null");
        }
    }

    public static boolean LIZJ(C19534111Nw c19534111Nw) throws JSONException {
        C11O5 c11o5 = c19534111Nw.LIZLLL;
        if (c11o5 == null) {
            C11O3.LIZJ(1001, c19534111Nw);
            C11MW.LIZ("gameWsPayloadEntity is null");
            return false;
        }
        String str = c11o5.LIZ;
        if (str != null && str.length() != 0) {
            if (GAppOrderDownloader.getInstance().LIZJ() == null) {
                C11O3.LIZJ(1003, c19534111Nw);
                C11MW.LIZ("curUserIdGetter is null");
                return false;
            }
            if (GAppOrderDownloader.getInstance().LIZJ().getCurUserId().equals(c11o5.LIZJ)) {
                return true;
            }
            C11O3.LIZJ(1004, c19534111Nw);
            C11MW.LIZ("different user id");
            return false;
        }
        C11O3.LIZJ(1002, c19534111Nw);
        C11MW.LIZ("gameWsPayloadEntity.gameId is null");
        return false;
    }

    public static JSONArray LJ(String str, C19534111Nw c19534111Nw) throws JSONException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C11O3.LIZIZ(1001, c19534111Nw);
            C11MW.LIZ("getResponseJsonArray response is null");
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null) {
                C11O3.LIZIZ(1003, c19534111Nw);
                C11MW.LIZ("getResponseJsonArray jsonArray is null");
                return null;
            }
            return jSONArrayOptJSONArray;
        }
        C11O3.LIZIZ(1002, c19534111Nw);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getResponseJsonArray response error code = ");
        sb.append(jSONObject.optInt("code"));
        C11MW.LIZ(StringBuilderCache.release(sb));
        return null;
    }

    public final void LIZLLL(final C19534111Nw c19534111Nw, long j) throws JSONException {
        Pair<String, Integer> pairLJIIIZ;
        String first;
        C11MW.LIZ("fetchGameInfo");
        C11O5 c11o5 = c19534111Nw.LIZLLL;
        if (c11o5 != null) {
            String str = c11o5.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            final HashMap map = new HashMap();
            String str3 = c11o5.LJIIIZ;
            if (str3 != null && str3.length() != 0) {
                map.put("order_ids", str3);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("game_id", str);
            jSONObject.putOpt("reserve_type", Integer.valueOf(c11o5.LJIIJ));
            jSONObject.putOpt("reserve_version_num", c11o5.LJIIJJI);
            if (!TextUtils.isEmpty(c11o5.LIZ())) {
                jSONObject.putOpt("game_version_code", Integer.valueOf(ToolUtils.getVersionCode(C11NB.LIZ(), c11o5.LIZ())));
                IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
                if (iGameCPBridge != null && (pairLJIIIZ = iGameCPBridge.LJIIIZ(str, c11o5.LIZ(), "OrderDownloadByWebSocketImpl.fetchGameInfo")) != null && (first = pairLJIIIZ.getFirst()) != null) {
                    str2 = first;
                }
                jSONObject.putOpt("local_apk_md5", str2);
            }
            map.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("status", "query_start");
            C11O3.LIZ(jSONObject2, c19534111Nw);
            C11OV.LJFF("order_download_by_ws_query_game_info", jSONObject2, null);
            C11O5 c11o52 = c19534111Nw.LIZLLL;
            if (c11o52 != null && C19533711Ns.LJFF() && c11o52.LJIIJ == 1) {
                Object value = this.LIZIZ.getValue();
                String str4 = c11o52.LIZ;
                value.getClass();
                if (!((TriggerDownloadRecordCacheImpl) OrderDownloadRealTriggerImpl.LIZIZ.getValue()).LIZ(str4)) {
                    C11O3.LIZIZ(1008, c19534111Nw);
                    C11MW.LIZ("gameWsPayloadEntity no need request，has download task");
                    return;
                }
            }
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11Nr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DownloadNetworkFactory downloadNetworkFactory = GlobalInfo.getDownloadNetworkFactory();
                    HashMap<String, Object> map2 = map;
                    final OrderDownloadByWebSocketImpl orderDownloadByWebSocketImpl = this;
                    final C19534111Nw c19534111Nw2 = c19534111Nw;
                    downloadNetworkFactory.execute("GET", "https://webcast.amemv.com/webcast/gamecp/user/auto_download/check/", map2, new IHttpCallback() { // from class: X.11O0
                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public final void onError(Throwable th) throws JSONException {
                            C11O5 c11o53;
                            int iIntValue;
                            OrderDownloadByWebSocketImpl orderDownloadByWebSocketImpl2 = orderDownloadByWebSocketImpl;
                            C19534111Nw c19534111Nw3 = c19534111Nw2;
                            orderDownloadByWebSocketImpl2.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("handleOnError t=");
                            sb.append(th);
                            C11MW.LIZIZ(StringBuilderCache.release(sb));
                            if (c19534111Nw3 != null && (c11o53 = c19534111Nw3.LIZLLL) != null) {
                                try {
                                    C11O3.LIZIZ(1006, c19534111Nw3);
                                    GlobalInfo.getTTMonitor().monitorException(th, "OrderDownloadByWs requestGameApi handleResponse");
                                    String str5 = c11o53.LIZ;
                                    Intrinsics.checkNotNull(str5);
                                    Integer num = orderDownloadByWebSocketImpl2.LIZ.get(str5);
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                        if (iIntValue > 2) {
                                            C11MW.LIZ("max retry limit");
                                            C11O3.LIZIZ(1007, c19534111Nw3);
                                            OrderDownloadByWebSocketImpl.LIZ(c19534111Nw3);
                                            return;
                                        }
                                    } else {
                                        iIntValue = 0;
                                    }
                                    int i = iIntValue + 1;
                                    orderDownloadByWebSocketImpl2.LIZ.put(str5, Integer.valueOf(i));
                                    orderDownloadByWebSocketImpl2.LIZLLL(c19534111Nw3, i * 1000);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.im.ord6", "hoer", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("e = ");
                                    sb2.append(e);
                                    C11MW.LIZIZ(StringBuilderCache.release(sb2));
                                    C11O3.LIZIZ(1000, c19534111Nw3);
                                    OrderDownloadByWebSocketImpl.LIZ(c19534111Nw3);
                                    GlobalInfo.getTTMonitor().monitorException(e, "handleOnError exception");
                                }
                            }
                            OrderDownloadByWebSocketImpl.LIZIZ(c19534111Nw3);
                        }

                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public final void onResponse(String str5) throws JSONException {
                            C11O5 c11o53;
                            JSONObject extra;
                            OrderDownloadByWebSocketImpl orderDownloadByWebSocketImpl2 = orderDownloadByWebSocketImpl;
                            C19534111Nw c19534111Nw3 = c19534111Nw2;
                            orderDownloadByWebSocketImpl2.getClass();
                            C11MW.LIZ("handleResponse response = " + str5);
                            if (c19534111Nw3 != null && (c11o53 = c19534111Nw3.LIZLLL) != null) {
                                try {
                                    TypeIntrinsics.asMutableMap(orderDownloadByWebSocketImpl2.LIZ).remove(c11o53.LIZ);
                                    JSONArray jSONArrayLJ = OrderDownloadByWebSocketImpl.LJ(str5, c19534111Nw3);
                                    if (jSONArrayLJ == null) {
                                        OrderDownloadByWebSocketImpl.LIZ(c19534111Nw3);
                                        C11MW.LIZ("handleResponse jsonArray is null");
                                        return;
                                    }
                                    int length = jSONArrayLJ.length();
                                    for (int i = 0; i < length; i++) {
                                        C11OY c11oyLIZIZ = C11OY.LIZIZ(null, jSONArrayLJ.optJSONObject(i));
                                        if (c11oyLIZIZ == null) {
                                            C11O3.LIZIZ(1004, c19534111Nw3);
                                            OrderDownloadByWebSocketImpl.LIZ(c19534111Nw3);
                                            C11MW.LIZ("GOrderDownloadItem.fromJson item is null");
                                        } else {
                                            AdDownloadModel adDownloadModel = c11oyLIZIZ.LJFF;
                                            if (adDownloadModel != null && (extra = adDownloadModel.getExtra()) != null) {
                                                extra.put("reserve_type", c11o53.LJIIJ);
                                                extra.put("reserve_version_num", c11o53.LJIIJJI);
                                            }
                                            C11MW.LIZ("orderStatus=" + c11oyLIZIZ.LIZJ);
                                            if (c11oyLIZIZ.LIZJ == 1) {
                                                orderDownloadByWebSocketImpl2.LJFF(c11oyLIZIZ, c19534111Nw3);
                                            } else {
                                                C11O3.LIZIZ(1005, c19534111Nw3);
                                                int i2 = c11oyLIZIZ.LIZJ;
                                                if (i2 == -2 || i2 == -1 || i2 == 0) {
                                                    OrderDownloadByWebSocketImpl.LIZ(c19534111Nw3);
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.im.ord6", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                                    C11MW.LIZIZ("e = " + e);
                                    C11O3.LIZIZ(1000, c19534111Nw3);
                                    OrderDownloadByWebSocketImpl.LIZ(c19534111Nw3);
                                    GlobalInfo.getTTMonitor().monitorException(e, "handleResponse exception");
                                }
                            }
                            OrderDownloadByWebSocketImpl.LIZIZ(c19534111Nw3);
                        }
                    });
                }
            }, j);
        }
        LIZIZ(c19534111Nw);
    }

    public final void LJI(JSONObject jSONObject, SdkInitStatusEnum sdkInitStatusEnum) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleOrderDownload currentThread is main thread ？");
        sb.append(Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()));
        sb.append(" --wsMessage = ");
        C19534111Nw c19534111Nw = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append(' ');
        C11MW.LIZ(StringBuilderCache.release(sb));
        try {
            C19534111Nw c19534111Nw2 = new C19534111Nw(jSONObject);
            try {
                Intrinsics.checkNotNullParameter(sdkInitStatusEnum, "<set-?>");
                c19534111Nw2.LJI = sdkInitStatusEnum;
                C11O3.LIZLLL(c19534111Nw2);
                if (C19533711Ns.LIZ() == 0) {
                    C11MW.LIZ("non-experimental-group");
                    return;
                }
                if (!LIZJ(c19534111Nw2)) {
                    C11MW.LIZ("conditionCheck not pass");
                    return;
                }
                C11O5 c11o5 = c19534111Nw2.LIZLLL;
                if (c11o5 != null && (str = c11o5.LIZ) != null) {
                    this.LIZ.remove(str);
                }
                LIZLLL(c19534111Nw2, 0L);
            } catch (Exception e) {
                e = e;
                c19534111Nw = c19534111Nw2;
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.im.ord6", "realHandleOrderDownload", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("e = ");
                sb2.append(e);
                C11MW.LIZIZ(StringBuilderCache.release(sb2));
                C11O3.LIZJ(1000, c19534111Nw);
                LIZ(c19534111Nw);
                GlobalInfo.getTTMonitor().monitorException(e, "handleOrderDownload exception");
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final void LJFF(C11OY c11oy, C19534111Nw c19534111Nw) throws JSONException {
        JSONObject jSONObject;
        String strOptString;
        if (c19534111Nw.LIZLLL != null) {
            int iLIZJ = C11OQ.LIZJ(c11oy);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doOrderDownloadCheck=");
            sb.append(iLIZJ);
            C11MW.LIZ(StringBuilderCache.release(sb));
            if (iLIZJ != 1) {
                if (iLIZJ != 2) {
                    if (iLIZJ != 6) {
                        C11O3.LIZIZ(1009, c19534111Nw);
                    } else {
                        C11O3.LIZIZ(1011, c19534111Nw);
                    }
                } else {
                    C11O3.LIZIZ(1010, c19534111Nw);
                }
            } else {
                C11O5 c11o5 = c19534111Nw.LIZLLL;
                if (c11o5 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("status", "query_success");
                    C11O3.LIZ(jSONObject2, c19534111Nw);
                    C11OV.LJFF("order_download_by_ws_query_game_info", jSONObject2, null);
                    C11MW.LIZ("realDownload");
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.putOpt("game_id", c11o5.LIZ);
                        jSONObject.putOpt("game_name", c11o5.LIZIZ);
                        jSONObject.putOpt("anchor_id", c11o5.LJ);
                        jSONObject.putOpt("room_id", c11o5.LJFF);
                        jSONObject.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(c11o5.LIZLLL));
                        jSONObject.putOpt("video_id", c11o5.LJI);
                        jSONObject.putOpt("biz_type", Integer.valueOf(c11o5.LJII));
                        jSONObject.putOpt("enter_from", "web_socket_auto_download");
                        jSONObject.putOpt("reserve_id", c11o5.LJIIIZ);
                        jSONObject.putOpt("promote_instance_id", c11o5.LJIIIIZZ);
                        jSONObject.putOpt("reserve_type", Integer.valueOf(c11o5.LJIIJ));
                        jSONObject.putOpt("reserve_version_num", c11o5.LJIIJJI);
                        jSONObject.putOpt(Constants.PACKAGE_NAME, c11o5.LIZ());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.ut.ord14", "grdowstapbws", "java/lang/Exception", ProfileManager.VERSION);
                        C11MW.LIZIZ("e = " + e);
                        jSONObject = new JSONObject();
                    }
                    try {
                        JSONObject jSONObject3 = c11oy.LJII;
                        if (jSONObject3 == null || (strOptString = jSONObject3.optString("pkg_name")) == null) {
                            strOptString = "";
                        }
                        jSONObject.putOpt(Constants.PACKAGE_NAME, strOptString);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.ord.ws.im.ord6", "rea1dow", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("realDownload#putOptKEY_PACKAGE_NAME exception = ");
                        sb2.append(e2);
                        C11MW.LIZIZ(StringBuilderCache.release(sb2));
                    }
                    C11MQ c11mq = new C11MQ(jSONObject);
                    OrderDownloadRealTriggerImpl orderDownloadRealTriggerImpl = (OrderDownloadRealTriggerImpl) this.LIZIZ.getValue();
                    OrderDownloadTriggerFrom orderDownloadTriggerFrom = OrderDownloadTriggerFrom.WEB_SOCKET;
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.putOpt("message_state", Integer.valueOf(c19534111Nw.LJFF));
                    SdkInitStatusEnum sdkInitStatusEnum = c19534111Nw.LJI;
                    if (sdkInitStatusEnum == null) {
                        sdkInitStatusEnum = SdkInitStatusEnum.DEFAULT;
                    }
                    jSONObject4.putOpt("game_wait_sdk_init_status", Integer.valueOf(sdkInitStatusEnum.getV()));
                    orderDownloadRealTriggerImpl.LIZLLL(c11oy, orderDownloadTriggerFrom, c11mq, jSONObject4);
                    ((C11OJ) OrderDownloadByWebSocketManager.LIZIZ.getValue()).LIZJ(c19534111Nw);
                }
                LIZIZ(c19534111Nw);
            }
        }
        LIZIZ(c19534111Nw);
    }
}
