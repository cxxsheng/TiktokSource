package com.ss.android.ugc.aweme.interest.tab;

import X.C1231630i2w;
import X.InterfaceC1231640i2x;
import com.ss.android.ugc.aweme.interest.IInterestSquareTabFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommonInterestTabFactory implements IInterestSquareTabFactory {
    public static volatile CommonInterestTabFactory LIZ;

    public static CommonInterestTabFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (CommonInterestTabFactory.class) {
                if (LIZ == null) {
                    LIZ = new CommonInterestTabFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1231660i2z
    public final CommonInterestTab LIZ(InterfaceC1231640i2x interfaceC1231640i2x) {
        C1231630i2w param = (C1231630i2w) interfaceC1231640i2x;
        Intrinsics.checkNotNullParameter(param, "param");
        return new CommonInterestTab(param);
    }
}
