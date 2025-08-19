package com.ss.android.ugc.aweme.routemonitor;

import X.AbstractC1252760ib1;
import X.C01UM;
import X.C1119520f87;
import X.C1253450ic8;
import X.C1253730ica;
import X.C1254670ie6;
import X.C1254850ieO;
import X.C1254920ieV;
import X.C1254930ieW;
import X.C1254950ieY;
import X.C1255380ifF;
import X.C205139158s;
import X.C374501Qu;
import X.C374601Qv;
import X.C374701Qw;
import X.C382501Tw;
import X.C385001Uv;
import X.InterfaceC1251290iYe;
import X.InterfaceC1252720iax;
import X.InterfaceC1252730iay;
import X.InterfaceC1253100ibZ;
import X.InterfaceC1254360idb;
import X.InterfaceC1255000ied;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.ug.expore.widget.CameraWidgetServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.IMicroAppService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchInitService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2LaunchInitServiceImpl;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetServiceImpl;
import com.ss.android.ugc.aweme.closefriends.widget.ICloseFriendsWidgetService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.experiment.LivePreloadAdvanceExperiment;
import com.ss.android.ugc.aweme.familiar.shortcut.IDouLiteShortcutService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.service.FollowRelationServiceImpl;
import com.ss.android.ugc.aweme.following.ui.FollowUpdateWidgetSplashActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.module.widget.IMFriendsWidgetServiceImpl;
import com.ss.android.ugc.aweme.im.service.widget.IIMFriendsWidgetService;
import com.ss.android.ugc.aweme.live.ILiveChannelService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.widget.preload.DesktopIconLivePreloadFixConfig;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.marketing.api.IMarketingUGProviderService;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.provider.ShoppingAppWidgetProvider;
import com.ss.android.ugc.aweme.marketing.impl.service.MarketingUGProviderService;
import com.ss.android.ugc.aweme.miniapp_business.impl.MicroAppServiceImpl;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.route_preload.PreloadScene;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.RouteMonitorEndListener;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.RouteInMonitorConfigSettings;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.shortcut.DouLiteShortcutServiceDefaultImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import com.ss.android.ugc.aweme.xtab.newtab.service.LiveChannelServiceImpl;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.api.IRouteLazyConfig;
import com.ss.android.ugc.route_monitor.impl.route_in.config.RouteInMonitorConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.e3;
import defpackage.i2;
import defpackage.j2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouteLazyConfigImpl implements IRouteLazyConfig {
    public static volatile RouteLazyConfigImpl LIZ;

    public static RouteLazyConfigImpl LJIIL() {
        if (LIZ == null) {
            synchronized (RouteLazyConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new RouteLazyConfigImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final AbstractC1252760ib1 LIZ() {
        return new HostAbilityImpl();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final Application getApplication() {
        return ApplicationHolder.getApplication();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final boolean LIZIZ() {
        return ((Boolean) RouteLazyConfigExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1252730iay> LIZJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1252730iay() { // from class: X.0ib0
            @Override // X.InterfaceC1252730iay
            public final boolean LIZ(List launchedComponentList, C1251120iYN launchInfo, Activity launchedActivity, String referrer) {
                String str;
                Intent intent;
                Uri data;
                Intent intent2;
                Intrinsics.checkNotNullParameter(launchedComponentList, "launchedComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                Intrinsics.checkNotNullParameter(referrer, "referrer");
                if ((Intrinsics.areEqual(launchedActivity.getClass().getName(), "com.ss.android.ugc.aweme.app.AppLinkHandler") && (intent2 = launchedActivity.getIntent()) != null && intent2.getBooleanExtra("is_ignore_zlink", false)) || Intrinsics.areEqual(launchedActivity.getClass().getName(), "com.ss.android.ugc.aweme.share.SystemShareActivity")) {
                    return true;
                }
                if (Intrinsics.areEqual(launchedActivity.getClass().getName(), "com.ss.android.ugc.aweme.app.AppLinkHandler") && (intent = launchedActivity.getIntent()) != null && (data = intent.getData()) != null && !data.getBooleanQueryParameter("needlaunchlog", false)) {
                    return true;
                }
                if (launchInfo.LJFF()) {
                    ListIterator listIterator = launchedComponentList.listIterator(launchedComponentList.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            C1252710iaw c1252710iaw = (C1252710iaw) listIterator.previous();
                            if (c1252710iaw.LIZIZ == ComponentType.ACTIVITY) {
                                str = c1252710iaw.LIZ;
                                break;
                            }
                        } else {
                            str = "";
                            break;
                        }
                    }
                    if (Intrinsics.areEqual(str, "com.bytedance.push.notification.PushActivity") || Intrinsics.areEqual(str, "com.ss.android.ugc.awemepushlib.PushWrapperActivity") || Intrinsics.areEqual(launchInfo.LJII, "com.xiaomi.mipush.sdk.NotificationClickedActivity")) {
                        return true;
                    }
                }
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1253100ibZ> LJFF() {
        return CollectionsKt__CollectionsKt.mutableListOf(RouteMonitorEndListener.INSTANCE);
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1251290iYe> LJI() {
        return CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1251290iYe() { // from class: X.0jI8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251290iYe
            public final Map<String, Object> LIZIZ(Activity activity) {
                String strR3;
                String searchSource;
                String searchId;
                Aweme awemeAl1;
                String aid;
                Intrinsics.checkNotNullParameter(activity, "activity");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if ((activity instanceof IMainActivity) && (activity instanceof FragmentActivity) && (awemeAl1 = C2002107m4.al1((FragmentActivity) activity)) != null && (aid = awemeAl1.getAid()) != null) {
                    linkedHashMap.put("group_id", aid);
                }
                if (DetailFeedServiceImpl.LIZ().isDetailActivity(activity)) {
                    C1994307ko.b.getClass();
                    String eventType = C562730LvQ.LIZ(activity).getEventType();
                    if (eventType != null) {
                        linkedHashMap.put("previous_scene", eventType);
                    }
                    if ((ActivityStack.getPreviousActivity() instanceof InterfaceC1181330gjo) && (searchId = C1IUN.LIZJ.getSearchId(null)) != null) {
                        linkedHashMap.put("search_id", searchId);
                    }
                }
                if (activity instanceof InterfaceC1181330gjo) {
                    InterfaceC1181330gjo interfaceC1181330gjo = (InterfaceC1181330gjo) activity;
                    String strV = interfaceC1181330gjo.v();
                    if (strV != null) {
                        linkedHashMap.put("from_scene_second", strV);
                    }
                    if (Intrinsics.areEqual(strV, "result")) {
                        String searchId2 = C1IUN.LIZJ.getSearchId(null);
                        if (searchId2 != null) {
                            linkedHashMap.put("search_id", searchId2);
                        }
                        SearchResultParam searchResultParamH2 = interfaceC1181330gjo.h2();
                        if (searchResultParamH2 != null && (searchSource = searchResultParamH2.getSearchSource()) != null) {
                            linkedHashMap.put("enter_method", searchSource);
                        }
                    } else if (Intrinsics.areEqual(strV, "sug") && (strR3 = interfaceC1181330gjo.r3()) != null) {
                        linkedHashMap.put("enter_method", strR3);
                        return linkedHashMap;
                    }
                }
                return linkedHashMap;
            }
        });
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final RouteInMonitorConfig LJIIJJI() {
        return (RouteInMonitorConfig) RouteInMonitorConfigSettings.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1254360idb> LJII() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1254360idb() { // from class: X.0iFK
            @Override // X.InterfaceC1254360idb
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1254360idb
            public final boolean LIZ(Context who, Intent intent, ResolveInfo resolveInfo) {
                String str;
                Activity activity;
                Intent intent2;
                Intrinsics.checkNotNullParameter(who, "who");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String str2 = null;
                if ((who instanceof Activity) && (activity = (Activity) who) != null && (intent2 = activity.getIntent()) != null) {
                    intent = intent2;
                }
                C1252820ib7 c1252820ib7LJIIIIZZ = RouteMonitorManager.LJIIJJI.LJIIIIZZ(intent);
                if (c1252820ib7LJIIIIZZ == null) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openUrl is ");
                String str3 = c1252820ib7LJIIIIZZ.LJJIFFI.LJ;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                sb.append(str3);
                StringBuilderCache.release(sb);
                String str5 = c1252820ib7LJIIIIZZ.LJJIFFI.LJ;
                if (str5 != null) {
                    str4 = str5;
                }
                try {
                    Uri uri = Uri.parse(str4);
                    String scheme = uri.getScheme();
                    String host = uri.getHost();
                    String path = uri.getPath();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(scheme);
                    sb2.append("://");
                    sb2.append(host);
                    sb2.append(path);
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isIntercept schemaHostPath ");
                    sb3.append(strRelease);
                    sb3.append(" schema ");
                    sb3.append(scheme);
                    sb3.append(" }");
                    CrashlyticsWrapper.log("SearchDeeplinkInterceptor", StringBuilderCache.release(sb3));
                    if (uri.getBooleanQueryParameter("search_enter_enable_one_step_from_mobile_site", false) && SettingsManager.getInstance().getBooleanValue("enable_ad_chatting_opt", false) && host != null && path != null && StringsKt__StringsJVMKt.equals("chatting", host, true)) {
                        if (StringsKt__StringsJVMKt.equals("/message", path, true) && resolveInfo != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("isMainActivity name ");
                            ActivityInfo activityInfo = resolveInfo.activityInfo;
                            if (activityInfo != null) {
                                str = activityInfo.name;
                            } else {
                                str = null;
                            }
                            sb4.append(str);
                            CrashlyticsWrapper.log("SearchDeeplinkInterceptor", StringBuilderCache.release(sb4));
                            ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                            if (activityInfo2 != null) {
                                str2 = activityInfo2.name;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("isMainActivity activityClassName ");
                            sb5.append(str2);
                            CrashlyticsWrapper.log("SearchDeeplinkInterceptor", StringBuilderCache.release(sb5));
                            if (Intrinsics.areEqual(str2, "com.ss.android.ugc.aweme.main.MainActivity") || Intrinsics.areEqual(str2, "com.ss.android.ugc.aweme.splash.SplashActivity")) {
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.sdk.act38.SearchDeeplinkHandlerMainActivityInterceptor", "isint", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
                return false;
            }
        });
        arrayList.add(new InterfaceC1254360idb() { // from class: X.0iFL
            @Override // X.InterfaceC1254360idb
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1254360idb
            public final boolean LIZ(Context who, Intent intent, ResolveInfo resolveInfo) {
                ActivityInfo activityInfo;
                List<String> listLIZ;
                Intrinsics.checkNotNullParameter(who, "who");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && Intrinsics.areEqual(activityInfo.packageName, who.getPackageName()) && DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(activityInfo.name)) {
                    CrashlyticsWrapper.log(4, "DeepLinkHandlerActivityInterceptor", "onInterceptStartActivity() called with: who = " + who + ", intent = " + intent + ", resolveInfo = " + resolveInfo);
                    boolean z = who instanceof Activity;
                    String activityClazzName = who.getClass().getName();
                    JSONObject jSONObject = new JSONObject();
                    Intrinsics.checkNotNull(activityClazzName);
                    C2058707vC.LIZ("who", activityClazzName, jSONObject);
                    try {
                        jSONObject.put("who_is_activity", z);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.act38.dee17", "pusaf2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    C2058707vC.LIZ("intent_data", String.valueOf(intent.getData()), jSONObject);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_start_deeplinkhandleractivity", jSONObject, "com.ss.android.ugc.aweme.routemonitor.sdk_impl.activity_interceptor.DeepLinkHandlerActivityInterceptor", "com.ss.android.ugc.aweme.routemonitor.sdk_impl.activity_interceptor.DeepLinkHandlerActivityInterceptor", "onInterceptStartActivity", "(Landroid/content/Context;Landroid/content/Intent;Landroid/content/pm/ResolveInfo;)Z", "0");
                    if (z) {
                        Intrinsics.checkNotNullParameter(activityClazzName, "activityClazzName");
                        C1239330iFM c1239330iFM = (C1239330iFM) ABManager.getInstance().getValueSafely(true, "ug_inner_start_deeplinkhandleractivity_optimize_exp", 31744, C1239330iFM.class, C1239340iFN.LIZ);
                        if (c1239330iFM != null && c1239330iFM.LIZIZ() && (listLIZ = c1239330iFM.LIZ()) != null && listLIZ.contains(activityClazzName)) {
                            CrashlyticsWrapper.log(4, "DeepLinkHandlerActivityInterceptor", "exec DeepLinkHandlerActivity start optimize");
                            DeepLinkServiceImpl.LIZ().deeplink((Activity) who, intent, DeepLinkEnv$FromScene.INNER_DEEPLINK_OPTIMIZE);
                            return true;
                        }
                    }
                }
                return false;
            }
        });
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "deeplink_landing_page_opt_exp", "com/ss/android/ugc/aweme/routemonitor/DeeplinkLandingPageOptExp", "ExpGroup1") == 1) {
            arrayList.add(new InterfaceC1254360idb() { // from class: X.0iFJ
                @Override // X.InterfaceC1254360idb
                public final void LIZIZ() {
                }

                public static void LIZJ(boolean z, C1251120iYN c1251120iYN, String str) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCutMainActivity result ");
                    sb.append(z);
                    sb.append(" openUrl ");
                    sb.append(c1251120iYN.LJ);
                    sb.append(' ');
                    sb.append(str);
                    sb.append(" intercept");
                    CrashlyticsWrapper.log(4, "DeeplinkHandlerMainActivityInterceptor", StringBuilderCache.release(sb));
                    if (z) {
                        DeepLinkServiceImpl.LIZ().setForceBackMainActivity(true);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", z);
                        jSONObject.put("open_url", c1251120iYN.LJ);
                        jSONObject.put("launch_mode", c1251120iYN.LIZ.LIZ);
                        jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
                        jSONObject.put("stack", Log.getStackTraceString(new Throwable()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("main_activity_cut", jSONObject, "com.ss.android.ugc.aweme.routemonitor.sdk_impl.activity_interceptor.DeeplinkHandlerMainActivityInterceptor", "com.ss.android.ugc.aweme.routemonitor.sdk_impl.activity_interceptor.DeeplinkHandlerMainActivityInterceptor", "reportMainActivityCut", "(ZLcom/ss/android/ugc/route_monitor/impl/launch_info/LaunchInfo;Ljava/lang/String;)V", "0");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.sdk.act38.DeeplinkHandlerMainActivityInterceptor", "reportMainActivityCut", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:84:0x0193, code lost:
                
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "MainActivityDynamicCutUtils", "match rule: " + r5 + ", enable: " + r12.LIZ());
                    r3 = r12.LIZIZ();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:85:0x01bb, code lost:
                
                    if (android.text.TextUtils.isEmpty(r3) != false) goto L87;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:86:0x01bd, code lost:
                
                    r1 = com.bytedance.memoryx.StringBuilderCache.get();
                    r1.append("exposeLocalExpVid vid: ");
                    r1.append(r3);
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "MainActivityDynamicCutUtils", com.bytedance.memoryx.StringBuilderCache.release(r1));
                    com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getDefaultExecutor().submit(new X.C01UO());
                 */
                /* JADX WARN: Code restructure failed: missing block: B:88:0x01e0, code lost:
                
                    if (r12.LIZ() == false) goto L94;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:89:0x01e2, code lost:
                
                    r3 = new kotlin.Pair(r11, r5);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01e7, code lost:
                
                    r1 = com.bytedance.memoryx.StringBuilderCache.get();
                    r1.append("MainActivityDynamicCut ");
                    r1.append((java.lang.String) r3.getFirst());
                    r1.append(' ');
                    r1.append(r3.getSecond());
                    LIZJ(true, r2, com.bytedance.memoryx.StringBuilderCache.release(r1));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x020c, code lost:
                
                    return true;
                 */
                @Override // X.InterfaceC1254360idb
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(android.content.Context r18, android.content.Intent r19, android.content.pm.ResolveInfo r20) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 544
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1239300iFJ.LIZ(android.content.Context, android.content.Intent, android.content.pm.ResolveInfo):boolean");
                }
            });
        }
        arrayList.add(C1254950ieY.LIZ);
        return arrayList;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final C01UM LJIIIIZZ() {
        C382501Tw c382501Tw = C374501Qu.LIZ;
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C382501Tw c382501Tw2 = C374501Qu.LIZ;
        C382501Tw c382501Tw3 = (C382501Tw) c385001UvLJ.LJII("route_out_background_component_config", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/RouteOutBackgroundComponentConfig", C382501Tw.class, c382501Tw2, "ExpGroup1");
        if (c382501Tw3 != null) {
            c382501Tw2 = c382501Tw3;
        }
        return new C01UM(c382501Tw2.LIZ(), c382501Tw2.LIZIZ());
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<C1253730ica> LJIIIZ() {
        C1254670ie6 c1254670ie6 = C374701Qw.LIZ;
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C1254670ie6 c1254670ie62 = C374701Qw.LIZ;
        C1254670ie6 c1254670ie63 = (C1254670ie6) c385001UvLJ.LJII("route_out_report_page_config", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/RouteOutReportPageConfig", C1254670ie6.class, c1254670ie62, "ExpGroup1");
        if (c1254670ie63 != null) {
            c1254670ie62 = c1254670ie63;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) c1254670ie62.LIZIZ());
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final C1253450ic8 LJ() {
        C1254920ieV c1254920ieV = C374601Qv.LIZ;
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C1254920ieV c1254920ieV2 = C374601Qv.LIZ;
        C1254920ieV c1254920ieV3 = (C1254920ieV) c385001UvLJ.LJII("route_out_monitor_combine_biz_event_config", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/RouteOutMonitorCombineBizEventSettings", C1254920ieV.class, c1254920ieV2, "ExpGroup1");
        if (c1254920ieV3 != null) {
            c1254920ieV2 = c1254920ieV3;
        }
        boolean zLJ = c1254920ieV2.LJ();
        int iLIZJ = c1254920ieV2.LIZJ();
        long jLIZIZ = c1254920ieV2.LIZIZ();
        long jLIZ = c1254920ieV2.LIZ();
        Map<String, C1254930ieW> mapLIZLLL = c1254920ieV2.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZLLL.size()));
        Iterator<T> it = mapLIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.put(((Map.Entry) it.next()).getKey(), new Object() { // from class: X.0ieQ
            });
        }
        return new C1253450ic8(zLJ, iLIZJ, jLIZIZ, jLIZ, linkedHashMap);
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final <T> List<T> LIZLLL() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = (T) Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        ArrayList arrayList = new ArrayList();
        if (!zBooleanValue && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
            if (LivePreloadAdvanceExperiment.LIZ.compareAndSet(false, true)) {
                C1255380ifF c1255380ifFLJIIZILJ = iLiveOuterServiceLLLLLLIL.LJIIZILJ();
                if ((c1255380ifFLJIIZILJ instanceof InterfaceC1255000ied) && c1255380ifFLJIIZILJ != null) {
                    arrayList.add(c1255380ifFLJIIZILJ);
                }
            }
            iLiveOuterServiceLLLLLLIL.LLJJJJLIIL();
            arrayList.add(new InterfaceC1255000ied() { // from class: X.0ifE
                @Override // X.InterfaceC1255000ied
                public final String getId() {
                    return "DesktopIconLivePreloadTaskMatcher";
                }

                @Override // X.InterfaceC1255000ied
                public final AbstractC2276421Dwj<?> LIZ(InterfaceC1255020ief preloadContext) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                    C1EWD.LIZJ(4, "DesktopIconLivePreloadTaskMatcher", "getPreloadTask is called.");
                    if (PreloadScene.DEEPLINK_EXTERNAL == preloadContext.getScene()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        String strLIZIZ = preloadContext.LIZIZ();
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "land_tab", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "homepage_tablive", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) AppWidgetKey.DESKTOP_ICON_LIVE.getValue(), false, 2, (Object) null)) {
                            C1EWD.LIZJ(4, "DesktopIconLivePreloadTaskMatcher", "getPreloadTask is called. match the condition");
                            return new AbstractC2276421Dwj<LiveTabFeedChannelResponse>(preloadContext) { // from class: X.0aIr
                                @Override // X.AbstractC2276421Dwj
                                public final LiveTabFeedChannelResponse LIZLLL() {
                                    Bundle bundle;
                                    LiveOuterService.LLLLLLIL().LLIILZL();
                                    if (!C2329561G0p.LIZ.hasPluginInstalled()) {
                                        C1EWD.LIZJ(4, "DesktopIconLivePreloadTask", "DesktopIconLivePreloadTask execute is called, lite plugin is not loaded.");
                                    } else {
                                        Uri uri = Uri.parse(this.LIZ.LIZIZ());
                                        String queryParameter = uri.getQueryParameter("room_id");
                                        String str = "";
                                        if (queryParameter == null) {
                                            queryParameter = "";
                                        }
                                        String queryParameter2 = uri.getQueryParameter("desktop_app_red_badge_show_type");
                                        String queryParameter3 = uri.getQueryParameter("enter_method");
                                        String queryParameter4 = uri.getQueryParameter("insert_type");
                                        if (queryParameter4 != null) {
                                            str = queryParameter4;
                                        }
                                        if (((Boolean) DesktopIconLivePreloadFixConfig.LIZ.getValue()).booleanValue()) {
                                            if (Intrinsics.areEqual(queryParameter2, "booking")) {
                                                C932440aGN.LIZ = queryParameter;
                                                return null;
                                            }
                                        } else {
                                            if (queryParameter.length() > 0 && Intrinsics.areEqual(queryParameter2, "booking")) {
                                                bundle = new Bundle();
                                                bundle.putString("insert_room_id_str", queryParameter);
                                                bundle.putString("insert_type", str);
                                            } else {
                                                bundle = null;
                                            }
                                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                            HashMap map = new HashMap();
                                            if (queryParameter3 != null && queryParameter3.length() > 0) {
                                                map.put("enter_method", queryParameter3);
                                            }
                                            ILiveChannelService iLiveChannelServiceLIZIZ = LiveChannelServiceImpl.LIZIZ();
                                            if (iLiveChannelServiceLIZIZ != null) {
                                                iLiveChannelServiceLIZIZ.enterLiveChannel(applicationContext, map, AppWidgetKey.DESKTOP_ICON_LIVE.getValue(), bundle, true, false, LiveTabForceRefreshStyle.NO_OP);
                                                return null;
                                            }
                                        }
                                    }
                                    return null;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(preloadContext);
                                    Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                                }
                            };
                        }
                    }
                    return null;
                }
            });
        }
        InterfaceC1255000ied interfaceC1255000iedLJJ = C205139158s.LIZIZ.LJJ();
        if ((interfaceC1255000iedLJJ instanceof InterfaceC1255000ied) && interfaceC1255000iedLJJ != null) {
            arrayList.add(interfaceC1255000iedLJJ);
        }
        Object detailPreloadTaskMatcher = PerfServiceImpl.LIZ().getDetailPreloadTaskMatcher();
        if ((detailPreloadTaskMatcher instanceof InterfaceC1255000ied) && detailPreloadTaskMatcher != null) {
            arrayList.add(detailPreloadTaskMatcher);
        }
        Object objLJJIIJ = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIIJ();
        if ((objLJJIIJ instanceof InterfaceC1255000ied) && objLJJIIJ != null) {
            arrayList.add(objLJJIIJ);
        }
        arrayList.add(new InterfaceC1255000ied() { // from class: X.0ieN
            @Override // X.InterfaceC1255000ied
            public final String getId() {
                return "IC2WidgetPreloadTaskMatcher";
            }

            @Override // X.InterfaceC1255000ied
            public final AbstractC2276421Dwj<?> LIZ(final InterfaceC1255020ief preloadContext) {
                Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
                if (c1251120iYN != null && !c1251120iYN.LJ() && !c1251120iYN.LJFF() && !Intrinsics.areEqual(c1251120iYN.LIZ, C1251100iYL.LIZLLL)) {
                    return new AbstractC2276421Dwj<InterfaceC1255020ief>(preloadContext) { // from class: X.0ieU
                        @Override // X.AbstractC2276421Dwj
                        public final InterfaceC1255020ief LIZLLL() {
                            IC2LaunchInitService iC2LaunchInitServiceLIZLLL;
                            C1251120iYN c1251120iYN2 = C1251150iYQ.LIZLLL;
                            if (c1251120iYN2 != null) {
                                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2LaunchInitService.class, false);
                                if (serviceFromMap != null) {
                                    iC2LaunchInitServiceLIZLLL = (IC2LaunchInitService) serviceFromMap;
                                } else {
                                    iC2LaunchInitServiceLIZLLL = C2LaunchInitServiceImpl.LIZLLL();
                                }
                                iC2LaunchInitServiceLIZLLL.LIZ(c1251120iYN2);
                                return null;
                            }
                            return null;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(preloadContext);
                            Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                        }
                    };
                }
                return null;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof Object) && next != null) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1252720iax> LJIIJ() {
        IDouLiteShortcutService iDouLiteShortcutServiceLIZJ;
        IMicroAppService iMicroAppServiceLIZJ;
        IFollowRelationService iFollowRelationServiceLJJIJ;
        IMarketingUGProviderService iMarketingUGProviderServiceLIZJ;
        ICloseFriendsWidgetService iCloseFriendsWidgetServiceLIZIZ;
        IIMFriendsWidgetService iIMFriendsWidgetServiceLIZIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1252720iax() { // from class: X.0ftZ
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "CJBizLaunchModeInfoGetter";
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                if (C1254180idJ.LIZ.contains(launchedActivity.getClass().getName())) {
                    return new C1148920ftX("cjpay");
                }
                return null;
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDouLiteShortcutService.class, false);
        if (serviceFromMap != null) {
            iDouLiteShortcutServiceLIZJ = (IDouLiteShortcutService) serviceFromMap;
        } else {
            iDouLiteShortcutServiceLIZJ = DouLiteShortcutServiceDefaultImpl.LIZJ();
        }
        C1254850ieO c1254850ieOLIZIZ = iDouLiteShortcutServiceLIZJ.LIZIZ();
        if ((c1254850ieOLIZIZ instanceof InterfaceC1252720iax) && c1254850ieOLIZIZ != null) {
            arrayList.add(c1254850ieOLIZIZ);
        }
        InterfaceC1252720iax pushBizLaunchModeInfoGetter = PushService.createIPushApibyMonsterPlugin(false).getPushBizLaunchModeInfoGetter();
        if ((pushBizLaunchModeInfoGetter instanceof InterfaceC1252720iax) && pushBizLaunchModeInfoGetter != null) {
            arrayList.add(pushBizLaunchModeInfoGetter);
        }
        InterfaceC1252720iax deeplinkBizLaunchModeInfoGetter = DeepLinkServiceImpl.LIZ().getDeeplinkBizLaunchModeInfoGetter();
        if ((deeplinkBizLaunchModeInfoGetter instanceof InterfaceC1252720iax) && deeplinkBizLaunchModeInfoGetter != null) {
            arrayList.add(deeplinkBizLaunchModeInfoGetter);
        }
        OpenPlatformServiceImpl.LJJIII().LIZ();
        arrayList.add(new InterfaceC1252720iax() { // from class: X.0LIB
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "OpenPlatformBizLaunchModeInfoGetter";
            }

            public static C1148920ftX LJ(Activity activity) {
                String str;
                Share$Request share$Request;
                String name = activity.getClass().getName();
                Intent intent = activity.getIntent();
                if (Intrinsics.areEqual(name, "com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity") && intent != null) {
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    C0LFF c0lff = new C0LFF((FragmentActivity) activity, intent, null, 0L, false, 28);
                    if (c0lff.LJIILIIL() && (share$Request = c0lff.LJJIJ) != null && share$Request.shareToType == 1) {
                        str = "open_sharedaily";
                    } else {
                        str = "open_publish";
                    }
                } else {
                    str = "";
                }
                if (str.length() > 0) {
                    return new C1148920ftX(str);
                }
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                return LJ(launchedActivity);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            
                if (r1.equals("com.ss.android.ugc.aweme.openshare.ShareToContactsActivity") != false) goto L17;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC1252720iax
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1148920ftX LIZ(android.app.Activity r4, X.C1251120iYN r5, java.util.List r6) {
                /*
                    r3 = this;
                    java.lang.String r0 = "launchComponentList"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "launchInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "launchedActivity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r1 = r5.LIZIZ
                    java.lang.String r0 = r4.getPackageName()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r2 = 0
                    if (r0 == 0) goto L1d
                    return r2
                L1d:
                    java.lang.Class r0 = r4.getClass()
                    java.lang.String r1 = r0.getName()
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -1405176322: goto L5c;
                        case 396630886: goto L3a;
                        case 681144625: goto L53;
                        case 1747076447: goto L43;
                        case 1913379132: goto L2d;
                        default: goto L2c;
                    }
                L2c:
                    return r2
                L2d:
                    java.lang.String r0 = "com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L2c
                    X.0ftX r0 = LJ(r4)
                    return r0
                L3a:
                    java.lang.String r0 = "com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L4b
                    return r2
                L43:
                    java.lang.String r0 = "com.ss.android.ugc.aweme.openshare.ShareToContactsActivity"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L2c
                L4b:
                    X.0ftX r1 = new X.0ftX
                    java.lang.String r0 = "open_sharefriend"
                    r1.<init>(r0)
                    return r1
                L53:
                    java.lang.String r0 = "com.ss.android.ugc.aweme.openplatform.auth.activity.SchemaAuthorizedActivity"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L65
                    return r2
                L5c:
                    java.lang.String r0 = "com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L65
                    return r2
                L65:
                    X.0ftX r1 = new X.0ftX
                    java.lang.String r0 = "open_access"
                    r1.<init>(r0)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0LIB.LIZ(android.app.Activity, X.0iYN, java.util.List):X.0ftX");
            }
        });
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IMicroAppService.class, false);
        if (serviceFromMap2 != null) {
            iMicroAppServiceLIZJ = (IMicroAppService) serviceFromMap2;
        } else {
            iMicroAppServiceLIZJ = MicroAppServiceImpl.LIZJ();
        }
        C1119520f87 c1119520f87LIZIZ = iMicroAppServiceLIZJ.LIZIZ();
        if ((c1119520f87LIZIZ instanceof InterfaceC1252720iax) && c1119520f87LIZIZ != null) {
            arrayList.add(c1119520f87LIZIZ);
        }
        Object serviceFromMap3 = MonsterSingleTon.getServiceFromMap(IFollowRelationService.class, false);
        if (serviceFromMap3 != null) {
            iFollowRelationServiceLJJIJ = (IFollowRelationService) serviceFromMap3;
        } else {
            iFollowRelationServiceLJJIJ = FollowRelationServiceImpl.LJJIJ();
        }
        iFollowRelationServiceLJJIJ.LJIILJJIL().LIZ();
        arrayList.add(new InterfaceC1252720iax() { // from class: X.0f84
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "FollowUpdateWidgetBizLaunchModeInfoGetter";
            }

            public final boolean LJ(Activity activity) {
                if (Intrinsics.areEqual(activity.getClass().getName(), FollowUpdateWidgetSplashActivity.class.getName())) {
                    if (activity.getIntent().getStringExtra("launch_mode") == null) {
                        Uri data = activity.getIntent().getData();
                        if (data != null && data.getQueryParameter("launch_mode") != null) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                if (LJ(launchedActivity)) {
                    return new C1148920ftX("desktop_widget");
                }
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                if (LJ(launchedActivity)) {
                    return new C1148920ftX("desktop_widget");
                }
                return null;
            }
        });
        Object serviceFromMap4 = MonsterSingleTon.getServiceFromMap(IMarketingUGProviderService.class, false);
        if (serviceFromMap4 != null) {
            iMarketingUGProviderServiceLIZJ = (IMarketingUGProviderService) serviceFromMap4;
        } else {
            iMarketingUGProviderServiceLIZJ = MarketingUGProviderService.LIZJ();
        }
        iMarketingUGProviderServiceLIZJ.LIZIZ();
        arrayList.add(new InterfaceC1252720iax() { // from class: X.0f85
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "ShoppingWidgetBizLaunchModeInfoGetter";
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                String action;
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                if (Intrinsics.areEqual(launchInfo.LJII, ShoppingAppWidgetProvider.class.getName())) {
                    Intent intent = launchInfo.LJI;
                    if (intent != null) {
                        action = intent.getAction();
                    } else {
                        action = null;
                    }
                    if (Intrinsics.areEqual(action, "com.ss.android.ugc.aweme.marketing.impl.APPWIDGET_CLICK")) {
                        return new C1148920ftX("desktop_widget");
                    }
                }
                return null;
            }
        });
        Object serviceFromMap5 = MonsterSingleTon.getServiceFromMap(ICloseFriendsWidgetService.class, false);
        if (serviceFromMap5 != null) {
            iCloseFriendsWidgetServiceLIZIZ = (ICloseFriendsWidgetService) serviceFromMap5;
        } else {
            iCloseFriendsWidgetServiceLIZIZ = CloseFriendsWidgetServiceImpl.LIZIZ();
        }
        iCloseFriendsWidgetServiceLIZIZ.LIZ();
        arrayList.add(j2.LIZ);
        Object serviceFromMap6 = MonsterSingleTon.getServiceFromMap(IIMFriendsWidgetService.class, false);
        if (serviceFromMap6 != null) {
            iIMFriendsWidgetServiceLIZIZ = (IIMFriendsWidgetService) serviceFromMap6;
        } else {
            iIMFriendsWidgetServiceLIZIZ = IMFriendsWidgetServiceImpl.LIZIZ();
        }
        iIMFriendsWidgetServiceLIZIZ.LIZ();
        arrayList.add(e3.LIZ);
        InterfaceC1252720iax searchWidgetBizLaunchModeInfoGetter = DySearchWidgetServiceImpl.LIZ().getSearchWidgetBizLaunchModeInfoGetter();
        if ((searchWidgetBizLaunchModeInfoGetter instanceof InterfaceC1252720iax) && searchWidgetBizLaunchModeInfoGetter != null) {
            arrayList.add(searchWidgetBizLaunchModeInfoGetter);
        }
        CameraWidgetServiceImpl.LIZLLL().LIZ();
        arrayList.add(i2.LIZ);
        return arrayList;
    }
}
