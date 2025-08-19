package com.ss.android.ugc.aweme.notification.utils;

import X.C158W;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes37.dex */
public final class BackToNotificationDetailWithTrace implements IRouteAction {
    public static final C158W Companion = new Object() { // from class: X.158W
    };
    public static int enterFrom;

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r9, java.lang.String r10, android.os.Bundle r11) {
        /*
            r8 = this;
            if (r9 != 0) goto L5
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L5:
            int r1 = com.ss.android.ugc.aweme.notification.utils.BackToNotificationDetailWithTrace.enterFrom
            r0 = 1
            if (r1 == r0) goto L52
            if (r1 == 0) goto L76
            r0 = 3
            java.lang.String r7 = "通知消息"
            if (r1 != r0) goto L27
            java.lang.String r0 = "aweme://user/homepage"
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r9, r0)
            r0.open()
            X.0XKr r2 = X.C851220XKr.LIZIZ
            int r1 = r2.LJFF()
            r0 = 0
            r2.LJIIJJI(r9, r1, r7, r0)
        L24:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L27:
            r6 = 6
            r5 = 5
            r4 = 4
            r3 = 2
            if (r1 == r3) goto L33
            if (r1 == r5) goto L33
            if (r1 == r4) goto L33
            if (r1 != r6) goto L24
        L33:
            X.0XKr r2 = X.C851220XKr.LIZIZ
            int r1 = r2.LJFF()
            int r0 = com.ss.android.ugc.aweme.notification.utils.BackToNotificationDetailWithTrace.enterFrom
            if (r0 == r3) goto L4f
            if (r0 == r4) goto L4c
            if (r0 == r5) goto L49
            if (r0 != r6) goto L4f
            java.lang.String r0 = "personal_navigation"
        L45:
            r2.LJIIJJI(r9, r1, r7, r0)
            goto L24
        L49:
            java.lang.String r0 = "personal_homepage"
            goto L45
        L4c:
            java.lang.String r0 = "notification_navigation"
            goto L45
        L4f:
            java.lang.String r0 = "homepage_navigation"
            goto L45
        L52:
            java.lang.String r1 = "aweme://main"
            java.lang.String r0 = "push_enter_chat"
            X.16ET r3 = X.C1726060uuP.LIZ(r1, r0)
            android.content.Intent r2 = r3.LIZJ
            java.lang.String r1 = "com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB"
            java.lang.String r0 = "NOTIFICATION"
            r2.putExtra(r1, r0)
            android.content.Intent r2 = r3.LIZJ
            java.lang.String r1 = "route_cid"
            java.lang.String r0 = "BackToNotificationDetailWithTrace_open_IM_TAB"
            r2.putExtra(r1, r0)
            android.content.Intent r1 = r3.LIZJ
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r1.addFlags(r0)
            r3.LIZIZ()
        L76:
            java.lang.String r0 = "aweme://notification"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r9, r0)
            int r0 = X.AnonymousClass0356.LIZ
            int r1 = r0 + 1000
            java.lang.String r0 = "from_where"
            r2.withParam(r0, r1)
            r2.open()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.utils.BackToNotificationDetailWithTrace.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
