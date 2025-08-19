package com.ss.android.ugc.incentive_publish.share.command;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import io.reactivex.Maybe;

/* loaded from: classes19.dex */
public interface ShareGenerateCommandApi {
    @POST("/aweme/v2/platform/share/command/gen/")
    Maybe<Command> getCommand(@Query("schema") String str, @Query("schema_type") int i, @Query("object_id") String str2, @Query("extra_params") String str3);
}
