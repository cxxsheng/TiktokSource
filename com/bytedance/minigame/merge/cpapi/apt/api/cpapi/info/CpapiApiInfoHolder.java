package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;

/* loaded from: classes47.dex */
public final class CpapiApiInfoHolder {
    public static final ApiInfoEntity ChooseAddressApiInfo;
    public static final ApiInfoEntity GetHostInfoSyncApiInfo;
    public static final ApiInfoEntity GetLaunchOptionsSyncApiInfo;
    public static final ApiInfoEntity GetSystemInfoApiInfo;
    public static final ApiInfoEntity GetSystemInfoSyncApiInfo;
    public static final ApiInfoEntity HideToastApiInfo;
    public static final ApiInfoEntity MakePhoneCallApiInfo;
    public static final ApiInfoEntity OpenInnerSchemaApiInfo;
    public static final ApiInfoEntity OpenLocationApiInfo;
    public static final ApiInfoEntity OpenSchemaApiInfo;
    public static final ApiInfoEntity ShowActionSheetApiInfo;
    public static final ApiInfoEntity ShowModalApiInfo;
    public static final ApiInfoEntity ShowToastApiInfo;

    static {
        PermissionInfoEntity permissionInfoEntity = new PermissionInfoEntity(new int[]{12}, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, null);
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        OpenLocationApiInfo = new ApiInfoEntity("openLocation", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        PermissionInfoEntity permissionInfoEntity2 = PermissionInfoEntity.DEFAULT;
        MakePhoneCallApiInfo = new ApiInfoEntity("makePhoneCall", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        GetLaunchOptionsSyncApiInfo = new ApiInfoEntity("getLaunchOptionsSync", SyncSampleEntry.TYPE, permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        ShowToastApiInfo = new ApiInfoEntity("showToast", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        HideToastApiInfo = new ApiInfoEntity("hideToast", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        ShowModalApiInfo = new ApiInfoEntity("showModal", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        ShowActionSheetApiInfo = new ApiInfoEntity("showActionSheet", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        GetHostInfoSyncApiInfo = new ApiInfoEntity("getHostInfoSync", SyncSampleEntry.TYPE, permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        GetSystemInfoSyncApiInfo = new ApiInfoEntity("getSystemInfoSync", SyncSampleEntry.TYPE, permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        GetSystemInfoApiInfo = new ApiInfoEntity("getSystemInfo", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        OpenSchemaApiInfo = new ApiInfoEntity("openSchema", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        OpenInnerSchemaApiInfo = new ApiInfoEntity("openInnerSchema", "pool", permissionInfoEntity2, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        ChooseAddressApiInfo = new ApiInfoEntity("chooseAddress", "pool", new PermissionInfoEntity(new int[]{15}, null, null), foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
