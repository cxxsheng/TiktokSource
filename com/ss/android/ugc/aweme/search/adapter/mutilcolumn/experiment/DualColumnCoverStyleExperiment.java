package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dual_column_cover_style")
/* loaded from: classes.dex */
public final class DualColumnCoverStyleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DualColumnCoverStyleExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "dual_column_cover_style", 31744, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.DualColumnCoverStyleExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                intValue = 0;
            }
            return Integer.valueOf(intValue);
        }
    });

    @ABKey("dual_column_image_replace_player")
    public static final class DualColumnImageReplacePlayerExperiment {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DualColumnCoverStyleExperiment$DualColumnImageReplacePlayerExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment$DualColumnImageReplacePlayerExperiment$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = 0;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "dual_column_image_replace_player", 31744, 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.DualColumnCoverStyleExperiment$DualColumnImageReplacePlayerExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Integer.valueOf(intValue);
            }
        });
    }

    public static boolean LIZ() {
        if (MixMultiColumnExperiment.LIZJ) {
            ((Number) DualColumnImageReplacePlayerExperiment.LIZ.getValue()).intValue();
            return true;
        }
        return false;
    }
}
