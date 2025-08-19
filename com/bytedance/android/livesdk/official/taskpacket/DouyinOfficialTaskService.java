package com.bytedance.android.livesdk.official.taskpacket;

import X.C1941407cH;
import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface DouyinOfficialTaskService {
    @POST
    Observable<C941030aUE<C1941407cH>> queryTaskStatus(@Url String str, @Query("only_task") boolean z, @Query("anchor_id") String str2);
}
