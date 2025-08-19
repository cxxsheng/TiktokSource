package com.ss.android.ugc.aweme.ad.container;

import X.C1781530wLs;
import com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil;
import com.ss.android.ugc.aweme.ad.container.resource.WebFileChooseDependImpl;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public final class AdCommonUtil implements IAdCommonUtil {
    public static volatile AdCommonUtil LIZ;

    public static AdCommonUtil LIZJ() {
        if (LIZ == null) {
            synchronized (AdCommonUtil.class) {
                if (LIZ == null) {
                    LIZ = new AdCommonUtil();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil
    public final WebFileChooseDependImpl LIZIZ() {
        return new WebFileChooseDependImpl();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil
    public final C1781530wLs LIZ(Function1 function1) {
        C1781530wLs c1781530wLs = new C1781530wLs();
        c1781530wLs.g = function1;
        return c1781530wLs;
    }
}
