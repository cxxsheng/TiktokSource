package com.ss.android.ugc.aweme.legoImp.task;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes21.dex */
public final class LocalLifeInitOptTask extends BaseLocalLifeInitTask {
    @Override // com.ss.android.ugc.aweme.legoImp.task.BaseLocalLifeInitTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "locallife_init";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.BaseLocalLifeInitTask, com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }
}
