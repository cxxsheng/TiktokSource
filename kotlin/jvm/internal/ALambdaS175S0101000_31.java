package kotlin.jvm.internal;

import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.container.InteractiveActivity;
import com.ss.android.ugc.aweme.bullet.bridge.common.OnBackPressedMethod;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS175S0101000_31 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS175S0101000_31 aLambdaS175S0101000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS175S0101000_31.l0).a;
        if (iGameContainer != null) {
            iGameContainer.onMemoryWarning(aLambdaS175S0101000_31.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS175S0101000_31 aLambdaS175S0101000_31) {
        ((OnBackPressedMethod) aLambdaS175S0101000_31.l0).sendEvent("onBackPressed_event", new JSONObject());
        boolean z = true;
        if (aLambdaS175S0101000_31.i1 != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S0101000_31(OnBackPressedMethod onBackPressedMethod, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = onBackPressedMethod;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S0101000_31(InteractiveActivity interactiveActivity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interactiveActivity;
        this.i1 = i;
    }
}
