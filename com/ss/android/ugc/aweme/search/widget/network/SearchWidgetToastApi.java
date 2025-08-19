package com.ss.android.ugc.aweme.search.widget.network;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.discover.model.suggest.SearchWidgetToastRecordResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public interface SearchWidgetToastApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SearchWidgetToastApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(436));
    }

    @GET("aweme/v1/search/widget_toast_record/")
    Task<SearchWidgetToastRecordResponse> recordWidgetToast(@Query("keys") String str, @Query("action_type") int i);
}
