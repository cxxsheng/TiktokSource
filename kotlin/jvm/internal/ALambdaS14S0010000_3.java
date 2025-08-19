package kotlin.jvm.internal;

import X.C1640906Nw;
import X.C1906107Rw;
import X.C289910BHu;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class ALambdaS14S0010000_3 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0010000_3(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0010000_3 aLambdaS14S0010000_3, Object obj) {
        ElementConstraint.Rule topToTop = (ElementConstraint.Rule) obj;
        Intrinsics.checkNotNullParameter(topToTop, "$this$topToTop");
        if (aLambdaS14S0010000_3.z0) {
            topToTop.LIZLLL = 20.0f;
        } else {
            topToTop.LIZLLL = 8.0f;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0010000_3 aLambdaS14S0010000_3, Object obj) {
        float f;
        ElementConstraint.Rule topToTop = (ElementConstraint.Rule) obj;
        Intrinsics.checkNotNullParameter(topToTop, "$this$topToTop");
        if (aLambdaS14S0010000_3.z0) {
            f = 10.0f;
        } else {
            f = 0.0f;
        }
        topToTop.LIZLLL = f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S0010000_3 aLambdaS14S0010000_3, Object obj) {
        C1640906Nw it = (C1640906Nw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Zk1().setValue(Boolean.valueOf(aLambdaS14S0010000_3.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S0010000_3 aLambdaS14S0010000_3, Object obj) {
        C1906107Rw it = (C1906107Rw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_AUDIENCE_SHARE_OPEN;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS14S0010000_3.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS14S0010000_3 aLambdaS14S0010000_3, Object obj) throws JSONException {
        String str;
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("code", 1);
        if (aLambdaS14S0010000_3.z0) {
            str = "active";
        } else {
            str = "inactive";
        }
        jSONObject.put("active", str);
        return Unit.INSTANCE;
    }
}
