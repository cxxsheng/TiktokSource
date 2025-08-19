package com.bytedance.ies.logic.model.common;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NaviEffectNetworkerImpl implements IEffectNetWorker {

    /* loaded from: classes3.dex */
    public interface EffectNetworkAPI {
        @GET
        @Streaming
        Call<TypedInput> doGet(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) LinkedHashMap<String, String> linkedHashMap);

        @POST
        @Streaming
        Call<TypedInput> doPost(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @Body Map<String, ? extends Object> map);
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
    public final InputStream execute(EffectRequest effectRequest) {
        InputStream inputStreamLIZ = null;
        if (effectRequest == null) {
            return null;
        }
        try {
            inputStreamLIZ = LIZ(effectRequest);
            return inputStreamLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.com.nav3", "exe", "java/lang/Exception", ProfileManager.VERSION);
            return inputStreamLIZ;
        }
    }

    public static InputStream LIZ(EffectRequest effectRequest) {
        SsResponse<TypedInput> ssResponseExecute;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        InputStream inputStreamIn = null;
        try {
            Pair<String, String> url = UrlUtils.parseUrl(effectRequest.getUrl(), linkedHashMap);
            String str = (String) url.first;
            String str2 = (String) url.second;
            boolean zIsUseCommonParams = effectRequest.isUseCommonParams();
            RetrofitUtils.getSsRetrofit(str);
            Intrinsics.checkNotNull(str);
            EffectNetworkAPI effectNetworkAPI = (EffectNetworkAPI) CreativeNetworkFactory.LIZ(str, EffectNetworkAPI.class, 1012, null);
            if (zIsUseCommonParams) {
                linkedHashMap.put("game_version", "1.0");
            }
            if (Intrinsics.areEqual("POST", effectRequest.getHttpMethod())) {
                Call<TypedInput> callDoPost = effectNetworkAPI.doPost(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, effectRequest.getParams());
                Intrinsics.checkNotNull(callDoPost);
                ssResponseExecute = callDoPost.execute();
            } else {
                Call<TypedInput> callDoGet = effectNetworkAPI.doGet(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap);
                Intrinsics.checkNotNull(callDoGet);
                ssResponseExecute = callDoGet.execute();
            }
            Intrinsics.checkNotNull(ssResponseExecute);
            if (ssResponseExecute.isSuccessful()) {
                inputStreamIn = ssResponseExecute.body().in();
                effectRequest.setContentLength(ssResponseExecute.body().length());
                return inputStreamIn;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.com.nav3", "re", "java/io/IOException", ProfileManager.VERSION);
            effectRequest.setErrorMsg(e.getMessage());
            return inputStreamIn;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.log1.mo.com.nav3", "re", "java/lang/Exception", ProfileManager.VERSION);
            effectRequest.setErrorMsg(e2.getMessage());
        }
        return inputStreamIn;
    }
}
