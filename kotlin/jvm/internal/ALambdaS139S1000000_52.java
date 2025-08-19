package kotlin.jvm.internal;

import X.C02ER;
import X.C1GMK;
import X.C1GML;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes49.dex */
public class ALambdaS139S1000000_52 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S1000000_52 aLambdaS139S1000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02EZ
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_view_adapter_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_view_adapter_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S1000000_52 aLambdaS139S1000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02EV
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_pager_adapter_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_pager_adapter_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1000000_52(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
