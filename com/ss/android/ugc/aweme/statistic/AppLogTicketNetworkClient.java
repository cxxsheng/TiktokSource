package com.ss.android.ugc.aweme.statistic;

import X.C0HNE;
import X.C0HNG;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.http.legacy.client.HttpResponseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class AppLogTicketNetworkClient implements C0HNG {
    public volatile AppLogGetApi LIZ;
    public volatile AppLogPostApi LIZIZ;

    public interface AppLogGetApi {
        @GET
        Call<String> getResponse(@Url String str);

        @GET
        Call<String> getResponse(@Url String str, @HeaderList List<Header> list);
    }

    public interface AppLogPostApi {
        @POST
        Call<String> doPost(@Url String str, @Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);

        @FormUrlEncoded
        @POST
        Call<String> getResponse(@Url String str, @HeaderList List<Header> list, @FieldMap Map<String, String> map, @MaxLength int i);

        @FormUrlEncoded
        @POST
        Call<String> getResponse(@Url String str, @FieldMap Map<String, String> map, @MaxLength int i);

        @FormUrlEncoded
        @POST
        Call<String> getResponse(@Url String str, @Body byte[] bArr, @FieldMap Map<String, String> map, @MaxLength int i);

        @POST
        Call<TypedInput> postDataStream(@MaxLength int i, @Url String str, @Body TypedOutput typedOutput, @HeaderList List<Header> list, @AddCommonParam boolean z);
    }

    public final AppLogPostApi LIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (AppLogPostApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(AppLogPostApi.class);
        }
        return this.LIZIZ;
    }

    public static List<Pair<String, String>> LIZIZ(List<Header> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (Header header : list) {
                arrayList.add(new Pair(header.getName(), header.getValue()));
            }
        }
        return arrayList;
    }

    @Override // X.C0HNG
    public final C0HNE get(String str, Map<String, String> map) throws CommonHttpException {
        if (str == null) {
            return null;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = (AppLogGetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(AppLogGetApi.class);
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
            if (arrayList.isEmpty()) {
                SsResponse<String> ssResponseExecute = this.LIZ.getResponse(str).execute();
                return new C0HNE(ssResponseExecute.code(), str, ssResponseExecute.body(), LIZIZ(ssResponseExecute.headers()));
            }
            SsResponse<String> ssResponseExecute2 = this.LIZ.getResponse(str, arrayList).execute();
            return new C0HNE(ssResponseExecute2.code(), str, ssResponseExecute2.body(), LIZIZ(ssResponseExecute2.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.app6", "g", "java/lang/Exception", ProfileManager.VERSION);
            if (e.getCause() instanceof HttpResponseException) {
                throw new CommonHttpException(((HttpResponseException) e.getCause()).getStatusCode(), e.getMessage());
            }
            throw new CommonHttpException(0, e.getMessage());
        }
    }

    @Override // X.C0HNG
    public final C0HNE post(String str, Map map, byte[] bArr) throws CommonHttpException {
        NetworkUtils.filterUrl(str);
        if (str == null) {
            return null;
        }
        try {
            HashMap map2 = (HashMap) map;
            String str2 = (String) map2.get("Content-Encoding");
            String str3 = (String) map2.get("Content-Type");
            ArrayList arrayList = new ArrayList();
            if (str2 != null) {
                arrayList.add(new Header("Content-Encoding", str2));
            }
            if (str3 != null && str3.length() > 0) {
                arrayList.add(new Header("Content-Type", str3));
            }
            for (Map.Entry entry : map2.entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
            SsResponse<String> ssResponseExecute = LIZ().doPost(str, new TypedByteArray(str3, bArr, new String[0]), 204800, arrayList).execute();
            return new C0HNE(ssResponseExecute.code(), str, ssResponseExecute.body(), LIZIZ(ssResponseExecute.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.app6", "po", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("bdticket# ", e);
            if (!(e.getCause() instanceof HttpResponseException)) {
                if (e.getCause() instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) e.getCause();
                    throw new CommonHttpException(cronetIOException.getStatusCode(), cronetIOException.getMessage());
                }
                throw new CommonHttpException(0, e.getMessage());
            }
            throw new CommonHttpException(((HttpResponseException) e.getCause()).getStatusCode(), e.getMessage());
        }
    }
}
