package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface IMMsgPublishApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IMMsgPublishApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(330));
    }

    @GET("/aweme/v1/im/group/validate_info")
    Observable<GroupValidateInfoResponse> getGroupValidateInfo(@Query("group_id") Long l, @Query(Scene.SCENE_SERVICE) Integer num, @Query("biz_ext") String str);
}
