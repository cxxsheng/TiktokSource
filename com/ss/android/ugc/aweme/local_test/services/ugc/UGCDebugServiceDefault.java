package com.ss.android.ugc.aweme.local_test.services.ugc;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService;

/* loaded from: classes43.dex */
public final class UGCDebugServiceDefault implements IUGCDebugService {
    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public boolean enableDebugLabelShow() {
        return IUGCDebugService.DefaultImpls.enableDebugLabelShow(this);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public void showOverallDebugPanel(Activity activity, String str) {
        IUGCDebugService.DefaultImpls.showOverallDebugPanel(this, activity, str);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public String tryGetRecallReason(Aweme aweme, boolean z) {
        return IUGCDebugService.DefaultImpls.tryGetRecallReason(this, aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public void showRecallDebugPanel(Activity activity, Aweme aweme, String str, String str2) {
        IUGCDebugService.DefaultImpls.showRecallDebugPanel(this, activity, aweme, str, str2);
    }
}
