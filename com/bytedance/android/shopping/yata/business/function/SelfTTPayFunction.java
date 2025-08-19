package com.bytedance.android.shopping.yata.business.function;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C353920DnP;
import X.C353940DnR;
import X.C354060Dnd;
import X.InterfaceC354070Dne;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SelfTTPayFunction extends AbsASyncHandleFunction {
    public final InterfaceC354070Dne LIZ;

    public SelfTTPayFunction(C353920DnP abilities) {
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        this.LIZ = abilities;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Object obj;
        String str;
        Object obj2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
        List list = null;
        if (eventFields != null) {
            obj = eventFields.get("tt_pay_params");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (eventFields != null) {
            obj2 = eventFields.get("success_code");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof List) {
            list = (List) obj2;
        }
        JSONObject jSONObject = this.LIZ.LJFF().parse(str);
        if (this.LIZ.LJFF().isFalsyValue(jSONObject)) {
            C354060Dnd.LIZ(this.LIZ, "selfTTPay", "ttpay params is empty", input);
            chainNextCallback.invoke(C0E67.LIZ(false, false, "ttpay params is empty", null, null, 57));
        } else {
            C353940DnR c353940DnRLIZLLL = this.LIZ.LIZLLL();
            Intrinsics.checkNotNull(jSONObject);
            c353940DnRLIZLLL.ttpay(jSONObject, new ALambdaS583S0200000_7(list, (List<Integer>) chainNextCallback, (Function1<? super C0E66, Unit>) 17));
        }
    }
}
