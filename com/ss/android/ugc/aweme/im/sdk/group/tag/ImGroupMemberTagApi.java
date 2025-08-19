package com.ss.android.ugc.aweme.im.sdk.group.tag;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetTagApplicationListResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupMemberTagGetResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupMemberTagScanResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface ImGroupMemberTagApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ImGroupMemberTagApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(648));
    }

    @GET("/aweme/v1/im/group_v2/tag/get")
    Observable<GroupMemberTagGetResponse> fetchGroupMemberTagGet(@Query("conv_short_id") long j, @Query("sec_uids") String str, @Query("choose") String str2, @Query("need_tag_item") boolean z);

    @GET("/aweme/v1/im/group_v2/tag/scan")
    Observable<GroupMemberTagScanResponse> fetchGroupMemberTagScan(@Query("conv_short_id") long j, @Query("cursor") long j2, @Query("limit") long j3, @Query("choose") String str);

    @GET("/aweme/v1/im/group_v2/tag/application/list")
    Observable<GetTagApplicationListResponse> getGroupTagApplicationList(@Query("conv_short_id") long j);
}
