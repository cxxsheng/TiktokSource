package com.ss.android.ugc.aweme.download.component_api;

import com.ss.android.ugc.aweme.download.component_api.ab.DownloadComponentSettings;
import com.ss.android.ugc.aweme.download.component_api.ab.DownloadPathExperiment;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloadServiceManager {
    public static final DownloadServiceManager INSTANCE = new DownloadServiceManager();
    public static final Lazy downloadService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(451));
    public static final boolean isAutoRemoveListener;
    public static final int retryExpCount;

    public final int getRetryExpCount() {
        return retryExpCount;
    }

    public final boolean isAutoRemoveListener() {
        return isAutoRemoveListener;
    }

    public final IDownloadService getDownloadService() {
        Object value = downloadService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IDownloadService) value;
    }

    public final boolean isOptimizeDownloadPath() {
        Lazy lazy = DownloadPathExperiment.LIZ;
        return ((Boolean) DownloadPathExperiment.LIZ.getValue()).booleanValue();
    }

    static {
        int i;
        if (DownloadComponentSettings.isEnable()) {
            i = 3;
        } else {
            i = 0;
        }
        retryExpCount = i;
        isAutoRemoveListener = DownloadComponentSettings.isEnable();
    }
}
