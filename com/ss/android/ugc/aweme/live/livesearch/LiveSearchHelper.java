package com.ss.android.ugc.aweme.live.livesearch;

import X.C407690Frw;
import X.InterfaceC20531815Fp;
import Y.AFunctionS474S0100000_42;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.live.livesearch.model.SearchUserResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveSearchHelper implements InterfaceC20531815Fp {
    public final String LIZ;
    public final ILiveSearchApi LIZIZ;

    public LiveSearchHelper() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSearchHelper[");
        sb.append(hashCode());
        sb.append(']');
        this.LIZ = StringBuilderCache.release(sb);
        if (this.LIZIZ == null) {
            this.LIZIZ = (ILiveSearchApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ILiveSearchApi.class);
        }
    }

    public static ImageModel LIZIZ(UrlModel urlModel) {
        ImageModel imageModel = new ImageModel();
        List<String> urlList = urlModel.getUrlList();
        Intrinsics.checkNotNull(urlList);
        imageModel.setUrls(urlList);
        Integer height = urlModel.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        imageModel.height = height.intValue();
        Integer width = urlModel.getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        imageModel.width = width.intValue();
        imageModel.setUri(urlModel.getUri());
        return imageModel;
    }

    public final Observable<C407690Frw> LIZ(long j, String str, int i, int i2, int i3, int i4, String str2) {
        Observable<SearchUserResponse> observableSearchUserList;
        ILiveSearchApi iLiveSearchApi = this.LIZIZ;
        if (iLiveSearchApi != null && (observableSearchUserList = iLiveSearchApi.searchUserList(j, str, i, i2, i3, i4, str2)) != null) {
            return observableSearchUserList.map(new AFunctionS474S0100000_42(new ALambdaS932S0100000_48(this, 257), 25));
        }
        return null;
    }
}
