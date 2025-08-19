package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C0LKT;
import X.C1170810gSq;
import X.C1189260gwb;
import X.C1191640h0R;
import X.C1191840h0l;
import X.C1200360hEV;
import X.C1203720hJv;
import X.C1212000hXH;
import X.C199800j3;
import X.C3269018m;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiRouterService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.thread.SearchAiJatoTrigger;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperimentConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.SearchAiPartShowActivity;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAiRouterService implements ISearchAiRouterService {
    public static volatile SearchAiRouterService LIZ;

    public static SearchAiRouterService LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchAiRouterService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiRouterService();
                }
            }
        }
        return LIZ;
    }

    public SearchAiRouterService() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(637));
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiRouterService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String string;
        String string2;
        String string3;
        Bundle extras;
        long j;
        ArrayList arrayList;
        Intent extra;
        Intent extra2;
        Bundle extras2;
        String string4;
        Intent extra3;
        Bundle extras3;
        String string5;
        Intent extra4;
        Bundle extras4;
        String string6;
        String string7;
        HashMap map;
        String string8;
        String strOptString;
        String string9;
        Bundle extras5;
        String string10;
        C1200360hEV c1200360hEVLIZ;
        Bundle extras6;
        String string11;
        Bundle extras7;
        Bundle extras8;
        Bundle extras9;
        Bundle extras10;
        String string12;
        Bundle extras11;
        Bundle extras12;
        Integer numValueOf;
        Bundle extras13;
        Bundle extras14;
        Bundle extras15;
        String string13;
        Intent extra5;
        Intent extra6;
        Bundle extras16;
        Bundle extras17;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        Bundle extras18 = null;
        String stringExtra = null;
        Intent extra7 = routeIntent.getExtra();
        if (extra7 != null && (extras17 = extra7.getExtras()) != null) {
            string = extras17.getString("enter_from");
        } else {
            string = null;
        }
        if (string != null) {
            StringsKt__StringsKt.isBlank(string);
        }
        Intent extra8 = routeIntent.getExtra();
        if (extra8 != null && (extras16 = extra8.getExtras()) != null) {
            string2 = extras16.getString("search_keyword");
        } else {
            string2 = null;
        }
        if (string2 != null && string2.length() > 600 && (extra6 = routeIntent.getExtra()) != null) {
            String strSubstring = string2.substring(0, 600);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            extra6.putExtra("search_keyword", strSubstring);
        }
        Intent extra9 = routeIntent.getExtra();
        if (extra9 != null && (extras15 = extra9.getExtras()) != null && (string13 = extras15.getString("input_keyword")) != null && string13.length() > 600 && (extra5 = routeIntent.getExtra()) != null) {
            String strSubstring2 = string13.substring(0, 600);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            extra5.putExtra("input_keyword", strSubstring2);
        }
        Intent extra10 = routeIntent.getExtra();
        if (extra10 == null || (extras14 = extra10.getExtras()) == null || !extras14.getBoolean("is_predict")) {
            Intent extra11 = routeIntent.getExtra();
            if ((extra11 != null && (extras13 = extra11.getExtras()) != null && extras13.getBoolean("skip_login", false)) || AccountProxyService.userService().isLogin()) {
                int i = C1212000hXH.LIZ;
                if (((Number) JatoSearchAIExperimentConfig.LIZJ.getValue()).longValue() == -1) {
                    j = PageSessionHandleDelay.DEFAULT;
                } else {
                    j = C1170810gSq.LIZJ;
                }
                C1212000hXH.LIZ(new int[]{2, 8, 1}, j, SearchAiJatoTrigger.PAGE_LAUNCH);
                ISearchAiService iSearchAiServiceLIZ = C1191840h0l.LIZ();
                if (iSearchAiServiceLIZ != null) {
                    if (C1189260gwb.LIZ) {
                        arrayList = new ArrayList();
                    } else {
                        arrayList = new ArrayList(C199800j3.LIZIZ);
                    }
                    Intent extra12 = routeIntent.getExtra();
                    if (extra12 != null && (numValueOf = Integer.valueOf(extra12.getIntExtra("client_strategy_mode", 0))) != null && numValueOf.intValue() == 2) {
                        arrayList.add(0, C1203720hJv.LIZIZ);
                        arrayList.add(0, C1203720hJv.LIZ);
                    }
                    iSearchAiServiceLIZ.LIZIZ(arrayList);
                    iSearchAiServiceLIZ.LIZ();
                    if (C3269018m.LIZ && (((extra = routeIntent.getExtra()) == null || (extras12 = extra.getExtras()) == null || extras12.get("pre_request_token") == null) && (extra2 = routeIntent.getExtra()) != null && (extras2 = extra2.getExtras()) != null && (string4 = extras2.getString("search_keyword")) != null && (extra3 = routeIntent.getExtra()) != null && (extras3 = extra3.getExtras()) != null && (string5 = extras3.getString("enter_method")) != null && (extra4 = routeIntent.getExtra()) != null && (extras4 = extra4.getExtras()) != null && (string6 = extras4.getString("enter_from")) != null)) {
                        Intent extra13 = routeIntent.getExtra();
                        if (extra13 != null && (extras11 = extra13.getExtras()) != null) {
                            string7 = extras11.getString("client_server_extra");
                        } else {
                            string7 = null;
                        }
                        Intent extra14 = routeIntent.getExtra();
                        if (extra14 != null && (extras10 = extra14.getExtras()) != null && (string12 = extras10.getString("request_params_extra")) != null) {
                            map = (HashMap) GsonUtil.fromJson(string12, (Class) new HashMap().getClass());
                        } else {
                            map = null;
                        }
                        Intent extra15 = routeIntent.getExtra();
                        if (extra15 != null && (extras9 = extra15.getExtras()) != null) {
                            string8 = extras9.getString("enter_from_second");
                        } else {
                            string8 = null;
                        }
                        Intent extra16 = routeIntent.getExtra();
                        if (extra16 != null && (extras8 = extra16.getExtras()) != null) {
                            strOptString = extras8.getString("ai_search_video_id");
                        } else {
                            strOptString = null;
                        }
                        Intent extra17 = routeIntent.getExtra();
                        if (extra17 != null && (extras7 = extra17.getExtras()) != null) {
                            string9 = extras7.getString("external_content_id");
                        } else {
                            string9 = null;
                        }
                        if (strOptString == null || strOptString.length() == 0) {
                            Intent extra18 = routeIntent.getExtra();
                            if (extra18 != null && (extras5 = extra18.getExtras()) != null && (string10 = extras5.getString("video_info")) != null) {
                                try {
                                    strOptString = new JSONObject(string10).optString("video_id");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.se.SearchAiRouterService", "trpre", "java/lang/Exception", ProfileManager.VERSION);
                                    SearchTool.LIZLLL(e);
                                    SearchTool.LJIIL("SearchCommonCustomCrash", e);
                                }
                            } else {
                                strOptString = null;
                            }
                        }
                        C1191640h0R c1191640h0R = C1191640h0R.LIZ;
                        Intent extra19 = routeIntent.getExtra();
                        if (extra19 != null && (extras6 = extra19.getExtras()) != null && (string11 = extras6.getString("image_info")) != null) {
                            c1200360hEVLIZ = C0LKT.LIZ(string11, null);
                        } else {
                            c1200360hEVLIZ = null;
                        }
                        int iLIZIZ = C1191640h0R.LIZIZ(c1191640h0R, iSearchAiServiceLIZ, string4, string5, string6, string7, map, c1200360hEVLIZ, strOptString, string8, string9, 3072);
                        Intent extra20 = routeIntent.getExtra();
                        if (extra20 != null) {
                            extra20.putExtra("pre_request_token", iLIZIZ);
                        }
                    }
                }
                Intent extra21 = routeIntent.getExtra();
                if (extra21 != null) {
                    stringExtra = extra21.getStringExtra("enter_type");
                }
                if (!Intrinsics.areEqual(stringExtra, "seven_split_screen")) {
                    return false;
                }
                Intent intent = new Intent(context, (Class<?>) SearchAiPartShowActivity.class);
                intent.putExtras(routeIntent.getExtra());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } else {
                Intent extra22 = routeIntent.getExtra();
                if (extra22 == null || (extras = extra22.getExtras()) == null || (string3 = extras.getString("enter_from")) == null) {
                    string3 = "";
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("only_one_login_activity", true);
                bundle.putString("router_schema", routeIntent.getUrl());
                Intent extra23 = routeIntent.getExtra();
                if (extra23 != null) {
                    extras18 = extra23.getExtras();
                }
                bundle.putBundle("router_bundle_extras", extras18);
                AccountProxyService.showLogin(context, "ai_chat", string3, bundle);
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiRouterService
    public final void LIZ(SmartRoute router, String schema, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Integer numLIZ = C1191640h0R.LIZ.LIZ(schema, str, "ai_click_related_search_anchor_v2", str2, str3, str4);
        if (numLIZ != null) {
            router.withParam("pre_request_token", numLIZ.intValue());
        }
    }
}
