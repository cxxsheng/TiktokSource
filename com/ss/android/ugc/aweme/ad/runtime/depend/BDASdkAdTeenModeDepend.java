package com.ss.android.ugc.aweme.ad.runtime.depend;

import com.bytedance.android.ad.sdk.api.user.IAdTeenModeDepend;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;

/* loaded from: classes48.dex */
public final class BDASdkAdTeenModeDepend implements IAdTeenModeDepend {
    @Override // com.bytedance.android.ad.sdk.api.user.IAdTeenModeDepend
    public final boolean isTeenModeOn() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }
}
