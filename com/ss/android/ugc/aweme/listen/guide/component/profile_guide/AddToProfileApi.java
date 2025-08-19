package com.ss.android.ugc.aweme.listen.guide.component.profile_guide;

import X.C1488405lP;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Single;
import java.util.Objects;

/* loaded from: classes23.dex */
public interface AddToProfileApi {
    public static final C1488405lP LIZ = C1488405lP.LIZ;

    @POST("/aweme/v2/content/consume/listen/profile/entry/update/")
    Single<BaseResponse> addEntry(@Query("status") int i);

    @GET("/aweme/v2/content/consume/listen/")
    Single<Response> getHasUserOpenConsumeListenEntry();

    public static final class Response extends BaseResponse {

        @SerializedName("is_profile_entry_active")
        public final int a;

        @SerializedName("is_profile_entry_added")
        public final int b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Response) {
                return CheckNpe.checkEqual(((Response) obj).getObjects(), getObjects());
            }
            return false;
        }

        public final Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)};
        }

        public final int hashCode() {
            return Objects.hash(getObjects());
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            return CheckNpe.toStringFormat("AddToProfileApi$Response:%s,%s", getObjects());
        }

        public final int LJJLIIIJLJLI() {
            return this.b;
        }

        public Response() {
            this(0, 0);
        }

        public Response(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }
}
