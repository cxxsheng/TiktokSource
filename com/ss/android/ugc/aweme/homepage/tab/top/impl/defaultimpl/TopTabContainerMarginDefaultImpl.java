package com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl;

import X.C085A;
import X.C14VX;
import X.C3296019n;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerMargin;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes37.dex */
public final class TopTabContainerMarginDefaultImpl implements ITopTabContainerMargin {
    public static volatile TopTabContainerMarginDefaultImpl LIZ;

    public static TopTabContainerMarginDefaultImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (TopTabContainerMarginDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new TopTabContainerMarginDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    public static ITopTabContainerMargin LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITopTabContainerMargin.class, false);
        if (serviceFromMap != null) {
            return (ITopTabContainerMargin) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerMargin
    public final int LIZ() {
        int iLIZ = 0;
        int i = 0;
        for (Object obj : C14VX.LIZIZ.LIZJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            iLIZ += ((int) C085A.LIZ(18.0f)) + ((Number) obj).intValue();
            i = i2;
        }
        return iLIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerMargin
    public final int LIZJ() {
        float f;
        int iLIZ = 0;
        int i = 0;
        for (Object obj : C14VX.LIZIZ.LIZ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            float fLIZ = C3296019n.LIZ(i) + 0.0f;
            if (i == 0) {
                f = 12.0f;
            } else {
                f = 6.0f;
            }
            iLIZ += ((int) C085A.LIZ(fLIZ + f)) + iIntValue;
            i = i2;
        }
        return iLIZ;
    }
}
