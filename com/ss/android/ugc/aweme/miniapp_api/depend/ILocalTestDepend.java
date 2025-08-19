package com.ss.android.ugc.aweme.miniapp_api.depend;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes35.dex */
public interface ILocalTestDepend {
    boolean enableBoeSkipDomainCheck();

    boolean enableBoeSkipHttpCheck();

    boolean enableUseWebLivePlayerTool();

    boolean enableUseWebVideoTool();

    boolean getAlwaysShowGameCenterGuideTip();

    boolean getForceMiniGameAddShortcut();

    String getMiniAppStartMode();

    boolean getSkipEnterPermissionCheck();

    boolean getSkipMiniGameRealNameAuth();

    void handleBulletCardTagClick(ViewGroup viewGroup, View view);

    void initHbridDevTool();

    boolean isHbridDevToolEnable();

    void recordAlwaysShowGameCenterGuideTip(boolean z);

    void recordBoeSkipDomainCheck(boolean z);

    void recordBoeSkipHttpCheck(boolean z);

    void recordForceMiniGameAddShortcut(boolean z);

    void recordMiniAppStartMode(String str);

    void recordSkipEnterPermissionCheck(boolean z);

    void recordSkipMiniGameRealNameAuth(boolean z);

    void recordUseWebLivePlayerTool(boolean z);

    void recordUseWebVideoTool(boolean z);

    void setHybridDevToolEnable(boolean z);
}
