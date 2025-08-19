package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.struct;

import X.C898510Z6o;
import bolts.Task;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Priority;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes20.dex */
public interface RealApi {
    @FormUrlEncoded
    @POST("{param}")
    @Priority(3)
    Task<C898510Z6o> buildTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map);
}
