package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class TestRefreshCase implements UgDebugButtonViewProvider {
    public static volatile TestRefreshCase LIZ;

    public static TestRefreshCase LIZ() {
        if (LIZ == null) {
            synchronized (TestRefreshCase.class) {
                if (LIZ == null) {
                    LIZ = new TestRefreshCase();
                }
            }
        }
        return LIZ;
    }
}
