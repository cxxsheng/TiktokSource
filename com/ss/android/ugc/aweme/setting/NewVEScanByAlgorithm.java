package com.ss.android.ugc.aweme.setting;

import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import kotlin.jvm.JvmStatic;

/* loaded from: classes9.dex */
public final class NewVEScanByAlgorithm {
    public static final NewVEScanByAlgorithm INSTANCE = new NewVEScanByAlgorithm();

    @JvmStatic
    public static final boolean isEnabled() {
        return AvOutsideServiceImpl.LIZ().abTestService().abNewScanByAlgorithm();
    }
}
