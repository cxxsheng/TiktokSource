package com.ss.android.ugc.aweme.im.group.impl.business.create.api;

import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.ActiveGroupInfoModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface CreateGroupApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("im/group_v2/group/self/active")
    Observable<ActiveGroupInfoModel> getActiveAndInactiveGroups();

    @GET("im/group_v2/action/check")
    Observable<GroupActionCheckResponse> getGroupActionCheck(@Query("action_check_type") Integer num, @Query("action_check_source") Integer num2, @Query("group_type") Integer num3, @Query("conversation_short_id") String str, @Query("new_owner_uid") String str2, @Query("biz_ext_json") String str3);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CreateGroupApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(205));

        public static CreateGroupApi LIZ() {
            CreateGroupApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
