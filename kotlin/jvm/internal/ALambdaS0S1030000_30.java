package kotlin.jvm.internal;

import X.C1468430oCs;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS0S1030000_30 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1030000_30 aLambdaS0S1030000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS0S1030000_30(aLambdaS0S1030000_30.z3, aLambdaS0S1030000_30.z2, aLambdaS0S1030000_30.s0, aLambdaS0S1030000_30.z1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1030000_30 aLambdaS0S1030000_30, Object obj) throws JSONException {
        String str;
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.put("launch_from_sei", aLambdaS0S1030000_30.z3);
        category.put("launch_from_enter_room", aLambdaS0S1030000_30.z2);
        category.put("entrance_status", aLambdaS0S1030000_30.s0);
        boolean z = aLambdaS0S1030000_30.z2;
        String str2 = ProfileManager.VERSION;
        if (z) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        category.put("entrance_from", str);
        if (!aLambdaS0S1030000_30.z1) {
            str2 = "0";
        }
        category.put("need_check_visible", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1030000_30(boolean z, boolean z2, String str, boolean z3, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.z2 = z2;
        this.s0 = str;
        this.z1 = z3;
    }
}
