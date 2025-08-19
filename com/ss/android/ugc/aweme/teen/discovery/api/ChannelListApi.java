package com.ss.android.ugc.aweme.teen.discovery.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.discovery.model.ChannelListResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class ChannelListApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(572));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(573));

    public interface IChannelListApi {
        @GET("/aweme/v2/minor/album/channel/list/")
        Observable<ChannelListResponse> getChannelListV2(@Query("age") int i);
    }
}
