package com.ss.android.ugc.aweme.bizmodule.serviceimpl.preload;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes.dex */
public final class NearbyClassPreloadTask extends BaseNearbyClassPreloadTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }
}
