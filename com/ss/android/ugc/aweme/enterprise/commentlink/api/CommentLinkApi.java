package com.ss.android.ugc.aweme.enterprise.commentlink.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.enterprise.commentlink.model.InvitedGroupInfo;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public interface CommentLinkApi {
    @GET("/aweme/v1/saiyan/im/video/tool/group/invite/")
    Deferred<InvitedGroupInfo> getInvitedGroupInfoAsync(@Query("tool_id") String str);
}
