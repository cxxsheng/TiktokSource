package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C1571740qtV;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BDASdkAdThreadExecutorDepend extends C1571740qtV {
    @Override // X.C1571740qtV, com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend
    public final ExecutorService getIOThreadExecutor() {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return iOExecutor;
    }

    @Override // X.C1571740qtV, com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend
    public final ExecutorService getNormalThreadExecutor() {
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        return defaultExecutor;
    }
}
