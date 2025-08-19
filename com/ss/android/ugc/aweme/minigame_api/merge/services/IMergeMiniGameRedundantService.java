package com.ss.android.ugc.aweme.minigame_api.merge.services;

import android.content.Context;
import kotlin.Deprecated;

@Deprecated(message = "此类后续会删除，暂时用于反向依赖主仓的main模块")
/* loaded from: classes35.dex */
public interface IMergeMiniGameRedundantService {
    void addMiniAppAnchorEvent(String str, String str2);

    void closeAnchorBaseActivity();

    boolean openAdLynxLandingPage(Context context, Object obj);

    boolean openAdOpenUrl(Context context, Object obj, boolean z);

    boolean openAdOpenUrl(Context context, String str, boolean z);

    void startAdsAppActivity(Context context, String str);
}
