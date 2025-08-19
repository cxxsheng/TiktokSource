package com.ss.android.ugc.aweme.sidebar.component.collect.api;

import X.C1302030jsU;
import com.ss.android.ugc.aweme.sidebar.component.collect.model.CollectVideoDetailDataBean;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface SideBarCollectDataApi {
    public static final C1302030jsU LIZ = C1302030jsU.LIZ;

    @GET("/aweme/v1/aweme/listcollection/")
    Object getCollectAwemeData(@Query("cursor") long j, @Query("user_id") String str, @Query("count") int i, @Query("source") String str2, Continuation<? super CollectVideoDetailDataBean> continuation);

    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Object getCollectAwemeData$default(SideBarCollectDataApi sideBarCollectDataApi, long j, String str, int i, String str2, Continuation continuation, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    str2 = "homepage_collection";
                }
                return sideBarCollectDataApi.getCollectAwemeData(j, str, i, str2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCollectAwemeData");
        }
    }
}
