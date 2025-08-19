package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1854350yFK;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("user_active_status_config")
/* loaded from: classes31.dex */
public final class UserActiveStatusConfigSettings {
    public static final C1854350yFK LIZ = new C1854350yFK(300, ReportExperiment.MASK_REPORT, 180, 600, 0.0d, 245);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));

    public static C1854350yFK LIZ() {
        C1854350yFK c1854350yFK = (C1854350yFK) LIZIZ.getValue();
        if (c1854350yFK == null) {
            c1854350yFK = LIZ;
        }
        if (c1854350yFK.LIZIZ() == 0 || c1854350yFK.LJI() == 0) {
            IMLog2.LJIIJ(IMModuleTag.ACTIVE_STATUS, "active status config is invalid", null);
            return LIZ;
        }
        return c1854350yFK;
    }
}
