package com.ss.android.ugc.aweme.listen.v2.api;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public interface ListenAwemePlayRecordApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ListenAwemePlayRecordApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(609));
    }

    @POST("/aweme/v1/listen/video/progress/update/")
    @Priority(3)
    Single<Object> recordVideoPlayAtScene(@Query("aweme_id") String str, @Query(Scene.SCENE_SERVICE) String str2, @Query("progress") int i);
}
