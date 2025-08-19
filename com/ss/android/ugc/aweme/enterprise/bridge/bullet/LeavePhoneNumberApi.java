package com.ss.android.ugc.aweme.enterprise.bridge.bullet;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class LeavePhoneNumberApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/saiyan/im/fancy/card/action/")
        Task<LeavePhoneNumberResponse> leavePhoneNumber(@FieldMap Map<String, String> map);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
