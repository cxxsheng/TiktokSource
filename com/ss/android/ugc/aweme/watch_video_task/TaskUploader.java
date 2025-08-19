package com.ss.android.ugc.aweme.watch_video_task;

import X.C21028085n;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes19.dex */
public final class TaskUploader {
    public static final IUploadApi LIZ;

    public interface IUploadApi {
        @FormUrlEncoded
        @POST
        Observable<C21028085n> uploadTask(@Url String str, @FieldMap Map<String, String> map);
    }

    static {
        IUploadApi iUploadApi;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        IRetrofitFactory iRetrofitFactory = (IRetrofitFactory) ServiceManagerExt.getOrNull(IRetrofitFactory.class);
        if (iRetrofitFactory != null && (iBuilderCreateBuilder = iRetrofitFactory.createBuilder(CommonConstants.LIZIZ)) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null) {
            iUploadApi = (IUploadApi) iRetrofitBuild.create(IUploadApi.class);
        } else {
            iUploadApi = null;
        }
        LIZ = iUploadApi;
    }
}
