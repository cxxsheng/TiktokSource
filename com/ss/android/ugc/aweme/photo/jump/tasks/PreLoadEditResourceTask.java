package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C1115050f0u;
import X.C2268221DjV;
import android.content.Context;
import com.ss.android.ugc.aweme.editframe.EditSnapBoostHelper;
import com.ss.android.ugc.aweme.editframe.InfiniRecordEditSnapBoostSwitch;
import com.ss.android.ugc.aweme.editframe.InfiniRecordPreloadEditPageViewsNew;
import com.ss.android.ugc.aweme.editframe.btc.EditByteBenchHelper;
import com.ss.android.ugc.aweme.property.ToolPreLoadEditPublishConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreLoadEditResourceTask implements ITask {
    public final Context a;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        C1115050f0u.LIZ(null, null);
        EditByteBenchHelper.LIZIZ();
        if (((Boolean) InfiniRecordPreloadEditPageViewsNew.LIZ.getValue()).booleanValue()) {
            C2268221DjV.LIZ().LJJIIJ().addNitaView();
        }
        if (((Boolean) InfiniRecordEditSnapBoostSwitch.LIZ.getValue()).booleanValue()) {
            EditSnapBoostHelper.LIZ(this.a);
        }
        if (((Boolean) ToolPreLoadEditPublishConfig.LIZIZ.getValue()).booleanValue()) {
            C2268221DjV.LIZ().LJJLIIIJLJLI().LIZ();
        }
        CreativeMonitorExperiment.LJII("preload_edit_resource_cost", new ALambdaS21S0000100_16(jCurrentTimeMillis, 3));
    }

    public PreLoadEditResourceTask(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
