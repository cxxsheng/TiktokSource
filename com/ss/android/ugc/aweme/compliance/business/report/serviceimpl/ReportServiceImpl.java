package com.ss.android.ugc.aweme.compliance.business.report.serviceimpl;

import X.C19R9;
import X.C19RA;
import X.C20083213bH;
import X.C20715515v4;
import X.C21629519e6;
import X.C939480aRj;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.report.IReportService;
import com.ss.android.ugc.aweme.compliance.business.experiment.IMReportUrlSettings;
import com.ss.android.ugc.aweme.compliance.business.experiment.ProfileReportUrlSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ReportServiceImpl implements IReportService {
    public static volatile ReportServiceImpl LIZ;

    public static ReportServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ReportServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ReportServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final boolean LJIIL() {
        return ABManager.getInstance().getBooleanValue(true, "enable_enhance_report", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final String LJII(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        return C19R9.LJIIJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJIIIIZZ(Map<String, String> map) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tip_off", map, "com.ss.android.ugc.aweme.compliance.business.report.ReportHelper", "com.ss.android.ugc.aweme.compliance.business.report.ReportHelper", "reportMobHelper", "(Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LIZIZ(Activity activity, Uri.Builder builder) {
        C19R9.LJI(activity, builder);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJFF(FragmentActivity fragmentActivity, HashMap map) {
        if (fragmentActivity != null) {
            String str = "";
            if (!AccountProxyService.userService().isLogin()) {
                String str2 = (String) map.get("report_from");
                if (str2 != null) {
                    str = str2;
                }
                AccountProxyService.showLogin(fragmentActivity, str, "report");
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, Uri.parse((String) ProfileReportUrlSettings.LIZ.getValue()).buildUpon().appendQueryParameter("url_query", (String) map.get("url_query")).build().toString());
            smartRouteBuildRoute.withParam("show_load_dialog", false);
            smartRouteBuildRoute.withParam("hide_nav_bar", true);
            smartRouteBuildRoute.withParam("status_bar_color", fragmentActivity.getResources().getString(R.color.reverse_bgContainer).replace("#", ""));
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJIILIIL(Activity activity, Uri.Builder builder) {
        Lazy lazy = IMReportUrlSettings.LIZIZ;
        if (Intrinsics.areEqual(((C19RA) lazy.getValue()).LIZ(), Boolean.TRUE)) {
            if (activity != null) {
                if (!AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(activity, builder.build().getQueryParameter("report_from"), "report");
                    return;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, Uri.parse(((C19RA) lazy.getValue()).LIZIZ()).buildUpon().appendQueryParameter("url_query", builder.build().getQuery()).build().toString());
                smartRouteBuildRoute.withParam("show_load_dialog", false);
                smartRouteBuildRoute.withParam("hide_nav_bar", true);
                smartRouteBuildRoute.withParam("status_bar_color", activity.getResources().getString(R.color.reverse_bgContainer).replace("#", ""));
                smartRouteBuildRoute.open();
                return;
            }
            return;
        }
        C19R9.LJI(activity, builder);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJIIIZ(Activity activity, Uri.Builder builder, Aweme aweme) {
        if (activity != null) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(activity, builder.build().getQueryParameter("report_from"), "report");
            } else {
                C19R9.LJIIIZ(activity, builder, aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJI(Activity activity, Aweme aweme, String str, String str2) {
        C19R9.LJII(activity, aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LIZJ(Activity activity, Aweme aweme, Map<String, String> map, String str) {
        long jLongValue;
        String logExtra;
        if (aweme != null && activity != null) {
            String strValueOf = "";
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(activity, "report", "");
                return;
            }
            Uri.Builder builderAppendQueryParameter = C20715515v4.LIZJ(aweme, "creative", C19R9.LJIIJJI(aweme)).appendQueryParameter("is_douplus", ProfileManager.VERSION);
            if (C19R9.LJFF(aweme, str).booleanValue()) {
                if (AwemeAdRankUtilsKt.LIZ(aweme) && (C19R9.LIZIZ(builderAppendQueryParameter) || C19R9.LIZJ(builderAppendQueryParameter, AwemeRawAdExtensions.LIZIZ(aweme)))) {
                    SmartRouter.buildRoute(activity, C939480aRj.LIZ(builderAppendQueryParameter, aweme)).open();
                    return;
                }
                if (map != null && !map.isEmpty()) {
                    for (String str2 : map.keySet()) {
                        builderAppendQueryParameter.appendQueryParameter(str2, map.get(str2));
                    }
                }
                C19R9.LIZ(builderAppendQueryParameter);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, Uri.parse("sslocal://annie_redirect?entry=works_report").buildUpon().appendQueryParameter("url_query", Uri.decode(builderAppendQueryParameter.toString().substring(1))).build().toString());
                smartRouteBuildRoute.withParam("show_load_dialog", false);
                smartRouteBuildRoute.withParam("hide_nav_bar", true);
                smartRouteBuildRoute.withParam("status_bar_color", activity.getResources().getString(R.color.reverse_bgContainer).replace("#", ""));
                if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    jLongValue = AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId().longValue();
                } else {
                    jLongValue = 0;
                }
                smartRouteBuildRoute.withParam("ad_id", jLongValue);
                if (AwemeRawAdExtensions.LIZIZ(aweme) == null) {
                    logExtra = "";
                } else {
                    logExtra = AwemeRawAdExtensions.LIZIZ(aweme).getLogExtra();
                }
                smartRouteBuildRoute.withParam("bundle_download_app_log_extra", logExtra);
                if (aweme.getMusic() != null) {
                    strValueOf = String.valueOf(aweme.getMusic().getId());
                }
                smartRouteBuildRoute.withParam("music_id", strValueOf);
                smartRouteBuildRoute.open();
                return;
            }
            C19R9.LJIIIZ(activity, builderAppendQueryParameter, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LIZLLL(String str, String str2, String str3, String str4, String str5) {
        C19R9.LJIIL(str, str2, "", str3, str4, 0, str5, "click_share_button", "", null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJIIJJI(String str, String str2, String str3, String str4, String str5) {
        C19R9.LJIIL(str, str2, "", str3, str4, 0, "", "click_share_button", str5, null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJIIJ(Activity activity, Aweme aweme, String str, String str2, String str3, Map<String, String> map, String str4) {
        String str5;
        VideoHighLightIds videoHighLightIdsLIZ;
        String parentAid = str;
        if (aweme != null) {
            C20083213bH.LIZJ = new WeakReference<>(aweme);
        }
        Map<String, String> mapLIZLLL = C19R9.LIZLLL(activity, str3);
        if (map != null) {
            ((HashMap) mapLIZLLL).putAll(map);
        }
        if (aweme.isSeriesAweme() && (videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme)) != null) {
            parentAid = videoHighLightIdsLIZ.getParentAid();
        }
        String strLJIIJJI = C19R9.LJIIJJI(aweme);
        String strValueOf = "";
        if (!C21629519e6.LJIJI(aweme)) {
            str5 = "";
        } else {
            str5 = "69";
        }
        if (aweme.getMusic() != null) {
            strValueOf = String.valueOf(aweme.getMusic().getId());
        }
        C19R9.LJIIIIZZ(activity, strLJIIJJI, str5, parentAid, str2, mapLIZLLL, strValueOf, aweme.isShouldOpenAdReport(), C19R9.LJFF(aweme, str4).booleanValue());
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.report.IReportService
    public final void LJ(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, Map map) {
        C19R9.LJIIL(str, str2, str3, str4, str5, i, "", str6, str7, map);
    }
}
