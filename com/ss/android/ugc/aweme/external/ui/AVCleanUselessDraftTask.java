package com.ss.android.ugc.aweme.external.ui;

import X.C2268221DjV;
import X.C756580TfJ;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AVCleanUselessDraftTask extends AVLegoTask {
    public static final AtomicBoolean b = new AtomicBoolean();
    public final Keva a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ToolsCleanTaskRepo", 1);

    @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!b.compareAndSet(false, true)) {
            return;
        }
        int i = this.a.getInt("key_clean_useless_draft_skip_count", 0);
        if (i > 0) {
            this.a.storeInt("key_clean_useless_draft_skip_count", i - 1);
            return;
        }
        this.a.storeInt("key_clean_useless_draft_skip_count", 3);
        if (SettingsManager.getInstance().getBooleanValue("creative_mob_draft_info_in_app_launch", true)) {
            try {
                C2268221DjV.LIZ().LJJJZ();
                DraftMobService.LIZ.LJIIIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.avc2", "mdrsii", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e, "AVCleanUselessDraftTask");
            }
        }
        if (SettingsManager.getInstance().getBooleanValue("creative_draft_clean_task_in_app_launch", true)) {
            try {
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.LJII(false);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ext.ui.avc2", "trcle1drca", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e2, "AVCleanUselessDraftTask");
            }
        }
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0Gj0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.storeInt("key_clean_useless_draft_skip_count", 0);
            }
        });
    }
}
