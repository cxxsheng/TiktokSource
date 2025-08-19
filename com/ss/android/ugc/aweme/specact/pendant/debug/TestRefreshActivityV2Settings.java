package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class TestRefreshActivityV2Settings implements UgDebugButtonViewProvider {
    public static volatile TestRefreshActivityV2Settings LIZ;

    public static TestRefreshActivityV2Settings LIZ() {
        if (LIZ == null) {
            synchronized (TestRefreshActivityV2Settings.class) {
                if (LIZ == null) {
                    LIZ = new TestRefreshActivityV2Settings();
                }
            }
        }
        return LIZ;
    }
}
