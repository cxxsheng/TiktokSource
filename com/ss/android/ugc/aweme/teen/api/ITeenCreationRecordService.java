package com.ss.android.ugc.aweme.teen.api;

import android.content.Context;
import com.bytedance.router.interceptor.IInterceptor;

/* loaded from: classes22.dex */
public interface ITeenCreationRecordService {
    void checkAndJumpToRecord(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    IInterceptor getVideoRecordInterceptor();

    boolean worksBeenPublished();
}
