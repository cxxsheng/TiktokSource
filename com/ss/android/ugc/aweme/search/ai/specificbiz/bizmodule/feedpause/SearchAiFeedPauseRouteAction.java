package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause;

import X.C1201460hGH;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes20.dex */
public final class SearchAiFeedPauseRouteAction implements IRouteAction {
    public static final C1201460hGH Companion = new Object() { // from class: X.0hGH
    };

    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r12, java.lang.String r13, android.os.Bundle r14) {
        /*
            r11 = this;
            r3 = 0
            if (r14 == 0) goto L37
            java.lang.String r0 = "placeholder"
            java.lang.String r6 = r14.getString(r0)
        L9:
            java.lang.String r9 = ""
            if (r14 == 0) goto L15
            java.lang.String r0 = "enter_from"
            java.lang.String r7 = r14.getString(r0)
            if (r7 != 0) goto L16
        L15:
            r7 = r9
        L16:
            if (r14 == 0) goto L20
            java.lang.String r0 = "enter_from_second"
            java.lang.String r8 = r14.getString(r0)
            if (r8 != 0) goto L21
        L20:
            r8 = r9
        L21:
            if (r14 == 0) goto L2c
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r14.getString(r0)
            if (r0 == 0) goto L2c
            r9 = r0
        L2c:
            if (r14 == 0) goto L5a
            java.lang.String r0 = "feed_pause_info"
            java.lang.String r1 = r14.getString(r0)
            if (r1 == 0) goto L5a
            goto L39
        L37:
            r6 = r3
            goto L9
        L39:
            java.lang.Class<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo> r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo.class
            java.lang.Object r10 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L42
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo r10 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo) r10     // Catch: java.lang.Exception -> L42
            goto L4f
        L42:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.FeedPauseFeedInfo$Companion"
            java.lang.String r0 = "toFeedInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            r10 = r3
        L4f:
            if (r10 == 0) goto L5a
            java.lang.String r0 = "feed_pause_info_bitmap"
            byte[] r0 = r14.getByteArray(r0)
            r10.LJI = r0
            goto L5b
        L5a:
            r10 = r3
        L5b:
            X.0hGD r5 = new X.0hGD
            r5.<init>(r6, r7, r8, r9, r10)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseSearchAiMiddleFragment r2 = new com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseSearchAiMiddleFragment
            r2.<init>()
            r2.setParams(r5)
            boolean r0 = r12 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La2
            androidx.fragment.app.FragmentActivity r12 = (androidx.fragment.app.FragmentActivity) r12
        L6e:
            if (r12 != 0) goto La0
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7b
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        L7b:
            if (r3 == 0) goto L9a
            boolean r0 = r3.isDestroyed()
            if (r0 != 0) goto L97
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L97
            androidx.fragment.app.FragmentManager r1 = r3.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "SearchAiFeedPauseRouteAction"
            r2.show(r1, r0)
        L97:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L9a:
            java.lang.String r0 = "Can't show FeedPauseSearchAiMiddleFragment without a FragmentActivity"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            goto L97
        La0:
            r3 = r12
            goto L7b
        La2:
            r12 = r3
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.SearchAiFeedPauseRouteAction.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
