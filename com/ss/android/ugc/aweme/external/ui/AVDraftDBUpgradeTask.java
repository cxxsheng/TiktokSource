package com.ss.android.ugc.aweme.external.ui;

import X.C2268221DjV;
import X.InterfaceC765020Tsv;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.experiment.AVDraftDBUpgradeTaskDelayExperiment;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AVDraftDBUpgradeTask extends AVLegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        if (AVDraftDBUpgradeTaskDelayExperiment.isEnable()) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.SPARSE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Unit unit;
        Unit unit2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!a.compareAndSet(false, true)) {
            return;
        }
        try {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null) {
                interfaceC765020TsvLIZ.LJJJZ();
                DraftMobService.LIZ.LJFF();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m1866constructorimpl(unit2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.ui.AVDraftDBUpgradeTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            InterfaceC765020Tsv interfaceC765020TsvLIZ2 = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ2 != null) {
                interfaceC765020TsvLIZ2.LJIJ();
                CreationXBizServiceImpl.LIZ.LIZ();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ext.ui.AVDraftDBUpgradeTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        Lazy lazy = PublishDraftManager.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str : PublishDraftManager.LIZLLL().getAll().keySet()) {
            long j = PublishDraftManager.LIZLLL().getLong(str, 0L);
            if (j > 0 && jCurrentTimeMillis - j > SettingsManager.getInstance().getIntValue("deleted_aweme_max_edit_minutes", 30) * 60000) {
                PublishDraftManager.LIZLLL().erase(str);
                PublishDraftManager.LIZIZ(null, str, "delete_published_draft");
            }
        }
    }
}
