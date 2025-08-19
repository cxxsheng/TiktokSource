package com.bytedance.android.shopping.new_cart.router;

import X.C360200DxX;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NewNativeCartRouter implements IECRouter {
    public static long LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(441));

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ecom_cart";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final android.content.Context r28, final android.net.Uri r29) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.router.NewNativeCartRouter.LIZ(android.content.Context, android.net.Uri):void");
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(Context context, Uri uri, boolean z) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            if (System.currentTimeMillis() - LIZIZ < 1500) {
                return true;
            }
            LIZIZ = System.currentTimeMillis();
        }
        if (ECAppInfoService.INSTANCE.isLegou()) {
            String queryParameter = uri.getQueryParameter("new_source_type");
            if (queryParameter == null) {
                queryParameter = "";
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                C360200DxX.LIZ(activity, queryParameter, new ALambdaS281S0300000_7(this, context, uri, 47), AFLambdaS303S0000000_7.get$arr$(442));
            }
            return true;
        }
        LIZ(context, uri);
        return true;
    }
}
