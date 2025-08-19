package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import X.C1723220upp;
import X.C1723230upq;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface EnterpriseChatConfigApi {
    public static final C1723220upp LIZ = C1723220upp.LIZ;

    @GET("/aweme/v1/saiyan/im/conversation/config/")
    Observable<C1723230upq> getGuidResponse(@Query("conversation_short_id") Long l, @Query("is_first_chat") Boolean bool, @Query("last_reception_time") Long l2, @Query("keywords") String str);
}
