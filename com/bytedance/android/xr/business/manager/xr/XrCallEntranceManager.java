package com.bytedance.android.xr.business.manager.xr;

import X.AbstractC1816710xGc;
import X.C1822560xQ3;
import X.InterfaceC1815200xEB;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.xr.XrCallEntranceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.GetUserSettingRequest;
import com.bytedance.android.xr.xrsdk_api.model.GetUserSettingResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrCallEntranceManager {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, JSONObject> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(98));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(97));

    public static String LIZIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callEntrance_");
        sb.append(XrUserManager.LIZJ());
        sb.append('_');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public static JSONObject LIZJ(String str) {
        JSONObject jSONObject;
        String string;
        ConcurrentHashMap<String, JSONObject> concurrentHashMap = LIZIZ;
        JSONObject jSONObject2 = concurrentHashMap.get(str);
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        InterfaceC1815200xEB interfaceC1815200xEB = (InterfaceC1815200xEB) LIZJ.getValue();
        String str2 = "";
        if (interfaceC1815200xEB != null && (string = interfaceC1815200xEB.getString(str, "")) != null) {
            str2 = string;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallEntranceCache, kevValue = ");
        sb.append(str2);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", StringBuilderCache.release(sb), null, 4);
        if (str2.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(str2);
        }
        concurrentHashMap.put(str, jSONObject);
        return jSONObject;
    }

    public static void LIZ(final String str, final long j, long j2, Long l) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUpdateCache, inUpdateRequest = ");
        sb.append(LIZ);
        sb.append(", lastTime = ");
        sb.append(j2);
        sb.append(", cacheValidTime = ");
        Lazy lazy = LIZLLL;
        sb.append(((Number) lazy.getValue()).longValue());
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", StringBuilderCache.release(sb), null, 4);
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        if ((1 <= jCurrentTimeMillis && jCurrentTimeMillis < ((Number) lazy.getValue()).longValue()) || LIZ) {
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", "checkUpdateCache, in time, return", null, 4);
            return;
        }
        LIZ = true;
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        GetUserSettingRequest getUserSettingRequest = new GetUserSettingRequest(j, l);
        AbstractC1816710xGc<ResultData<GetUserSettingResponse>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<GetUserSettingResponse>>() { // from class: X.0xEi
            @Override // X.AbstractC1816710xGc
            public final C1816720xGd LIZ() {
                return new C1816720xGd("check_call_entrance", null, jCurrentTimeMillis2, null, null, null, "caller", str, 58);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkUpdateCache, onError = ");
                sb2.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger2, "XrCallEntranceManager", StringBuilderCache.release(sb2), null, 4);
                XrCallEntranceManager.LIZ = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:49:0x00f9 A[Catch: JSONException -> 0x010e, TryCatch #0 {JSONException -> 0x010e, blocks: (B:49:0x00f9, B:51:0x0104, B:47:0x00f2), top: B:56:0x00f2 }] */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0104 A[Catch: JSONException -> 0x010e, TRY_LEAVE, TryCatch #0 {JSONException -> 0x010e, blocks: (B:49:0x00f9, B:51:0x0104, B:47:0x00f2), top: B:56:0x00f2 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.Object r10, java.util.List r11) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815530xEi.onSuccess(java.lang.Object, java.util.List):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false, false, 7);
            }
        };
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrCallEntranceManager", "checkUpdateCache, request ing ...", null, 4);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", "checkCallEntrance", null, 4);
        Lazy lazy2 = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "im/voip/user_settings/v1/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), getUserSettingRequest, abstractC1816710xGc, new TypeToken<ResultData<GetUserSettingResponse>>() { // from class: X.0xEa
        }.getType(), false, 192);
    }
}
