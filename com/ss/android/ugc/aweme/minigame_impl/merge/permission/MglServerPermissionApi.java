package com.ss.android.ugc.aweme.minigame_impl.merge.permission;

import X.C2236801CZv;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes44.dex */
public interface MglServerPermissionApi {
    public static final C2236801CZv LIZ = C2236801CZv.LIZ;

    @POST("/mgplatform/api/apps/scope/get_user_scope_auth_record")
    Observable<MglServerPermissionResp<MglServerPermissionModel>> queryMglServerPermissions(@Body QueryServerPermissionsInfo queryServerPermissionsInfo);

    @POST("/mgplatform/api/apps/scope/save_user_scope_auth_record")
    Observable<MglServerPermissionResp<Object>> saveMglServerPermissions(@Body SaveServerPermissionsInfo saveServerPermissionsInfo);
}
