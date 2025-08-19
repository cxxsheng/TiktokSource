package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.api;

import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface CreatorFansGroupApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CreatorFansGroupApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(471));
    }

    @GET("im/group/list/self/")
    ListenableFuture<SelfFansGroupResponse> getSelfFansGroup(@Query("cursor") Long l, @Query("source") String str, @Query("fans_number") Integer num, @Query("optional_group_types") String str2, @Query("entry_conv_id") String str3, @Query(Scene.SCENE_SERVICE) Integer num2);
}
