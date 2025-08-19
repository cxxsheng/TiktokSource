package com.ss.android.ugc.aweme.im.compatible;

import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FansPromptResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes6.dex */
public interface CommonCreatorFansGroupApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CommonCreatorFansGroupApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(266));
    }

    @FormUrlEncoded
    @POST("im/group/prompt_create")
    Observable<FansPromptResponse> promptCreateGroup(@Field("prompt_owner_sec_id") String str, @Field("source") Integer num);
}
