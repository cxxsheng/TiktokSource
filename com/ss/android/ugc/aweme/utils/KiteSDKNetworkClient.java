package com.ss.android.ugc.aweme.utils;

import X.C0HO1;
import X.InterfaceC444220HNh;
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
import com.ss.android.constants.CommonConstants;
import com.ss.android.http.legacy.client.HttpResponseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class KiteSDKNetworkClient implements InterfaceC444220HNh {
    public KitePostApi LIZ;
    public KiteGetApi LIZIZ;

    public interface KiteGetApi {
        @GET
        Call<String> getResponse(@Url String str);

        @GET
        Call<String> getResponse(@Url String str, @HeaderList List<Header> list);
    }

    public interface KitePostApi {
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

    public final KitePostApi LIZ() {
        if (this.LIZ == null) {
            this.LIZ = (KitePostApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(KitePostApi.class);
        }
        return this.LIZ;
    }

    public static Map<String, String> LIZIZ(List<Header> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (Header header : list) {
                map.put(header.getName(), header.getValue());
            }
        }
        return map;
    }

    @Override // X.InterfaceC444220HNh
    public final C0HO1 get(String str, Map<String, String> map) throws CommonHttpException {
        if (str == null) {
            return null;
        }
        try {
            if (this.LIZIZ == null) {
                this.LIZIZ = (KiteGetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(KiteGetApi.class);
            }
            if (map != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                if (!arrayList.isEmpty()) {
                    SsResponse<String> ssResponseExecute = this.LIZIZ.getResponse(str, arrayList).execute();
                    return new C0HO1(ssResponseExecute.code(), str, ssResponseExecute.body(), LIZIZ(ssResponseExecute.headers()));
                }
            }
            SsResponse<String> ssResponseExecute2 = this.LIZIZ.getResponse(str).execute();
            return new C0HO1(ssResponseExecute2.code(), str, ssResponseExecute2.body(), LIZIZ(ssResponseExecute2.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.KiteSDKNetworkClient", "g", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("[kite] ", e);
            if (e.getCause() instanceof HttpResponseException) {
                throw new CommonHttpException(((HttpResponseException) e.getCause()).getStatusCode(), e.getMessage());
            }
            throw new CommonHttpException(0, e.getMessage());
        }
    }

    @Override // X.InterfaceC444220HNh
    public final C0HO1 post(String str, Map<String, String> map, byte[] bArr) throws CommonHttpException {
        com.ss.android.common.util.NetworkUtils.filterUrl(str);
        if (str == null) {
            return null;
        }
        try {
            if (map != null) {
                String str2 = map.get("Content-Encoding");
                String str3 = map.get("Content-Type");
                ArrayList arrayList = new ArrayList();
                if (str2 != null) {
                    arrayList.add(new Header("Content-Encoding", str2));
                }
                if (str3 != null && !str3.isEmpty()) {
                    arrayList.add(new Header("Content-Type", str3));
                }
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                SsResponse<String> ssResponseExecute = LIZ().doPost(str, new TypedByteArray(str3, bArr, new String[0]), 204800, arrayList).execute();
                return new C0HO1(ssResponseExecute.code(), str, ssResponseExecute.body(), LIZIZ(ssResponseExecute.headers()));
            }
            SsResponse<String> ssResponseExecute2 = LIZ().doPost(str, new TypedByteArray(null, bArr, new String[0]), 204800, null).execute();
            return new C0HO1(ssResponseExecute2.code(), str, ssResponseExecute2.body(), LIZIZ(ssResponseExecute2.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.KiteSDKNetworkClient", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("[kite] ", e);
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
