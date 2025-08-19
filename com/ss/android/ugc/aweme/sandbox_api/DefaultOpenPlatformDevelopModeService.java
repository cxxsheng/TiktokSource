package com.ss.android.ugc.aweme.sandbox_api;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DefaultOpenPlatformDevelopModeService implements IOpenPlatformDevelopModeService {
    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean exitDevelopMode(String closeReason, String from, boolean z) {
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
        Intrinsics.checkNotNullParameter(from, "from");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final List<String> getBindDevelopAppListCache() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean hasDevelopModeFileMark() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDebugBindMiniApp(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDebugMpInDevelopMode(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDevelopMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDevelopModeBindUser() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isSandboxBindMiniApp(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isSandboxMpInDevelopMode(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean shouldDevelopModeEntranceVisible() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final void tryInitDevelopMode(List<String> pathList) {
        Intrinsics.checkNotNullParameter(pathList, "pathList");
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final Interceptor getSandboxInterceptor() {
        return new Interceptor() { // from class: com.ss.android.ugc.aweme.sandbox_api.DefaultOpenPlatformDevelopModeService.getSandboxInterceptor.1
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) {
                return chain.proceed(chain.request());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final void getLatestBindDevelopAppList(Function1<? super List<String>, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        onSuccess.invoke(CollectionsKt__CollectionsKt.emptyList());
    }
}
