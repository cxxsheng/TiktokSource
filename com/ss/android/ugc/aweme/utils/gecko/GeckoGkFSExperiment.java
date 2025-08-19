package com.ss.android.ugc.aweme.utils.gecko;

import X.C2387331IQu;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

/* loaded from: classes49.dex */
public final class GeckoGkFSExperiment {
    public static final C2387331IQu LIZ = (C2387331IQu) ABManager.getInstance().getValueSafely(true, "gecko_gkfs_with_lynx", 31744, C2387331IQu.class, GkFSExperiment.CONFIG);

    @ABKey("gecko_gkfs_with_lynx")
    public interface GkFSExperiment {

        @Group(isDefault = true, value = "experiments")
        public static final C2387331IQu CONFIG = new C2387331IQu();
    }
}
