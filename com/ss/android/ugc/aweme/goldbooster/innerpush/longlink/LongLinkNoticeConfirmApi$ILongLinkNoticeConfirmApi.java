package com.ss.android.ugc.aweme.goldbooster.innerpush.longlink;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes.dex */
public interface LongLinkNoticeConfirmApi$ILongLinkNoticeConfirmApi {
    @POST("/luckycat/aweme/v1/notice_msg/confirm")
    Observable<Object> noticeConfirm(@QueryMap Map<String, String> map);
}
