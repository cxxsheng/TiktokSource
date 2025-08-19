package com.ss.android.ugc.aweme.launch;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes21.dex */
public final class PoiLynxPreloadOptTask extends BasePoiLynxPreloadTask {
    @Override // com.ss.android.ugc.aweme.launch.BasePoiLynxPreloadTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "poi_lynx";
    }

    @Override // com.ss.android.ugc.aweme.launch.BasePoiLynxPreloadTask, com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.launch.BasePoiLynxPreloadTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        super.run(context);
    }
}
