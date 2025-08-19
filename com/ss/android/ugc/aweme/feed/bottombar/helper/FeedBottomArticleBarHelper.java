package com.ss.android.ugc.aweme.feed.bottombar.helper;

import O.O;
import X.C1690690tzM;
import X.C16DV;
import X.C1975207hj;
import X.C19M0;
import X.C19M3;
import X.C19M5;
import X.C19M7;
import X.C19MS;
import X.C440190H7u;
import Y.ACallableS27S1100000_44;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.alog.middleware.ALogService;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.api.TouTiaoNewAttributionReporter;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.SpareOpenAppSchemaItem;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.ToutiaoReadingBarExtra;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.fragment.ClientParamsConfig;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.android.ugc.aweme.feed.quick.presenter.BottomBarDiversionController;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ReadingBarStruct;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedBottomArticleBarHelper {
    public static final FeedBottomArticleBarHelper LIZ = new FeedBottomArticleBarHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(485));
    public static final String LIZJ = "general_daoliu";
    public static final String LIZLLL = "radical_daoliu";
    public static final String LJ = "aweme://lynxview";
    public static final String LJFF = "aweme://webview";
    public static final String LJI = "sslocal://microapp";
    public static final String LJII = "aweme://toutiao_panel";
    public static C19M5 LJIIIIZZ;
    public static final TransmitHandler LJIIIZ;
    public static C19M7 LJIIJ;
    public static ApplicationInfo LJIIJJI;
    public static ApplicationInfo LJIIL;
    public static long LJIILIIL;
    public static long LJIILJJIL;
    public static final long LJIILL;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.VideoItemParams LJIIIZ() {
        /*
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r1 = r0.getCurrentActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            r2 = 0
            if (r0 == 0) goto L2a
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L2a
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = (com.ss.android.ugc.aweme.feed.services.ICommonFeedService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r0.tryGetCurVideoItemParams(r1)
        L22:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto L29
            r2 = r1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r2
        L29:
            return r2
        L2a:
            r1 = r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIIIZ():com.ss.android.ugc.aweme.feed.model.VideoItemParams");
    }

    public static boolean LJIIJ() {
        boolean z = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "feed_bottom_article_ask_dialog_not_ask_again", 0).getBoolean("not_ask_again", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasChooseNotAskAgain: ");
        sb.append(z);
        ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LJIIJJI() {
        boolean z = false;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "feed_bottom_article_ask_dialog_not_ask_again", 0);
        if (sharedPreferences.getBoolean("not_ask_again", false) && Intrinsics.areEqual(sharedPreferences.getString("read_scene", ""), "NOT_CHOOSE_DEFAULT_IN_AWEME")) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasChooseNotAskAgainDefault: ");
        sb.append(z);
        ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LJIIL() {
        boolean z = false;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "feed_bottom_article_ask_dialog_not_ask_again", 0);
        if (sharedPreferences.getBoolean("not_ask_again", false) && Intrinsics.areEqual(sharedPreferences.getString("read_scene", ""), "READ_IN_AWEME")) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasChooseReadInAweme: ");
        sb.append(z);
        ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LJIILIIL() {
        boolean z = false;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "feed_bottom_article_ask_dialog_not_ask_again", 0);
        if (sharedPreferences.getBoolean("not_ask_again", false) && Intrinsics.areEqual(sharedPreferences.getString("read_scene", ""), "READ_IN_TOUTIAO")) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasChooseReadInToutiao: ");
        sb.append(z);
        ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb));
        return z;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedBottomArticleBarHelper_<clinit>_mHandler");
        LJIIIZ = transmitHandler;
        Keva.getRepo("diversion_hint_status");
        LJIILL = TimeUnit.SECONDS.toMillis(20L);
    }

    public static String LIZLLL() {
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        Integer numValueOf;
        VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
        String from = null;
        if (videoItemParamsLJIIIZ != null && (feedParamLJJ2 = videoItemParamsLJIIIZ.LJJ()) != null && (numValueOf = Integer.valueOf(feedParamLJJ2.getPageType())) != null) {
            if (numValueOf.intValue() == 0) {
                return "feed";
            }
            if (numValueOf.intValue() == 9) {
                return "search";
            }
        }
        VideoItemParams videoItemParamsLJIIIZ2 = LJIIIZ();
        if (videoItemParamsLJIIIZ2 != null && (feedParamLJJ = videoItemParamsLJIIIZ2.LJJ()) != null) {
            from = feedParamLJJ.getFrom();
        }
        if (Intrinsics.areEqual(from, "from_profile_self") || Intrinsics.areEqual(from, "from_profile_other")) {
            return "aweme_mine";
        }
        return "other";
    }

    public static boolean LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct != null && readingBarStruct.openAppSchema != null) {
            return ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.news");
        }
        return false;
    }

    public static boolean LJIILJJIL(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, LJII, false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILL(String str) {
        if (TextUtils.isEmpty(str) || str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "liandong_extra", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILLIIL(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, LJ, false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIZILJ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, LJI, false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LJIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C19M3.LIZ(ReadingBarDataHelperKt.LIZIZ(aweme)) && !LIZJ(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJIJI(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, LJFF, false, 2, null)) {
            return false;
        }
        return true;
    }

    public static String LJFF(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            if (readingBarStruct != null) {
                str = readingBarStruct.openAppSchema;
            } else {
                str = null;
            }
            if (str != null) {
                return "radical_daoliu";
            }
            return LJ(aweme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "genmicpat1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIIJ()) {
            if (LJIILIIL() && LIZJ(aweme)) {
                return LIZLLL;
            }
            return LIZJ;
        }
        if (LIZJ(aweme)) {
            return LIZLLL;
        }
        return LIZJ;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        ReadingBarStruct readingBarStruct;
        String str;
        if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null && (str = readingBarStruct.extra) != null) {
            try {
                if (new JSONObject(str).optInt("enable_prefetch", 0) != 1) {
                    return false;
                }
                return true;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "gser1enapre3", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static String LJII(Aweme aweme) {
        String queryParameter;
        Uri uri;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null) {
            return "";
        }
        try {
            Uri uri2 = Uri.parse(readingBarStruct.openUrl);
            if (!LJIILLIIL(aweme) && !LJIJI(aweme) && !LJIILJJIL(aweme)) {
                if (!LJIIZILJ(aweme) || (uri = Uri.parse(O.C("http://", uri2.getQueryParameter("start_page")))) == null || (queryParameter = uri.getQueryParameter("log_data")) == null) {
                    return "";
                }
            } else {
                queryParameter = Uri.parse(uri2.getQueryParameter("url")).getQueryParameter("log_data");
                if (queryParameter == null) {
                    return "";
                }
            }
            return queryParameter;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "gld", "java/lang/Exception", ProfileManager.VERSION);
        }
        return "";
    }

    public static boolean LJJIIJZLJL(Aweme aweme) {
        Boolean boolValueOf;
        C19M7 c19m7;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[shouldShowAskDialog] hasMoreTargetApp = ");
        sb.append(C19M3.LIZ(ReadingBarDataHelperKt.LIZIZ(aweme)));
        sb.append(", canJumpToTouTiaoApp = ");
        sb.append(LIZJ(aweme));
        sb.append(", strategy.shouldShowAskDialog = ");
        C19M7 c19m72 = LJIIJ;
        if (c19m72 != null) {
            boolValueOf = Boolean.valueOf(c19m72.LIZIZ(aweme));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb));
        if (!LJIJ(aweme) || (c19m7 = LJIIJ) == null || !c19m7.LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.pm.ApplicationInfo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJJIIZ(android.content.Context r12) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIILIIL
            long r3 = r3 - r0
            long r1 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIILL
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r7 = 128(0x80, float:1.794E-43)
            java.lang.String r4 = "c.s.a.u.aw.f.bo.h.fee12"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Exception"
            r11 = 0
            if (r0 > 0) goto L51
            android.content.pm.ApplicationInfo r10 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIIJJI
        L1d:
            long r8 = android.os.SystemClock.elapsedRealtime()
            long r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIILJJIL
            long r8 = r8 - r0
            long r5 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIILL
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 > 0) goto L32
            android.content.pm.ApplicationInfo r11 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIIL
        L2c:
            if (r10 == 0) goto L73
            if (r11 == 0) goto L70
            r0 = 1
            return r0
        L32:
            android.content.pm.PackageManager r1 = r12.getPackageManager()     // Catch: java.lang.Exception -> L4a
            if (r1 == 0) goto L2c
            java.lang.String r0 = "com.ss.android.article.lite"
            android.content.pm.ApplicationInfo r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(r1, r0, r7)     // Catch: java.lang.Exception -> L4a
            if (r2 == 0) goto L2c
            long r0 = android.os.SystemClock.elapsedRealtime()
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIILJJIL = r0
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIIL = r2
            r11 = r2
            goto L2c
        L4a:
            r1 = move-exception
            java.lang.String r0 = "toutialitapki"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
            goto L2c
        L51:
            android.content.pm.PackageManager r1 = r12.getPackageManager()     // Catch: java.lang.Exception -> L68
            if (r1 == 0) goto L6e
            java.lang.String r0 = "com.ss.android.article.news"
            android.content.pm.ApplicationInfo r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(r1, r0, r7)     // Catch: java.lang.Exception -> L68
            if (r10 == 0) goto L6e
            long r0 = android.os.SystemClock.elapsedRealtime()
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIILIIL = r0
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIIJJI = r10
            goto L1d
        L68:
            r1 = move-exception
            java.lang.String r0 = "toutiaapki"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
        L6e:
            r10 = r11
            goto L1d
        L70:
            r0 = 13
            return r0
        L73:
            if (r11 == 0) goto L78
            r0 = 35
            return r0
        L78:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJJIIZ(android.content.Context):int");
    }

    public static void LIZIZ(Aweme aweme) {
        String str;
        String str2;
        String str3;
        Uri.Builder builderBuildUpon;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        Uri uriBuild = null;
        if (readingBarStruct != null) {
            str = readingBarStruct.openAppSchema;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "mp_enter", false, 2, (Object) null)) {
                try {
                    ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
                    if (readingBarStruct2 != null) {
                        str2 = readingBarStruct2.openUrl;
                    } else {
                        str2 = null;
                    }
                    Uri uri = Uri.parse(str2);
                    ReadingBarStruct readingBarStruct3 = aweme.toutiaoReadingBar;
                    if (readingBarStruct3 != null) {
                        str3 = readingBarStruct3.openAppSchema;
                    } else {
                        str3 = null;
                    }
                    Uri uri2 = Uri.parse(str3);
                    String queryParameter = uri.getQueryParameter("bdp_log");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (uri2 == null) {
                        builderBuildUpon = null;
                    } else {
                        builderBuildUpon = uri2.buildUpon();
                    }
                    JSONObject jSONObject = new JSONObject(queryParameter);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "launch_from");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "location");
                    String strLJFF = LJFF(aweme);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{\"launch_from\": \"");
                    sb.append(string);
                    sb.append("\",\"location\": \"");
                    sb.append(string2);
                    sb.append("\",\"enter_micro_pattern\": \"");
                    sb.append(strLJFF);
                    sb.append("\"}");
                    String string3 = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
                    if (builderBuildUpon != null) {
                        builderBuildUpon.appendQueryParameter("mp_enter", string3);
                        builderBuildUpon.appendQueryParameter("source", "");
                        builderBuildUpon.appendQueryParameter("search_id", "");
                        builderBuildUpon.appendQueryParameter("main_group_id", "");
                    }
                    ReadingBarStruct readingBarStruct4 = aweme.toutiaoReadingBar;
                    if (readingBarStruct4 != null) {
                        if (builderBuildUpon != null) {
                            uriBuild = builderBuildUpon.build();
                        }
                        readingBarStruct4.openAppSchema = String.valueOf(uriBuild);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "apptsch", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(Aweme aweme) {
        String str;
        Uri uri;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "unknown";
        try {
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            Object obj = null;
            if (readingBarStruct != null) {
                str = readingBarStruct.openUrl;
            } else {
                str = null;
            }
            Uri uri2 = Uri.parse(str);
            if (!LJIILLIIL(aweme) && !LJIJI(aweme) && !LJIILJJIL(aweme)) {
                Uri uri3 = Uri.parse(O.C("http://", uri2.getQueryParameter("start_page")));
                if (uri3 != null) {
                    try {
                        objCreateFailure2 = uri3.getQueryParameter("diversion_type_v2");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.h.fee12", "gdivtyv2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                        obj = objCreateFailure2;
                    }
                    String str2 = (String) obj;
                    T t2 = str2;
                    if (str2 == null) {
                        t2 = (String) objectRef.element;
                    }
                    objectRef.element = t2;
                }
            } else {
                String queryParameter = uri2.getQueryParameter("url");
                if (queryParameter != null && (uri = Uri.parse(queryParameter)) != null) {
                    try {
                        objCreateFailure = uri.getQueryParameter("diversion_type_v2");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.bo.h.fee12", "gdivtyv2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    String str3 = (String) obj;
                    T t3 = str3;
                    if (str3 == null) {
                        t3 = (String) objectRef.element;
                    }
                    objectRef.element = t3;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "gdivtyv2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) objectRef.element;
    }

    public static String LJJIIZI(String str) throws JSONException, UnsupportedEncodingException {
        Uri uri;
        String queryParameter;
        Uri uri2;
        Integer numValueOf;
        String packageName;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        try {
            uri = Uri.parse(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "uex", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (uri == null || (uri2 = Uri.parse((queryParameter = uri.getQueryParameter("url")))) == null) {
            return str;
        }
        String queryParameter2 = uri2.getQueryParameter("liandong_extra");
        if (TextUtils.isEmpty(queryParameter2)) {
            return str;
        }
        JSONObject jSONObject = new JSONObject(queryParameter2);
        String packageName2 = null;
        if (currentActivity != null) {
            LIZ.getClass();
            numValueOf = Integer.valueOf(LJJIIZ(currentActivity));
        } else {
            numValueOf = null;
        }
        jSONObject.put("installed", numValueOf);
        jSONObject.put("enter_micro_pattern_result", LIZJ);
        LIZ.getClass();
        if (currentActivity == null) {
            packageName = null;
        } else {
            packageName = currentActivity.getPackageName();
        }
        if (Intrinsics.areEqual("com.ss.android.ugc.aweme", packageName)) {
            jSONObject.put("from_app_name", "aweme");
        } else {
            if (currentActivity != null) {
                packageName2 = currentActivity.getPackageName();
            }
            if (Intrinsics.areEqual("com.ss.android.ugc.aweme.lite", packageName2)) {
                jSONObject.put("from_app_name", "douyin_lite");
            } else {
                jSONObject.put("from_app_name", "");
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.String");
            String strEncode = URLEncoder.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            String strEncode2 = URLEncoder.encode(LJJIII(queryParameter, "liandong_extra", strEncode), "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
            str = LJJIII(str, "url", strEncode2);
            return str;
        }
        return str;
    }

    public static void LJIJJ(Aweme aweme, String str) {
        Task.call(new ACallableS27S1100000_44(aweme, str, 2), MobClickHelper.getExecutorService());
    }

    public static void LJJI(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        LJJII(context, aweme, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0194  */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r14, com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public static String LJJIII(String url, String key, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(key)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(key);
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(key);
            sb2.append('=');
            sb2.append(value);
            return regex.replace(url, StringBuilderCache.release(sb2));
        }
        return url;
    }

    public static void LJIL(Aweme aweme, boolean z, boolean z2) {
        List<SpareOpenAppSchemaItem> schemaList;
        String schema;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        ToutiaoReadingBarExtra toutiaoReadingBarExtraLIZIZ = ReadingBarDataHelperKt.LIZIZ(aweme);
        String str = null;
        if (toutiaoReadingBarExtraLIZIZ != null) {
            schemaList = toutiaoReadingBarExtraLIZIZ.getSchemaList();
        } else {
            schemaList = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[openAppDirectly] schemaList = ");
        sb.append(schemaList);
        ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb));
        if (schemaList != null) {
            for (SpareOpenAppSchemaItem spareOpenAppSchemaItem : schemaList) {
                String packageName = spareOpenAppSchemaItem.getPackageName();
                if (packageName != null && packageName.length() != 0 && (schema = spareOpenAppSchemaItem.getSchema()) != null && schema.length() != 0) {
                    if (ToolUtils.isInstalledApp(applicationContext, spareOpenAppSchemaItem.getPackageName())) {
                        try {
                            FeedBottomArticleBarHelper feedBottomArticleBarHelper = LIZ;
                            String schema2 = spareOpenAppSchemaItem.getSchema();
                            feedBottomArticleBarHelper.getClass();
                            LJJ(applicationContext, aweme, schema2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[openAppDirectly] schemaList open package: ");
                            sb2.append(spareOpenAppSchemaItem.getPackageName());
                            ALogService.LIZLLL("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb2));
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "opappdir3", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[openAppDirectly] schemaList exception = ");
                            sb3.append(e.getMessage());
                            ALogService.LIZ("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb3));
                        }
                    } else {
                        continue;
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[openAppDirectly] data wrong, packageName = ");
                    sb4.append(spareOpenAppSchemaItem.getPackageName());
                    sb4.append(", schema = ");
                    sb4.append(spareOpenAppSchemaItem.getSchema());
                    ALogService.LJI("FeedBottomArticleAnchorPresenter", StringBuilderCache.release(sb4));
                }
            }
        }
        if (!LIZJ(aweme)) {
            LJJII(applicationContext, aweme, z, z2);
            return;
        }
        if (z) {
            LJJIIJ("open", z2 ? 1 : 0, aweme, LIZLLL);
        }
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct != null) {
            str = readingBarStruct.openAppSchema;
        }
        LJJ(applicationContext, aweme, str);
    }

    public static void LJJIFFI(Aweme aweme, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        String schema;
        String eventType;
        if (z) {
            String strLJFF = LJFF(aweme);
            if (!Intrinsics.areEqual("un_general_daoliu", strLJFF)) {
                strLJFF = "general_daoliu";
            }
            LJJIIJ("cancel", z2 ? 1 : 0, aweme, strLJFF);
        }
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, LJFF, false, 2, null)) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            LIZ.getClass();
            SmartRouter.buildRoute(currentActivity, LJJIIZI(str)).open();
            return;
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.position("related_reading");
        String aid = aweme.getAid();
        String str5 = "";
        if (aid == null) {
            aid = "";
        }
        builder.groupId(aid);
        if (C1975207hj.LIZ(aweme)) {
            str2 = MicroConstants.Scene.AD_FEED;
        } else {
            str2 = MicroConstants.Scene.HOME_PAGE_BAR;
        }
        builder.scene(str2);
        ExtraParams extraParamsBuild = builder.build();
        ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
        if (readingBarStruct2 != null && (str3 = readingBarStruct2.openUrl) != null) {
            LIZ.getClass();
            SchemaInfo.Builder builder2 = new SchemaInfo.Builder(str3);
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            builder2.bdpLogField("impr_id", requestId);
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            builder2.bdpLogField("author_id", authorUid);
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
            if (iLJIIIZ != 1) {
                if (iLJIIIZ != 2) {
                    str4 = "natural";
                } else {
                    str4 = "effective_ad";
                }
            } else {
                str4 = "dou_plus";
            }
            builder2.bdpLogField("is_ad_channel", str4);
            builder2.bdpLogField("entrance_form", UGCMonitor.TYPE_VIDEO);
            VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
            if (videoItemParamsLJIIIZ != null && (eventType = videoItemParamsLJIIIZ.getEventType()) != null) {
                str5 = eventType;
            }
            builder2.bdpLogField("enter_from_merge", str5);
            builder2.bdpLogField("enter_position", "bottom_related_link");
            builder2.bdpLogField("timestamp", String.valueOf(System.currentTimeMillis()));
            SchemaInfo schemaInfoBuild = builder2.build();
            if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                str3 = schema;
            }
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity2 != null) {
                service.openMiniApp(currentActivity2, str3, extraParamsBuild);
            }
        }
    }

    public static void LJIJJLI(Aweme aweme, String str, boolean z) {
        String str2;
        String str3;
        String eventType;
        String str4;
        String str5;
        String str6;
        int i;
        String str7;
        String strLJ = str;
        if (aweme.toutiaoReadingBar == null) {
            return;
        }
        if (z) {
            str2 = "mp_click";
        } else {
            str2 = "mp_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        String eventType2 = null;
        if (readingBarStruct != null) {
            str3 = readingBarStruct.id;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", str3);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.HOME_PAGE_BAR);
        eventMapBuilderNewBuilder.appendParam("launch_from", "homepage_bottom");
        VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
        if (videoItemParamsLJIIIZ != null) {
            eventType = videoItemParamsLJIIIZ.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("position", "related_reading");
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                str4 = "natural";
            } else {
                str4 = "effective_ad";
            }
        } else {
            str4 = "dou_plus";
        }
        eventMapBuilderNewBuilder.appendParam("is_ad_channel", str4);
        eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
        VideoItemParams videoItemParamsLJIIIZ2 = LJIIIZ();
        if (videoItemParamsLJIIIZ2 != null) {
            eventType2 = videoItemParamsLJIIIZ2.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", eventType2);
        eventMapBuilderNewBuilder.appendParam("enter_position", "bottom_related_link");
        LIZ.getClass();
        if (DetailPagePanelProxy.LJFF(LJIIIZ())) {
            eventMapBuilderNewBuilder.appendParam("show_from", "title_toast");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "mobClickOrShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;)V", "0");
        if (z) {
            str5 = "toutiao_related_article_click";
        } else {
            str5 = "toutiao_related_article_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder2, aweme);
        eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
        int iLIZ = BottomBarDiversionController.LIZ(2);
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                str6 = "always_ask";
            } else {
                str6 = "open_toutiao";
            }
        } else {
            str6 = "stay_aweme";
        }
        eventMapBuilderNewBuilder2.appendParam("open_state", str6);
        if (LJIILIIL()) {
            i = 1;
        } else if (LJIIL()) {
            i = 0;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder2.appendParam("jumpoff_status", i);
        if (z) {
            if (Intrinsics.areEqual(strLJ, "general_daoliu")) {
                strLJ = LJ(aweme);
            }
            eventMapBuilderNewBuilder2.appendParam("enter_micro_pattern_result", strLJ);
        }
        String strLJII = LJII(aweme);
        if ((!StringsKt__StringsKt.isBlank(strLJII)) && strLJII != null) {
            eventMapBuilderNewBuilder2.appendParam("log_data", strLJII);
        }
        C16DV.LIZ.getClass();
        if (C16DV.LIZ(aweme)) {
            str7 = "word";
        } else {
            str7 = UGCMonitor.TYPE_ARTICLE;
        }
        eventMapBuilderNewBuilder2.appendParam("bind_type", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "mobClickOrShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.19M5, java.lang.Object, java.lang.Runnable] */
    public static void LJJ(Context context, final Aweme aweme, String str) {
        String str2;
        ReadingBarStruct readingBarStruct;
        Object obj;
        Integer num;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        Bundle bundle;
        String strReplace$default = str;
        if (strReplace$default != null && StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "snssdk143detail:", false, 2, null)) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (aweme != null) {
                ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
                if (readingBarStruct2 != null) {
                    str2 = readingBarStruct2.openAppSchema;
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str2) && (readingBarStruct = aweme.toutiaoReadingBar) != null && !TextUtils.isEmpty(readingBarStruct.openAppSchema) && !TextUtils.isEmpty(readingBarStruct.abParam)) {
                    try {
                        String string = JSONObjectProtectorUtils.getString(new JSONObject(readingBarStruct.abParam), "target_app_package_name");
                        if (!TextUtils.isEmpty(string) && "com.ss.android.article.news".equals(string)) {
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, string, 128)) != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                                obj = bundle.get("UPDATE_VERSION_CODE");
                            } else {
                                obj = null;
                            }
                            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                                if (num.intValue() < 85010) {
                                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "snssdk143detail:", "snssdk143dydl1:", false, 4, (Object) null);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.fee12", "chtou1minve", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            }
        }
        Uri uri = Uri.parse(strReplace$default);
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("zlink");
        if (queryParameter != null) {
            TouTiaoNewAttributionReporter.LIZ(queryParameter).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZE
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                }
            }, new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(278), 39));
        }
        if (LJIILL(uri.getQueryParameter("url"))) {
            Intrinsics.checkNotNull(strReplace$default, "null cannot be cast to non-null type kotlin.String");
            Uri uri2 = Uri.parse(LJJIIZI(strReplace$default));
            if (uri2 != null) {
                uri = uri2;
            }
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("timestamp", String.valueOf(System.currentTimeMillis())).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-feed_related_article_bottombar_jump_toutiao");
        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
        intent.setFlags(268435456);
        AppJumpEntry.startActivity(context, intent, tokenCertWith);
        final String string2 = uriBuild.toString();
        C19M5 c19m5 = LJIIIIZZ;
        if (c19m5 != null) {
            QmiHandler.removeCallbacks2(LJIIIZ, c19m5);
            c19m5.run();
            LJIIIIZZ = null;
        }
        ?? r3 = new C19M0(string2) { // from class: X.19M5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    LIZ(aweme, true);
                } else {
                    LIZ(aweme, false);
                }
                FeedBottomArticleBarHelper.LJIIIIZZ = null;
            }
        };
        LJIIIIZZ = r3;
        TransmitHandler transmitHandler = LJIIIZ;
        Intrinsics.checkNotNull(r3);
        transmitHandler.postDelayed(r3, 5000L);
        C19M7 c19m7 = LJIIJ;
        if (c19m7 != null) {
            c19m7.LIZLLL(aweme);
        }
    }

    public static void LJJIIJ(String str, int i, Aweme aweme, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("item_site", LIZLLL());
        eventMapBuilderNewBuilder.appendParam("hide_type", str);
        if (i != -1) {
            eventMapBuilderNewBuilder.appendParam("if_remember", i);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("enter_micro_pattern_result", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_related_article_jump_off_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper", "reportNewAlertEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LJJII(Context context, final Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = null;
        if (LJIILLIIL(aweme)) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            if (readingBarStruct != null) {
                str = readingBarStruct.openUrl;
            }
            SmartRouter.buildRoute(currentActivity, str).open();
            return;
        }
        if (LJIILJJIL(aweme)) {
            C19MS.LIZJ = System.currentTimeMillis();
            ClientParamsConfig clientParams = ReadingBarDataHelperKt.getClientParams(aweme);
            if (clientParams != null && clientParams.LIZ()) {
                ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
                if (readingBarStruct2 != null) {
                    str = readingBarStruct2.openUrl;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, String.valueOf(str));
                smartRouteBuildRoute.withParam("aweme", (Serializable) aweme);
                smartRouteBuildRoute.withParam("callback", new IArticleHalfScreenPanelCallback() { // from class: com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper$openSchema$1
                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public String getSource() {
                        return "feed";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public boolean isAddMask() {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null) {
                            return Intrinsics.areEqual(clientParams2.LIZJ(), Boolean.FALSE);
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onPanelClose() {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null && Intrinsics.areEqual(clientParams2.isVideoPause(), Boolean.TRUE) && !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onPanelShow() {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null && Intrinsics.areEqual(clientParams2.isVideoPause(), Boolean.TRUE) && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onShowHeightPercentChange(float f) {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null && Intrinsics.areEqual(clientParams2.isVideoPause(), Boolean.TRUE)) {
                            return;
                        }
                        if (f == 1.0f) {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                            }
                        } else {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                return;
                            }
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }
                });
                smartRouteBuildRoute.open();
                return;
            }
            ReadingBarStruct readingBarStruct3 = aweme.toutiaoReadingBar;
            if (readingBarStruct3 != null) {
                str = readingBarStruct3.openUrl;
            }
            SmartRouter.buildRoute(context, String.valueOf(str)).open();
            return;
        }
        if (!LJIIZILJ(aweme) && !LJIJI(aweme)) {
            ReadingBarStruct readingBarStruct4 = aweme.toutiaoReadingBar;
            if (readingBarStruct4 != null) {
                str = readingBarStruct4.openUrl;
            }
            SmartRouter.buildRoute(context, String.valueOf(str)).open();
            return;
        }
        LJJIFFI(aweme, z, z2);
    }
}
