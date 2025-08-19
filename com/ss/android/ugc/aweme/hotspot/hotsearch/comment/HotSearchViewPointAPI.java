package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowListStruct;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public interface HotSearchViewPointAPI {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<HotSearchViewPointAPI> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(459));
    }

    @FormUrlEncoded
    @POST
    Object getHotViewPointApi(@Url String str, @FieldMap(encode = true) Map<String, String> map, @Field("cursor") long j, @Field(Scene.SCENE_SERVICE) String str2, @Field("entrance") String str3, Continuation<? super HotFlowListStruct> continuation);
}
