package com.ss.android.ugc.aweme.qrcode.logic;

import X.C1381380lwT;
import X.C19404610p7;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.qrcode.userqr.UserQRActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class QRCodeRouteInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "QRCodeRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual(host, "qrcodev2");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Class<?> cls;
        Intent extra;
        if (!C1381380lwT.LIZ()) {
            RelationLog.i("qr_log", "privacy check not passed，intercept open qrcode page");
            return true;
        }
        Activity previousActivity = ActivityStack.getPreviousActivity();
        Bundle extras = null;
        if (previousActivity != null) {
            cls = previousActivity.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls, UserQRActivity.class) && !previousActivity.isFinishing()) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                topActivity.finish();
            }
            RelationLog.i("qr_log", "open qr by close current");
            return true;
        }
        Activity topActivity2 = ActivityStack.getTopActivity();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || iAccountUserServiceUserService.isLogin()) {
            return false;
        }
        if (topActivity2 != null) {
            final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(topActivity2, routeIntent, 93);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("router showLogin with: ");
            sb.append(topActivity2.getClass().getName());
            C19404610p7.LIZ(StringBuilderCache.release(sb));
            if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                extras = extra.getExtras();
            }
            AccountProxyService.showLogin(topActivity2, "homepage_hot", "plus_cell", extras, new AccountProxyService.OnLoginCallback() { // from class: X.10p6
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C19404610p7.LIZ("router login onResultOK");
                    aLambdaS563S0200000_38.invoke();
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    C19404610p7.LIZ("router login onResultCancelled");
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }
            });
            return true;
        }
        C19404610p7.LIZ("router showLogin failed, no activity valid");
        return true;
    }
}
