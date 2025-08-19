package com.bytedance.bdp.appbase.core;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;

/* loaded from: classes4.dex */
public interface IAppInfo {
    String getAppId();

    String getAppName();

    int getAuthPass();

    String getBdpLog();

    String getEntranceForm();

    String getExtJson();

    String getExtraJson();

    String getGameEngineType();

    String getIcon();

    String getIndustry();

    int getIsOpenLocation();

    String getIsOuter();

    String getLaunchFrom();

    String getLaunchType();

    String getLoadingBg();

    String getLocation();

    MetaInfo getMetaInfo();

    String getPrivacyPolicyUrl();

    String getScene();

    SchemaInfo getSchemeInfo();

    int getShareLevel();

    String getShareTicket();

    String getSubScene();

    String getTechType();

    String getToken();

    String getTtId();

    int getType();

    String getUniqueId();

    String getVersion();

    long getVersionCode();

    SchemaInfo.VersionType getVersionType();

    boolean isAudit();

    boolean isCloudNormalGame();

    boolean isGame();

    boolean isInnerApp();

    boolean isInteractGame();

    boolean isLandScape();

    boolean isLiveInteractTool();

    boolean isLocalDev();

    boolean isLocalTest();

    boolean isPlayableGame();

    boolean isPreview();

    boolean isSCGame();

    void setMetaInfo(MetaInfo metaInfo);

    void setSchemeInfo(SchemaInfo schemaInfo);
}
