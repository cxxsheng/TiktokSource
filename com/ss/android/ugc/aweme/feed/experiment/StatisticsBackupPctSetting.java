package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("statistics_backup_pct")
/* loaded from: classes13.dex */
public final class StatisticsBackupPctSetting {
    public static final StatisticsBackupPctSetting LIZ = new StatisticsBackupPctSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((StatisticsBackupPctSetting$delayTime$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.StatisticsBackupPctSetting$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(SettingsManager.getInstance().getIntValue("statistics_backup_pct", LivePhotoEditExperiments.DEFAULT));
        }
    });
}
