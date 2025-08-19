package com.ss.android.ugc.aweme.im.sdk.chatprofile;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsWordsResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.MemberLimitDataResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface GroupDetailApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<GroupDetailApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(515));
    }

    @GET("/aweme/v1/im/group/settings/entry_limit/")
    Observable<GroupSettingsMenuResponse> getGroupSettingsMenuResponse(@Query("group_id") long j, @Query("group_create_type") int i, @Query("group_type") Integer num);

    @GET("/aweme/v1/im/group/settings/words/")
    Observable<GroupSettingsWordsResponse> getGroupSettingsWordsResponse(@Query("group_id") long j);

    @GET("/aweme/v1/im/group_v2/member_module_info/")
    Observable<MemberLimitDataResponse> getMemberModuleInfo(@Query("group_type") String str);
}
