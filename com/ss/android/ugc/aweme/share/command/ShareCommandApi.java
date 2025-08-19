package com.ss.android.ugc.aweme.share.command;

import com.ss.android.ugc.aweme.feed.share.command.Command;
import io.reactivex.Maybe;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface ShareCommandApi {
    @POST("/aweme/v2/platform/share/command/gen/")
    Maybe<Command> getCommand(@Query("schema") String str, @Query("share_scene") String str2, @Query("schema_type") int i, @Query("object_id") String str3, @Query("copy_type") String str4, @Query("extra_params") String str5, @Query("activity_info") String str6);

    @FormUrlEncoded
    @POST("/aweme/v2/platform/share/command/gen/")
    Maybe<Command> getCommandWithField(@Field("schema") String str, @Field("share_scene") String str2, @Field("schema_type") int i, @Field("object_id") String str3, @Field("copy_type") String str4, @Field("extra_params") String str5, @Field("activity_info") String str6);
}
