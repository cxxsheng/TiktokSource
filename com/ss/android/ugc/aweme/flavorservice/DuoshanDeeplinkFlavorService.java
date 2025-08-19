package com.ss.android.ugc.aweme.flavorservice;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.im.service.IMGuideToMayaServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DuoshanDeeplinkFlavorService implements IDeepLinkFlavorService {
    @Override // com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService
    public boolean canJumpToDeeplinkActivity(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (IMGuideToMayaServiceImpl.LJFF().LJ(schema)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService
    public boolean activityPassed(boolean z, String activityClassName) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        if (z) {
            AccountProxyService.get().getDuoshsanLoginService().getClass();
            String name = DYLoginActivity.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!TextUtils.equals(activityClassName, name)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
