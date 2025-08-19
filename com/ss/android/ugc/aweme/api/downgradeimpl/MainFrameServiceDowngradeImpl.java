package com.ss.android.ugc.aweme.api.downgradeimpl;

import com.ss.android.ugc.aweme.api.mainframe.IMainFrameService;
import com.ss.android.ugc.aweme.api.mainframe.STATUS;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MainFrameServiceDowngradeImpl implements IMainFrameService {
    public static volatile MainFrameServiceDowngradeImpl LIZ;

    public static MainFrameServiceDowngradeImpl LIZ() {
        if (LIZ == null) {
            synchronized (MainFrameServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainFrameServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.mainframe.IMainFrameService
    public final void reportCommonTaskProcessEvent(STATUS status, String str, String str2) {
        Intrinsics.checkNotNullParameter(status, "status");
    }
}
