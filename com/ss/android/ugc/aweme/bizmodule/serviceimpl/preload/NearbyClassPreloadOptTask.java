package com.ss.android.ugc.aweme.bizmodule.serviceimpl.preload;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes.dex */
public final class NearbyClassPreloadOptTask extends BaseNearbyClassPreloadTask {
    @Override // com.ss.android.ugc.aweme.bizmodule.serviceimpl.preload.BaseNearbyClassPreloadTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "nearby_class";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }
}
