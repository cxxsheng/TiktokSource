package com.bytedance.ug.sdk.luckydog.api.network;

import X.C151N;
import X.C151U;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionCompatibleHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogCookieInterceptor implements Interceptor {
    public final JSONObject LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", LuckyDogUtils.getLuckyDogSdkVersionName());
            jSONObject.put("api_version", LuckyDogUtils.getLuckyDogApiVersionName());
            NetworkManager.getInstance().getClass();
            C151U c151u = C151N.LIZ;
            jSONObject.put("static_settings_version", C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC));
            NetworkManager.getInstance().getClass();
            jSONObject.put("dynamic_settings_version", C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC));
            NetworkManager.getInstance().getClass();
            jSONObject.put("polling_settings_version", C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.POLL));
            jSONObject.put("act_base", TokenUnionCompatibleHelper.getInstance().getActBase());
            jSONObject.put("act_data", TokenUnionCompatibleHelper.getInstance().getActData());
            jSONObject.put("act_token", TokenUnionCompatibleHelper.getInstance().getActToken());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.n.LuckyDogCookieInterceptor", "getCommonJson", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogCookieInterceptor", "getCommonJson meet throwable, throwable is " + th);
            return jSONObject;
        }
    }

    public static String LIZJ(List<Header> list) {
        for (Header header : list) {
            if (header != null && "Content-Encoding".equalsIgnoreCase(header.getName())) {
                return header.getValue();
            }
        }
        return "";
    }

    public static void LIZ(Uri.Builder builder) {
        if (builder == null) {
            return;
        }
        Set<String> queryParameterNames = builder.build().getQueryParameterNames();
        NetworkManager.getInstance().getClass();
        LuckyDogLogger.i("NetworkManager", "getCommonParams called");
        HashMap map = new HashMap();
        NetworkManager.LIZ(map);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!queryParameterNames.contains(str) && !TextUtils.isEmpty(str2)) {
                builder.appendQueryParameter(str, str2);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:100|101|(2:103|132)(2:104|(18:376|106|372|107|354|108|370|109|364|110|(10:356|111|(3:113|352|114)(1:426)|116|404|218|(2:417|220)|(2:340|224)|(2:360|228)|(2:409|232))|115|389|134|385|135|381|(3:348|137|(11:342|139|(9:144|(3:334|146|(0))|160|378|161|374|162|(1:166)|167)(1:143)|419|148|378|161|374|162|(2:164|166)|167)(7:160|378|161|374|162|(0)|167))(0))(4:394|128|(2:400|130)|131))|133|389|134|385|135|381|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:342|139|(9:144|(3:334|146|(0))|160|378|161|374|162|(1:166)|167)(1:143)|419|148|378|161|374|162|(2:164|166)|167) */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x031d, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0320, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x032d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.ug.sd.luc.api.n.LuckyDogCookieInterceptor", "int", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.w("LuckyDogCookieInterceptor", r1.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0381, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0384, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0387, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x025d A[Catch: all -> 0x038a, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x038a, blocks: (B:79:0x01e6, B:81:0x01f9, B:88:0x0216, B:100:0x025d, B:103:0x0263, B:104:0x0270, B:92:0x022e, B:95:0x0238), top: B:393:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x033f A[Catch: all -> 0x0381, TRY_LEAVE, TryCatch #25 {all -> 0x0381, blocks: (B:159:0x032d, B:160:0x033f, B:148:0x0317), top: B:381:0x02ea, inners: #36, #47 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x035b A[Catch: all -> 0x037b, TryCatch #22 {all -> 0x037b, blocks: (B:162:0x0348, B:164:0x035b, B:166:0x036b, B:167:0x036f), top: B:374:0x0348 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0522 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x03f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x046f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x02ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0486 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x03c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0409 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x05b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x049d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0395 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0458 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e A[Catch: all -> 0x0425, TRY_ENTER, TryCatch #4 {all -> 0x0425, blocks: (B:86:0x020e, B:90:0x021e, B:93:0x0232, B:97:0x023e), top: B:338:0x020e }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022e A[Catch: all -> 0x038a, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x038a, blocks: (B:79:0x01e6, B:81:0x01f9, B:88:0x0216, B:100:0x025d, B:103:0x0263, B:104:0x0270, B:92:0x022e, B:95:0x0238), top: B:393:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023e A[Catch: all -> 0x0425, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0425, blocks: (B:86:0x020e, B:90:0x021e, B:93:0x0232, B:97:0x023e), top: B:338:0x020e }] */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r34) throws java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.network.LuckyDogCookieInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
