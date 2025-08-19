package com.bytedance.android.livesdkapi.explore;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.explore.LiveExploreService")
/* loaded from: classes25.dex */
public interface ILiveExploreService extends IService {
    ILiveExploreLynxFragmentCreator getLiveExploreLynxFragmentCreator(boolean z, LiveExploreLynxCallback liveExploreLynxCallback);
}
