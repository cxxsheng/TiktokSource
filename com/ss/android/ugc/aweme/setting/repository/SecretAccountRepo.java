package com.ss.android.ugc.aweme.setting.repository;

import X.C411550FyA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface SecretAccountRepo {
    public static final C411550FyA LIZ = C411550FyA.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<SecretAccountRepoBaseResponse> setItem(@Field("field") String str, @Field("value") int i);

    public static final class SecretAccountRepoBaseResponse extends BaseResponse {

        @SerializedName("not_mate_can_see")
        public Integer notMateCanSee = 0;

        public final Integer getNotMateCanSee() {
            return this.notMateCanSee;
        }

        public final void setNotMateCanSee(Integer num) {
            this.notMateCanSee = num;
        }
    }
}
