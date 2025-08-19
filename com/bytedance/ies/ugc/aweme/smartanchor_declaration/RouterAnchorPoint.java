package com.bytedance.ies.ugc.aweme.smartanchor_declaration;

import X.C0FVR;
import X.C0VU7;
import X.C1013550cNC;
import X.C1027220cjF;
import X.C1079290e5E;
import X.C1189780gxR;
import X.C1236000i9z;
import X.C12V0;
import X.C1302430jt8;
import X.C1316040kF5;
import X.C1346310l1u;
import X.C1491760ooV;
import X.C1837710xoU;
import X.C19391710n2;
import X.C19471010zp;
import X.C19512111Fk;
import X.C1IUN;
import X.C2202621B2j;
import X.C2250601CwB;
import X.C2264311DdC;
import X.C2267061Dhd;
import X.C2397761Imx;
import X.C385001Uv;
import X.C550590Lbq;
import X.InterfaceC1239230iFC;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.RouteManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.common.CertRouterInterceptor;
import com.ss.android.ugc.aweme.app.router.RouterOpenService;
import com.ss.android.ugc.aweme.app.router.RouterOpenServiceDefaultImpl;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.quick.interceptor.FeedBottomArticleAnchorHalfScreenInterceptor;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.MiniAppRouter;
import com.ss.android.ugc.aweme.miniapp.MiniAppShortSchemaRouter;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppInterceptorService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppInterceptorServiceImpl;
import com.ss.android.ugc.aweme.mix.interceptor.MixVideoInterceptor;
import com.ss.android.ugc.aweme.mix.service.IMixDetailInterceptorService;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.playlet.service.IPlayletDetailInterceptorService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletVideoInterceptorService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.profile.craftsman.CraftsmanQrCodeServiceImpl;
import com.ss.android.ugc.aweme.poi.profile.craftsman.ICraftsmanQrCodeService;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.clonex.CloneXServiceImpl;
import com.ss.android.ugc.aweme.profile.clonex.ICloneXService;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.router.CommerceInterceptor;
import com.ss.android.ugc.aweme.router.PlayletDetailInterceptor;
import com.ss.android.ugc.aweme.router.PlayletVideoInterceptor;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.search.common.impl.ECSearchInterceptor;
import com.ss.android.ugc.aweme.search.common.impl.PhotoSearchInterceptor;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraServiceImp;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS2S5000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class RouterAnchorPoint implements InterfaceC1239230iFC {
    public static InterfaceC1239230iFC getPoint() {
        return new RouterAnchorPoint();
    }

    /* JADX WARN: Type inference failed for: r0v209, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1239230iFC
    public void run(Object obj) {
        IInterceptor iInterceptorLIZ;
        IInterceptor iInterceptorLIZ2;
        IInterceptor iInterceptorLIZ3;
        IInterceptor iInterceptorLIZ4;
        IMiniAppInterceptorService iMiniAppInterceptorServiceLIZ;
        IMiniAppInterceptorService iMiniAppInterceptorServiceLIZ2;
        ICloneXService iCloneXServiceLJIJJ;
        ICraftsmanQrCodeService iCraftsmanQrCodeServiceLIZIZ;
        ISocialCameraService iSocialCameraServiceLJFF;
        IInterceptor iInterceptorLIZLLL;
        SmartRouter.addInterceptor(new C1316040kF5());
        System.out.println("Config will add Business");
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0kFs
            public final ArrayList<String> a = CollectionsKt__CollectionsKt.arrayListOf("aweme://challenge/detail/:id", "aweme://music/detail/:id", "aweme://assmusic/category/:cid", "aweme://music/category/:mc_id", "aweme://user/profile/:uid", "aweme://user/profile/:uid/:room_id/:room_owner_id/:request_id/:user_type", "aweme://user/profile/:uid/:room_id/:room_owner_id/:request_id/:user_type/:enter_from", "aweme://aweme/detail/:id", "aweme://aweme/detaillist/:id", "aweme://tuwen/detail/:id", "aweme://aweme/zhima/:type", "aweme://poi/detail/:id", "aweme://stickers/detail/:id", "aweme://aweme/forward/:forward_id", "aweme://music_streaming/playlist_detail/:playlistId", "aweme://music_streaming/playlist_preview/:playlistId", "aweme://aweme/reedit/:id");
            public String b = "";

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "UrlPathParamsInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String strRelease;
                String strReplace$default = null;
                if (routeIntent != null) {
                    strRelease = routeIntent.getUrl();
                } else {
                    strRelease = null;
                }
                if (strRelease != null) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "//", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme:");
                        sb.append(strRelease);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    if (strRelease != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("snssdk");
                        sb2.append(AppContextManager.INSTANCE.getAppId());
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strRelease, StringBuilderCache.release(sb2), "aweme", false, 4, (Object) null);
                    }
                }
                Iterator<String> it = this.a.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    if (C022H.LIZJ(next, strReplace$default)) {
                        this.b = next;
                        return true;
                    }
                }
                this.b = "";
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String str;
                Set<String> queryParameterNames;
                String queryParameter;
                Uri uri;
                if (TextUtils.isEmpty(this.b)) {
                    return false;
                }
                String string = null;
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.b, new String[]{"/:"}, false, 0, 6, (Object) null);
                if (!(!listSplit$default.isEmpty())) {
                    str = "";
                } else {
                    str = (String) listSplit$default.get(0);
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                C1440650nU4 c1440650nU4 = new C1440650nU4(str);
                List<String> listLIZ = C022H.LIZ(this.b);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    string = uri.toString();
                }
                List<String> listLIZ2 = C022H.LIZ(string);
                int size = listLIZ.size();
                for (int i = 1; i < size; i++) {
                    if (i < size) {
                        String str2 = listLIZ.get(i);
                        String str3 = listLIZ2.get(i);
                        Intrinsics.checkNotNull(str2);
                        String strSubstring = str2.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        c1440650nU4.LIZLLL(strSubstring, str3);
                    }
                }
                if (routeIntent != null) {
                    Uri uri2 = routeIntent.getUri();
                    if (uri2 != null && (queryParameterNames = uri2.getQueryParameterNames()) != null) {
                        for (String str4 : queryParameterNames) {
                            if (!TextUtils.isEmpty(str4)) {
                                Uri uri3 = routeIntent.getUri();
                                if (uri3 != null) {
                                    queryParameter = uri3.getQueryParameter(str4);
                                } else {
                                    queryParameter = null;
                                }
                                c1440650nU4.LIZLLL(str4, queryParameter);
                            }
                        }
                    }
                    routeIntent.setUrl(c1440650nU4.LJ());
                }
                this.b = "";
                return false;
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixDetailInterceptorService.class, false);
        if (serviceFromMap != null) {
            iInterceptorLIZ = (IInterceptor) serviceFromMap;
        } else {
            iInterceptorLIZ = MixVideoInterceptor.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iInterceptorLIZ, "getService(...)");
        SmartRouter.addInterceptor(iInterceptorLIZ);
        PlayletServiceProvider.INSTANCE.getClass();
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IPlayletDetailInterceptorService.class, false);
        if (serviceFromMap2 != null) {
            iInterceptorLIZ2 = (IInterceptor) serviceFromMap2;
        } else {
            iInterceptorLIZ2 = PlayletDetailInterceptor.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iInterceptorLIZ2, "getService(...)");
        SmartRouter.addInterceptor(iInterceptorLIZ2);
        Object serviceFromMap3 = MonsterSingleTon.getServiceFromMap(IPlayletVideoInterceptorService.class, false);
        if (serviceFromMap3 != null) {
            iInterceptorLIZ3 = (IInterceptor) serviceFromMap3;
        } else {
            iInterceptorLIZ3 = PlayletVideoInterceptor.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iInterceptorLIZ3, "getService(...)");
        SmartRouter.addInterceptor(iInterceptorLIZ3);
        System.out.println("Cofig will add challenge");
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0VVI
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ChallengeUrlInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "aweme/challenge/detail", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Set<String> queryParameterNames;
                String queryParameter;
                Uri uri;
                Uri.Builder builderBuildUpon = Uri.parse("aweme://challenge/detail").buildUpon();
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    queryParameterNames = uri.getQueryParameterNames();
                } else {
                    queryParameterNames = null;
                }
                if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                    for (String str : queryParameterNames) {
                        Uri uri2 = routeIntent.getUri();
                        if (uri2 != null) {
                            queryParameter = uri2.getQueryParameter(str);
                        } else {
                            queryParameter = null;
                        }
                        builderBuildUpon.appendQueryParameter(str, queryParameter);
                    }
                }
                if (routeIntent != null) {
                    routeIntent.setUrl(builderBuildUpon.toString());
                }
                return false;
            }
        });
        System.out.println("Config will add Main");
        if (!RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt && (iInterceptorLIZLLL = RouteMonitor.LJJJJLL().LIZLLL()) != null) {
            SmartRouter.addInterceptor(iInterceptorLIZLLL);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        SmartRouter.addInterceptor(new C2250601CwB());
        SmartRouter.addInterceptor(PoiCreateInstanceImpl.LJJJJIZL().LJIJJLI());
        C1013550cNC c1013550cNCLJIJ = PoiCreateInstanceImpl.LJJJJIZL().LJIJ();
        if (c1013550cNCLJIJ != null) {
            SmartRouter.addInterceptor(c1013550cNCLJIJ);
        }
        PoiLiveServiceDelegate.LJIL().LJI();
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.1CwE
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                String path;
                Uri uri2;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                if (!Intrinsics.areEqual(host, "livelife") || (uri = routeIntent.getUri()) == null || (path = uri.getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/shelf", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Intent extra;
                if (context == null || routeIntent == null || routeIntent.getUri() == null || (extra = routeIntent.getExtra()) == null) {
                    return false;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String stringExtra = extra.getStringExtra("page_source");
                if (stringExtra != null) {
                    linkedHashMap.put("page_source", stringExtra);
                }
                String stringExtra2 = extra.getStringExtra("page_type");
                if (stringExtra2 != null) {
                    linkedHashMap.put("page_type", stringExtra2);
                }
                String stringExtra3 = extra.getStringExtra("selected_tab_id");
                if (stringExtra3 != null) {
                    linkedHashMap.put("selected_tab_id", stringExtra3);
                }
                String stringExtra4 = extra.getStringExtra("room_id");
                if (stringExtra4 != null) {
                    linkedHashMap.put("room_id", stringExtra4);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String stringExtra5 = extra.getStringExtra("from_position");
                if (stringExtra5 != null) {
                    linkedHashMap2.put("from_position", stringExtra5);
                }
                String stringExtra6 = extra.getStringExtra("coupon_ids");
                if (stringExtra6 != null) {
                    linkedHashMap2.put("coupon_ids", stringExtra6);
                }
                String stringExtra7 = extra.getStringExtra("extra_request_params");
                if (stringExtra7 != null) {
                    linkedHashMap2.put("extra_request_params", stringExtra7);
                }
                if (!linkedHashMap2.isEmpty()) {
                    linkedHashMap.put("params", linkedHashMap2);
                }
                EventBusWrapper.post(new C0JYV(linkedHashMap));
                return true;
            }
        });
        Object serviceFromMap4 = MonsterSingleTon.getServiceFromMap(RouterOpenService.class, false);
        if (serviceFromMap4 != null) {
            iInterceptorLIZ4 = (IInterceptor) serviceFromMap4;
        } else {
            iInterceptorLIZ4 = RouterOpenServiceDefaultImpl.LIZ();
        }
        SmartRouter.addInterceptor(iInterceptorLIZ4);
        SmartRouter.addInterceptor(new MiniAppRouter());
        SmartRouter.addInterceptor(new MiniAppShortSchemaRouter());
        Object serviceFromMap5 = MonsterSingleTon.getServiceFromMap(IMiniAppInterceptorService.class, false);
        if (serviceFromMap5 != null) {
            iMiniAppInterceptorServiceLIZ = (IMiniAppInterceptorService) serviceFromMap5;
        } else {
            iMiniAppInterceptorServiceLIZ = MiniAppInterceptorServiceImpl.LIZ();
        }
        IInterceptor landingPageInterceptor = iMiniAppInterceptorServiceLIZ.getLandingPageInterceptor();
        if (landingPageInterceptor != null) {
            SmartRouter.addInterceptor(landingPageInterceptor);
        }
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0drd
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ListenAwemeRouteInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                if (routeIntent == null || (uri = routeIntent.getUri()) == null) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append(uri.getPath());
                return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "listen/feed", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String simpleName;
                Intent extra;
                Intent extra2;
                if (routeIntent != null && (extra2 = routeIntent.getExtra()) != null) {
                    extra2.putExtra("timestamp", System.currentTimeMillis());
                }
                try {
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    int childCount = viewGroup.getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            break;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() != -1 && Intrinsics.areEqual(activity.getResources().getResourceEntryName(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId()), "navigationBarBackground")) {
                            int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                            if (height > 0 && C19843612dj.LIZIZ((Activity) context) && routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                                extra.putExtra("extra_navigation_bar_height", height);
                            }
                        } else {
                            i++;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.lis22", "ointrou", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                Activity previousActivity = ActivityStack.getPreviousActivity();
                if (previousActivity != null) {
                    simpleName = previousActivity.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                if (!Intrinsics.areEqual(simpleName, "ListenAwemeActivityV2") && !Intrinsics.areEqual(simpleName, "ListenAwemeListActivity")) {
                    return false;
                }
                return true;
            }
        });
        Object serviceFromMap6 = MonsterSingleTon.getServiceFromMap(IMiniAppInterceptorService.class, false);
        if (serviceFromMap6 != null) {
            iMiniAppInterceptorServiceLIZ2 = (IMiniAppInterceptorService) serviceFromMap6;
        } else {
            iMiniAppInterceptorServiceLIZ2 = MiniAppInterceptorServiceImpl.LIZ();
        }
        IInterceptor landingPageInterceptorV2 = iMiniAppInterceptorServiceLIZ2.getLandingPageInterceptorV2();
        if (landingPageInterceptorV2 != null) {
            SmartRouter.addInterceptor(landingPageInterceptorV2);
        }
        ToolsExternalBusinessServiceImpl.LJJJJZI().LIZ();
        ToolsDetailServiceImpl.LJJIJIIJI().LIZ();
        SmartRouter.addInterceptor(new C1346310l1u());
        SmartRouter.addInterceptor(new C2202621B2j());
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0l1x
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "VQEvaluationInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                return Intrinsics.areEqual(host, "videoQualityEvaluation");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                ILegacyService iLegacyServiceLegacyService;
                ILegacyRouterService iLegacyRouterServiceLegacyRouterService;
                IAVRouterIntentParser iAVRouterIntentParserProvideRouterIntentParser;
                if (context == null || routeIntent == null) {
                    return false;
                }
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iLegacyServiceLegacyService = orNull.legacyService()) != null && (iLegacyRouterServiceLegacyRouterService = iLegacyServiceLegacyService.legacyRouterService()) != null && (iAVRouterIntentParserProvideRouterIntentParser = iLegacyRouterServiceLegacyRouterService.provideRouterIntentParser()) != null) {
                    iAVRouterIntentParserProvideRouterIntentParser.parserToEdit(context, routeIntent);
                    return true;
                }
                return true;
            }
        });
        SmartRouter.addInterceptor(ComplianceServiceProvider.parentalService().provideParentalPlatformInterceptor());
        Iterator<T> it = C1027220cjF.LIZIZ().getShoppingInterceptor().iterator();
        while (it.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it.next());
        }
        SecurityServiceImpl.LJIIIIZZ().LIZLLL();
        C1236000i9z c1236000i9z = C1236000i9z.LIZ;
        SmartRouter.addInterceptor(C1236000i9z.LJ);
        SmartRouter.addInterceptor(C550590Lbq.LIZ.getRouterInterceptor());
        SmartRouter.addInterceptor(new CommerceInterceptor());
        SmartRouter.addInterceptor(new C0VU7());
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0Vdy
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                return Intrinsics.areEqual("rebind_phone", host);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r1
              0x0027: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:13:0x0025, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0033 A[PHI: r1
              0x0033: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String), (r1v3 java.lang.String) binds: [B:13:0x0025, B:15:0x002b, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r5, com.bytedance.router.RouteIntent r6) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.account.service.IBindService r3 = com.ss.android.ugc.aweme.account.AccountProxyService.bindService()
                    boolean r0 = r5 instanceof android.app.Activity
                    r2 = 0
                    if (r0 == 0) goto Ld
                    android.app.Activity r5 = (android.app.Activity) r5
                    if (r5 != 0) goto L13
                Ld:
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r5 = r0.getCurrentActivity()
                L13:
                    if (r6 == 0) goto L23
                    android.content.Intent r1 = r6.getExtra()
                    if (r1 == 0) goto L23
                    java.lang.String r0 = "enter_from"
                    java.lang.String r1 = r1.getStringExtra(r0)
                    if (r1 != 0) goto L27
                L23:
                    java.lang.String r1 = ""
                    if (r6 == 0) goto L33
                L27:
                    android.content.Intent r0 = r6.getExtra()
                    if (r0 == 0) goto L33
                    android.os.Bundle r0 = r0.getExtras()
                    if (r0 != 0) goto L38
                L33:
                    android.os.Bundle r0 = new android.os.Bundle
                    r0.<init>()
                L38:
                    X.0VMG r3 = (X.C0VMG) r3
                    r3.LJIIIZ(r5, r1, r0, r2)
                    r0 = 1
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C806710Vdy.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        });
        SmartRouter.addInterceptor(new CertRouterInterceptor());
        SmartRouter.addInterceptor(LargeFontModeService.LIZ().getRouterInterceptor());
        ServiceManager serviceManager = ServiceManager.get();
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0hhN
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "OlympicInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                return TextUtils.equals(StringBuilderCache.release(sb), "item_slide");
            }

            /* JADX WARN: Type inference failed for: r0v49, types: [T, kotlin.Unit] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) throws JSONException {
                Uri uri;
                String queryParameter;
                String queryParameter2;
                String queryParameter3;
                String queryParameter4;
                boolean booleanQueryParameter;
                String queryParameter5;
                String queryParameter6;
                String queryParameter7;
                Uri uri2;
                String string;
                String queryParameter8;
                String queryParameter9;
                String queryParameter10;
                String queryParameter11;
                if (context != null) {
                    HashMap map = new HashMap();
                    if (routeIntent != null) {
                        uri = routeIntent.getUri();
                    } else {
                        uri = null;
                    }
                    if (uri != null) {
                        queryParameter = uri.getQueryParameter("item_list");
                    } else {
                        queryParameter = null;
                    }
                    if (!C1146530fpg.LIZIZ(queryParameter)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        if (uri != null) {
                            queryParameter11 = uri.getQueryParameter("item_list");
                        } else {
                            queryParameter11 = null;
                        }
                        sb.append(queryParameter11);
                        sb.append(']');
                        map.put("item_list", StringBuilderCache.release(sb));
                    }
                    String str = "";
                    if (uri == null || (queryParameter2 = uri.getQueryParameter("url")) == null) {
                        queryParameter2 = "";
                    }
                    map.put("url", queryParameter2);
                    if (uri != null && (queryParameter10 = uri.getQueryParameter("offset")) != null) {
                        str = queryParameter10;
                    }
                    map.put("offset", str);
                    Bundle bundle = new Bundle();
                    if (uri != null) {
                        queryParameter3 = uri.getQueryParameter("force_deep_reel_bar");
                    } else {
                        queryParameter3 = null;
                    }
                    bundle.putBoolean("force_deep_reel_bar", Intrinsics.areEqual(queryParameter3, ProfileManager.VERSION));
                    if (uri != null) {
                        queryParameter4 = uri.getQueryParameter("item_id");
                    } else {
                        queryParameter4 = null;
                    }
                    bundle.putString("id", queryParameter4);
                    if (uri != null) {
                        booleanQueryParameter = uri.getBooleanQueryParameter("need_scroll", true);
                    } else {
                        booleanQueryParameter = true;
                    }
                    bundle.putBoolean("need_scroll", booleanQueryParameter);
                    String str2 = "from_olympic";
                    bundle.putString("video_from", "from_olympic");
                    if (uri != null) {
                        queryParameter5 = uri.getQueryParameter("feed_param_log_extra");
                    } else {
                        queryParameter5 = null;
                    }
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult = callScope2.getCallResult();
                        if (uri != null && (queryParameter9 = uri.getQueryParameter("refer")) != null) {
                            str2 = queryParameter9;
                        }
                        bundle.putString("refer", str2);
                        bundle.putString("feed_param_log_extra", queryParameter5);
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    if (JxVideoHolderLeftAdapterExp.LIZIZ()) {
                        if (uri != null) {
                            queryParameter8 = uri.getQueryParameter("gd_label");
                        } else {
                            queryParameter8 = null;
                        }
                        bundle.putString("gd_label", queryParameter8);
                    }
                    if (uri != null) {
                        queryParameter6 = uri.getQueryParameter("bottom_bar_lynx_url");
                    } else {
                        queryParameter6 = null;
                    }
                    bundle.putString("bottom_bar_lynx_url", queryParameter6);
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        try {
                            String strOptString = new JSONObject(queryParameter5).optString("enter_from");
                            if (!TextUtils.isEmpty(strOptString)) {
                                bundle.putString("enter_from", strOptString);
                                bundle.putString("refer", strOptString);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.oly2.oly3", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
                    if (uri != null) {
                        queryParameter7 = uri.getQueryParameter("log_extra");
                    } else {
                        queryParameter7 = null;
                    }
                    JSONObject jsonObject = c1192580h1x.jsonObject(queryParameter7);
                    Iterator<String> itKeys = jsonObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj2 = jsonObject.get(next);
                        if (obj2 instanceof String) {
                            bundle.putString(next, (String) obj2);
                        } else if (obj2 instanceof Integer) {
                            bundle.putInt(next, ((Number) obj2).intValue());
                        } else if (obj2 instanceof Double) {
                            bundle.putDouble(next, ((Number) obj2).doubleValue());
                        } else if (obj2 instanceof Float) {
                            bundle.putFloat(next, ((Number) obj2).floatValue());
                        } else if (obj2 instanceof Long) {
                            bundle.putLong(next, ((Number) obj2).longValue());
                        } else {
                            if (obj2 != null) {
                                string = obj2.toString();
                            } else {
                                string = null;
                            }
                            bundle.putString(next, string);
                        }
                    }
                    bundle.putSerializable("feed_param_extra", map);
                    if (routeIntent != null && (uri2 = routeIntent.getUri()) != null && uri2.getQueryParameter("ug_jx_data_feature") != null) {
                        MLVideoChannelImpl.LJJIL().LJIILIIL(context, routeIntent, bundle);
                        return true;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.open();
                    return true;
                }
                return false;
            }
        });
        SmartRouter.addInterceptor(ComplianceServiceProvider.parentalService().provideChatSetInterceptor());
        SmartRouter.addInterceptor(((ILiveOuterService) serviceManager.getService(ILiveOuterService.class)).LLLIZZ());
        SmartRouter.addInterceptor(((ILiveOuterService) serviceManager.getService(ILiveOuterService.class)).LLLII());
        SmartRouter.addInterceptor(((IFeedLiveShareService) serviceManager.getService(IFeedLiveShareService.class)).LIZLLL().LJIJI());
        C1837710xoU c1837710xoULJJIIJ = ((IXrtcProxyService) serviceManager.getService(IXrtcProxyService.class)).LJJIIJ();
        if (c1837710xoULJJIIJ != null) {
            SmartRouter.addInterceptor(c1837710xoULJJIIJ);
        }
        C2267061Dhd c2267061DhdLJJJJ = ((ILiveOuterService) serviceManager.getService(ILiveOuterService.class)).LJJJJ();
        if (c2267061DhdLJJJJ != null) {
            SmartRouter.addInterceptor(c2267061DhdLJJJJ);
        }
        C1302430jt8 c1302430jt8LJJIIZI = ((IXrtcProxyService) serviceManager.getService(IXrtcProxyService.class)).LJJIIZI();
        if (c1302430jt8LJJIIZI != null) {
            SmartRouter.addInterceptor(c1302430jt8LJJIIZI);
        }
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0jtE
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "AdditionalActionInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                return false;
            }
        });
        if (((ILiveOuterService) serviceManager.getService(ILiveOuterService.class)).LLLIIIIL() != null) {
            SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0Vyp
                @Override // com.bytedance.router.interceptor.IInterceptor
                public final String getName() {
                    return "LiveAppointmentInterceptor";
                }

                @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
                public final /* synthetic */ int getPriority() {
                    return IInterceptor.CC.$default$getPriority(this);
                }

                @Override // com.bytedance.router.interceptor.IInterceptor
                public final boolean matchInterceptRules(RouteIntent routeIntent) {
                    String host;
                    if (routeIntent != null) {
                        host = routeIntent.getHost();
                    } else {
                        host = null;
                    }
                    return Intrinsics.areEqual("webcast_live_appointment", host);
                }

                @Override // com.bytedance.router.interceptor.IInterceptor
                public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                    Activity currentActivity;
                    Uri uri;
                    if (LiveHostOuterService.LJ().LJJLIIIJJI(context)) {
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        currentActivity = ActivityStack.getPreviousActivity((Activity) context);
                    } else {
                        currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    }
                    if (currentActivity != null) {
                        C818810VxU c818810VxULLLIIIIL = LiveOuterService.LLLLLLIL().LLLIIIIL();
                        if (routeIntent != null) {
                            uri = routeIntent.getUri();
                        } else {
                            uri = null;
                        }
                        c818810VxULLLIIIIL.LIZ(currentActivity, uri);
                        return true;
                    }
                    return true;
                }
            });
        }
        Iterator<T> it2 = NearbyServiceImpl.LIZIZ().LJJJLL().iterator();
        while (it2.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it2.next());
        }
        C1IUN.LIZJ.LLZLLIL();
        for (Object obj2 : C19391710n2.LIZIZ.getRouteInterceptors()) {
            if (obj2 instanceof IInterceptor) {
                SmartRouter.addInterceptor((IInterceptor) obj2);
            }
        }
        Iterator<T> it3 = RelationService.INSTANCE.getRouteInterceptors().iterator();
        while (it3.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it3.next());
        }
        Iterator<T> it4 = RelationService.INSTANCE.f2fService().LIZJ().iterator();
        while (it4.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it4.next());
        }
        for (Object obj3 : QrCodeImpl.LJIIJJI().LJIIIIZZ()) {
            if (obj3 instanceof IInterceptor) {
                SmartRouter.addInterceptor((IInterceptor) obj3);
            }
        }
        Iterator<T> it5 = C2397761Imx.LIZIZ.getRouterInterceptors().iterator();
        while (it5.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it5.next());
        }
        Iterator<T> it6 = C1079290e5E.LIZIZ.getRouteInterceptors().iterator();
        while (it6.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it6.next());
        }
        SmartRouter.addInterceptor(SchoolService.INSTANCE.LJIIJ());
        C12V0.LIZIZ.addUpdateCheckInterceptor();
        Object serviceFromMap7 = MonsterSingleTon.getServiceFromMap(ICloneXService.class, false);
        if (serviceFromMap7 != null) {
            iCloneXServiceLJIJJ = (ICloneXService) serviceFromMap7;
        } else {
            iCloneXServiceLJIJJ = CloneXServiceImpl.LJIJJ();
        }
        SmartRouter.addInterceptor(iCloneXServiceLJIJJ.LJII());
        Object serviceFromMap8 = MonsterSingleTon.getServiceFromMap(ICraftsmanQrCodeService.class, false);
        if (serviceFromMap8 != null) {
            iCraftsmanQrCodeServiceLIZIZ = (ICraftsmanQrCodeService) serviceFromMap8;
        } else {
            iCraftsmanQrCodeServiceLIZIZ = CraftsmanQrCodeServiceImpl.LIZIZ();
        }
        SmartRouter.addInterceptor(iCraftsmanQrCodeServiceLIZIZ.LIZ());
        C1189780gxR.LIZJ.LIZIZ.getClass();
        SmartRouter.addInterceptor(new ECSearchInterceptor());
        SmartRouter.addInterceptor(new PhotoSearchInterceptor());
        SmartRouter.addInterceptor(new FeedBottomArticleAnchorHalfScreenInterceptor());
        MomentService momentService = MomentService.INSTANCE;
        SmartRouter.addInterceptor(momentService.LJJIIZI());
        Iterator<T> it7 = momentService.LJI().iterator();
        while (it7.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it7.next());
        }
        List<IInterceptor> listLIZLLL = C0FVR.LIZIZ.LIZLLL();
        if (listLIZLLL != null) {
            Iterator<T> it8 = listLIZLLL.iterator();
            while (it8.hasNext()) {
                SmartRouter.addInterceptor((IInterceptor) it8.next());
            }
        }
        SmartRouter.addInterceptor(((IProfileService) serviceManager.getService(IProfileService.class)).getProfileUserActivityPreloadInterceptor());
        SmartRouter.addInterceptor(((IProfileService) serviceManager.getService(IProfileService.class)).getProfileSchemaInterceptor());
        Iterator<T> it9 = C2264311DdC.LIZIZ.LJFF().iterator();
        while (it9.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it9.next());
        }
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0VYh
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "CommonSettingInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                String path = null;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, "setting")) {
                    Uri uri2 = routeIntent.getUri();
                    if (uri2 != null) {
                        path = uri2.getPath();
                    }
                    if (Intrinsics.areEqual(path, "/common")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                boolean zIsLogin = AccountProxyService.userService().isLogin();
                if (!zIsLogin) {
                    AccountProxyService.showLogin(context, "schema", "schema_open_common_setting_page");
                }
                return !zIsLogin;
            }
        });
        SmartRouter.addInterceptor(C19512111Fk.LIZIZ.getCardEntryRouterInterceptor());
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_anniex_interceptor", "com/ss/android/ugc/aweme/router/AnnieXInterceptorExperiment", "ExpGroup2", true)) {
            SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0g0D
                @Override // com.bytedance.router.interceptor.IInterceptor
                public final /* synthetic */ String getName() {
                    return getClass().getName();
                }

                @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
                public final /* synthetic */ int getPriority() {
                    return IInterceptor.CC.$default$getPriority(this);
                }

                @Override // com.bytedance.router.interceptor.IInterceptor
                public final boolean matchInterceptRules(RouteIntent routeIntent) {
                    Uri uri;
                    if (routeIntent == null || (uri = routeIntent.getUri()) == null || ((!Intrinsics.areEqual(uri.getAuthority(), "webview") && !Intrinsics.areEqual(uri.getAuthority(), "webview_page") && !Intrinsics.areEqual(uri.getAuthority(), "webview_popup") && !Intrinsics.areEqual(uri.getAuthority(), "lynxview") && !Intrinsics.areEqual(uri.getAuthority(), "lynxview_page") && !Intrinsics.areEqual(uri.getAuthority(), "lynxview_popup")) || !Intrinsics.areEqual(uri.getQueryParameter("mix_container_type"), "anniex"))) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.router.interceptor.IInterceptor
                public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                    Uri uri;
                    if (context != null) {
                        IBulletService iBulletService = (IBulletService) ServiceManager.get().getServiceForReal(IBulletService.class);
                        if (routeIntent != null) {
                            uri = routeIntent.getUri();
                        } else {
                            uri = null;
                        }
                        iBulletService.open(context, String.valueOf(uri));
                        return true;
                    }
                    return false;
                }
            });
        }
        Iterator<T> it10 = CJApiServiceImpl.LJIIJ().LJI().iterator();
        while (it10.hasNext()) {
            SmartRouter.addInterceptor((IInterceptor) it10.next());
        }
        SmartRouter.addInterceptor(C19471010zp.LIZIZ.LJIILL());
        Object serviceFromMap9 = MonsterSingleTon.getServiceFromMap(ISocialCameraService.class, false);
        if (serviceFromMap9 != null) {
            iSocialCameraServiceLJFF = (ISocialCameraService) serviceFromMap9;
        } else {
            iSocialCameraServiceLJFF = SocialCameraServiceImp.LJFF();
        }
        iSocialCameraServiceLJFF.LIZLLL().LIZ();
        XBridge.INSTANCE.registerIDLMethod(C1491760ooV.class, XBridgePlatformType.ALL, "DEFAULT");
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0L3S
            public static final List<String> a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"use_superstar", "use_cny"});

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "CommerceRecordRouterInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String queryParameter = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                if (!StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "dynamicRecord/record", false, 2, null)) {
                    return false;
                }
                List<String> list = a;
                if (routeIntent != null && (queryParameter = Uri.parse(routeIntent.getUrl()).getQueryParameter("type")) == null) {
                    queryParameter = "";
                }
                if (!CollectionsKt___CollectionsKt.contains(list, queryParameter)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Context applicationContext;
                if (routeIntent == null || !C535000Krn.LIZ(routeIntent, false)) {
                    return true;
                }
                if (context instanceof Activity) {
                    Intent intent = new Intent(context, (Class<?>) DynamicRecordPermissionActivity.class);
                    LIZ(intent, routeIntent);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
                    return true;
                }
                if (context == null) {
                    applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
                } else {
                    applicationContext = context;
                }
                Intent intent2 = new Intent(context, (Class<?>) DynamicRecordPermissionActivity.class);
                LIZ(intent2, routeIntent);
                intent2.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent2);
                return true;
            }

            public final void LIZ(Intent intent, RouteIntent routeIntent) {
                String stringExtra;
                ICommerceChallengeService iCommerceChallengeServiceLJJ;
                Uri uri;
                int iIntValue;
                Integer intOrNull;
                intent.putExtra("extra_is_dynamic_record", true);
                intent.putExtra("dynamic_record_scene", 0);
                String queryParameter = Uri.parse(routeIntent.getUrl()).getQueryParameter("type");
                String str = "";
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (!Intrinsics.areEqual(queryParameter, "use_challenge")) {
                    queryParameter = null;
                }
                if (queryParameter != null) {
                    intent.putExtra("publish_page_disable", 1);
                }
                String url = routeIntent.getUrl();
                if (url != null && (uri = Uri.parse(url)) != null) {
                    String queryParameter2 = uri.getQueryParameter("is_commerce");
                    if (queryParameter2 != null) {
                        intent.putExtra("is_commerce", queryParameter2);
                    }
                    String queryParameter3 = uri.getQueryParameter("challenge_id");
                    if (queryParameter3 != null) {
                        intent.putExtra("challenge_id", queryParameter3);
                    }
                    String queryParameter4 = uri.getQueryParameter("uid");
                    if (queryParameter4 != null) {
                        intent.putExtra("uid", StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4));
                    }
                    String queryParameter5 = uri.getQueryParameter("nickname");
                    if (queryParameter5 != null) {
                        intent.putExtra("nickname", queryParameter5);
                    }
                    String queryParameter6 = uri.getQueryParameter("display_hashtag_sticker");
                    if (queryParameter6 != null) {
                        intent.putExtra("display_hashtag_sticker", StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter6));
                    }
                    String queryParameter7 = uri.getQueryParameter("dynamic_recorder_lynx_channel");
                    if (queryParameter7 != null) {
                        intent.putExtra("dynamic_recorder_lynx_channel", queryParameter7);
                    }
                    String queryParameter8 = uri.getQueryParameter("dynamic_activity_id");
                    if (queryParameter8 != null) {
                        intent.putExtra("dynamic_activity_id", queryParameter8);
                    }
                    String queryParameter9 = uri.getQueryParameter("shoot_way");
                    if (queryParameter9 != null) {
                        intent.putExtra("shoot_way", queryParameter9);
                    }
                    String queryParameter10 = uri.getQueryParameter("enter_from");
                    if (queryParameter10 != null) {
                        intent.putExtra("enter_from", queryParameter10);
                    }
                    String queryParameter11 = uri.getQueryParameter("dynamic_animate_enable");
                    if (queryParameter11 != null) {
                        intent.putExtra("dynamic_animate_enable", StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter11));
                    }
                    String queryParameter12 = uri.getQueryParameter("dynamic_challenge_names");
                    if (queryParameter12 != null) {
                        intent.putExtra("dynamic_challenge_names", queryParameter12);
                    }
                    String queryParameter13 = uri.getQueryParameter("dynamic_record_schema");
                    if (queryParameter13 != null) {
                        intent.putExtra("dynamic_record_schema", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("activity_video_type");
                    if (queryParameter14 != null) {
                        intent.putExtra("activity_video_type", StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter14));
                    }
                    String queryParameter15 = uri.getQueryParameter("activity_extra_json");
                    if (queryParameter15 != null) {
                        intent.putExtra("activity_extra_json", queryParameter15);
                    }
                    String queryParameter16 = uri.getQueryParameter("activity_video_type");
                    if (queryParameter16 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter16)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    String queryParameter17 = uri.getQueryParameter("activity_extra_json");
                    if (queryParameter17 != null) {
                        str = queryParameter17;
                    }
                    if (iIntValue > 0 && str.length() > 0) {
                        intent.putExtra("publish_page_disable", 1);
                    }
                }
                if (TextUtils.equals(ProfileManager.VERSION, intent.getStringExtra("is_commerce")) && (stringExtra = intent.getStringExtra("challenge_id")) != null && (iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ()) != null) {
                    iCommerceChallengeServiceLJJ.LJIL(stringExtra);
                }
            }
        });
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0L0G
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ECommerceRecordRouterInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                boolean zAreEqual;
                Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
                StringBuilder sb = StringBuilderCache.get();
                Uri uri = routeIntent.getUri();
                if (uri != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                Uri uri2 = routeIntent.getUri();
                if (uri2 != null) {
                    path = uri2.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "dynamicRecord/record", false, 2, null);
                String url = routeIntent.getUrl();
                if (url != null) {
                    zAreEqual = Intrinsics.areEqual(Uri.parse(url).getQueryParameter("type"), "use_effectbeauty");
                } else {
                    zAreEqual = true;
                }
                if (!zStartsWith$default || !zAreEqual) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
                if (!C535000Krn.LIZ(routeIntent, false)) {
                    return true;
                }
                if (context instanceof Activity) {
                    Intent intent = new Intent(context, (Class<?>) DynamicRecordPermissionActivity.class);
                    intent.putExtra("dynamic_record_scene", 1);
                    intent.putExtra("dynamic_recorder_lynx_channel", Uri.parse(routeIntent.getUrl()).getQueryParameter("dynamic_recorder_lynx_channel"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
                    return true;
                }
                if (context == null) {
                    context = C2268221DjV.LIZIZ().getApplicationContext();
                }
                Intent intent2 = new Intent(context, (Class<?>) DynamicRecordPermissionActivity.class);
                intent2.putExtra("dynamic_record_scene", 1);
                intent2.putExtra("dynamic_recorder_lynx_channel", Uri.parse(routeIntent.getUrl()).getQueryParameter("dynamic_recorder_lynx_channel"));
                intent2.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                return true;
            }
        });
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0L3R
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "DynamicRecordRouterInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "dynamic/record", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Context applicationContext;
                if (routeIntent != null) {
                    boolean zLIZ = C535000Krn.LIZ(routeIntent, true);
                    Uri uri = Uri.parse(routeIntent.getUrl());
                    String queryParameter = uri.getQueryParameter("dynamic_activity_id");
                    String queryParameter2 = uri.getQueryParameter("shoot_way");
                    String queryParameter3 = uri.getQueryParameter("enter_from");
                    String queryParameter4 = uri.getQueryParameter("poi_id");
                    String queryParameter5 = uri.getQueryParameter("activity_anchor_itemid");
                    if (zLIZ) {
                        CreativeMonitorExperiment.LJII("ic_parse_schema", new ALambdaS2S5000000_12(queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5, 2));
                        if (context instanceof Activity) {
                            Intent intent = new Intent(context, (Class<?>) DynamicRecordPermissionActivity.class);
                            LIZ(intent, routeIntent);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
                        } else {
                            if (context == null) {
                                applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
                            } else {
                                applicationContext = context;
                            }
                            Intent intent2 = new Intent(context, (Class<?>) DynamicRecordPermissionActivity.class);
                            LIZ(intent2, routeIntent);
                            intent2.addFlags(268435456);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent2);
                            return true;
                        }
                    } else {
                        CreativeMonitorExperiment.LJII("ic_check_version_failed", new ALambdaS2S5000000_12(queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5, 3));
                        return true;
                    }
                }
                return true;
            }

            public final void LIZ(Intent intent, RouteIntent routeIntent) {
                String stringExtra;
                ICommerceChallengeService iCommerceChallengeServiceLJJ;
                Uri uri;
                int iIntValue;
                int iIntValue2;
                Integer intOrNull;
                intent.putExtra("extra_is_dynamic_record", true);
                intent.putExtra("dynamic_record_scene", 2);
                String url = routeIntent.getUrl();
                if (url != null && (uri = Uri.parse(url)) != null) {
                    String queryParameter = uri.getQueryParameter("schema_mode_id");
                    if (queryParameter != null) {
                        intent.putExtra("schema_mode_id", queryParameter);
                    }
                    String queryParameter2 = uri.getQueryParameter("is_commerce");
                    if (queryParameter2 != null) {
                        intent.putExtra("is_commerce", queryParameter2);
                    }
                    String queryParameter3 = uri.getQueryParameter("challenge_id");
                    if (queryParameter3 != null) {
                        intent.putExtra("challenge_id", queryParameter3);
                    }
                    String queryParameter4 = uri.getQueryParameter("dynamic_activity_id");
                    if (queryParameter4 != null) {
                        intent.putExtra("dynamic_activity_id", queryParameter4);
                    }
                    String queryParameter5 = uri.getQueryParameter("shoot_way");
                    String str = "dynamic_record";
                    if (queryParameter5 == null) {
                        queryParameter5 = "dynamic_record";
                    }
                    intent.putExtra("shoot_way", queryParameter5);
                    String queryParameter6 = uri.getQueryParameter("enter_from");
                    if (queryParameter6 != null) {
                        str = queryParameter6;
                    }
                    intent.putExtra("enter_from", str);
                    String queryParameter7 = uri.getQueryParameter("dynamic_record_schema");
                    if (queryParameter7 != null) {
                        intent.putExtra("dynamic_record_schema", queryParameter7);
                    }
                    String queryParameter8 = uri.getQueryParameter("activity_video_type");
                    if (queryParameter8 != null) {
                        intent.putExtra("activity_video_type", StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter8));
                    }
                    String queryParameter9 = uri.getQueryParameter("activity_extra_json");
                    if (queryParameter9 != null) {
                        intent.putExtra("activity_extra_json", queryParameter9);
                    }
                    String queryParameter10 = uri.getQueryParameter("activity_video_type");
                    if (queryParameter10 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter10)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    String queryParameter11 = uri.getQueryParameter("activity_extra_json");
                    if (queryParameter11 == null) {
                        queryParameter11 = "";
                    }
                    if (iIntValue > 0 && queryParameter11.length() > 0) {
                        intent.putExtra("publish_page_disable", 1);
                    }
                    String queryParameter12 = uri.getQueryParameter("dynamic_camera_type");
                    if (queryParameter12 != null) {
                        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter12);
                        if (intOrNull2 != null) {
                            iIntValue2 = intOrNull2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        intent.putExtra("dynamic_camera_type", iIntValue2);
                        Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter12);
                        if (intOrNull3 != null && intOrNull3.intValue() == 1) {
                            intent.putExtra("dynamic_record_scene", 3);
                            intent.putExtra("extra_is_dynamic_record", false);
                        }
                    }
                    intent.putExtra("dynamic_router_schema", uri.toString());
                    String queryParameter13 = uri.getQueryParameter("poi_id");
                    if (queryParameter13 != null) {
                        intent.putExtra("poi_id", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("poi_name");
                    if (queryParameter14 != null) {
                        intent.putExtra("poi_name", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("hashtags");
                    if (queryParameter15 != null && (true ^ StringsKt__StringsKt.isBlank(queryParameter15))) {
                        intent.putStringArrayListExtra("hashtags", C567970M9g.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) queryParameter15, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null))));
                    }
                    String queryParameter16 = uri.getQueryParameter("activity_anchor_itemid");
                    if (queryParameter16 != null) {
                        intent.putExtra("activity_anchor_itemid", queryParameter16);
                    }
                }
                if (TextUtils.equals(ProfileManager.VERSION, intent.getStringExtra("is_commerce")) && (stringExtra = intent.getStringExtra("challenge_id")) != null && (iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ()) != null) {
                    iCommerceChallengeServiceLJJ.LJIL(stringExtra);
                }
            }
        });
    }
}
