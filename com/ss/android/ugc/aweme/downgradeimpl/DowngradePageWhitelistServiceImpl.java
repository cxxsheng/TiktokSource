package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DowngradePageWhitelistServiceImpl implements IPageWhitelistService {
    public static volatile DowngradePageWhitelistServiceImpl LIZ;

    public static DowngradePageWhitelistServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DowngradePageWhitelistServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradePageWhitelistServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService
    public final void setWhitelist(List<String> list) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService
    public final boolean shouldShowInPage(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService
    public final boolean shouldShowInPageFromContentX(String str) {
        return true;
    }

    public static IPageWhitelistService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPageWhitelistService.class, false);
        if (serviceFromMap != null) {
            return (IPageWhitelistService) serviceFromMap;
        }
        return LIZIZ();
    }
}
