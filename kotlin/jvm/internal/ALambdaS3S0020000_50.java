package kotlin.jvm.internal;

import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS3S0020000_50 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0020000_50 aLambdaS3S0020000_50, Object obj) {
        LynxLoadConfig updateLynxLoadConfig = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(aLambdaS3S0020000_50.z0);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(aLambdaS3S0020000_50.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0020000_50 aLambdaS3S0020000_50, Object obj) {
        com.bytedance.locallife.cube.api.config.LynxLoadConfig updateLynxLoadConfig = (com.bytedance.locallife.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(aLambdaS3S0020000_50.z0);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(aLambdaS3S0020000_50.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0020000_50(boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
        this.z1 = z2;
    }
}
