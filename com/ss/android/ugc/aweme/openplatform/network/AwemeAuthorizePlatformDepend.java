package com.ss.android.ugc.aweme.openplatform.network;

import X.C1221250hmC;
import X.InterfaceC2214851Bfc;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AwemeAuthorizePlatformDepend implements InterfaceC2214851Bfc {
    public final AuthorizeApi LIZ = (AuthorizeApi) OpenPlatformApi.LIZIZ.create(AuthorizeApi.class);
    public final ExecutorService LIZIZ = ThreadPoolHelper.getIOExecutor();

    public interface AuthorizeApi {
        @GET
        ListenableFuture<String> doGet(@Url String str);

        @FormUrlEncoded
        @POST
        ListenableFuture<String> doPost(@Url String str, @FieldMap Map<String, String> map);
    }

    @Override // X.InterfaceC2214851Bfc
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2214851Bfc
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2214851Bfc
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2214851Bfc
    public final boolean LJ() {
        return NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext());
    }

    public AwemeAuthorizePlatformDepend(C1221250hmC c1221250hmC) {
        new WeakReference(c1221250hmC);
    }

    @Override // X.InterfaceC2214851Bfc
    public final String executeGet(String str) throws ExecutionException, InterruptedException {
        String str2 = this.LIZ.doGet(str).get();
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        return str2;
    }

    @Override // X.InterfaceC2214851Bfc
    public void onLogEvent(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.openplatform.network.AwemeAuthorizePlatformDepend", "com.ss.android.ugc.aweme.openplatform.network.AwemeAuthorizePlatformDepend", "onLogEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // X.InterfaceC2214851Bfc
    public final String LIZ(String str, Map<String, String> map) throws ExecutionException, InterruptedException {
        String str2 = this.LIZ.doPost(str, map).get();
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        return str2;
    }
}
