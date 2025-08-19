package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.property.ToolsAigcEffectLoadingTime;
import com.ss.android.ugc.aweme.property.ToolsAigcLoraLoadingAnimationDuration;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS66S0010000_29 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S0010000_29 aLambdaS66S0010000_29) {
        int iIntValue;
        if (aLambdaS66S0010000_29.z0) {
            iIntValue = ((Number) ToolsAigcLoraLoadingAnimationDuration.LIZ.getValue()).intValue();
        } else {
            iIntValue = ((Number) ToolsAigcEffectLoadingTime.LIZ.getValue()).intValue();
        }
        return Long.valueOf(iIntValue * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0010000_29 aLambdaS66S0010000_29) {
        int iIntValue;
        if (aLambdaS66S0010000_29.z0) {
            iIntValue = ((Number) ToolsAigcLoraLoadingAnimationDuration.LIZ.getValue()).intValue();
        } else {
            iIntValue = ((Number) ToolsAigcEffectLoadingTime.LIZ.getValue()).intValue();
        }
        return Long.valueOf(iIntValue * 1000);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0010000_29(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
