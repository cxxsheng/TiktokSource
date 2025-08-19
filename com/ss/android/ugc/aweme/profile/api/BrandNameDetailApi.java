package com.ss.android.ugc.aweme.profile.api;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class BrandNameDetailApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v1/saiyan/profile/brand_name/detail/")
        Task<BrandNameDetailResponse> fetchInfo(@Query("status") Integer num);
    }

    public static final class BrandNameConfig implements Serializable {

        @SerializedName("brand_name")
        public final String brandName;

        @SerializedName("status")
        public final Integer status;

        public final String getBrandName() {
            return this.brandName;
        }

        public final Integer getStatus() {
            return this.status;
        }
    }

    public static final class BrandNameDetailResponse implements Serializable {

        @SerializedName("brand_name_list")
        public final List<BrandNameConfig> brandNameList;

        @SerializedName("status_code")
        public final Integer statusCode;

        @SerializedName("status_msg")
        public final String statusMsg;

        public final List<BrandNameConfig> getBrandNameList() {
            return this.brandNameList;
        }

        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }
    }

    @JvmStatic
    public static final Task<BrandNameDetailResponse> LIZ() {
        return LIZ.fetchInfo(1);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
