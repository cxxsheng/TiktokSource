package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C1511100pJh;
import X.C2321321Fmx;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ShowLocalToastMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        return "showLocalToast";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowLocalToastMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZLLL = C1511100pJh.LIZLLL(data, "message");
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            C2321321Fmx.LJII(new ALambdaS126S1000000_31(strLIZLLL, 7));
            return AbstractC1511000pJX.LIZLLL(this, null, 3);
        }
        return AbstractC1511000pJX.LIZIZ("message is null");
    }
}
