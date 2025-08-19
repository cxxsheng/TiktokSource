package kotlin.jvm.internal;

import X.C965790b8A;
import X.InterfaceC1101290eei;
import com.bytedance.android.btm.api.model.Event2CheckModel;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug.SystemAIMsgMiddleware;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS33S2200000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S2200000_50 aLambdaS33S2200000_50, Object obj) {
        C965790b8A response = (C965790b8A) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!((SystemAIMsgMiddleware) aLambdaS33S2200000_50.l3).LJFF(response, aLambdaS33S2200000_50.s1, aLambdaS33S2200000_50.s0, false, (Function1) aLambdaS33S2200000_50.l2)) {
            ((SystemAIMsgMiddleware) aLambdaS33S2200000_50.l3).LIZJ(aLambdaS33S2200000_50.s0, (Function1) aLambdaS33S2200000_50.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S2200000_50 aLambdaS33S2200000_50, Object obj) throws JSONException {
        boolean z;
        String str;
        String str2;
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("event", ((Event2CheckModel) aLambdaS33S2200000_50.l2).getEvent());
        String str3 = aLambdaS33S2200000_50.s0;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str = "null";
        } else {
            str = aLambdaS33S2200000_50.s0;
        }
        jSONObject.put("btm", str);
        String str4 = aLambdaS33S2200000_50.s1;
        if (str4 == null || str4.length() == 0) {
            str2 = "null";
        } else {
            str2 = "not_null";
        }
        jSONObject.put("showId", str2);
        jSONObject.put("page_name", ((JSONObject) aLambdaS33S2200000_50.l3).optString("page_name", "null"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S2200000_50(SystemAIMsgMiddleware systemAIMsgMiddleware, SystemAIMsgMiddleware systemAIMsgMiddleware2, String str, String str2, Function1<? super InterfaceC1101290eei, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = systemAIMsgMiddleware;
        this.s1 = systemAIMsgMiddleware2;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2200000_50(Event2CheckModel event2CheckModel, String str, String str2, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = event2CheckModel;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = jSONObject;
    }
}
