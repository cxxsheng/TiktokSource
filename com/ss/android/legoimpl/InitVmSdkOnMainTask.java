package com.ss.android.legoimpl;

import Y.ARunnableS363S0100000_27;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;

/* loaded from: classes21.dex */
public class InitVmSdkOnMainTask extends InitVmSdkOnMiniTask {
    @Override // com.ss.android.legoimpl.InitVmSdkOnMiniTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.legoimpl.InitVmSdkOnMiniTask, com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.legoimpl.InitVmSdkOnMiniTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS363S0100000_27(this, 28));
    }
}
