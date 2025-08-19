package com.bytedance.ies.bullet.service.router;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DefaultRouterInterceptor implements IRouterInterceptor {
    @Override // com.bytedance.ies.bullet.service.router.IRouterInterceptor
    public final boolean onRouter(Uri bulletUri) {
        Intrinsics.checkNotNullParameter(bulletUri, "bulletUri");
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.router.IRouterInterceptor
    public final boolean onPrepare(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.isHierarchical() && !TextUtils.isEmpty(uri.getScheme()) && !TextUtils.isEmpty(uri.getHost())) {
            return true;
        }
        return false;
    }
}
