package com.ss.android.ugc.aweme.poi.share.business;

import X.C103F;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes33.dex */
public final class CouponShareInfoModel {
    public final RealApi LIZ;

    public interface RealApi {
        public static final C103F LIZ = C103F.LIZ;

        @GET("/data/v1/life/marketing/play/share/get")
        Observable<CouponShareInfo> getSharePlayInfo(@QueryMap Map<String, Object> map);
    }

    public CouponShareInfoModel() {
        RealApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (RealApi) objCreate;
    }

    /* loaded from: classes.dex */
    public static final class CouponShareInfo extends BaseResponse {

        @SerializedName("template_url")
        public final String a;

        @SerializedName("raw_data")
        public final String b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CouponShareInfo) {
                return CheckNpe.checkEqual(((CouponShareInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public final Object[] getObjects() {
            return new Object[]{this.a, this.b};
        }

        public final int hashCode() {
            return Objects.hash(getObjects());
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            return CheckNpe.toStringFormat("CouponShareInfoModel$CouponShareInfo:%s,%s", getObjects());
        }

        public CouponShareInfo(String templateUrl, String rawData) {
            Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            this.a = templateUrl;
            this.b = rawData;
        }
    }
}
