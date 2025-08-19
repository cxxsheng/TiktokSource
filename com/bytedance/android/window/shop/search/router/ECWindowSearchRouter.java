package com.bytedance.android.window.shop.search.router;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowSearchRouter implements IECRouter {
    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "goods/shop/search";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, z, null, new ALambdaS487S0200000_14(context, uri, 92), AFLambdaS311S0000000_14.get$arr$(496));
        return true;
    }
}
