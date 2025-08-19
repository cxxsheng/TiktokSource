package com.ss.android.ugc.aweme.profile.api;

import X.C19452910wu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes33.dex */
public interface ProfileLikePrivacyConfigApi {
    public static final C19452910wu LIZ = C19452910wu.LIZ;

    @GET("/aweme/v1/familiar/favorite/config/")
    Observable<ProfileLikePrivacyConfig> getProfileLikePrivacyConfig();

    public static final class ProfileLikePrivacyConfig extends BaseResponse {

        @SerializedName("is_show_panel")
        public boolean a;

        public final boolean LJJLIIIJLJLI() {
            return this.a;
        }
    }
}
