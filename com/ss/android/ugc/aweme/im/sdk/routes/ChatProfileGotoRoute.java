package com.ss.android.ugc.aweme.im.sdk.routes;

import X.C1018230cUk;
import X.C1838840xqJ;
import X.InterfaceC1749770vWe;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes17.dex */
public final class ChatProfileGotoRoute implements IRouteAction, IInterceptor {
    public static final C1018230cUk Companion = new Object() { // from class: X.0cUk
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "ChatProfileGotoRoute";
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
            if (TextUtils.equals("/group/detail", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptRoute(android.content.Context r11, com.bytedance.router.RouteIntent r12) {
        /*
            r10 = this;
            java.lang.String r1 = "conversation_id"
            r2 = 0
            if (r12 == 0) goto L1d
            android.content.Intent r0 = r12.getExtra()
            if (r0 == 0) goto L1d
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L1d
            java.lang.String r0 = r0.getString(r1)
        L15:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r9 = 0
            if (r0 == 0) goto L1f
            return r9
        L1d:
            r0 = r2
            goto L15
        L1f:
            X.14qf r3 = X.C1723450uqC.LIZ()
            if (r12 == 0) goto Lc5
            android.content.Intent r0 = r12.getExtra()
            if (r0 == 0) goto L37
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L49
        L37:
            android.content.Intent r0 = r12.getExtra()
            if (r0 == 0) goto Lc5
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto Lc5
            java.lang.String r0 = "cid"
            java.lang.String r0 = r1.getString(r0)
        L49:
            com.bytedance.im.core.model.Conversation r8 = r3.LJII(r0)
            if (r8 == 0) goto Lc0
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto Lc3
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto Lc3
            java.lang.String r0 = "a:s_group_create_type"
            java.lang.Object r7 = r1.get(r0)
            java.lang.String r7 = (java.lang.String) r7
        L63:
            X.0azC r6 = X.C960240azD.LIZ
            boolean r0 = r6.LIZ()
            r5 = 1
            if (r0 == 0) goto Lc1
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L78
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLLJ(r8)
            if (r0 == 0) goto L7e
        L78:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfilePageConfig.LIZ(r8)
            if (r0 == 0) goto Lc1
        L7e:
            r4 = 1
        L7f:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_PROFILE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "groupType:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ",enable:"
            r1.append(r0)
            boolean r0 = r6.LIZ()
            r1.append(r0)
            java.lang.String r0 = ",hasUpgrade:"
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLLJ(r8)
            r1.append(r0)
            java.lang.String r0 = ",isSmallGroup:"
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfilePageConfig.LIZ(r8)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r2)
            if (r4 != 0) goto Lc7
            boolean r0 = X.C966320b91.LIZ(r8)
            if (r0 != 0) goto Lc7
        Lc0:
            return r9
        Lc1:
            r4 = 0
            goto L7f
        Lc3:
            r7 = r2
            goto L63
        Lc5:
            r0 = r2
            goto L49
        Lc7:
            if (r12 == 0) goto Ldb
            java.lang.String r1 = r12.getUrl()
            android.content.Intent r0 = r12.getExtra()
            if (r0 == 0) goto Ld7
            android.os.Bundle r2 = r0.getExtras()
        Ld7:
            r10.open(r11, r1, r2)
            return r5
        Ldb:
            r1 = r2
            goto Ld7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.routes.ChatProfileGotoRoute.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        String string2;
        String string3;
        if (context == null) {
            return null;
        }
        if (bundle != null) {
            string = bundle.getString("enter_from");
        } else {
            string = null;
        }
        InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
        if (bundle != null) {
            string2 = bundle.getString("conversation_id");
            if (string2 == null) {
                string2 = bundle.getString("cid");
            }
            string3 = bundle.getString("quit");
        } else {
            string2 = null;
            string3 = null;
        }
        interfaceC1749770vWeLJFF.LJJ(context, string2, string3, string);
        return null;
    }
}
