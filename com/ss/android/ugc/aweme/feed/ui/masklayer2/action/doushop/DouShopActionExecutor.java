package com.ss.android.ugc.aweme.feed.ui.masklayer2.action.doushop;

import X.C1091990ePi;
import X.C1975607hn;
import X.C21629519e6;
import X.C2244551CmQ;
import X.InterfaceC1091910ePa;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouShopActionExecutor implements InterfaceC1091910ePa {
    public static final /* synthetic */ int h = 0;
    public final Context a;
    public final Aweme b;
    public final String c;
    public final String d;
    public long e;
    public final Lazy f;
    public final Lazy g;

    public final void LIZIZ() {
        String str;
        Aweme aweme = this.b;
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
        eventMapBuilderNewBuilder.appendParam("source_type", (String) this.g.getValue());
        if (C21629519e6.LJJJJLL(aweme)) {
            str = "my_group";
        } else {
            str = "other_group";
        }
        eventMapBuilderNewBuilder.appendParam("promote_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_shop_promote_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.doushop.DouShopActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.doushop.DouShopActionExecutor", "onShow", "()V", "0");
    }

    public final void LIZ() {
        Context context;
        final int i;
        int i2;
        String str;
        final Aweme aweme = this.b;
        if (aweme == null || (context = this.a) == null) {
            return;
        }
        if (CommonAdDataBaseUtils.LJJIL(aweme)) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110288).show();
            return;
        }
        if (C1975607hn.LIZJ(aweme) && C21629519e6.LJJJJLL(aweme)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f110f8f).show();
            return;
        }
        this.e = System.currentTimeMillis();
        ((C2244551CmQ) this.f.getValue()).bindModel(new C1091990ePi());
        ((C2244551CmQ) this.f.getValue()).LJJ(this);
        if (aweme.isMultiImage()) {
            i = 3;
        } else {
            i = 1;
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.07ho
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    int i3;
                    if (AccountProxyService.userService().getCurUser().getUid() == null) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    ((C2244551CmQ) this.a.f.getValue()).sendRequest(aweme.getAid(), Integer.valueOf(i3), Integer.valueOf(i));
                }
            });
        } else {
            if (AccountProxyService.userService().getCurUser().getUid() == null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            ((C2244551CmQ) this.f.getValue()).sendRequest(aweme.getAid(), Integer.valueOf(i2), Integer.valueOf(i));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
        eventMapBuilderNewBuilder.appendParam("source_type", (String) this.g.getValue());
        if (C21629519e6.LJJJJLL(aweme)) {
            str = "my_group";
        } else {
            str = "other_group";
        }
        eventMapBuilderNewBuilder.appendParam("promote_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_shop_promote_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.doushop.DouShopActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.doushop.DouShopActionExecutor", "onClick", "()V", "0");
    }

    @Override // X.InterfaceC1091910ePa
    public final void k71(AwemeAdStatus awemeAdStatus) {
        Context context;
        String str;
        String string;
        if (awemeAdStatus != null && (context = this.a) != null) {
            Uri uri = Uri.parse(awemeAdStatus.LJJLJ());
            Aweme aweme = this.b;
            if (aweme != null && aweme.isMultiImage()) {
                str = "image";
            } else {
                Aweme aweme2 = this.b;
                if (aweme2 != null && aweme2.isLive()) {
                    str = "live";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
            }
            String str2 = "share_own_video";
            String authorUid = null;
            if (Intrinsics.areEqual(uri.getScheme(), "aweme") && Intrinsics.areEqual(uri.getHost(), "webview")) {
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("rn_schema");
                Aweme aweme3 = this.b;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                }
                if (!TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
                    str2 = "share_other_video";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter);
                sb.append("&from=");
                sb.append(this.c);
                sb.append("&shop_source=douyin&shop_sub_source=origin_entrance&shop_medium=");
                sb.append(str2);
                sb.append("&utm_source=qianchuan-origin-entrance&utm_medium=douyin&click_icon_time=");
                sb.append(this.e);
                sb.append("&utm_campaign=douyin-press&utm_term=");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(queryParameter2);
                sb2.append("&from=");
                sb2.append(this.c);
                sb2.append("&shop_source=douyin&shop_sub_source=origin_entrance&shop_medium=");
                sb2.append(str2);
                String strRelease2 = StringBuilderCache.release(sb2);
                Bundle bundle = new Bundle();
                bundle.putBoolean("hide_nav_bar", true);
                bundle.putInt("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
                if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                    String BRAND = Build.BRAND;
                    Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = BRAND.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (TextUtils.equals("meizu", lowerCase)) {
                        bundle.putBoolean("is_adjust_pan", true);
                        bundle.putBoolean("bundle_fix_webview", false);
                    }
                }
                try {
                    String queryParameter3 = uri.getQueryParameter("url");
                    if (queryParameter3 != null) {
                        bundle.putString("dou_plus_fail_monitor_url", queryParameter3);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.act1.dou23.dou24", "endousho1ordpag", "java/lang/Throwable", ProfileManager.VERSION);
                }
                Intrinsics.checkNotNull(uri);
                try {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (String str3 : queryParameterNames) {
                        if (Intrinsics.areEqual(str3, "url")) {
                            builderClearQuery.appendQueryParameter("url", strRelease);
                        } else if (Intrinsics.areEqual(str3, "rn_schema")) {
                            builderClearQuery.appendQueryParameter("rn_schema", strRelease2);
                        } else {
                            builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                        }
                    }
                    string = builderClearQuery.build().toString();
                    Intrinsics.checkNotNull(string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.act1.dou23.dou24", "apenftsch", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("enter dou+ failed, error srcUri: " + uri);
                    string = uri.toString();
                    Intrinsics.checkNotNull(string);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, string);
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(Api.LIZIZ);
            sb3.append(awemeAdStatus.LJJLJ());
            sb3.append("&from=");
            sb3.append(this.c);
            Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb3)).buildUpon();
            builderBuildUpon.appendQueryParameter("shop_source", "douyin").appendQueryParameter("shop_sub_source", "origin_entrance");
            Aweme aweme4 = this.b;
            if (aweme4 != null) {
                authorUid = aweme4.getAuthorUid();
            }
            if (TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
                builderBuildUpon.appendQueryParameter("shop_medium", "share_own_video");
            } else {
                builderBuildUpon.appendQueryParameter("shop_medium", "share_other_video");
            }
            builderBuildUpon.appendQueryParameter("utm_source", "qianchuan-origin-entrance");
            builderBuildUpon.appendQueryParameter("utm_medium", "douyin");
            builderBuildUpon.appendQueryParameter("click_icon_time", String.valueOf(this.e));
            builderBuildUpon.appendQueryParameter("utm_campaign", "douyin-press");
            builderBuildUpon.appendQueryParameter("utm_term", str);
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Intent intent = new Intent();
            intent.setData(Uri.parse(string2));
            intent.putExtra("hide_nav_bar", true);
            intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
            if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                String BRAND2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND2, "BRAND");
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = BRAND2.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (TextUtils.equals("meizu", lowerCase2)) {
                    intent.putExtra("is_adjust_pan", true);
                    intent.putExtra("bundle_fix_webview", false);
                }
            }
            intent.putExtra("dou_plus_fail_monitor_url", string2);
            AppBaseUtils.LIZJ(context, intent);
        }
    }

    public DouShopActionExecutor(Context context, Aweme aweme, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.a = context;
        this.b = aweme;
        this.c = enterFrom;
        this.d = enterMethod;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 557));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 558));
    }

    @Override // X.InterfaceC1091910ePa
    public final void hs0(Exception exc, AwemeAdStatus awemeAdStatus, String str, Aweme aweme) {
        if (exc instanceof ApiServerException) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), ((ApiServerException) exc).getErrorMsg()).show();
        } else {
            if (!(exc instanceof CronetIOException)) {
                return;
            }
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125af).show();
        }
    }
}
