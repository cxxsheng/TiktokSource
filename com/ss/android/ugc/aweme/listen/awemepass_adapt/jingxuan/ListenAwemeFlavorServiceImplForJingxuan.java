package com.ss.android.ugc.aweme.listen.awemepass_adapt.jingxuan;

import com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeTitleChange;
import kotlin.Lazy;

/* loaded from: classes36.dex */
public final class ListenAwemeFlavorServiceImplForJingxuan implements IListenAwemeFlavorService {
    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public boolean isListenAwemeEnableInDiscovery() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public String getListenAwemeTitle() {
        Lazy lazy = ListenAwemeTitleChange.LIZ;
        if (!((Boolean) ListenAwemeTitleChange.LIZ.getValue()).booleanValue()) {
            return "听精选";
        }
        return "听视频";
    }
}
