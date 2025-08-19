package com.ss.android.ugc.aweme.app.api;

import X.C1221040hlr;
import X.C1292890jdk;
import X.C1292900jdl;
import X.C1A6Y;
import X.C2376871HuM;
import X.C535690Ksu;
import X.InterfaceC535700Ksv;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.exceptions.local.EmptyResponseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class Api {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static NetApi LIZLLL;
    public static CachePolicy LJ;

    public interface NetApi {
        @GET
        ListenableFuture<String> doGet(@MaxLength int i, @Url String str, @HeaderList List<Header> list);

        @GET
        ListenableFuture<String> doGet(@Url String str, @HeaderList List<Header> list);

        @GET
        ListenableFuture<String> doPreloadGet(@Url String str, @HeaderList List<Header> list, @ExtraInfo Object obj);
    }

    static {
        String str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
        LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("/aweme/v1/upload/image/");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("/aweme/v1/upload/image/");
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("/aweme/v1/weibo/bind/");
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append("/aweme/v1/friend/register/notice/");
        StringBuilderCache.release(sb5);
        LJ = null;
    }

    public static boolean LJI(JSONObject jSONObject) {
        if (jSONObject.has("statusCode") && jSONObject.optInt("statusCode") == 0) {
            return true;
        }
        if (jSONObject.has("status_code") && jSONObject.optInt("status_code") == 0) {
            return true;
        }
        if (jSONObject.has("message") && TextUtils.equals("success", jSONObject.optString("message"))) {
            return true;
        }
        return false;
    }

    public static boolean LJII(String str) {
        try {
            if (!new URL(str).getPath().startsWith("/aweme/v1/aweme/post/")) {
                if (!new URL(str).getPath().startsWith("/aweme/v1/private/aweme/")) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.Api", "needBigResponse", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void LIZ(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (!StringUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            if (!LJI(jSONObject)) {
                if (jSONObject.has("message") && TextUtils.equals(jSONObject.optString("message"), "error") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                    ApiServerException apiServerException = new ApiServerException(jSONObjectOptJSONObject.optInt("error_code"));
                    apiServerException.setErrorMsg(jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC, ""));
                    apiServerException.setResponse(str);
                    apiServerException.setUrl(str2);
                    throw apiServerException;
                }
                ApiServerException apiServerException2 = new ApiServerException(jSONObject.optInt("status_code"));
                apiServerException2.setErrorMsg(jSONObject.optString("message", ""));
                apiServerException2.setErrorMsg(jSONObject.optString("status_msg", ""));
                apiServerException2.setPrompt(jSONObject.optString("prompts", ""));
                apiServerException2.setResponse(str);
                apiServerException2.setUrl(str2);
                apiServerException2.setBlockCode(jSONObject.optInt("block_code"));
                throw apiServerException2;
            }
            return;
        }
        throw new EmptyResponseException();
    }

    public static void LIZIZ(String str, String str2, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (!StringUtils.isEmpty(str)) {
            if (!LJI(jSONObject)) {
                if (jSONObject.has("message") && TextUtils.equals(jSONObject.optString("message"), "error") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                    ApiServerException apiServerException = new ApiServerException(jSONObjectOptJSONObject.optInt("error_code"));
                    apiServerException.setErrorMsg(jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC, ""));
                    apiServerException.setResponse(str);
                    apiServerException.setUrl(str2);
                    throw apiServerException;
                }
                ApiServerException apiServerException2 = new ApiServerException(jSONObject.optInt("status_code"));
                apiServerException2.setErrorMsg(jSONObject.optString("message", ""));
                apiServerException2.setErrorMsg(jSONObject.optString("status_msg", ""));
                apiServerException2.setPrompt(jSONObject.optString("prompts", ""));
                apiServerException2.setResponse(str);
                apiServerException2.setUrl(str2);
                apiServerException2.setBlockCode(jSONObject.optInt("block_code"));
                throw apiServerException2;
            }
            return;
        }
        throw new EmptyResponseException();
    }

    public static Object LJ(String str, Class cls, String str2, C1292900jdl c1292900jdl) {
        if (String.class.equals(cls)) {
            return LIZJ(str, C535690Ksu.LIZ, str2, c1292900jdl, null);
        }
        return LIZJ(str, new C1221040hlr(cls, 0), str2, c1292900jdl, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0251, code lost:
    
        if (r7 != 0) goto L134;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T LJIIIIZZ(java.lang.String r16, X.InterfaceC535700Ksv<T> r17, java.lang.String r18, java.lang.String r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.api.Api.LJIIIIZZ(java.lang.String, X.0Ksv, java.lang.String, java.lang.String):java.lang.Object");
    }

    public static Object LIZLLL(String str, Class cls, String str2, C1292900jdl c1292900jdl, String str3) {
        if (String.class.equals(cls)) {
            return LIZJ(str, C535690Ksu.LIZ, str2, c1292900jdl, str3);
        }
        return LIZJ(str, new C1221040hlr(cls), str2, c1292900jdl, str3);
    }

    public static Object LIZJ(String str, InterfaceC535700Ksv interfaceC535700Ksv, String str2, C1292900jdl c1292900jdl, String str3) throws Throwable {
        String str4;
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) || (!TextUtils.isEmpty(str) && str.contains("/aweme/v1/feed/?type=0"))) {
            if (LIZLLL == null) {
                LIZLLL = (NetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NetApi.class);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) c1292900jdl.a;
            for (C1A6Y c1a6y : (C1A6Y[]) arrayList2.toArray(new C1A6Y[arrayList2.size()])) {
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
            try {
                if (TextUtils.isEmpty(str3)) {
                    if (LJII(str)) {
                        str4 = LIZLLL.doGet(1073741824, str, arrayList).get();
                    } else {
                        str4 = LIZLLL.doGet(str, arrayList).get();
                    }
                } else {
                    if (LJ == null) {
                        CachePolicy cachePolicy = new CachePolicy();
                        LJ = cachePolicy;
                        cachePolicy.LIZLLL = "profile_preload";
                        cachePolicy.LIZIZ = 100000;
                        cachePolicy.LIZ = 6;
                    }
                    C1292890jdk c1292890jdk = new C1292890jdk();
                    c1292890jdk.LIZ(CachePolicy.class, LJ);
                    str4 = LIZLLL.doPreloadGet(str, arrayList, c1292890jdk).get();
                }
                return LJIIIIZZ(str4, interfaceC535700Ksv, str2, str);
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.Api", "exeg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw e.getCause();
            }
        }
        boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(ActivityStack.getMainActivity());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appNetworkAvailable: false,mainActNetworkAvailable: ");
        sb.append(zIsNetworkAvailable);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public static <T> T LJFF(String str, int i, String str2, Class<T> cls, String str3, List<C2376871HuM> list) throws IOException {
        if (String.class.equals(cls)) {
            C535690Ksu c535690Ksu = C535690Ksu.LIZ;
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                return (T) LJIIIIZZ(NetworkUtils.postFile(i, str, "file", str2), c535690Ksu, str3, str);
            }
            throw new IOException();
        }
        C1221040hlr c1221040hlr = new C1221040hlr(cls);
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return (T) LJIIIIZZ(NetworkUtils.postFile(i, str, "file", str2, list), c1221040hlr, str3, str);
        }
        throw new IOException();
    }
}
