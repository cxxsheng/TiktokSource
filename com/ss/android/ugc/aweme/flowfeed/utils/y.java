package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C0XNL;
import X.C1349370l6q;
import X.C21566819Lr;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoReadingEnterPresenter$onBindSafe$1;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ReadingBarStruct;
import defpackage.v2;
import java.io.Serializable;
import java.util.Set;

/* loaded from: classes40.dex */
public final class y implements View.OnClickListener {
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ IArticleHalfScreenPanelCallback c;
    public final /* synthetic */ String d;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, y.class.getName());
            LIZIZ(this, view);
        }
    }

    public static String LIZ(String str) {
        String queryParameter;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter2 = uri.getQueryParameter("url");
            if (queryParameter2 == null) {
                return str;
            }
            String strConcat = queryParameter2.concat("&pass_through_in_search_result_page=1");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str2 : queryParameterNames) {
                if (str2.equals("url")) {
                    queryParameter = strConcat;
                } else {
                    queryParameter = uri.getQueryParameter(str2);
                }
                builderClearQuery.appendQueryParameter(str2, queryParameter);
            }
            return builderClearQuery.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ut.ReadingBarHelper$2", "appendSearchResultPage", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static void LIZIZ(y yVar, View view) {
        String simpleName;
        String aid;
        yVar.getClass();
        try {
            ReadingBarStruct readingBarStruct = yVar.a.toutiaoReadingBar;
            if (readingBarStruct != null) {
                String str = readingBarStruct.openUrl;
                if (str != null) {
                    String strLIZ = LIZ(str);
                    if (strLIZ.startsWith("sslocal://microapp")) {
                        ExtraParams.Builder builder = new ExtraParams.Builder();
                        builder.position("related_reading");
                        if (yVar.a.getAid() != null) {
                            aid = yVar.a.getAid();
                        } else {
                            aid = "";
                        }
                        builder.groupId(aid);
                        builder.scene(MicroConstants.Scene.HOMEPAGE_BOTTOM);
                        MiniAppServiceProxy.inst().getService().openMiniApp(yVar.b, strLIZ, builder.build());
                    } else if (strLIZ.startsWith("aweme://lynxview")) {
                        SmartRouter.buildRoute(yVar.b, strLIZ).open();
                    } else if (strLIZ.startsWith("aweme://webview")) {
                        Context context = yVar.b;
                        SmartRouter.buildRoute(context, C21566819Lr.LJ(context, strLIZ)).open();
                    } else if (strLIZ.startsWith("aweme://toutiao_panel")) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(yVar.b, strLIZ);
                        smartRouteBuildRoute.withParam("aweme", (Serializable) yVar.a);
                        smartRouteBuildRoute.withParam("callback", yVar.c);
                        smartRouteBuildRoute.open();
                    }
                }
                if (CommonAdDataBaseUtils.LJJJJL(yVar.a)) {
                    C1349370l6q.LIZIZ().LJIILL(view.getContext(), yVar.a);
                }
                ReadingBarHelper.LIZJ(Boolean.TRUE, yVar.a, yVar.d, yVar.b);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ut.ReadingBarHelper$2", "com_ss_android_ugc_aweme_flowfeed_utils_ReadingBarHelper$2__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(yVar.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.flo4.ut.ReadingBarHelper$2", "com_ss_android_ugc_aweme_flowfeed_utils_ReadingBarHelper$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public y(Aweme aweme, Context context, SearchVideoReadingEnterPresenter$onBindSafe$1 searchVideoReadingEnterPresenter$onBindSafe$1, String str) {
        this.a = aweme;
        this.b = context;
        this.c = searchVideoReadingEnterPresenter$onBindSafe$1;
        this.d = str;
    }
}
