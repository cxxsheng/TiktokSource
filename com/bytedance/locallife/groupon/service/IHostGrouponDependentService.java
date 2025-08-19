package com.bytedance.locallife.groupon.service;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes17.dex */
public interface IHostGrouponDependentService {
    Fragment getGrouponContainerFragment(NearbyPageType nearbyPageType);

    LegoTask getGrouponGeckoUpdateTask();

    LegoTask getGrouponPreloadDiamondTask();

    LegoTask getGrouponPreloadLynxCardTask();

    String getGrouponScanLocateHandlerClassName();

    boolean undertakeGrouponEnterInRouter(Context context, Bundle bundle);
}
