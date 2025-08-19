package com.ss.android.ugc.aweme.material;

import X.C01K5;
import X.C1324670kT0;
import X.C1324910kTO;
import X.C1324980kTV;
import X.C1324990kTW;
import X.C1325050kTc;
import X.C1325270kTy;
import X.C1325320kU3;
import X.C1325540kUP;
import X.C1325660kUb;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.VideoCutPageSettingData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.ui.videocutv2.ui.CancelDownloadingDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class VideoCutDetailUtils {
    public static long LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(382));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS326S0000000_28.get$arr$(383));

    public static boolean LIZJ() {
        return Intrinsics.areEqual(C01K5.LIZ().LIZIZ(), ProfileManager.VERSION);
    }

    public static boolean LIZLLL() {
        return Intrinsics.areEqual(C01K5.LIZ().LIZJ(), ProfileManager.VERSION);
    }

    public static Keva LJIIIIZZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static String LJI() {
        int clientType = AppContextManager.INSTANCE.getClientType();
        if (clientType != 0) {
            if (clientType != 3) {
                if (clientType != 6) {
                    return null;
                }
                return "aweme_hotsoon";
            }
            return "aweme_lite";
        }
        return "aweme";
    }

    public static void LJFF() {
        try {
            CancelDownloadingDialog.Companion.getClass();
            CancelDownloadingDialog cancelDownloadingDialog = CancelDownloadingDialog.cancelDownloadingDialog;
            if (cancelDownloadingDialog != null) {
                cancelDownloadingDialog.dismiss();
            }
            CancelDownloadingDialog.cancelDownloadingDialog = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.vid126", "discan1dowdi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static boolean LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ToolUtils.isInstalledApp(context, "com.lemon.lv");
    }

    public static Uri.Builder LIZIZ(Uri.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("ug_open_third_app_cert_id", "1023913986");
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "appendQueryParameter(...)");
        return builderAppendQueryParameter;
    }

    public static void LJIJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(activity, 378);
        CrashlyticsWrapper.log("VideoCutDownloadManager", "pauseDownload");
        Integer numLIZJ = C1325660kUb.LIZJ(activity, "com.lemon.lv");
        if (numLIZJ != null) {
            int iIntValue = numLIZJ.intValue();
            if (Downloader.getInstance(activity).isDownloading(iIntValue)) {
                Downloader.getInstance(activity).pause(iIntValue);
                C1325540kUP.LJ = aLambdaS859S0100000_28;
            } else {
                aLambdaS859S0100000_28.invoke();
            }
        }
    }

    public static void LJIILJJIL(C1324980kTV request) {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-awe_jump_to_videocut_template_detail");
        Uri uriLJ = LJ(request);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJumpToVideoCut[], ");
        sb.append(uriLJ);
        sb.append(" ; ");
        sb.append(request.LIZIZ);
        CrashlyticsWrapper.log(4, "VideoCutDetailUtils_", StringBuilderCache.release(sb));
        if (request.LIZIZ == null) {
            return;
        }
        String str2 = VideoCutDiversionTraceUtil.LIZ;
        String strValueOf = String.valueOf(uriLJ);
        String str3 = request.LIZLLL;
        Map<String, String> map = request.LJIIIIZZ;
        if (map == null || (str = map.get("author_id")) == null) {
            str = "";
        }
        VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str2, strValueOf, str3, str, request.LIZJ);
        try {
            Intent intent = new Intent();
            intent.setData(uriLJ);
            Activity activity = request.LIZIZ;
            if (activity != null) {
                AppJumpEntry.startActivity(activity, intent, (Cert) tokenCertWith);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.vid126", "ojutvicut", "java/lang/Exception", ProfileManager.VERSION);
            String name = VideoCutDetailUtils.class.getName();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("未安装剪映, e = ");
            sb2.append(e);
            CrashlyticsWrapper.log(name, StringBuilderCache.release(sb2));
        }
    }

    public static final void LJIJJLI(C1324990kTW c1324990kTW) {
        boolean z;
        String strRelease;
        String strLIZ;
        String strReplace$default;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - LIZ >= PageSessionHandleDelay.DEFAULT) {
            LIZ = jElapsedRealtime;
            z = true;
        } else {
            z = false;
        }
        String str = "Android";
        if (!TextUtils.isEmpty(c1324990kTW.LIZJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lv.ulikecam.com/activity/lv/sharevideo?template_id=");
            sb.append(c1324990kTW.LIZ);
            sb.append("&enter_from=");
            String strLJI = LJI();
            if (strLJI != null) {
                str = strLJI;
            }
            sb.append(str);
            sb.append("&aweme_item_id=");
            Object obj = c1324990kTW.LIZIZ;
            if (obj == null) {
                obj = 0;
            }
            sb.append(obj);
            sb.append("&music_id=");
            sb.append(c1324990kTW.LIZJ);
            sb.append("&music_begin_time=");
            sb.append(c1324990kTW.LIZLLL);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://lv.ulikecam.com/activity/lv/sharevideo?template_id=");
            sb2.append(c1324990kTW.LIZ);
            sb2.append("&enter_from=");
            String strLJI2 = LJI();
            if (strLJI2 != null) {
                str = strLJI2;
            }
            sb2.append(str);
            sb2.append("&aweme_item_id=");
            Object obj2 = c1324990kTW.LIZIZ;
            if (obj2 == null) {
                obj2 = 0;
            }
            sb2.append(obj2);
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("0 一键剪同款 ");
        sb3.append(strRelease);
        sb3.append(" 复制此链接，打开【剪映】，热门视频抢先剪 a@u.gYni 1983078");
        String strRelease2 = StringBuilderCache.release(sb3);
        Lazy lazy = LIZJ;
        if (Intrinsics.areEqual(((C1324670kT0) lazy.getValue()).LIZIZ(), Boolean.TRUE) && (strLIZ = ((C1324670kT0) lazy.getValue()).LIZ()) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "{token}", strRelease, false, 4, (Object) null)) != null) {
            strRelease2 = strReplace$default;
        }
        LJIJJ(strRelease2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LJ(X.C1324980kTV r9) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.VideoCutDetailUtils.LJ(X.0kTV):android.net.Uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.07km] */
    public static void LJIJI(C1324990kTW request) {
        String scheme;
        Intrinsics.checkNotNullParameter(request, "request");
        if (C1325540kUP.LJFF) {
            return;
        }
        if (StringExtKt.isNotNullOrEmpty(request.LJI)) {
            scheme = request.LJI;
        } else {
            scheme = String.valueOf(LJ(request.LJII));
        }
        String zlink = request.LJFF;
        if (scheme != null && scheme.length() > 0 && zlink != null && zlink.length() > 0) {
            VideoCutDetailApi.LIZ.getClass();
            C1325050kTc.LIZIZ.doGet(zlink, MapsKt__MapsKt.hashMapOf(TuplesKt.to("did", DeviceidManager.INSTANCE.tryGetDeviceId()), TuplesKt.to("zlink_as_api", ProfileManager.VERSION)), MapsKt__MapsKt.hashMapOf(TuplesKt.to("x-ss-no-cookie", "true"), TuplesKt.to("x-uc-bypass-token", ProfileManager.VERSION))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS385S0000000_27.get$arr$(84), 61), new AConsumerS115S0100000_28((Function1) AFLambdaS385S0000000_27.get$arr$(85), 61));
            VideoCutDetailApi.LIZ.getClass();
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(zlink, "zlink");
            VideoCutDetailApi videoCutDetailApi = C1325050kTc.LIZIZ;
            final String string = Uri.parse(scheme).buildUpon().appendQueryParameter("zlink", zlink).appendQueryParameter("zlink_click_time", String.valueOf(System.currentTimeMillis())).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            videoCutDetailApi.getZlinkClipboardText(new Object(string) { // from class: X.07km
                public static final /* synthetic */ int LIZIZ = 0;

                @SerializedName("scheme")
                public final String LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("ZlinkClipboardTextRequest:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(string, "scheme");
                    this.LIZ = string;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C1994107km)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C1994107km) obj).LIZ}, new Object[]{this.LIZ});
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(request, 192), 61), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(request, 193), 61));
            return;
        }
        LJIJJLI(request);
    }

    public static void LJIJJ(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!C1325540kUP.LJFF || z) {
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            ClipData clipDataNewPlainText = ClipData.newPlainText(text, text);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, TokenCert.Companion.with("bpea-videocut_template_new_user"), 2);
        }
    }

    public static boolean LJIILIIL(Uri uri, Map map) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (!uri.getQueryParameterNames().contains("ug_open_third_app_cert_id") && (map == null || !map.containsKey("ug_open_third_app_cert_id"))) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.vid126", "needAppendUgOpenThirdAppCertId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static String LJII(Integer num, String str, String str2) {
        String notTemplateDownloadUrl;
        if (num != null && num.intValue() == 1) {
            VideoCutPageSettingData videoCutPageSettingDataLIZ = C1324910kTO.LIZ();
            if (videoCutPageSettingDataLIZ == null || (notTemplateDownloadUrl = videoCutPageSettingDataLIZ.getTemplateDownloadUrl()) == null) {
                notTemplateDownloadUrl = "https://zlink.toutiao.com/Uxv5";
            }
        } else {
            VideoCutPageSettingData videoCutPageSettingDataLIZ2 = C1324910kTO.LIZ();
            if (videoCutPageSettingDataLIZ2 == null || (notTemplateDownloadUrl = videoCutPageSettingDataLIZ2.getNotTemplateDownloadUrl()) == null) {
                notTemplateDownloadUrl = "https://d.toutiao.com/JTHK";
            }
        }
        if (!StringExtKt.isNotNullOrEmpty(str2)) {
            str2 = notTemplateDownloadUrl;
        }
        String string = Uri.parse(str2).buildUpon().appendQueryParameter("did", DeviceidManager.INSTANCE.tryGetDeviceId()).appendQueryParameter("item_id", str).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, int i, int i2, long j, String str, String str2) {
        eventMapBuilder.appendParam("app_name", "lv");
        eventMapBuilder.appendParam("is_install_lv", i);
        eventMapBuilder.appendParam("video_type_id", i2);
        eventMapBuilder.appendParam("template_id", j);
        eventMapBuilder.appendParam("author_id", str);
        eventMapBuilder.appendParam("group_id", str2);
    }

    public static void LJIILL(String str, Activity activity, String str2, String str3, String str4, String str5, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILJJIL(new C1324980kTV(str, activity, str2, str3, null, "aweme_template", str4, str5, map));
    }

    public static void LJIIJ(String clickType, int i, int i2, long j, String authorId, String groupId, String pageType, Map map, String str) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, i, i2, j, authorId, groupId);
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("page_type", pageType);
        C1325320kU3.LIZIZ(map, eventMapBuilderNewBuilder);
        C1325320kU3.LIZ(str, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_transfer_start_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.VideoCutDetailUtils", "com.ss.android.ugc.aweme.material.VideoCutDetailUtils", "mobClickTransferStartCreate", "(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public static SpannableString LJIILLIIL(final Context context, String str, String privilegeListName, final String privilegeListURL, String privacyPolicyName, final String privacyPolicyURL, String featureDescName, final String featureDescUrl, final C1325270kTy c1325270kTy) {
        String plainText = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(privilegeListName, "privilegeListName");
        Intrinsics.checkNotNullParameter(privilegeListURL, "privilegeListURL");
        Intrinsics.checkNotNullParameter(privacyPolicyName, "privacyPolicyName");
        Intrinsics.checkNotNullParameter(privacyPolicyURL, "privacyPolicyURL");
        Intrinsics.checkNotNullParameter(featureDescName, "featureDescName");
        Intrinsics.checkNotNullParameter(featureDescUrl, "featureDescUrl");
        if (!LIZLLL()) {
            plainText = StringsKt__StringsKt.replaceAfterLast$default(plainText, privacyPolicyName, "", (String) null, 4, (Object) null);
        }
        SpannableString spannableString = new SpannableString(plainText);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, privilegeListName, 0, false, 6, (Object) null);
        int length = privilegeListName.length() + iIndexOf$default;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0kTT
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                long jLJIIIZ;
                String uid;
                Map<String, String> mapLIZLLL;
                Activity activity;
                User userLIZ;
                Intrinsics.checkNotNullParameter(widget, "widget");
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://webview/?url=");
                sb.append(URLEncoder.encode(privilegeListURL, "UTF-8"));
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, StringBuilderCache.release(sb));
                smartRouteBuildRoute.withParam("show_load_dialog", true);
                int iLJIIJ = 0;
                smartRouteBuildRoute.withParam("hide_nav_bar", false);
                smartRouteBuildRoute.withParam("use_webview_title", true);
                smartRouteBuildRoute.open();
                C1325270kTy c1325270kTy2 = c1325270kTy;
                if (c1325270kTy2 != null) {
                    Context context3 = context;
                    Lazy lazy = VideoCutDetailUtils.LIZIZ;
                    boolean zLJIIIZ = VideoCutDetailUtils.LJIIIZ(context3);
                    C1325190kTq c1325190kTq = (C1325190kTq) c1325270kTy2.b.getValue();
                    if (c1325190kTq != null) {
                        iLJIIJ = c1325190kTq.LJIIJ();
                    }
                    C1325190kTq c1325190kTq2 = (C1325190kTq) c1325270kTy2.b.getValue();
                    if (c1325190kTq2 != null) {
                        jLJIIIZ = c1325190kTq2.LJIIIZ();
                    } else {
                        jLJIIIZ = 0;
                    }
                    C1325190kTq c1325190kTq3 = (C1325190kTq) c1325270kTy2.b.getValue();
                    String str2 = "";
                    if (c1325190kTq3 == null || (userLIZ = c1325190kTq3.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
                        uid = "";
                    }
                    String str3 = (String) c1325270kTy2.f.getValue();
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
                        mapLIZLLL = C1325320kU3.LIZLLL(activity);
                    } else {
                        mapLIZLLL = null;
                    }
                    VideoCutDetailUtils.LJIIJ("app_info", zLJIIIZ ? 1 : 0, iLJIIJ, jLJIIIZ, uid, str2, "", mapLIZLLL, null);
                }
            }
        }, iIndexOf$default, length, 33);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, privacyPolicyName, 0, false, 6, (Object) null);
        int length2 = privacyPolicyName.length() + iIndexOf$default2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), iIndexOf$default2, length2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0kTU
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                long jLJIIIZ;
                String uid;
                Map<String, String> mapLIZLLL;
                Activity activity;
                User userLIZ;
                Intrinsics.checkNotNullParameter(widget, "widget");
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://webview/?url=");
                sb.append(URLEncoder.encode(privacyPolicyURL, "UTF-8"));
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, StringBuilderCache.release(sb));
                smartRouteBuildRoute.withParam("show_load_dialog", true);
                int iLJIIJ = 0;
                smartRouteBuildRoute.withParam("hide_nav_bar", false);
                smartRouteBuildRoute.withParam("use_webview_title", true);
                smartRouteBuildRoute.open();
                C1325270kTy c1325270kTy2 = c1325270kTy;
                if (c1325270kTy2 != null) {
                    Context context3 = context;
                    Lazy lazy = VideoCutDetailUtils.LIZIZ;
                    boolean zLJIIIZ = VideoCutDetailUtils.LJIIIZ(context3);
                    C1325190kTq c1325190kTq = (C1325190kTq) c1325270kTy2.b.getValue();
                    if (c1325190kTq != null) {
                        iLJIIJ = c1325190kTq.LJIIJ();
                    }
                    C1325190kTq c1325190kTq2 = (C1325190kTq) c1325270kTy2.b.getValue();
                    if (c1325190kTq2 != null) {
                        jLJIIIZ = c1325190kTq2.LJIIIZ();
                    } else {
                        jLJIIIZ = 0;
                    }
                    C1325190kTq c1325190kTq3 = (C1325190kTq) c1325270kTy2.b.getValue();
                    String str2 = "";
                    if (c1325190kTq3 == null || (userLIZ = c1325190kTq3.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
                        uid = "";
                    }
                    String str3 = (String) c1325270kTy2.f.getValue();
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
                        mapLIZLLL = C1325320kU3.LIZLLL(activity);
                    } else {
                        mapLIZLLL = null;
                    }
                    VideoCutDetailUtils.LJIIJ("app_info", zLJIIIZ ? 1 : 0, iLJIIJ, jLJIIIZ, uid, str2, "", mapLIZLLL, null);
                }
            }
        }, iIndexOf$default2, length2, 33);
        if (featureDescName.length() > 0 && featureDescUrl.length() > 0) {
            spannableString = spannableString;
            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, featureDescName, 0, false, 6, (Object) null);
            if (iIndexOf$default3 != -1) {
                int length3 = featureDescName.length() + iIndexOf$default3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), iIndexOf$default3, length3, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0BlW
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        try {
                            objCreateFailure = URLEncoder.encode(featureDescUrl, "UTF-8");
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.VideoCutDetailUtils$setSpannableComplianceInfo$3", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        String str2 = (String) objCreateFailure;
                        if (str2 != null) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://webview/?url=".concat(str2));
                            smartRouteBuildRoute.withParam("show_load_dialog", true);
                            smartRouteBuildRoute.withParam("hide_nav_bar", false);
                            smartRouteBuildRoute.withParam("use_webview_title", true);
                            smartRouteBuildRoute.open();
                        }
                    }
                }, iIndexOf$default3, length3, 33);
            }
        }
        return spannableString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(java.lang.String r13, int r14, int r15, long r16, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.util.HashMap r21, java.lang.String r22, int r23) {
        /*
            r1 = r23
            r3 = r21
            r4 = r20
            r0 = r1 & 64
            if (r0 == 0) goto Lc
            java.lang.String r4 = "anchor"
        Lc:
            r0 = r1 & 128(0x80, float:1.794E-43)
            r2 = 0
            if (r0 == 0) goto L12
            r3 = r2
        L12:
            r0 = r1 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L18
            r2 = r22
        L18:
            java.lang.String r5 = "status"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r5)
            java.lang.String r0 = "authorId"
            r11 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "groupId"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "download_start"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            r9 = 0
            r8 = 1
            if (r0 == 0) goto Lae
            boolean r0 = X.C1325540kUP.LIZ
            if (r0 != 0) goto Lae
            r7 = 1
        L3a:
            java.lang.String r0 = "download_finish"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto Lac
            boolean r0 = X.C1325540kUP.LIZIZ
            if (r0 != 0) goto Lac
            r6 = 1
        L47:
            java.lang.String r0 = "download_cancel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto Laa
            boolean r0 = X.C1325540kUP.LIZJ
            if (r0 != 0) goto Laa
            r1 = 1
        L54:
            java.lang.String r0 = "download_suspend"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto L61
            boolean r0 = X.C1325540kUP.LIZLLL
            if (r0 != 0) goto L61
            r9 = 1
        L61:
            if (r7 != 0) goto La5
            if (r6 != 0) goto La7
            if (r1 != 0) goto La7
            if (r9 == 0) goto La4
        L69:
            X.C1325540kUP.LIZLLL = r8
        L6b:
            if (r6 == 0) goto L6f
            X.C1325540kUP.LIZIZ = r8
        L6f:
            if (r1 == 0) goto L73
            X.C1325540kUP.LIZJ = r8
        L73:
            java.lang.String r1 = "show_transfer_install_status"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "newBuilder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r9 = r16
            r7 = r14
            r8 = r15
            LIZ(r6, r7, r8, r9, r11, r12)
            r6.appendParam(r5, r13)
            java.lang.String r0 = "template_method"
            r6.appendParam(r0, r4)
            r6.appendParam(r3)
            X.C1325320kU3.LIZ(r2, r6)
            java.util.Map r2 = r6.builder()
            java.lang.String r3 = "com.ss.android.ugc.aweme.material.VideoCutDetailUtils"
            java.lang.String r4 = "com.ss.android.ugc.aweme.material.VideoCutDetailUtils"
            java.lang.String r5 = "mobShowTransferInstallStatus"
            java.lang.String r6 = "(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V"
            java.lang.String r7 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r1, r2, r3, r4, r5, r6, r7)
        La4:
            return
        La5:
            X.C1325540kUP.LIZ = r8
        La7:
            if (r9 == 0) goto L6b
            goto L69
        Laa:
            r1 = 0
            goto L54
        Lac:
            r6 = 0
            goto L47
        Lae:
            r7 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.VideoCutDetailUtils.LJIIL(java.lang.String, int, int, long, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.lang.String, int):void");
    }
}
