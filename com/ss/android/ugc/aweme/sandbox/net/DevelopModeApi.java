package com.ss.android.ugc.aweme.sandbox.net;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes40.dex */
public final class DevelopModeApi {
    public static final IRetrofit LIZ;
    public static final IRetrofit LIZIZ;

    public interface DevelopModeRealApi {
        @POST("/outer/api/v1/dev_config/bind_debug_device/")
        ListenableFuture<BindAwemeUserResponse> bingDebugAwemeUser(@Body JsonObject jsonObject);

        @POST("/outer/api/v1/sandbox/bindAwemeUser/")
        ListenableFuture<BindAwemeUserResponse> bingSandboxAwemeUser(@Body JsonObject jsonObject);

        @GET("/outer/api/v1/dev_config/debug_device_bind_app_list/")
        ListenableFuture<DevelopAppList> getDevelopAppList();

        @POST("/outer/api/v1/dev_config/unbind_debug_device/")
        ListenableFuture<BindAwemeUserResponse> unbindAwemeUser(@Body JsonObject jsonObject);
    }

    public static class HeaderInterceptor implements Interceptor {
        public HeaderInterceptor() {
        }

        public /* synthetic */ HeaderInterceptor(int i) {
            this();
        }

        public static String LIZ(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (header.getName().equalsIgnoreCase("x-tt-logid")) {
                    return header.getValue();
                }
            }
            return "";
        }

        @Override // com.bytedance.retrofit2.intercept.Interceptor
        public final SsResponse intercept(Interceptor.Chain chain) {
            SsResponse ssResponseProceed = chain.proceed(chain.request());
            if (!Objects.equals(chain.request().getPath(), "/outer/api/v1/dev_config/debug_device_bind_app_list/")) {
                BindAwemeUserResponse bindAwemeUserResponse = (BindAwemeUserResponse) ssResponseProceed.body();
                int code = bindAwemeUserResponse.getCode();
                String msg = bindAwemeUserResponse.getMsg();
                if (code != 0 && code != 10006) {
                    List<Header> listHeaders = ssResponseProceed.headers();
                    String url = chain.request().getUrl();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("develop mode request error, url:");
                    sb.append(url);
                    sb.append(", code:");
                    sb.append(code);
                    sb.append(", msg:");
                    sb.append(msg);
                    sb.append(", logId:");
                    sb.append(LIZ(listHeaders));
                    ALog.e("DevelopModeApi", StringBuilderCache.release(sb));
                }
            } else {
                DevelopAppList developAppList = (DevelopAppList) ssResponseProceed.body();
                int code2 = developAppList.getCode();
                String msg2 = developAppList.getMsg();
                if (code2 != 0) {
                    List<Header> listHeaders2 = ssResponseProceed.headers();
                    String url2 = chain.request().getUrl();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("develop mode request error, url:");
                    sb2.append(url2);
                    sb2.append(", code:");
                    sb2.append(code2);
                    sb2.append(", msg:");
                    sb2.append(msg2);
                    sb2.append(", logId:");
                    sb2.append(LIZ(listHeaders2));
                    ALog.e("DevelopModeApi", StringBuilderCache.release(sb2));
                    return ssResponseProceed;
                }
            }
            return ssResponseProceed;
        }
    }

    static {
        HeaderInterceptor headerInterceptor = new HeaderInterceptor(0);
        LIZ = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ma.zijieapi.com").addInterceptor(headerInterceptor).build();
        LIZIZ = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://microapp.bytedance.com").addInterceptor(headerInterceptor).build();
    }

    public static DevelopAppList LIZJ() {
        try {
            return ((DevelopModeRealApi) LIZ.create(DevelopModeRealApi.class)).getDevelopAppList().get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.ne.dev10", "gdev2appli", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DevelopModeApi", e);
            return null;
        }
    }

    public static BindAwemeUserResponse LIZLLL(String str, boolean z) {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("appid", str);
            jsonObject.addProperty("sandbox", Boolean.valueOf(z));
            return ((DevelopModeRealApi) LIZ.create(DevelopModeRealApi.class)).unbindAwemeUser(jsonObject).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.ne.dev10", "unbawus", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DevelopModeApi", e);
            return null;
        }
    }

    public static BindAwemeUserResponse LIZ(int i, String str, String str2, String str3) {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("did_type", Integer.valueOf(i));
            jsonObject.addProperty("random_key", str);
            jsonObject.addProperty("account_name", str2);
            jsonObject.addProperty("app_name", str3);
            return ((DevelopModeRealApi) LIZ.create(DevelopModeRealApi.class)).bingDebugAwemeUser(jsonObject).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.ne.dev10", "bideawus", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DevelopModeApi", e);
            return null;
        }
    }

    public static BindAwemeUserResponse LIZIZ(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("appid", str);
            jsonObject.addProperty("aweme_uid", str2);
            jsonObject.addProperty("aweme_did", str3);
            jsonObject.addProperty("random_key", str4);
            jsonObject.addProperty("account_name", str5);
            jsonObject.addProperty("app_name", str6);
            return ((DevelopModeRealApi) LIZIZ.create(DevelopModeRealApi.class)).bingSandboxAwemeUser(jsonObject).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.ne.dev10", "bisanawus", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DevelopModeApi", e);
            return null;
        }
    }
}
