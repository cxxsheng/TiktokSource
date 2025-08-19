package com.ss.android.ugc.aweme.profile.api;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public final class EnterpriseModuleDetailApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v1/saiyan/profile/module/detail/")
        Task<EnterpriseModuleDetailInfo> fetchInfo(@Query("module_type") int i);
    }

    public static final class EnterpriseModuleDetailInfo implements Serializable {

        @SerializedName("module_map")
        public Map<String, ModuleDetailInfo> moduleMap;

        public final Map<String, ModuleDetailInfo> getModuleMap() {
            return this.moduleMap;
        }

        public final void setModuleMap(Map<String, ModuleDetailInfo> map) {
            this.moduleMap = map;
        }
    }

    public static final class ModuleDetailInfo implements Serializable {

        @SerializedName("audit_status")
        public final int auditStatus;

        public final int getAuditStatus() {
            return this.auditStatus;
        }
    }

    @JvmStatic
    public static final Task LIZ() {
        return LIZ.fetchInfo(6);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
