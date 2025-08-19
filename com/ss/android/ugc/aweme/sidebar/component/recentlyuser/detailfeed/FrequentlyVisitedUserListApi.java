package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import X.C378390Elm;
import X.C438201gP;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface FrequentlyVisitedUserListApi {
    public static final C378390Elm LIZ = C378390Elm.LIZ;

    @POST("/aweme/v1/view/user/visited/list/")
    Observable<C438201gP> fetch(@Query("cursor") String str, @Query("count") int i, @Query("freq_visit_uid_list") List<String> list);
}
