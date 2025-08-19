package com.ss.android.ugc.aweme.im.business.danmuemojipage;

import X.C1736940vBx;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DanmuEmojiRoute extends BaseActionbarRoute {
    public static final C1736940vBx Companion = new Object() { // from class: X.0vBx
    };

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a A[PHI: r2
      0x002a: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:14:0x0027, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getEnterChatFromSession(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L26
            java.util.Map r1 = r5.getLogExtras()
            if (r1 == 0) goto L26
            java.lang.String r0 = "enter_chat_from"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
        L11:
            java.util.Map r1 = r5.getLogExtras()
            if (r1 == 0) goto L2a
            java.lang.String r0 = "enter_from"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L1f:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto L2c
            return r2
        L26:
            r2 = r3
            if (r5 == 0) goto L2a
            goto L11
        L2a:
            r1 = r3
            goto L1f
        L2c:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L43
            java.lang.String r0 = "chat"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L43
            java.lang.String r0 = "chat_half"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L43
            return r1
        L43:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiRoute.getEnterChatFromSession(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (PlatformAbility.LIZIZ.getPad().isPad()) {
            DanmuEmojiUtil.LJIIL("isPad, not show danmu acb entrance");
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doAction(android.content.Context r16, java.lang.String r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiRoute.doAction(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
