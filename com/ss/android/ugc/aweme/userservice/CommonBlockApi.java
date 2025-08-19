package com.ss.android.ugc.aweme.userservice;

import X.C19339210eZ;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public final class CommonBlockApi {
    public static final BlockService LIZ = (BlockService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(BlockService.class);

    public interface BlockService {
        @FormUrlEncoded
        @POST("/aweme/v1/user/block/")
        Call<BlockUserResponse> block(@Field("user_id") String str, @Field("sec_user_id") String str2, @Field("block_type") int i, @Field("source") int i2, @Field(MiPushMessage.KEY_EXTRA) String str3);
    }

    public static BlockUserResponse LIZ(C19339210eZ c19339210eZ) {
        return LIZ.block(c19339210eZ.LIZ, c19339210eZ.LIZIZ, c19339210eZ.LIZJ, c19339210eZ.LIZLLL, c19339210eZ.LJFF).execute().body();
    }
}
