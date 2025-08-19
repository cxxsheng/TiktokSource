package com.bytedance.android.shopping.yata.business.function;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C353920DnP;
import X.C354050Dnc;
import X.C354060Dnd;
import X.C639902Uw;
import X.InterfaceC354070Dne;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfDelayFunction extends AbsASyncHandleFunction {
    public final InterfaceC354070Dne LIZ;

    public SelfDelayFunction(C353920DnP abilities) {
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        this.LIZ = abilities;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) throws Throwable {
        Object obj;
        Integer num;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        C639902Uw.LIZ("selfDelay", "selfDelay starts");
        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
        if (eventFields != null) {
            obj = eventFields.get("duration");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (!this.LIZ.LJFF().isPositive(num)) {
            C354060Dnd.LIZ(this.LIZ, "selfDelay", "duration is not positive", input);
            chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
        } else {
            C354050Dnc c354050DncLJ = this.LIZ.LJ();
            Intrinsics.checkNotNull(num);
            c354050DncLJ.delay(num.intValue(), new ALambdaS838S0100000_7((Function1) chainNextCallback, 1039));
        }
    }
}
