package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import X.C378380Ell;
import X.C438001gN;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;
import kotlinx.coroutines.Deferred;
import retrofit2.http.QueryMap;

/* loaded from: classes54.dex */
public interface FrequentlyVisitedApi {
    public static final C378380Ell LIZ = C378380Ell.LIZ;

    @POST("/aweme/v1/view/user/visited/item/list/")
    Deferred<C438001gN> fetchAsync(@QueryMap Map<String, String> map);
}
