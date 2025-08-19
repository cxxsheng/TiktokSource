package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1510510pIk;
import X.C1FZO;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ShowLocalToastMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "showLocalToast";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowLocalToastMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZLLL = C1510510pIk.LIZLLL(data, "message");
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            C1FZO.LJII(new ALambdaS126S1000000_31(strLIZLLL, 11));
            return AbstractC1510460pIf.LIZLLL(this, null, 3);
        }
        return AbstractC1510460pIf.LIZIZ("message is null");
    }
}
