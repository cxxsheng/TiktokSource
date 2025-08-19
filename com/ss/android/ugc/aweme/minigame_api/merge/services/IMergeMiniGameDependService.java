package com.ss.android.ugc.aweme.minigame_api.merge.services;

import com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameAdDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.ISocialInviteDepend;

/* loaded from: classes30.dex */
public interface IMergeMiniGameDependService {
    IABTestDepend getABTestDepend();

    IMiniGameAdDepend getAdDepend();

    IMiniGameBaseLibDepend getBaseLibDepend();

    String getBusinessVersionName();

    IConstantDepend getConstantDepend();

    IMiniGameEProjectDepend getEProjectDepend();

    IMergeMiniGameGardenTaskDepend getGardenTaskDepend();

    IIMDepend getIMDepend();

    ILocalTestDepend getLocalTestDepend();

    IMonitorDepend getMonitorDepend();

    INetWorkDepend getNetWorkDepend();

    IPopToastDepend getPopToastDepend();

    IMiniGameRouterDepend getRouterDepend();

    ISettingsDepend getSettingsDepend();

    ISocialInviteDepend getSocialInviteDepend();

    IMergeMiniGameVideoEditorDepend getVideoEditorDepend();
}
