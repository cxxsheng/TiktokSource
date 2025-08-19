package com.bytedance.minigame.merge.cpapi.apt.api.miniapp.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;

/* loaded from: classes47.dex */
public final class MiniappApiInfoHolder {
    public static final ApiInfoEntity InsertHTMLWebViewApiInfo;
    public static final ApiInfoEntity InsertVideoPlayerApiInfo;
    public static final ApiInfoEntity OperateVideoContextApiInfo;
    public static final ApiInfoEntity RemoveHTMLWebViewApiInfo;
    public static final ApiInfoEntity RemoveVideoPlayerApiInfo;
    public static final ApiInfoEntity SetSwipeBackModeApiInfo;
    public static final ApiInfoEntity UpdateHTMLWebViewApiInfo;
    public static final ApiInfoEntity UpdateVideoPlayerApiInfo;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        SetSwipeBackModeApiInfo = new ApiInfoEntity("setSwipeBackMode", SyncSampleEntry.TYPE, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        InsertVideoPlayerApiInfo = new ApiInfoEntity("insertVideoPlayer", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        UpdateVideoPlayerApiInfo = new ApiInfoEntity("updateVideoPlayer", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        OperateVideoContextApiInfo = new ApiInfoEntity("operateVideoContext", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        RemoveVideoPlayerApiInfo = new ApiInfoEntity("removeVideoPlayer", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        InsertHTMLWebViewApiInfo = new ApiInfoEntity("insertHTMLWebView", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        UpdateHTMLWebViewApiInfo = new ApiInfoEntity("updateHTMLWebView", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        RemoveHTMLWebViewApiInfo = new ApiInfoEntity("removeHTMLWebView", "pool", permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
