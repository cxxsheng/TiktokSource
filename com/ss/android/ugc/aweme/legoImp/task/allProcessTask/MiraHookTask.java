package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;

/* loaded from: classes21.dex */
public class MiraHookTask extends LegoRunStateTask {
    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        IPluginInternalService iPluginInternalServiceLJIIL;
        if (Keva.getRepo("ab_repo_cold_boot").getBoolean("mira_ensure_hook", true) && (iPluginInternalServiceLJIIL = MiraPluginInternalServiceImpl.LJIIL()) != null) {
            iPluginInternalServiceLJIIL.LJIIIIZZ();
        }
    }
}
