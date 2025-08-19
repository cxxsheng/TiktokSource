package com.ss.android.ugc.aweme.helper.ambient.config;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AmbientBindParams {
    public final FragmentActivity LIZ;
    public final TabInfo LIZIZ;
    public final SearchBackgroundConfig LIZJ;
    public final AmbientClientConfig LIZLLL;
    public SearchImmersiveConfig LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final FragmentActivity getActivity() {
        return this.LIZ;
    }

    public final SearchBackgroundConfig getBackgroundConfig() {
        return this.LIZJ;
    }

    public final AmbientClientConfig getClientConfig() {
        return this.LIZLLL;
    }

    public final SearchImmersiveConfig getImmersiveConfig() {
        return this.LJ;
    }

    public final TabInfo getTabInfo() {
        return this.LIZIZ;
    }

    public final boolean getVisible() {
        return this.LJFF;
    }

    public final void setImmersiveConfig(SearchImmersiveConfig searchImmersiveConfig) {
        this.LJ = searchImmersiveConfig;
    }

    public /* synthetic */ AmbientBindParams(FragmentActivity fragmentActivity, TabInfo tabInfo, SearchBackgroundConfig searchBackgroundConfig, AmbientClientConfig ambientClientConfig, SearchImmersiveConfig searchImmersiveConfig, boolean z, int i) {
        this(fragmentActivity, tabInfo, searchBackgroundConfig, ambientClientConfig, (i & 16) != 0 ? null : searchImmersiveConfig, (i & 32) != 0 ? true : z, false);
    }

    public AmbientBindParams(FragmentActivity activity, TabInfo tabInfo, SearchBackgroundConfig searchBackgroundConfig, AmbientClientConfig clientConfig, SearchImmersiveConfig searchImmersiveConfig, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.LIZ = activity;
        this.LIZIZ = tabInfo;
        this.LIZJ = searchBackgroundConfig;
        this.LIZLLL = clientConfig;
        this.LJ = searchImmersiveConfig;
        this.LJFF = z;
        this.LJI = z2;
    }
}
