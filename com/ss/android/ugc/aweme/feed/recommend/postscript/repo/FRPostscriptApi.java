package com.ss.android.ugc.aweme.feed.recommend.postscript.repo;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.constants.CommonConstants;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public final class FRPostscriptApi implements IFRPostscriptApi {
    public static final FRPostscriptApi LIZIZ = new FRPostscriptApi();
    public final /* synthetic */ IFRPostscriptApi LIZ = (IFRPostscriptApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IFRPostscriptApi.class);

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.repo.IFRPostscriptApi
    @FormUrlEncoded
    @POST("/aweme/v1/familiar/recommend/postscript/delete/")
    public Object deleteSuspend(@FieldMap Map<String, String> map, Continuation<? super FRPostscriptDeleteResponse> continuation) {
        return this.LIZ.deleteSuspend(map, continuation);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.repo.IFRPostscriptApi
    @FormUrlEncoded
    @POST("/aweme/v1/familiar/recommend/postscript/submit/")
    public Object submitSuspend(@FieldMap Map<String, String> map, Continuation<? super FRPostscriptSubmitResponse> continuation) {
        return this.LIZ.submitSuspend(map, continuation);
    }
}
