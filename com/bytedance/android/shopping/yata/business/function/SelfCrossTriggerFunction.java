package com.bytedance.android.shopping.yata.business.function;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import X.C353920DnP;
import X.C354060Dnd;
import X.InterfaceC354070Dne;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfCrossTriggerFunction extends C0E64 {
    public final InterfaceC354070Dne LIZ;

    public SelfCrossTriggerFunction(C353920DnP abilities) {
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        this.LIZ = abilities;
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Object obj;
        Map map;
        Object obj2;
        Map<String, ? extends Object> map2;
        Object obj3;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
        if (eventFields != null) {
            obj = eventFields.get("match_vo");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (eventFields != null) {
            obj2 = eventFields.get("trigger_params");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        if (eventFields != null) {
            obj3 = eventFields.get("trigger_type");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        List<C0E6Y> nodeListFilterFields = this.LIZ.LIZJ().getNodeListFilterFields(new ALambdaS891S0100000_7(map, (Map<String, ?>) 490));
        if (nodeListFilterFields != null && !nodeListFilterFields.isEmpty()) {
            Iterator<T> it = nodeListFilterFields.iterator();
            while (it.hasNext()) {
                this.LIZ.LIZJ().triggerEvent(null, ((C0E6Y) it.next()).LJIJJ(), str, map2);
            }
            return C0E67.LIZJ(false, null, null, 7);
        }
        C354060Dnd.LIZ(this.LIZ, "selfCrossTrigger", "matchVoNodes is null", input);
        return C0E67.LIZ(false, false, "matchVoNodes is null", null, null, 57);
    }
}
