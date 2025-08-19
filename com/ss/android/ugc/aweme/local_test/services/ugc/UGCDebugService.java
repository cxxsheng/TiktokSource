package com.ss.android.ugc.aweme.local_test.services.ugc;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UGCDebugService implements IUGCDebugService {
    public static final UGCDebugService INSTANCE = new UGCDebugService();
    public final /* synthetic */ IUGCDebugService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public boolean enableDebugLabelShow() {
        return this.$$delegate_0.enableDebugLabelShow();
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public void showOverallDebugPanel(Activity activity, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_0.showOverallDebugPanel(activity, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public void showRecallDebugPanel(Activity activity, Aweme aweme, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_0.showRecallDebugPanel(activity, aweme, enterFrom, str);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService
    public String tryGetRecallReason(Aweme aweme, boolean z) {
        return this.$$delegate_0.tryGetRecallReason(aweme, z);
    }

    public UGCDebugService() {
        IUGCDebugService uGCLocalService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getUGCLocalService();
        this.$$delegate_0 = uGCLocalService == null ? new UGCDebugServiceDefault() : uGCLocalService;
    }
}
