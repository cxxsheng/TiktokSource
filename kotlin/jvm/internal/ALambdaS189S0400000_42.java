package kotlin.jvm.internal;

import X.AbstractC20661415mL;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS189S0400000_42 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS189S0400000_42 r15, java.lang.Object r16, java.lang.Object r17, java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS189S0400000_42.invoke$0(kotlin.jvm.internal.ALambdaS189S0400000_42, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS189S0400000_42 r21, java.lang.Object r22, java.lang.Object r23, java.lang.Object r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS189S0400000_42.invoke$1(kotlin.jvm.internal.ALambdaS189S0400000_42, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS189S0400000_42(Bundle bundle, Bundle bundle2, AbstractC20661415mL abstractC20661415mL, Activity activity, Function0<Unit> function0) {
        super(3);
        this.$t = function0;
        this.l1 = bundle;
        this.l3 = bundle2;
        this.l0 = abstractC20661415mL;
        this.l2 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S0400000_42(Bundle bundle, IECSendJsEventCallBack iECSendJsEventCallBack, JSONObject jSONObject, Activity activity, int i) {
        super(3);
        this.$t = i;
        this.l1 = bundle;
        this.l2 = iECSendJsEventCallBack;
        this.l3 = jSONObject;
        this.l0 = activity;
    }
}
