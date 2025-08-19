package com.ss.android.ugc.aweme.miniapp.ad;

import X.C19HZ;
import com.ss.android.ugc.aweme.rewarded_ad.network.ResourcePreloadListenerImpl;
import java.util.List;

/* loaded from: classes40.dex */
public final class RewardedAdResourcePreloadListenerCompat implements C19HZ {
    public final ResourcePreloadListenerImpl LIZ = new ResourcePreloadListenerImpl();

    @Override // com.ss.android.excitingvideo.IResourcePreloadListener
    public final void preload(String str, List<String> list) {
        this.LIZ.preload(str, list);
    }
}
