package com.ss.android.ugc.flow.impl.auth;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.flow.api.ab.FlowSamplingReportEventConfig;
import com.ss.android.ugc.flow.api.auth.BizResponse;
import com.ss.android.ugc.flow.api.auth.FlowAuthData;
import com.ss.android.ugc.flow.impl.net.IAwemeHttpConnection;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Charsets;
import kotlinx.coroutines.CompletableDeferred;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FlowAwemeAuthHelper {
    public static volatile CompletableDeferred<Boolean> LIZIZ;
    public static volatile Pair<String, BizResponse> LJ;
    public static final FlowAwemeAuthHelper LIZ = new FlowAwemeAuthHelper();
    public static volatile ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();
    public static volatile ConcurrentHashMap<String, FlowAuthData> LIZLLL = new ConcurrentHashMap<>();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(712));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(713));
    public static final int LJII = Random.Default.nextInt(1, 101);
    public static final Keva LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flow_auth_test", 1);

    public static boolean LIZLLL() {
        FlowAuthData flowAuthDataLIZIZ;
        if (AccountProxyService.userService().isLogin() && (flowAuthDataLIZIZ = LIZIZ()) != null && flowAuthDataLIZIZ.isValid()) {
            return true;
        }
        return false;
    }

    public static FlowAuthData LIZIZ() {
        Object objCreateFailure;
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (!Intrinsics.areEqual(LIZJ.get(curSecUserId), Boolean.TRUE) && !LIZLLL.containsKey(curSecUserId)) {
            String string = LJIIIIZZ.getString(curSecUserId, "{}");
            try {
                LIZ.getClass();
                objCreateFailure = (FlowAuthData) ((Gson) LJFF.getValue()).fromJson(string, FlowAuthData.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.flo.im.aut.FlowAwemeAuthHelper", "getAuthData", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Long authExpireTs = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            FlowAuthData flowAuthData = (FlowAuthData) objCreateFailure;
            if (flowAuthData != null) {
                LIZLLL.put(curSecUserId, flowAuthData);
            } else {
                flowAuthData = null;
            }
            LIZJ.put(curSecUserId, Boolean.TRUE);
            StringBuilder sb = new StringBuilder("getAuthData from cache: curSecUserId = ");
            sb.append(curSecUserId);
            sb.append(", restored authExpireTs = ");
            if (flowAuthData != null) {
                authExpireTs = flowAuthData.getAuthExpireTs();
            }
            sb.append(authExpireTs);
            ALog.i("FlowAwemeAuthHelper", sb.toString());
            ALog.d("FlowAwemeAuthHelper", "getAuthData from cache: cached = " + string + ", restored = " + flowAuthData);
        }
        return LIZLLL.get(curSecUserId);
    }

    public static void LIZJ() {
        BizResponse bizResponse;
        Lazy lazy = AwemeLaunchHelper.LIZ;
        ALog.i("AwemeLaunchHelper", "[requestLaunchInfo] start");
        try {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("req_biz_id", "Basic");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            TypedByteArray typedByteArray = new TypedByteArray("application/json", bytes, new String[0]);
            IAwemeHttpConnection.LIZ.getClass();
            SsResponse<String> ssResponseExecute = ((CommonApi) RetrofitUtils.createSsRetrofit("https://api-normal.doubao.com", CollectionsKt__CollectionsJVMKt.listOf(IAwemeHttpConnection.LIZIZ), null).create(CommonApi.class)).doPost("/alice/user/launch", null, typedByteArray, map, null).execute();
            Object value = AwemeLaunchHelper.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Object objFromJson = ((Gson) value).fromJson(ssResponseExecute.body(), BizResponse.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            bizResponse = (BizResponse) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.flo.im.aut.AwemeLaunchHelper", "preRequestLaunchInfo", "java/lang/Throwable", ProfileManager.VERSION);
            bizResponse = new BizResponse(-1L, "", "", "");
        }
        ALog.i("AwemeLaunchHelper", "[requestLaunchInfo] end");
        long code = bizResponse.getCode();
        String msg = bizResponse.getMsg();
        String payload = bizResponse.getPayload();
        String data = bizResponse.getData();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[handleUpdateMainBotConversationId] code = ");
        sb.append(code);
        sb.append(", msg = ");
        sb.append(msg);
        sb.append(", playLoad = ");
        sb.append(payload);
        sb.append(" data = ");
        sb.append(data);
        ALog.i("FlowAwemeAuthHelper", StringBuilderCache.release(sb));
        if (bizResponse.isSuccess()) {
            LJ = new Pair<>(AccountProxyService.userService().getCurSecUserId(), bizResponse);
        }
    }

    public static void LJFF(int i, String str) {
        Lazy lazy = LJI;
        if (((FlowSamplingReportEventConfig) lazy.getValue()).getEnableCloseFrequentlyReportEvent() && ((FlowSamplingReportEventConfig) lazy.getValue()).getCloseReportEvents().contains("flow_silent_auth_result")) {
            return;
        }
        if (((FlowSamplingReportEventConfig) lazy.getValue()).getEnableSamplingReport() && LJII > ((FlowSamplingReportEventConfig) lazy.getValue()).getPresetSamplingRate() && ((FlowSamplingReportEventConfig) lazy.getValue()).getPresetSamplingEvents().contains("flow_silent_auth_result")) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("auth_status", i);
        bundle.putString("auth_result", str);
        bundle.putString("auth_scene", "pre_silent_auth");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flow_silent_auth_result", bundle, "com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper", "com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper", "mobSilentAuthResult", "(ILjava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c A[PHI: r0
      0x011c: PHI (r0v26 java.lang.String) = (r0v20 java.lang.String), (r0v27 java.lang.String) binds: [B:52:0x00fb, B:44:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.flow.api.auth.FlowAuthData r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper.LIZ(com.ss.android.ugc.flow.api.auth.FlowAuthData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(com.ss.android.ugc.flow.api.auth.FlowAuthData r16, boolean r17, kotlin.coroutines.Continuation<? super java.lang.Boolean> r18) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper.LJ(com.ss.android.ugc.flow.api.auth.FlowAuthData, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(com.ss.android.ugc.flow.api.auth.FlowAuthData r11, boolean r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper.LJI(com.ss.android.ugc.flow.api.auth.FlowAuthData, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
