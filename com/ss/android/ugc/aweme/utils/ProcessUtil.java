package com.ss.android.ugc.aweme.utils;

import X.C1740710vI2;
import com.ss.android.common.util.ToolUtils;

/* loaded from: classes44.dex */
public final class ProcessUtil {
    public static final ProcessUtil INSTANCE = new ProcessUtil();

    public final String getCurrentProcessName() {
        return ToolUtils.getCurProcessName(C1740710vI2.LIZJ());
    }

    public final boolean isMainProcess() {
        return ToolUtils.isMainProcess(C1740710vI2.LIZJ());
    }
}
