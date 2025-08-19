package com.ss.android.ugc.appdownload.api;

import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.aweme.download.component_api.ab.DownloadComponentSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AppDownloadServiceManager {
    public static final AppDownloadServiceManager INSTANCE = new AppDownloadServiceManager();
    public static final Lazy appDownloadService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(317));
    public static final int retryExpCount;

    public final int getRetryExpCount() {
        return retryExpCount;
    }

    public final IAppDownloadService getAppDownloadService() {
        Object value = appDownloadService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAppDownloadService) value;
    }

    static {
        int i;
        if (DownloadComponentSettings.isEnable()) {
            i = 3;
        } else {
            i = 0;
        }
        retryExpCount = i;
    }
}
