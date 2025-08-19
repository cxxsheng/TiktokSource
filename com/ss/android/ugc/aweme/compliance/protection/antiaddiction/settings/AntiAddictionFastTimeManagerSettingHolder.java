package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings;

import X.C01LE;
import X.C404510Fmo;
import X.C404520Fmp;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("anti_addict_fast_time_manager")
/* loaded from: classes2.dex */
public final class AntiAddictionFastTimeManagerSettingHolder {
    public static final Lazy LIZ;
    public static final C404520Fmp LIZIZ;

    static {
        C404520Fmp c404520FmpLIZ;
        Map<String, C01LE> mapLIZIZ;
        Map<String, C01LE> mapLIZIZ2;
        Map<String, C01LE> mapLIZIZ3;
        Map<String, C01LE> mapLIZIZ4;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(176));
        LIZ = lazy;
        C404510Fmo c404510Fmo = (C404510Fmo) lazy.getValue();
        if (c404510Fmo != null) {
            c404520FmpLIZ = c404510Fmo.LIZ();
        } else {
            c404520FmpLIZ = null;
        }
        LIZIZ = c404520FmpLIZ;
        C404510Fmo c404510Fmo2 = (C404510Fmo) lazy.getValue();
        if (c404510Fmo2 != null && (mapLIZIZ4 = c404510Fmo2.LIZIZ()) != null) {
            mapLIZIZ4.get("teenager");
        }
        C404510Fmo c404510Fmo3 = (C404510Fmo) lazy.getValue();
        if (c404510Fmo3 != null && (mapLIZIZ3 = c404510Fmo3.LIZIZ()) != null) {
            mapLIZIZ3.get("elder");
        }
        C404510Fmo c404510Fmo4 = (C404510Fmo) lazy.getValue();
        if (c404510Fmo4 != null && (mapLIZIZ2 = c404510Fmo4.LIZIZ()) != null) {
            mapLIZIZ2.get("adult");
        }
        C404510Fmo c404510Fmo5 = (C404510Fmo) lazy.getValue();
        if (c404510Fmo5 != null && (mapLIZIZ = c404510Fmo5.LIZIZ()) != null) {
            mapLIZIZ.get("adult-elder");
        }
    }
}
