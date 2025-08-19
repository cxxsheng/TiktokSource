package com.ss.android.ugc.aweme.shootguide;

import X.C0O58;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;

/* loaded from: classes22.dex */
public final class AwemePermissionCheck {
    public static final IAwemePermissionCheck LIZ = (IAwemePermissionCheck) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IAwemePermissionCheck.class);

    public interface IAwemePermissionCheck {
        @GET("/aweme/v1/permission/check/")
        Call<C0O58> checkIsAllow(@Query("aweme_id") String str, @Query("check_type") int i);
    }
}
