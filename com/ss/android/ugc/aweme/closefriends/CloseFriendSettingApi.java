package com.ss.android.ugc.aweme.closefriends;

import X.C412180FzB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface CloseFriendSettingApi {
    public static final C412180FzB LIZ = C412180FzB.LIZ;

    @GET("/aweme/v1/cf/feed/get/settings/")
    Object getSettings(@Query("field") String str, Continuation<? super GetSettingResponse> continuation);

    /* loaded from: classes45.dex */
    public static final class GetSettingResponse extends BaseResponse {

        @SerializedName("data")
        public final long a;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GetSettingResponse) {
                return CheckNpe.checkEqual(((GetSettingResponse) obj).getObjects(), getObjects());
            }
            return false;
        }

        public final Object[] getObjects() {
            return new Object[]{Long.valueOf(this.a)};
        }

        public final int hashCode() {
            return Objects.hash(getObjects());
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            return CheckNpe.toStringFormat("CloseFriendSettingApi$GetSettingResponse:%s", getObjects());
        }

        public final long LJJLIIIJLJLI() {
            return this.a;
        }

        public GetSettingResponse(long j) {
            this.a = j;
        }
    }
}
