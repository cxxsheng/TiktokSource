package kotlin.jvm.internal;

import X.C05VU;
import X.C289910BHu;
import X.C941030aUE;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS19S0001000_2 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0001000_2(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0001000_2 aLambdaS19S0001000_2, Object obj) {
        if (((C941030aUE) obj).statusCode == 0) {
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH;
            Integer numValueOf = Integer.valueOf(aLambdaS19S0001000_2.i0);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0001000_2 aLambdaS19S0001000_2, Object obj) {
        C05VU setState = (C05VU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS19S0001000_2.i0;
        String content = setState.LIZIZ;
        setState.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return new C05VU(i, content);
    }
}
