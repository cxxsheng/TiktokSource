package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.discount;

import bolts.Task;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface MallDiscountsApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<MallDiscountsApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(460));
    }

    @GET("/aweme/v1/search/middle_page_banners/")
    Task<String> getMallDiscounts(@Query("location_permission") boolean z, @Query("enter_from") String str);
}
