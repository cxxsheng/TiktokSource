package com.bytedance.minigame.merge.appbase.history;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.tt.miniapphost.entity.AppLaunchInfo;
import java.util.List;

/* loaded from: classes4.dex */
public interface BdpAppHistoryService extends IBdpService {
    void addToRecentApps(GameAppInfo gameAppInfo, BdpAppContext bdpAppContext);

    void addToRecentApps(GameAppInfo gameAppInfo, BdpAppContext bdpAppContext, boolean z);

    void deleteRecentApp(String str, BdpDelAppHistoryCallback bdpDelAppHistoryCallback);

    List<AppLaunchInfo> getCacheList();

    void getRecentAppList(LifecycleOwner lifecycleOwner, BdpGetAppHistoryCallback bdpGetAppHistoryCallback);
}
