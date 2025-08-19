package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392601Xt;
import X.C1IIL;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.player.TFEDelayCalculator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@ABKey("player_delay_setting_response")
/* loaded from: classes36.dex */
public final class PlayerDelaySettingResponse extends AbstractC392601Xt {
    public static final PlayerDelaySettingResponse LIZ;
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final Lazy LJ;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "key_player_delay_setting_response";
    }

    @Override // X.AbstractC392601Xt, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final /* bridge */ /* synthetic */ Integer getDefValue() {
        return getDefValue();
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_delay_setting_response", 31744, 0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC392601Xt, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer getDefValue() {
        if (C1IIL.LJ()) {
            return 10005000;
        }
        return super.getDefValue();
    }

    public final int LIZ() {
        if (((Boolean) LJ.getValue()).booleanValue()) {
            return TFEDelayCalculator.LIZ.getInt("keva_key_default_max_delay_time_by_calculator", LIZJ);
        }
        PlayerDelaySettingFailed.LIZ.getClass();
        return TFEDelayCalculator.LIZ.getInt("keva_key_failed_max_delay_time_by_calculator", PlayerDelaySettingFailed.LIZJ);
    }

    static {
        PlayerDelaySettingResponse playerDelaySettingResponse = new PlayerDelaySettingResponse();
        LIZ = playerDelaySettingResponse;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(738));
        int iPow = (int) Math.pow(10.0d, ((playerDelaySettingResponse.getValue().intValue() / 10000) / 10000) % 10);
        LIZJ = (playerDelaySettingResponse.getValue().intValue() % 10000) * iPow;
        LIZLLL = ((playerDelaySettingResponse.getValue().intValue() / 10000) % 10000) * iPow;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(739));
    }

    public static void LIZIZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        PlayerLaunchOpt.LIZJ().storeBoolean("key_player_delay_setting_response_result", z);
    }
}
