package com.ss.android.ugc.aweme.profile.api;

import X.C2009307nE;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public final class EnterpriseVerifyInfoApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v1/saiyan/user/cert/info/")
        Task<EnterpriseVerifyInfo> fetchInfo();

        @POST("/aweme/v1/user/cert/update/")
        Task<UpdateEnterpriseInfoResponse> updateInfo(@Body C2009307nE c2009307nE);
    }

    public static final class EnterpriseVerifyInfo implements Serializable {

        @SerializedName("review_info")
        public EnterpriseVerifyReviewInfo reviewInfo;

        @SerializedName("status_code")
        public int statusCode;

        @SerializedName("status_msg")
        public String statusMsg;

        public final EnterpriseVerifyReviewInfo getReviewInfo() {
            return this.reviewInfo;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public final void setReviewInfo(EnterpriseVerifyReviewInfo enterpriseVerifyReviewInfo) {
            this.reviewInfo = enterpriseVerifyReviewInfo;
        }

        public final void setStatusCode(int i) {
            this.statusCode = i;
        }

        public final void setStatusMsg(String str) {
            this.statusMsg = str;
        }
    }

    public static final class EnterpriseVerifyReviewInfo implements Serializable {

        @SerializedName("can_update_now")
        public final boolean canUpdateNow;

        @SerializedName("forbid_update_reason")
        public final String forbidUpdateReason;

        @SerializedName("status")
        public final int reviewStatus;

        public final boolean getCanUpdateNow() {
            return this.canUpdateNow;
        }

        public final String getForbidUpdateReason() {
            return this.forbidUpdateReason;
        }

        public final int getReviewStatus() {
            return this.reviewStatus;
        }
    }

    public static final class UpdateEnterpriseInfoResponse implements Serializable {

        @SerializedName("status_code")
        public int statusCode;

        @SerializedName("status_msg")
        public String statusMsg;

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public final void setStatusCode(int i) {
            this.statusCode = i;
        }

        public final void setStatusMsg(String str) {
            this.statusMsg = str;
        }
    }

    @JvmStatic
    public static final Task<EnterpriseVerifyInfo> LIZ() {
        return LIZ.fetchInfo();
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.07nE] */
    @JvmStatic
    public static final Task<UpdateEnterpriseInfoResponse> LIZIZ(final String str, final List<String> list) {
        return LIZ.updateInfo(new Object(str, list) { // from class: X.07nE

            @SerializedName("want_cert_name")
            public final String LIZ;

            @SerializedName("supplementary_img_uri_list")
            public final List<String> LIZIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2009307nE)) {
                    return false;
                }
                C2009307nE c2009307nE = (C2009307nE) obj;
                return Intrinsics.areEqual(this.LIZ, c2009307nE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2009307nE.LIZIZ);
            }

            public final int hashCode() {
                String str2 = this.LIZ;
                int iHashCode = (str2 == null ? 0 : str2.hashCode()) * 31;
                List<String> list2 = this.LIZIZ;
                return iHashCode + (list2 != null ? list2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UpdateEnterpriseVerifyInfo(verifyInfo=");
                sb.append(this.LIZ);
                sb.append(", imageUris=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = str;
                this.LIZIZ = list;
            }
        });
    }
}
