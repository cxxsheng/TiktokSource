package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import X.C1723230upq;
import X.C1747120vSN;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface EnterpriseChatReportClickApi {
    public static final C1747120vSN LIZ = C1747120vSN.LIZ;

    @GET("/aweme/v1/saiyan/im/report/click/")
    Observable<C1723230upq> getClickResponse(@Query("report_type") Integer num);
}
