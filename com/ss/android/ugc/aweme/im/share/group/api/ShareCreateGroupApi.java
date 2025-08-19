package com.ss.android.ugc.aweme.im.share.group.api;

import X.C529230KiU;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import kotlin.coroutines.Continuation;

/* loaded from: classes5.dex */
public interface ShareCreateGroupApi {
    @POST("/aweme/v1/im/group/name_icon/gen/")
    Object fetchShareCreateGroupInfo(@Body C529230KiU c529230KiU, Continuation<? super GenGroupNameAndIconResponse> continuation);
}
