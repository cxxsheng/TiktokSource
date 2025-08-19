package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider;

/* loaded from: classes12.dex */
public final class TestDoubleRefreshActivityV2Settings implements UgDebugButtonViewProvider {
    public static volatile TestDoubleRefreshActivityV2Settings LIZ;

    public static TestDoubleRefreshActivityV2Settings LIZ() {
        if (LIZ == null) {
            synchronized (TestDoubleRefreshActivityV2Settings.class) {
                if (LIZ == null) {
                    LIZ = new TestDoubleRefreshActivityV2Settings();
                }
            }
        }
        return LIZ;
    }
}
