package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;

/* loaded from: classes31.dex */
public final class PublicGroupCreateRouteInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals("im", host)) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path = uri.getPath();
            }
            if (TextUtils.equals("/public_group_create", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptRoute(android.content.Context r17, com.bytedance.router.RouteIntent r18) {
        /*
            r16 = this;
            r8 = 0
            if (r18 == 0) goto L17
            android.content.Intent r0 = r18.getExtra()
            if (r0 == 0) goto L17
            android.os.Bundle r4 = r0.getExtras()
        Ld:
            X.0xhG r2 = X.C1833230xhG.LIZ
            boolean r0 = r2.LIZLLL(r4)
            r3 = 0
            if (r0 != 0) goto L19
            return r3
        L17:
            r4 = r8
            goto Ld
        L19:
            boolean r0 = r2.LIZLLL(r4)
            java.lang.String r1 = "biz_scene"
            if (r0 == 0) goto L43
            if (r4 == 0) goto L75
            java.lang.String r0 = r4.getString(r1)
        L27:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L5c
            java.lang.String r0 = "check_source"
            int r0 = X.C1833230xhG.LIZJ(r2, r4, r0)
            if (r0 <= 0) goto L5c
            if (r4 == 0) goto L5a
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r4.getString(r0)
        L3d:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L5c
        L43:
            r3 = 1
        L44:
            java.lang.String r0 = "biz_line"
            int r2 = X.C1833230xhG.LIZJ(r2, r4, r0)
            if (r4 == 0) goto L58
            java.lang.String r1 = r4.getString(r1)
        L50:
            java.lang.String r0 = "open_create_public_group_page"
            X.C1833230xhG.LJ(r2, r3, r0, r1, r8)
            r0 = r3 ^ 1
            return r0
        L58:
            r1 = r8
            goto L50
        L5a:
            r0 = r8
            goto L3d
        L5c:
            com.bytedance.dux.toast.DuxToastV2 r5 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            android.content.Context r6 = X.C1740710vI2.LIZJ()
            r0 = 2131837364(0x7f1141b4, float:1.930792E38)
            java.lang.String r7 = X.C817760Vvn.LJFF(r0)
            r10 = 0
            r14 = 252(0xfc, float:3.53E-43)
            r9 = r8
            r11 = r10
            r12 = r8
            r13 = r10
            r15 = r8
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L44
        L75:
            r0 = r8
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteInterceptor.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
