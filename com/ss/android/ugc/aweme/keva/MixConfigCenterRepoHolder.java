package com.ss.android.ugc.aweme.keva;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.experiment.ConfigCenterRepoOptExperiment;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class MixConfigCenterRepoHolder {
    public static SingleMultiMixKeva singleMultiMixKeva;
    public static final Keva keva = Keva.getRepo("ab_repo_cold_boot");
    public static final AtomicInteger status = new AtomicInteger(0);
    public static volatile boolean isMainOnly = false;

    public static void stopRecord() {
        status.set(-1);
    }

    public static void setup() {
        boolean z;
        int iIntValue = ((Number) ConfigCenterRepoOptExperiment.LIZ.getValue()).intValue();
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && iIntValue > 0) {
            Keva keva2 = keva;
            long j = keva2.getLong("key_multi_time", -1L);
            long j2 = keva2.getLong("key_single_time", 0L);
            if (iIntValue == 1) {
                z = true;
            } else {
                z = false;
            }
            isMainOnly = z;
            if (j == j2) {
                status.set(2);
            } else {
                status.set(1);
            }
        }
    }

    public static void updateMultiVersion(long j) {
        keva.storeLong("key_multi_time", j);
    }

    public static void updateSingleVersion(long j) {
        keva.storeLong("key_single_time", j);
    }
}
