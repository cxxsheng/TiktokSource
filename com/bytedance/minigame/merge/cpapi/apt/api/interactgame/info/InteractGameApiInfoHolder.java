package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;

/* loaded from: classes43.dex */
public final class InteractGameApiInfoHolder {
    public static final ApiInfoEntity AdTrackUrlsApiInfo;
    public static final ApiInfoEntity AddHostEventListenerApiInfo;
    public static final ApiInfoEntity CallContainerApiInfo;
    public static final ApiInfoEntity CallHostMethodApiInfo;
    public static final ApiInfoEntity CallHostMethodSyncApiInfo;
    public static final ApiInfoEntity CheckSessionApiInfo;
    public static final ApiInfoEntity CloudDownloadFileApiInfo;
    public static final ApiInfoEntity CloudUploadFileApiInfo;
    public static final ApiInfoEntity CreateCloudSocketTaskSyncApiInfo;
    public static final ApiInfoEntity CreateInnerGatewayRequestApiInfo;
    public static final ApiInfoEntity GetAppbrandSettingsSyncApiInfo;
    public static final ApiInfoEntity GetUserInfoApiInfo;
    public static final ApiInfoEntity GetUserProfileApiInfo;
    public static final ApiInfoEntity GetUserTotalInfoApiInfo;
    public static final ApiInfoEntity LoginApiInfo;
    public static final ApiInfoEntity OperateCloudSocketTaskApiInfo;
    public static final ApiInfoEntity SendAdLogApiInfo;
    public static final ApiInfoEntity SendLogV3ApiInfo;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        LoginApiInfo = new ApiInfoEntity("login", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        CheckSessionApiInfo = new ApiInfoEntity("checkSession", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        GetUserInfoApiInfo = new ApiInfoEntity("getUserInfo", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, new LoginStatusInfoEntity(true, true));
        GetUserProfileApiInfo = new ApiInfoEntity("getUserProfile", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, new LoginStatusInfoEntity(true, true));
        GetUserTotalInfoApiInfo = new ApiInfoEntity("getUserTotalInfo", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, new LoginStatusInfoEntity(true, true));
        CallContainerApiInfo = new ApiInfoEntity("callContainer", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        CreateCloudSocketTaskSyncApiInfo = new ApiInfoEntity("createCloudSocketTaskSync", SyncSampleEntry.TYPE, permissionInfoEntity, new ForeBackStrategyInfoEntity(true, false), new LoginStatusInfoEntity(true, true));
        OperateCloudSocketTaskApiInfo = new ApiInfoEntity("operateCloudSocketTask", "pool", permissionInfoEntity, new ForeBackStrategyInfoEntity(false, true), loginStatusInfoEntity);
        CloudUploadFileApiInfo = new ApiInfoEntity("cloudUploadFile", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, new LoginStatusInfoEntity(true, true));
        CloudDownloadFileApiInfo = new ApiInfoEntity("cloudDownloadFile", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, new LoginStatusInfoEntity(true, true));
        CreateInnerGatewayRequestApiInfo = new ApiInfoEntity("createInnerGatewayRequest", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        SendLogV3ApiInfo = new ApiInfoEntity("sendLogV3", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        SendAdLogApiInfo = new ApiInfoEntity("sendAdLog", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        AdTrackUrlsApiInfo = new ApiInfoEntity("adTrackUrls", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        GetAppbrandSettingsSyncApiInfo = new ApiInfoEntity("getAppbrandSettingsSync", SyncSampleEntry.TYPE, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        CallHostMethodSyncApiInfo = new ApiInfoEntity("callHostMethodSync", SyncSampleEntry.TYPE, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        CallHostMethodApiInfo = new ApiInfoEntity("callHostMethod", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        AddHostEventListenerApiInfo = new ApiInfoEntity("addHostEventListener", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
