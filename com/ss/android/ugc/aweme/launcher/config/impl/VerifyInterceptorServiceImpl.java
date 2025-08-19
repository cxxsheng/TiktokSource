package com.ss.android.ugc.aweme.launcher.config.impl;

import X.C1280940jKT;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.sec.IVerifyInterceptorService;
import java.io.InputStream;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class VerifyInterceptorServiceImpl implements IVerifyInterceptorService {
    public static VerifyInterceptorServiceImpl LIZIZ() {
        return new VerifyInterceptorServiceImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jKT] */
    @Override // com.ss.android.ugc.aweme.sec.IVerifyInterceptorService
    public final C1280940jKT LIZ() {
        return new Interceptor() { // from class: X.0jKT
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                String string;
                boolean z;
                String strHeader;
                String strName;
                Response responseProceed = chain.proceed(chain.request());
                String strHeader2 = responseProceed.header("Content-Type");
                Request request = responseProceed.request();
                String str = "";
                if (request == null || request.url() == null) {
                    string = "";
                } else {
                    string = request.url().toString();
                }
                if (TextUtils.isEmpty(strHeader2)) {
                    return responseProceed;
                }
                if ((!TextUtils.isEmpty(strHeader2) && !strHeader2.contains("json")) || (!TextUtils.isEmpty(string) && (string.contains("/effect/api") || string.contains("/model/api")))) {
                    return responseProceed;
                }
                ResponseBody responseBodyBody = responseProceed.body();
                if (responseBodyBody != null) {
                    BufferedSource bufferedSourceSource = responseProceed.body().source();
                    bufferedSourceSource.request(Long.MAX_VALUE);
                    InputStream inputStream = bufferedSourceSource.buffer().m3607clone().inputStream();
                    String strHeader3 = responseProceed.header("Content-Encoding");
                    if (strHeader3 != null && "gzip".equalsIgnoreCase(strHeader3)) {
                        z = true;
                    } else {
                        Logger.debug();
                        z = false;
                    }
                    try {
                        MediaType mediaTypeContentType = responseBodyBody.contentType();
                        if (mediaTypeContentType != null) {
                            strHeader = mediaTypeContentType.toString();
                        } else {
                            strHeader = responseProceed.header("Content-Type");
                        }
                        if (strHeader != null) {
                            str = strHeader;
                        }
                        boolean zTestIsSSBinary = NetworkUtils.testIsSSBinary(str);
                        String strResponse2String = null;
                        if (responseBodyBody.contentLength() <= 2147483647L) {
                            if (mediaTypeContentType == null || mediaTypeContentType.charset() == null || (strName = mediaTypeContentType.charset().name()) == null) {
                                strName = "UTF-8";
                            }
                            strResponse2String = NetworkUtils.response2String(z, zTestIsSSBinary, 0, inputStream, strName);
                        }
                        NetworkUtils.safeClose(inputStream);
                        if (!TextUtils.isEmpty(strResponse2String)) {
                            try {
                                JSONObject jSONObject = new JSONObject(strResponse2String);
                                C1280950jKU c1280950jKU = new C1280950jKU(chain, responseProceed);
                                if (c1280950jKU.verify(chain.request().url().toString(), jSONObject)) {
                                    return c1280950jKU.getResult();
                                }
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sec2.ver4", "int", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return responseProceed;
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sec2.ver4", "int", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                return responseProceed;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sec2.ver4", "int", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                        return responseProceed;
                    } catch (Throwable th) {
                        NetworkUtils.safeClose(inputStream);
                        throw th;
                    }
                }
                throw new IllegalArgumentException("HTTP body may not be null");
            }
        };
    }
}
