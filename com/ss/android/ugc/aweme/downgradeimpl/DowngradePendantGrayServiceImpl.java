package com.ss.android.ugc.aweme.downgradeimpl;

import X.InterfaceC1128960fNL;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DowngradePendantGrayServiceImpl implements IPendantGrayService {
    public static volatile DowngradePendantGrayServiceImpl LIZ;

    public static DowngradePendantGrayServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DowngradePendantGrayServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradePendantGrayServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public final void addListener(InterfaceC1128960fNL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public final boolean isPendantSetGray() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public final void removeListener(InterfaceC1128960fNL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService
    public final void setPendantGray(Boolean bool, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }
}
