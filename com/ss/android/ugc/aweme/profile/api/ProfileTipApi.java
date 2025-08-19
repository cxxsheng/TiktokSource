package com.ss.android.ugc.aweme.profile.api;

import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface ProfileTipApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ProfileTipApi> LIZIZ = FeedDescExternalKt.LIZLLL(AFLambdaS336S0000000_38.get$arr$(505));
    }

    @FormUrlEncoded
    @POST("/aweme/v1/profile/tips/")
    Single<ProfileTipsResponse> getProfileTips(@Field("get_task_list") String str);
}
