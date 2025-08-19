package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowListStruct;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.SortType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface HotSearchCommentListAPI {
    public static final Companion LIZ = Companion.LIZ;

    @GET
    Object getHotVideoCommentListApi(@Url String str, @QueryMap(encode = true) Map<String, String> map, @Query("cursor") long j, @Query("sort_type") int i, Continuation<? super HotFlowListStruct> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<HotSearchCommentListAPI> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(458));

        public static Object LIZ(String str, Map map, long j, int i, ContinuationImpl continuationImpl) {
            Object objClone;
            HashMap map2;
            HashMap map3 = null;
            if ((map instanceof HashMap) && (map2 = (HashMap) map) != null) {
                objClone = map2.clone();
            } else {
                objClone = null;
            }
            if (objClone instanceof HashMap) {
                map3 = (HashMap) objClone;
            }
            if (i == SortType.REALTIME.ordinal() && map3 != null) {
                map3.remove("insert_ids");
            }
            HotSearchCommentListAPI value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value.getHotVideoCommentListApi(str, map3, j, i, continuationImpl);
        }
    }
}
