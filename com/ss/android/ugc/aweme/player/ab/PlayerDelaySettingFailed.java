package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392601Xt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("player_delay_setting_fail")
/* loaded from: classes.dex */
public final class PlayerDelaySettingFailed extends AbstractC392601Xt {
    public static final PlayerDelaySettingFailed LIZ;
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_delay_setting_fail";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_delay_setting_fail", 31744, 0));
    }

    static {
        PlayerDelaySettingFailed playerDelaySettingFailed = new PlayerDelaySettingFailed();
        LIZ = playerDelaySettingFailed;
        LIZIZ = LazyKt__LazyJVMKt.lazy((PlayerDelaySettingFailed$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerDelaySettingFailed$isEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (PlayerDelaySettingFailed.LIZ.getValue().intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        int iPow = (int) Math.pow(10.0d, ((playerDelaySettingFailed.getValue().intValue() / 10000) / 10000) % 10);
        LIZJ = (playerDelaySettingFailed.getValue().intValue() % 10000) * iPow;
        LIZLLL = ((playerDelaySettingFailed.getValue().intValue() / 10000) % 10000) * iPow;
    }
}
