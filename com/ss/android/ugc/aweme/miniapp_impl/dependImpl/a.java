package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend;

/* loaded from: classes48.dex */
public final class a implements IABTestDepend {
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend
    public final boolean showRecentMicroAppType() {
        if (ABManager.getInstance().getIntValue(true, "micro_app_item_type", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
