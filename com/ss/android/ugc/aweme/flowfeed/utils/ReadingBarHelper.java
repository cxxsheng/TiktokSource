package com.ss.android.ugc.aweme.flowfeed.utils;

import O.O;
import X.C19QB;
import X.C1IUN;
import X.C21566819Lr;
import X.C21566919Ls;
import X.C349101Ha;
import Y.ACallableS407S0100000_20;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoReadingEnterPresenter$onBindSafe$1;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.ToutiaoReadingBarExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.ugc.aweme.ReadingBarStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ReadingBarHelper {
    public static int LIZ(Context context, Aweme aweme) {
        String str;
        ReadingBarStruct readingBarStruct;
        Integer num;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null) {
            ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
            Object obj = null;
            if (readingBarStruct2 != null) {
                str = readingBarStruct2.openAppSchema;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && (readingBarStruct = aweme.toutiaoReadingBar) != null && !TextUtils.isEmpty(readingBarStruct.openAppSchema) && !TextUtils.isEmpty(readingBarStruct.abParam)) {
                try {
                    JSONObject jSONObject = new JSONObject(readingBarStruct.abParam);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "target_app_package_name");
                    if (!TextUtils.isEmpty(string)) {
                        long j = JSONObjectProtectorUtils.getLong(jSONObject, "target_app_min_update_version_code");
                        if (j > 0) {
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, string, 128)) != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                                obj = bundle.get("UPDATE_VERSION_CODE");
                            }
                            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                                if (num.intValue() >= j) {
                                    return 1;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.h.rea6", "chraddiv", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
        return 0;
    }

    public static boolean LIZIZ(Aweme aweme, Boolean bool, String str) {
        if (C349101Ha.LIZ(str) && aweme != null && !C19QB.LIZ(aweme, "bottom_bar_search") && !aweme.isHotSearchAweme() && !aweme.isHotVideoAweme() && (aweme.getHotListStruct() == null || TextUtils.isEmpty(aweme.getHotListStruct().getTitile()))) {
            if (bool.booleanValue()) {
                ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
                if (readingBarStruct == null || readingBarStruct.disableDisplay == 1) {
                    return false;
                }
                return true;
            }
            if (aweme.toutiaoReadingBar != null) {
                return true;
            }
        }
        return false;
    }

    public static void LIZJ(Boolean bool, Aweme aweme, String str, Context context) {
        String str2;
        String aid;
        String str3;
        if (bool.booleanValue()) {
            str2 = "click";
        } else {
            str2 = "show";
        }
        String strLIZ = "";
        if (aweme.getAid() == null) {
            aid = "";
        } else {
            aid = aweme.getAid();
        }
        String queryParameter = Uri.parse(O.C("http://", Uri.parse(aweme.toutiaoReadingBar.openUrl).getQueryParameter("start_page"))).getQueryParameter("groupID");
        String strConcat = "mp_".concat(str2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("mp_id", aweme.toutiaoReadingBar.id);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, com.ss.android.ugc.aweme.miniapp_api.model.Scene.HOME_PAGE_BAR);
        eventMapBuilderNewBuilder.appendParam("launch_from", "general_search_bottom");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("position", "related_reading");
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper", "com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper", "onReadingBarClickOrShow", "(Ljava/lang/Boolean;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Landroid/content/Context;)V", ProfileManager.VERSION);
        try {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("group_id", aid);
            eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder2.appendParam("enter_from", str);
            eventMapBuilderNewBuilder2.appendParam("reading_bar_title", aweme.toutiaoReadingBar.title);
            eventMapBuilderNewBuilder2.appendParam("toutiao_group_id", queryParameter);
            eventMapBuilderNewBuilder2.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("search_id", C1IUN.LIZJ.getSearchId("")).put("search_result_id", aid)));
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            int i = 1;
            String strSubstring = null;
            if (readingBarStruct != null && (str3 = readingBarStruct.openAppSchema) != null) {
                if (TextUtils.isEmpty(str3)) {
                    strSubstring = "";
                } else {
                    int length = str3.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (str3.charAt(i2) == ':') {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    strSubstring = str3.substring(0, i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
            }
            eventMapBuilderNewBuilder2.appendParam("radical_redirect_app", strSubstring);
            try {
                ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
                if (readingBarStruct2 != null && readingBarStruct2.openAppSchema != null) {
                    strLIZ = "radical_daoliu";
                } else {
                    strLIZ = C21566819Lr.LIZ(aweme);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.h.rea6", "genmicpat1", "java/lang/Exception", ProfileManager.VERSION);
            }
            eventMapBuilderNewBuilder2.appendParam("enter_micro_pattern", strLIZ);
            Intrinsics.checkNotNullParameter(context, "context");
            C21566919Ls c21566919Ls = FeedBottomArticleAnchorPresenter.F;
            ApplicationInfo applicationInfoLIZLLL = C21566919Ls.LIZLLL(context);
            ApplicationInfo applicationInfoLJ = C21566919Ls.LJ(context);
            if (applicationInfoLIZLLL != null) {
                if (applicationInfoLJ == null) {
                    i = 13;
                }
            } else if (applicationInfoLJ != null) {
                i = 35;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("installed", i);
            eventMapBuilderNewBuilder2.appendParam("app_version_is_radical_daoliu", LIZ(context, aweme));
            eventMapBuilderNewBuilder2.appendParam("log_data", C21566819Lr.LIZJ(aweme));
            eventMapBuilderNewBuilder2.appendParam("group_type", C21566819Lr.LIZIZ(aweme));
            if (bool.booleanValue()) {
                eventMapBuilderNewBuilder2.appendParam("enter_micro_pattern_result", C21566819Lr.LIZ(aweme));
            }
            new StringBuilder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3(O.C("toutiao_related_article_", str2), eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper", "com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper", "onReadingBarClickOrShow", "(Ljava/lang/Boolean;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Landroid/content/Context;)V", ProfileManager.VERSION);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.flo4.ut.rea41", "orea7barclors", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(Context context, Aweme aweme, ViewGroup viewGroup, RemoteImageView remoteImageView, DmtTextView dmtTextView, String str, boolean z, Boolean bool, SearchVideoReadingEnterPresenter$onBindSafe$1 searchVideoReadingEnterPresenter$onBindSafe$1) {
        ToutiaoReadingBarExtra toutiaoReadingBarExtraLIZIZ = ReadingBarDataHelperKt.LIZIZ(aweme);
        if (bool.booleanValue() && toutiaoReadingBarExtraLIZIZ != null && toutiaoReadingBarExtraLIZIZ.getHideSearchResultBar()) {
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        if (LIZIZ(aweme, bool, str)) {
            if (viewGroup != null) {
                if (remoteImageView != null) {
                    FrescoHelper.LJIIJJI(aweme.toutiaoReadingBar.icon, remoteImageView);
                }
                if (dmtTextView != null) {
                    dmtTextView.setText(aweme.toutiaoReadingBar.title);
                }
                viewGroup.setVisibility(0);
                LIZJ(Boolean.FALSE, aweme, str, context);
                if (z) {
                    Task.callInBackground(new ACallableS407S0100000_20(aweme, 11));
                } else {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(aweme.toutiaoReadingBar.openUrl);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new y(aweme, context, searchVideoReadingEnterPresenter$onBindSafe$1, str));
                return;
            }
            return;
        }
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
