package com.bytedance.ies.ugc.aweme.book.book.share;

import X.C107B;
import X.C192270103t;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes33.dex */
public interface BookShareApi {
    public static final C107B LIZ = C107B.LIZ;

    @GET("aweme/v1/book/bullet/msg/")
    Observable<C192270103t> fetchBookImShare(@Query("book_id") String str);
}
