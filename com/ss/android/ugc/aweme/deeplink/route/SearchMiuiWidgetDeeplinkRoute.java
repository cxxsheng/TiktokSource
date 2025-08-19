package com.ss.android.ugc.aweme.deeplink.route;

import X.C1118810f6y;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS188S1200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchMiuiWidgetDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1118810f6y Companion = new Object() { // from class: X.0f6y
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("search", "com.ss.android.ugc.aweme.search.activity.SearchResultActivity"), TuplesKt.to("homepage", "com.ss.android.ugc.aweme.main.MainActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "homepage";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        return super.parseParamsFromUri(uri);
    }

    private final Intent getHomepageIntent(Context context) {
        Uri.Builder builderBuildUpon = Uri.parse("aweme://main").buildUpon();
        if (context != null) {
            ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return iSearchServiceLIZ.LLLIIIL(context, uriBuild);
        }
        return null;
    }

    public final boolean shouldInterceptJumpToSearch(Context context) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(context, 146));
            return true;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(context, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.net.Uri getSearchUri(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto La
            int r0 = r6.length()     // Catch: java.lang.Exception -> L33
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 == 0) goto L1c
            java.lang.String r0 = "aweme://search"
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L33
            android.net.Uri$Builder r0 = r0.buildUpon()     // Catch: java.lang.Exception -> L33
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Exception -> L33
            return r0
        L1c:
            android.net.Uri r0 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L33
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Exception -> L33
            java.lang.String r0 = "snssdk1128"
            r1.scheme(r0)     // Catch: java.lang.Exception -> L33
            java.lang.String r0 = "search"
            r1.authority(r0)     // Catch: java.lang.Exception -> L33
            android.net.Uri r0 = r1.build()     // Catch: java.lang.Exception -> L33
            return r0
        L33:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.dee.rou.sea70"
            java.lang.String r0 = "gseauri"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "search widget parse url error"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.deeplink.route.SearchMiuiWidgetDeeplinkRoute.getSearchUri(java.lang.String):android.net.Uri");
    }

    private final Intent getSearchIntent(Context context, String str) {
        Uri searchUri;
        if (context != null && (searchUri = getSearchUri(str)) != null) {
            return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIIL(context, searchUri);
        }
        return null;
    }

    private final Intent getIntentInner(Context context, String str) {
        ISearchService.LIZ.getClass();
        if (ISearchService.Companion.LIZIZ() == null) {
            Hive.INSTANCE.loadServiceByUser(ISearchService.class, "search", new ALambdaS188S1200000_25(this, context, str, 0));
            return null;
        }
        return buildIntent(!shouldInterceptJumpToSearch(context), context, str);
    }

    public final Intent buildIntent(boolean z, Context context, String str) {
        if (z) {
            Intent searchIntent = getSearchIntent(context, str);
            if (searchIntent == null) {
                return null;
            }
            return searchIntent.addFlags(268468224);
        }
        Intent homepageIntent = getHomepageIntent(context);
        if (homepageIntent == null) {
            return null;
        }
        return homepageIntent.addFlags(603979776);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        try {
            return getIntentInner(context, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea70", "gint2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, getIntent(context, str, bundle));
                z = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea70", "op", "java/lang/Exception", ProfileManager.VERSION);
                z = false;
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
