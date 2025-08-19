package com.ss.android.ugc.aweme.homepage.tab.config.impl.defaultimpl;

import X.C2309031FJq;
import X.C2309051FJs;
import X.C2309061FJt;
import com.ss.android.ugc.aweme.homepage.tab.config.IMainTitleBarStyleDefaultConfig;

/* loaded from: classes47.dex */
public final class MainTitleBarStyleDefaultConfigDefaultImpl implements IMainTitleBarStyleDefaultConfig {
    public static volatile MainTitleBarStyleDefaultConfigDefaultImpl LIZ;

    public static MainTitleBarStyleDefaultConfigDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (MainTitleBarStyleDefaultConfigDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainTitleBarStyleDefaultConfigDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.config.IMainTitleBarStyleDefaultConfig
    public final C2309051FJs getDefaultConfig() {
        return new C2309051FJs(Boolean.TRUE, 6, 12, 6, 6, 12, 6, 6, 17, 18, 0, 17, 10, 26, -1, new C2309061FJt(false, new C2309031FJq(2, 8, 3, 6, null, 20, null)));
    }
}
