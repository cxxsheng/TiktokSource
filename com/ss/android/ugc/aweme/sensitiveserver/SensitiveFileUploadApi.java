package com.ss.android.ugc.aweme.sensitiveserver;

import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class SensitiveFileUploadApi {
    public static final SensitiveFileService LIZ;

    /* loaded from: classes3.dex */
    public interface SensitiveFileService {
        @Multipart
        @POST("/pssresource/external/upload")
        Task<String> uploadSensitiveFile(@Part("file") TypedFile typedFile, @Part(Constants.APP_ID) Integer num, @Part("channel_key") TypedString typedString, @Part("ftype") Integer num2);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (SensitiveFileService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(SensitiveFileService.class);
    }
}
