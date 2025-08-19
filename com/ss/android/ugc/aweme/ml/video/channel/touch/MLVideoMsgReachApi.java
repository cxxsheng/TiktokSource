package com.ss.android.ugc.aweme.ml.video.channel.touch;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public final class MLVideoMsgReachApi {
    public static final IMLVideoMsgReachAPI LIZ = (IMLVideoMsgReachAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://api5-normal-lf.amemv.com/").build().create(IMLVideoMsgReachAPI.class);

    public interface IMLVideoMsgReachAPI {
        @POST("/douyin/select/red/point/report/")
        Call<BaseResponse> reportRedPointShow(@Body Map<String, String> map);
    }
}
