package com.bytedance.gamecenter.base.order.ws.impl;

import X.C11MW;
import X.C11ND;
import X.C11O5;
import X.C11OJ;
import X.C19533711Ns;
import X.C19534111Nw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.order.GWaitDownloadSDKInit;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.bytedance.gamecenter.base.order.ws.OrderDownloadByWebSocketManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class WebSocketMessageBackupHandlerImpl implements C11OJ {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(227));

    public final Keva LJFF() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final Map<String, JSONObject> LIZLLL() throws JSONException {
        String str;
        try {
            Map<String, ?> all = LJFF().getAll();
            if (all != null) {
                HashMap map = new HashMap();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.putOpt("message_state", 3);
                    }
                }
                return map;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.im.WebSocketMessageBackupHandlerImpl", "getAllCacheMessageJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            C11MW.LIZIZ("getAllCacheMessageJsonObject exception = " + e);
        }
        return null;
    }

    @Override // X.C11OJ
    public final void LIZJ(C19534111Nw c19534111Nw) {
        String strLJ = LJ(c19534111Nw);
        if (strLJ != null) {
            LJFF().erase(strLJ);
        }
    }

    public static String LJ(C19534111Nw c19534111Nw) {
        C11O5 c11o5 = c19534111Nw.LIZLLL;
        if (c11o5 != null) {
            String str = c11o5.LIZ;
            String str2 = c11o5.LIZJ;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('_');
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            return null;
        }
        return null;
    }

    @Override // X.C11OJ
    public final void LIZ(String userId) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Map<String, JSONObject> mapLIZLLL = LIZLLL();
        if (mapLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始恢复长连接触发静默下载流程 map = ");
            sb.append(mapLIZLLL);
            C11MW.LIZIZ(StringBuilderCache.release(sb));
            for (Map.Entry entry : ((HashMap) mapLIZLLL).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) userId, false, 2, (Object) null)) {
                    OrderDownloadByWebSocketImpl orderDownloadByWebSocketImpl = OrderDownloadByWebSocketManager.LIZ;
                    orderDownloadByWebSocketImpl.getClass();
                    if (C19533711Ns.LJIIJ()) {
                        GWaitDownloadSDKInit.LIZ(new C11ND(orderDownloadByWebSocketImpl, jSONObject));
                    } else {
                        orderDownloadByWebSocketImpl.LJI(jSONObject, SdkInitStatusEnum.DEFAULT);
                    }
                    try {
                        int iOptInt = jSONObject.optInt("message_retry_times");
                        JSONObject jSONObjectLJ = C19533711Ns.LJ();
                        int iOptInt2 = 3;
                        if (jSONObjectLJ != null) {
                            iOptInt2 = jSONObjectLJ.optInt("max_retry_count", 3);
                        }
                        if (iOptInt >= iOptInt2) {
                            C11MW.LIZIZ("checkMaxRetryCount 超出最大重试次数开始移除当前消息 message = " + jSONObject);
                            LJFF().erase(str);
                        } else {
                            jSONObject.putOpt("message_retry_times", Integer.valueOf(iOptInt + 1));
                            LJFF().storeString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.im.WebSocketMessageBackupHandlerImpl", "checkMaxRetryCount", "java/lang/Exception", ProfileManager.VERSION);
                        C11MW.LIZIZ("checkMaxRetryCount exception = " + e);
                    }
                }
            }
        }
    }

    @Override // X.C11OJ
    public final void LIZIZ(C19534111Nw c19534111Nw) throws JSONException {
        JSONObject jSONObject;
        if (c19534111Nw != null) {
            if (c19534111Nw.LJFF == 3) {
                C11MW.LIZIZ("cacheMessage ：have the same cached message");
                return;
            }
            JSONObject jSONObjectLJ = C19533711Ns.LJ();
            int iOptInt = 10;
            if (jSONObjectLJ != null && jSONObjectLJ.optInt("max_cache_count", 10) <= 0) {
                C11MW.LIZIZ("最大消息缓存数小于等于0，不进行缓存");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("触发静默下载过程异常，开始缓存消息 gameWsMessage = ");
            sb.append(c19534111Nw);
            C11MW.LIZIZ(StringBuilderCache.release(sb));
            String strLJ = LJ(c19534111Nw);
            if (strLJ != null && (jSONObject = c19534111Nw.LIZ) != null) {
                jSONObject.putOpt("client_timestamp", Long.valueOf(System.currentTimeMillis()));
                if (!LJFF().contains(strLJ)) {
                    JSONObject jSONObjectLJ2 = C19533711Ns.LJ();
                    if (jSONObjectLJ2 != null) {
                        iOptInt = jSONObjectLJ2.optInt("max_cache_count", 10);
                    }
                    try {
                        Map<String, JSONObject> mapLIZLLL = LIZLLL();
                        if (mapLIZLLL != null) {
                            HashMap map = (HashMap) mapLIZLLL;
                            if (map.size() >= iOptInt) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String str = "";
                                for (Map.Entry entry : map.entrySet()) {
                                    String str2 = (String) entry.getKey();
                                    long jOptLong = ((JSONObject) entry.getValue()).optLong("client_timestamp");
                                    if (jOptLong <= jCurrentTimeMillis) {
                                        str = str2;
                                        jCurrentTimeMillis = jOptLong;
                                    }
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    C11MW.LIZIZ("超出最大缓存消息数，开准备移除消息 key = " + str);
                                    LJFF().erase(str);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ws.im.WebSocketMessageBackupHandlerImpl", "trimToSize", "java/lang/Exception", ProfileManager.VERSION);
                        C11MW.LIZIZ("trimToSize exception = " + e);
                    }
                    LJFF().storeString(strLJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("缓存中已包含相同的key， gameWsMessage = ");
                sb2.append(c19534111Nw);
                C11MW.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
    }
}
