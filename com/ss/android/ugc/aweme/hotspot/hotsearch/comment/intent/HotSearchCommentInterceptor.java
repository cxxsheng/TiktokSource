package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent;

import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class HotSearchCommentInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "HotSearchCommentInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        String path;
        if (routeIntent == null || (uri = routeIntent.getUri()) == null || (path = uri.getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "hotspot/comment", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062 A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:11:0x0033, B:13:0x0039, B:15:0x0047, B:18:0x0059, B:20:0x0062), top: B:34:0x0033 }] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0e2u] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptRoute(android.content.Context r14, com.bytedance.router.RouteIntent r15) {
        /*
            r13 = this;
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            r1 = 0
            if (r15 == 0) goto Lae
            java.lang.String r6 = r15.getUrl()
            if (r6 == 0) goto Lae
            com.ss.android.ugc.aweme.hotspot.utils.HotSpotDetailPageType r2 = com.ss.android.ugc.aweme.hotspot.utils.HotSpotDetailPageType.HOTSPOT_COMMENT
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.C1077980e37.LIZJ = r2
            java.lang.String r0 = ""
            X.C1077980e37.LIZLLL = r0
            com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState r0 = com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState.INTERCEPTOR_START
            X.C1077980e37.LIZ(r0, r1)
            X.0e2u r8 = new X.0e2u
            android.content.Intent r0 = r15.getExtra()
            r2 = 0
            if (r0 == 0) goto L31
            android.os.Bundle r0 = r0.getExtras()
        L2c:
            r8.<init>(r6, r0)
            r5 = 1
            goto L33
        L31:
            r0 = r2
            goto L2c
        L33:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r6)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L62
            android.net.Uri r7 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r7.getHost()     // Catch: java.lang.Exception -> L67
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L62
            java.lang.String r6 = r7.getHost()     // Catch: java.lang.Exception -> L67
            java.lang.String r7 = r7.getPath()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "hotspot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L6f
            if (r7 == 0) goto L6f
            java.lang.String r6 = "comment"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r6, r1, r0, r2)     // Catch: java.lang.Exception -> L67
            if (r0 != r5) goto L6f
        L62:
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam r2 = r8.LIZ()     // Catch: java.lang.Exception -> L67
            goto L6f
        L67:
            r7 = move-exception
            java.lang.String r6 = "c.s.a.u.aw.hot.hot1.com4.int10.hot7"
            java.lang.String r0 = "bupar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r0, r3, r4)
        L6f:
            java.lang.String r6 = "hotspot_discuss_page_click_pv"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.util.Map r7 = r0.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.hotspot.HotSpotMobHelper"
            java.lang.String r9 = "com.ss.android.ugc.aweme.hotspot.HotSpotMobHelper"
            java.lang.String r10 = "mobEnterDiscussPage"
            java.lang.String r11 = "()V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            if (r2 == 0) goto Lae
            java.lang.String r0 = r2.getPreviousPage()
            X.C1077980e37.LIZLLL = r0
            if (r14 == 0) goto Lad
            com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState r0 = com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState.CALL_START_ACTIVITY
            X.C1077980e37.LIZ(r0, r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity> r0 = com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity.class
            r1.<init>(r14, r0)
            java.lang.String r0 = "extra_hot_search_comment_param"
            r1.putExtra(r0, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r14, r1)     // Catch: java.lang.Exception -> La5
            return r5
        La5:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.u.aw.hot.hot1.com4.hot41"
            java.lang.String r0 = "lauhotseacom1ac"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r3, r4)
        Lad:
            return r5
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentInterceptor.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
