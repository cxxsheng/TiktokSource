package com.ss.android.ugc.aweme.api.tab;

import android.os.Bundle;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.Deprecated;

/* loaded from: classes42.dex */
public interface ITabSwitcher {
    @Deprecated(message = "use switchToTab(Int, TabRouteConfig) instead.")
    boolean switchToTab(int i, Bundle bundle);

    boolean switchToTab(int i, TabRouteConfig tabRouteConfig);

    @Deprecated(message = "use switchToTab(String, TabRouteConfig) instead.")
    boolean switchToTab(String str, Bundle bundle);

    boolean switchToTab(String str, TabRouteConfig tabRouteConfig);
}
