package com.bytedance.router.mapping;

import X.C1270370j3Q;
import X.C1270760j43;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.CGLynxPageRouter;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.CloudGameRouter;
import com.bytedance.android.gamecp_business_impl.service.router.RouterSchemeRouter;
import com.bytedance.android.gamecp_business_impl.service.router.TeamPlayOpenGameRouter;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideLaunchInterceptor;
import com.bytedance.ies.ugc.aweme.interest.album.InterestAlbumActivity;
import com.bytedance.ies.ugc.aweme.learning.utils.interceptor.BookVideoDetailInterceptor;
import com.bytedance.locallife.aweme.groupon.guesslike.router.ChannelConfig;
import com.bytedance.locallife.aweme.groupon.guesslike.router.GuessLikeJoinUpSetting;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.IInterceptorInitializer;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.util.Util;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DspOfflineEvaluationAB;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.common.CertRouterInterceptor;
import com.ss.android.ugc.aweme.app.interceptor.ToastInterceptor;
import com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventInterceptor;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.NearbyUgcDetailActivity;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailBizType;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailFeedParam;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension.NearbyUgcDetailDataExtension;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension.NearbyUgcDetailMobExtension;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension.NearbyUgcDetailUIExtension;
import com.ss.android.ugc.aweme.commerce.sdk.ab.MallSaasPreloadAB;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.settings.AggrSettings;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.ab.AIGuideLynxFullPageExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.ab.ECAIGuideABExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ECAIGuideLibra;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.TransferInterceptorConfig;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.intercepter.MarkDialogFragmentInterceptor;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.extensions.hybrid.DetailHybridExtensionInterceptor;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.ultra.router.UltraDetailRouterInterceptor;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hamlet.impl.router.HamletWorldRouter;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentInterceptor;
import com.ss.android.ugc.aweme.hotspot.intent.HotSpotDetailActivityInterceptor;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteInterceptor;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.ParamsInterceptor;
import com.ss.android.ugc.aweme.im.sdk.routes.CallSystemPhoneRoute;
import com.ss.android.ugc.aweme.im.sdk.routes.ChatProfileGotoRoute;
import com.ss.android.ugc.aweme.interceptor.RelatedVideoInterceptor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.notification.UrgeRouteInterceptor;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.plugin.xground.ground.XGroundLoadingAction;
import com.ss.android.ugc.aweme.poi.router.deeplink.PoiGoodsAnchorDeeplinkRoute;
import com.ss.android.ugc.aweme.promotion.campaign.router.CallSystemNotificationSettingRoute;
import com.ss.android.ugc.aweme.promotion.campaign.router.SnackBarRoute;
import com.ss.android.ugc.aweme.promotion.campaign.router.SocialCampaignRouteInterceptor;
import com.ss.android.ugc.aweme.searcharticle.detail.interceptor.ArticleJumpInterceptor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class SmartRouterInterceptor implements IInterceptorInitializer {
    @Override // com.bytedance.router.IInterceptorInitializer
    public void initAssignInterceptors(Map<String, IInterceptor> map) {
        map.put("SettingPageRefactorInterceptor", new IInterceptor() { // from class: X.0cuf
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "SettingPageRefactorSmartRouteIntercept";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            public static boolean LIZ(RouteIntent routeIntent) {
                if (routeIntent != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(routeIntent.getHost());
                    sb.append(routeIntent.getPath());
                    if (Intrinsics.areEqual(StringBuilderCache.release(sb), "setting/pip")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                if (!LIZ(routeIntent)) {
                    if (routeIntent != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(routeIntent.getHost());
                        sb.append(routeIntent.getPath());
                        if (!Intrinsics.areEqual(StringBuilderCache.release(sb), "setting/common") || !Intrinsics.areEqual(routeIntent.getExtra().getStringExtra("highlight_id"), "mute_open_douyin")) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                if (context == null || routeIntent == null || !matchInterceptRules(routeIntent)) {
                    return false;
                }
                String stringExtra = routeIntent.getExtra().getStringExtra("highlight_id");
                if (LIZ(routeIntent)) {
                    stringExtra = "pip";
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//setting/player_manager");
                smartRouteBuildRoute.withParam("highlight_id", stringExtra);
                smartRouteBuildRoute.open();
                return true;
            }
        });
        map.put("cert", new CertRouterInterceptor());
        map.put("create_playlist", new IInterceptor() { // from class: X.1Afg
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "MusicPlaylistCreateInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0023 A[PHI: r8
              0x0023: PHI (r8v6 java.lang.String) = (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:16:0x0021, B:14:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0031 A[PHI: r8
              0x0031: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String), (r8v6 java.lang.String) binds: [B:16:0x0021, B:18:0x0027, B:20:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0034 A[PHI: r8 r9
              0x0034: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:22:0x0032, B:20:0x002f] A[DONT_GENERATE, DONT_INLINE]
              0x0034: PHI (r9v4 java.lang.String) = (r9v0 java.lang.String), (r9v5 java.lang.String) binds: [B:22:0x0032, B:20:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0042 A[PHI: r8 r9
              0x0042: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String) binds: [B:22:0x0032, B:24:0x0038, B:26:0x0040] A[DONT_GENERATE, DONT_INLINE]
              0x0042: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String), (r9v4 java.lang.String) binds: [B:22:0x0032, B:24:0x0038, B:26:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r19, com.bytedance.router.RouteIntent r20) {
                /*
                    r18 = this;
                    r3 = r19
                    boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto Lc
                    androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
                L8:
                    r4 = 1
                    if (r3 != 0) goto Le
                    return r4
                Lc:
                    r3 = 0
                    goto L8
                Le:
                    java.lang.String r11 = ""
                    if (r20 == 0) goto L20
                    android.content.Intent r1 = r20.getExtra()
                    if (r1 == 0) goto L20
                    java.lang.String r0 = "enter_from"
                    java.lang.String r8 = r1.getStringExtra(r0)
                    if (r8 != 0) goto L23
                L20:
                    r8 = r11
                    if (r20 == 0) goto L31
                L23:
                    android.content.Intent r1 = r20.getExtra()
                    if (r1 == 0) goto L31
                    java.lang.String r0 = "enter_method"
                    java.lang.String r9 = r1.getStringExtra(r0)
                    if (r9 != 0) goto L34
                L31:
                    r9 = r11
                    if (r20 == 0) goto L42
                L34:
                    android.content.Intent r1 = r20.getExtra()
                    if (r1 == 0) goto L42
                    java.lang.String r0 = "previous_page"
                    java.lang.String r10 = r1.getStringExtra(r0)
                    if (r10 != 0) goto L44
                L42:
                    java.lang.String r10 = "unkown MusicPlaylistCreateInterceptor route page"
                L44:
                    if (r20 == 0) goto L55
                    android.content.Intent r1 = r20.getExtra()
                    if (r1 == 0) goto L55
                    java.lang.String r0 = "queue_name"
                    java.lang.String r0 = r1.getStringExtra(r0)
                    if (r0 == 0) goto L55
                    r11 = r0
                L55:
                    X.1Agg r5 = com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog.Companion
                    X.1Ae7 r6 = new X.1Ae7
                    r6 = r6
                    r7 = r3
                    r8 = r8
                    r9 = r9
                    r11 = r11
                    r6.<init>()
                    r7 = 0
                    r16 = 0
                    r17 = 2002(0x7d2, float:2.805E-42)
                    r10 = r7
                    r12 = r7
                    r13 = r7
                    r14 = r7
                    r15 = r7
                    com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog r2 = X.C2190031Agg.LIZ(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                    androidx.fragment.app.FragmentManager r1 = r3.getSupportFragmentManager()
                    java.lang.String r0 = "MusicPlaylistCreateInterceptor"
                    r2.show(r1, r0)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2189411Afg.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        });
        map.put("ec_assistant_interceptor", new IInterceptor() { // from class: X.16at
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
                return Intrinsics.areEqual(host, "shopping_guide");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                String stringExtra;
                String stringExtra2;
                String host;
                Object obj;
                List<String> listLIZ;
                C778902uG c778902uG;
                String strLIZIZ;
                Object objCreateFailure;
                String strLIZIZ2;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    Uri uri2 = routeIntent.getUri();
                    String str = "search_order_center_guide_bot";
                    if (uri2 != null && (host = uri2.getHost()) != null) {
                        if (Intrinsics.areEqual(host, "shopping_guide")) {
                            obj = "search_order_center_guide_bot";
                        } else {
                            obj = "shopping_guide_ai_bot";
                        }
                        C778902uG c778902uG2 = AIGuideLynxFullPageExperiment.LIZ;
                        Lazy lazy = AIGuideLynxFullPageExperiment.LIZIZ;
                        C778902uG c778902uG3 = (C778902uG) lazy.getValue();
                        if (c778902uG3 != null && (listLIZ = c778902uG3.LIZ()) != null && listLIZ.contains(obj) && (c778902uG = (C778902uG) lazy.getValue()) != null && (strLIZIZ = c778902uG.LIZIZ()) != null && strLIZIZ.length() > 0) {
                            try {
                                C2324991Fss.LJFF();
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.ShoppingAIGuideInterceptor", "useLynxFullPage", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                            C778902uG c778902uG4 = (C778902uG) AIGuideLynxFullPageExperiment.LIZIZ.getValue();
                            if (c778902uG4 != null && (strLIZIZ2 = c778902uG4.LIZIZ()) != null) {
                                HashMap map2 = new HashMap();
                                for (String str2 : uri2.getQueryParameterNames()) {
                                    String queryParameter = uri2.getQueryParameter(str2);
                                    if (queryParameter != null) {
                                        map2.put(str2, queryParameter);
                                    }
                                }
                                JSONObject jSONObject = (JSONObject) ECAIGuideABExperiment.LIZIZ.getValue();
                                try {
                                    jSONObject.put("ec_ai_guide_switch_center", (JSONObject) ECAIGuideLibra.LIZIZ.getValue());
                                    Result.m1866constructorimpl(jSONObject.put("commerce_llm_shopping_guide_mix_config", FormatExtensionKtKt.toJSONObject((C412660Fzx) AggrSettings.LIZ.getValue())));
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.aia.ShoppingAIGuideInterceptor", "useLynxFullPage", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                                map2.put("ec_aiguide_ab_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                map2.put("host", host);
                                map2.put("page_name", obj);
                                C604702Hi c604702Hi = new C604702Hi(strLIZIZ2);
                                for (Map.Entry entry : map2.entrySet()) {
                                    ((ArrayList) c604702Hi.LIZIZ).add(new C2376871HuM((String) entry.getKey(), (String) entry.getValue()));
                                }
                                SmartRouter.buildRoute(context, c604702Hi.LIZIZ()).open();
                                return true;
                            }
                        }
                    }
                    if (!Intrinsics.areEqual(uri.getHost(), "shopping_guide")) {
                        str = "shopping_guide_ai_bot";
                    } else {
                        String string = HunterUtilsKt.LJFF(uri, "shopping_ai_guide").toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        C604702Hi c604702Hi2 = new C604702Hi(string);
                        c604702Hi2.LIZ("agent_name", "search_helper");
                        String strLIZIZ3 = c604702Hi2.LIZIZ();
                        routeIntent.setUrl(strLIZIZ3);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onInterceptRoute: ");
                        sb.append(strLIZIZ3);
                        C2324781FsX.LIZ("ShoppingAIGuideInterceptor", StringBuilderCache.release(sb));
                    }
                    Intent extra = routeIntent.getExtra();
                    if (extra != null) {
                        stringExtra = extra.getStringExtra("mix_main_page_name");
                    } else {
                        stringExtra = null;
                    }
                    String strLIZ = C550160Lb9.LIZ(stringExtra);
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    C2322421Foj.LIZIZ(routeIntent, "mix_main_page_name", str);
                    C412660Fzx c412660Fzx = (C412660Fzx) AggrSettings.LIZ.getValue();
                    List<String> listLIZ2 = c412660Fzx.LIZ();
                    if (listLIZ2 != null && listLIZ2.contains(str)) {
                        C2322421Foj.LIZIZ(routeIntent, "agent_name", "aggr");
                    }
                    String strLIZIZ4 = c412660Fzx.LIZIZ();
                    Intent extra2 = routeIntent.getExtra();
                    if (extra2 != null) {
                        stringExtra2 = extra2.getStringExtra("guide_ui_type");
                    } else {
                        stringExtra2 = null;
                    }
                    if (!C1027390cjW.LIZ(stringExtra2) && C1027390cjW.LIZ(strLIZIZ4) && strLIZIZ4 != null) {
                        C2322421Foj.LIZIZ(routeIntent, "guide_ui_type", strLIZIZ4);
                        return false;
                    }
                    return false;
                }
                return false;
            }
        });
        map.put("hotspot", new HotSpotDetailActivityInterceptor());
        map.put("hotspot/comment", new HotSearchCommentInterceptor());
        map.put("sessionParams", new ParamsInterceptor());
        map.put("urge", new UrgeRouteInterceptor());
        map.put("whole_song_detail", new IInterceptor() { // from class: X.0l4n
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "MDCustomActivityInterceptor";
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
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) throws NumberFormatException {
                InterfaceC2188361Adz interfaceC2188361Adz;
                if (((Number) DspOfflineEvaluationAB.LIZ.getValue()).longValue() <= 0 && context != null && routeIntent != null) {
                    try {
                        if (routeIntent.getUri() != null) {
                            String queryParameter = routeIntent.getUri().getQueryParameter("dsp_music_id");
                            String queryParameter2 = routeIntent.getUri().getQueryParameter(Scene.SCENE_SERVICE);
                            String queryParameter3 = routeIntent.getUri().getQueryParameter("enter_method");
                            String queryParameter4 = routeIntent.getUri().getQueryParameter("previous_page");
                            boolean booleanQueryParameter = routeIntent.getUri().getBooleanQueryParameter("single_song", true);
                            if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null && queryParameter2.length() != 0) {
                                final int i = Integer.parseInt(queryParameter2);
                                String string = context.getString(R.string.__res_0x7f115fdf);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                PageParam pageParam = new PageParam();
                                String string2 = context.getString(R.string.__res_0x7f115fe1);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                pageParam.buildPageTitle(string2);
                                pageParam.buildEnableShoot(false);
                                pageParam.buildEnablePreload(true);
                                pageParam.buildEnableDialogSplit(true);
                                pageParam.buildReleaseWhenExit(true);
                                pageParam.buildCollectionSucceedToastString(string);
                                RequestParam requestParam = new RequestParam();
                                requestParam.buildMusicId(queryParameter);
                                requestParam.buildScene(i);
                                requestParam.buildRequestType(RequestType.MusicDetail);
                                MobParam mobParam = new MobParam();
                                mobParam.buildEnterFrom("w_song_detail");
                                if (queryParameter3 == null) {
                                    queryParameter3 = "";
                                }
                                mobParam.buildEnterMethod(queryParameter3);
                                mobParam.buildPageName("w_song_detail");
                                mobParam.buildQueueName("single");
                                if (queryParameter4 == null) {
                                    queryParameter4 = "";
                                }
                                mobParam.buildPreviousPage(queryParameter4);
                                mobParam.buildActionSheetName("w_song_detail");
                                if (!booleanQueryParameter) {
                                    interfaceC2188361Adz = null;
                                } else {
                                    interfaceC2188361Adz = new InterfaceC2188361Adz() { // from class: X.0l4o
                                        @Override // X.InterfaceC2188361Adz
                                        public final void loadMore(Object[] args) {
                                            Intrinsics.checkNotNullParameter(args, "args");
                                        }
                                    };
                                    pageParam.buildEnablePlayModeSwitch(false);
                                    pageParam.buildPlayMode(PlayMode.SINGLE_LOOP);
                                }
                                InterfaceC2195991AqI interfaceC2195991AqI = new InterfaceC2195991AqI() { // from class: X.0l4k
                                    @Override // X.InterfaceC2195991AqI
                                    public final boolean rq0(int i2, String str, WeakReference weakReference) {
                                        if (str != null) {
                                            DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LJ(i2, i, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(weakReference, (WeakReference<InterfaceC1348060l4j>) 89), 33), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(weakReference, (WeakReference<InterfaceC1348060l4j>) 90), 33));
                                            return true;
                                        }
                                        return true;
                                    }
                                };
                                DspParam.CREATOR.getClass();
                                C2193291Alw c2193291Alw = new C2193291Alw();
                                c2193291Alw.LIZ(mobParam);
                                c2193291Alw.LIZIZ(pageParam);
                                c2193291Alw.LIZJ(requestParam);
                                DspParam dspParam = new DspParam(c2193291Alw);
                                MusicLoggerUtil.LJJJJJL("//music_streaming/whole_song_detail");
                                IDspHelper.DefaultImpls.openDspPlayPage$default(DspHelper.LJIIJ(), context, null, interfaceC2195991AqI, interfaceC2188361Adz, dspParam, false, 32, null);
                            }
                            return true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cus2.mdc1", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return true;
            }
        });
    }

    @Override // com.bytedance.router.IInterceptorInitializer
    public void initInterceptors(List<IInterceptor> list) {
        list.add(new SocialCampaignRouteInterceptor());
        list.add(new SchemaEventInterceptor());
        list.add(new C1270760j43());
        list.add(new C1270370j3Q());
        list.add(new PublicGroupCreateRouteInterceptor());
        list.add(new ChatProfileGotoRoute());
        list.add(new CallSystemPhoneRoute());
        list.add(new XGroundLoadingAction());
        list.add(new CGLynxPageRouter());
        list.add(new CloudGameRouter());
        list.add(new TeamPlayOpenGameRouter());
        list.add(new PoiGoodsAnchorDeeplinkRoute());
        list.add(new HamletWorldRouter());
        list.add(new IInterceptor() { // from class: X.0VUI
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
                return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "interest/photo_album", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(final Context context, final RouteIntent routeIntent) {
                Context currentActivity;
                if (!AccountProxyService.userService().isLogin()) {
                    if (context instanceof Activity) {
                        currentActivity = context;
                    } else {
                        currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    }
                    AccountProxyService.loginService().LJJIZ();
                    AccountProxyService.showLogin(currentActivity, "douyin_interest", "schema", null, new AccountProxyService.OnLoginCallback() { // from class: X.0VUJ
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            Intent extra;
                            C0VUI c0vui = this.a;
                            Context context2 = context;
                            RouteIntent routeIntent2 = routeIntent;
                            c0vui.getClass();
                            if (context2 != null) {
                                Intent intent = new Intent(context2, (Class<?>) InterestAlbumActivity.class);
                                if (routeIntent2 != null && (extra = routeIntent2.getExtra()) != null) {
                                    intent.putExtras(extra);
                                }
                                if (context2 instanceof Application) {
                                    intent.addFlags(268435456);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                            }
                        }
                    });
                    return true;
                }
                return false;
            }
        });
        list.add(new IInterceptor() { // from class: X.0cui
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
                Lazy lazy = MallSaasPreloadAB.LIZ;
                if (!((Boolean) MallSaasPreloadAB.LIZ.getValue()).booleanValue()) {
                    return false;
                }
                String host2 = null;
                if (routeIntent != null) {
                    host = routeIntent.getHost();
                } else {
                    host = null;
                }
                if (!Intrinsics.areEqual(host, "ecom_cart")) {
                    if (routeIntent != null) {
                        host2 = routeIntent.getHost();
                    }
                    if (!Intrinsics.areEqual(host2, "ecom_order_list")) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String host;
                if (routeIntent != null) {
                    host = routeIntent.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, "ecom_cart")) {
                    final String str = "product_cart_page";
                    final String str2 = "homepage_product_cart_page";
                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0Mrp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IECMallFeedOptService iECMallFeedOptServiceOptServiceForFirstScreen = ECMallFeedService.LIZJ().optServiceForFirstScreen();
                            iECMallFeedOptServiceOptServiceForFirstScreen.LIZIZ(str);
                            iECMallFeedOptServiceOptServiceForFirstScreen.LIZLLL(str, str2);
                        }
                    });
                    return false;
                }
                if (!Intrinsics.areEqual(host, "ecom_order_list")) {
                    return false;
                }
                final String str3 = "order_list_page";
                final String str4 = "homepage_order_list_page";
                ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0Mrp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IECMallFeedOptService iECMallFeedOptServiceOptServiceForFirstScreen = ECMallFeedService.LIZJ().optServiceForFirstScreen();
                        iECMallFeedOptServiceOptServiceForFirstScreen.LIZIZ(str3);
                        iECMallFeedOptServiceOptServiceForFirstScreen.LIZLLL(str3, str4);
                    }
                });
                return false;
            }
        });
        list.add(new IInterceptor() { // from class: X.0cnV
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ECTransferInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Boolean bool;
                String queryParameter;
                TransferInterceptorConfig transferInterceptorConfigLIZ = C1027520cjj.LIZ();
                Object objCreateFailure = null;
                if (transferInterceptorConfigLIZ != null) {
                    bool = transferInterceptorConfigLIZ.getSwitch();
                } else {
                    bool = null;
                }
                if (bool == null || !bool.booleanValue() || routeIntent == null || Intrinsics.areEqual(routeIntent.getUri().getQueryParameter("do_not_redirect"), ProfileManager.VERSION)) {
                    return false;
                }
                if (Intrinsics.areEqual(routeIntent.getHost(), "ffh.jinritemai.com") && Intrinsics.areEqual(routeIntent.getPath(), "/render/transfer")) {
                    return true;
                }
                if (Intrinsics.areEqual(routeIntent.getHost(), "webview") && (queryParameter = routeIntent.getUri().getQueryParameter("url")) != null) {
                    try {
                        Uri uri = Uri.parse(queryParameter);
                        if (uri != null) {
                            if (Intrinsics.areEqual(uri.getHost(), "ffh.jinritemai.com") && Intrinsics.areEqual(uri.getPath(), "/render/transfer")) {
                                return true;
                            }
                            objCreateFailure = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.ect32", "matintrul1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String jsUrl;
                TransferInterceptorConfig transferInterceptorConfigLIZ = C1027520cjj.LIZ();
                if (transferInterceptorConfigLIZ == null || (jsUrl = transferInterceptorConfigLIZ.getJsUrl()) == null || ((!C01ZB.LJ && !C01ZB.LIZ && !C01ZB.LIZJ) || context == null || routeIntent == null)) {
                    return false;
                }
                C2270211Dmi c2270211Dmi = C2270211Dmi.LIZ;
                Uri uri = routeIntent.getUri();
                Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
                c2270211Dmi.getClass();
                return C2270211Dmi.LIZIZ(context, jsUrl, uri, false, null);
            }
        });
        list.add(new MarkDialogFragmentInterceptor());
        list.add(new IInterceptor() { // from class: X.0cof
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "MarkCmtDialogFragmentInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(uri.getHost());
                    sb.append(uri.getPath());
                    return Intrinsics.areEqual(StringBuilderCache.release(sb), "ecom/mark_anchor/comment");
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String string;
                Uri uri;
                FragmentActivity fragmentActivityTryAsFragmentActivity;
                Long longOrNull;
                Long longOrNull2;
                Uri uri2;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkCmtDialogFragmentInterceptor");
                Long longOrNull3 = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    string = uri2.toString();
                } else {
                    string = null;
                }
                eCLoggerTag.d(String.valueOf(string));
                if (routeIntent == null || (uri = routeIntent.getUri()) == null || context == null || (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) == null) {
                    return false;
                }
                CmtDialogFragment.Companion.getClass();
                CmtDialogFragment cmtDialogFragment = new CmtDialogFragment();
                String strLJFF = C028B.LJFF(uri, "spu_id");
                if (strLJFF != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF);
                } else {
                    longOrNull = null;
                }
                String strLJFF2 = C028B.LJFF(uri, "service_id");
                String strLJFF3 = C028B.LJFF(uri, "select_aggregated_id");
                if (strLJFF3 != null) {
                    longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF3);
                } else {
                    longOrNull2 = null;
                }
                String strLJFF4 = C028B.LJFF(uri, "focus_comment_id");
                String strLJFF5 = C028B.LJFF(uri, "comment_total");
                if (strLJFF5 != null) {
                    longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF5);
                }
                C1033760ctn c1033760ctn = new C1033760ctn(longOrNull, strLJFF2, longOrNull2, strLJFF4, longOrNull3, C028B.LJFF(uri, "valid_time"), C028B.LJFF(uri, "source_btm_token"), 128);
                String strLJFF6 = C028B.LJFF(uri, "context_params");
                if (strLJFF6 != null && strLJFF6.length() != 0) {
                    try {
                        c1033760ctn.LJII = (Map) GsonUtil.fromJson(strLJFF6, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mw
                        }.getType());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.mo.CmtDialogFragmentVO", "setTrackParams", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                cmtDialogFragment.setCmtDialogFragmentVO(c1033760ctn);
                cmtDialogFragment.show(fragmentActivityTryAsFragmentActivity.getSupportFragmentManager(), "CmtDialogFragment");
                return true;
            }
        });
        list.add(new ArticleJumpInterceptor());
        list.add(new IInterceptor() { // from class: X.0FYh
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
                String url;
                if (routeIntent == null || (url = routeIntent.getUrl()) == null || !StringsKt__StringsJVMKt.startsWith$default(url, "aweme://kmp/host", false, 2, null)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                final String stringExtra;
                System.out.println((Object) "KMPRouteIntercept");
                try {
                    final Intent intent = (Intent) Reflect.on(routeIntent).field("mExtraIntent", Intent.class).get();
                    if (intent == null || (stringExtra = intent.getStringExtra("krouter-builtin_uri_key")) == null || intent.getBooleanExtra("krouter-builtin_is_from_kmp_key", false)) {
                        return false;
                    }
                    new C0FYF();
                    C0FYF.LIZIZ(new Function1() { // from class: X.0FYG
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Set<String> setKeySet;
                            String str = stringExtra;
                            Intent intent2 = intent;
                            C0FYI open = (C0FYI) obj;
                            Intrinsics.checkNotNullParameter(open, "$this$open");
                            open.getClass();
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            open.LIZ = str;
                            Bundle extras = intent2.getExtras();
                            if (extras != null && (setKeySet = extras.keySet()) != null) {
                                for (String key : setKeySet) {
                                    Object obj2 = extras.get(key);
                                    if (obj2 instanceof Float) {
                                        Intrinsics.checkNotNull(key);
                                        float fFloatValue = ((Number) obj2).floatValue();
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        open.LIZJ.put(key, Double.valueOf(fFloatValue));
                                    }
                                    if (obj2 instanceof Double) {
                                        Intrinsics.checkNotNull(key);
                                        double dDoubleValue = ((Number) obj2).doubleValue();
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        open.LIZJ.put(key, Double.valueOf(dDoubleValue));
                                    }
                                    if (obj2 instanceof Integer) {
                                        Intrinsics.checkNotNull(key);
                                        int iIntValue = ((Number) obj2).intValue();
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        open.LIZIZ.put(key, Long.valueOf(iIntValue));
                                    }
                                    if (obj2 instanceof Long) {
                                        Intrinsics.checkNotNull(key);
                                        long jLongValue = ((Number) obj2).longValue();
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        open.LIZIZ.put(key, Long.valueOf(jLongValue));
                                    }
                                    if (obj2 instanceof Boolean) {
                                        Intrinsics.checkNotNull(key);
                                        open.LIZIZ(key, ((Boolean) obj2).booleanValue());
                                    }
                                    if (obj2 instanceof String) {
                                        Intrinsics.checkNotNull(key);
                                        open.LIZ(key, (String) obj2);
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.KMPRouteIntercept", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                }
                return false;
            }
        });
        list.add(new RouterSchemeRouter());
        list.add(new RelatedVideoInterceptor());
        list.add(new IInterceptor() { // from class: X.0cV5
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "PadCinemaActivityInterceptor";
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
                String queryParameter;
                Uri uri;
                Uri uri2;
                String string;
                Uri uri3;
                if (routeIntent == null || (uri3 = routeIntent.getUri()) == null || (queryParameter = uri3.getQueryParameter("from_page")) == null) {
                    queryParameter = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onInterceptRoute ");
                if (routeIntent != null) {
                    uri = routeIntent.getUri();
                } else {
                    uri = null;
                }
                sb.append(uri);
                sb.append(", fromPage=");
                sb.append(queryParameter);
                C109X.LIZLLL("PadCinemaActivityInterceptor", StringBuilderCache.release(sb));
                if (routeIntent == null || (uri2 = routeIntent.getUri()) == null || (string = uri2.toString()) == null || !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//lvideo_page", false, 2, (Object) null)) {
                    return false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme://land_tab?tabid=homepage_pad_cinema&enter_from=");
                sb2.append(queryParameter);
                SmartRouter.buildRoute(context, StringBuilderCache.release(sb2)).open();
                return true;
            }
        });
        list.add(new BookVideoDetailInterceptor());
        list.add(new IInterceptor() { // from class: X.0j5y
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "MixDetailInterceptor";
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
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//mix/detail", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//aweme/mix/detail", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//mix_video/detail", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                Intent extra;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "aweme://mix/detail", false, 2, (Object) null)) {
                        Intent extra2 = routeIntent.getExtra();
                        if (extra2 != null) {
                            extra2.setData(Uri.parse("aweme://mix/detail"));
                        }
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//aweme/mix/detail", false, 2, (Object) null)) {
                        Intent extra3 = routeIntent.getExtra();
                        if (extra3 != null) {
                            extra3.setData(Uri.parse("//aweme/mix/detail"));
                            return false;
                        }
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//mix_video/detail", false, 2, (Object) null) && (extra = routeIntent.getExtra()) != null) {
                        extra.setData(Uri.parse("//mix_video/detail"));
                        return false;
                    }
                }
                return false;
            }
        });
        list.add(new DetailHybridExtensionInterceptor());
        list.add(new UltraDetailRouterInterceptor());
        list.add(new CallSystemNotificationSettingRoute());
        list.add(new SnackBarRoute());
        list.add(new IInterceptor() { // from class: X.05n9
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "WatchLaterListInterceptor";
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
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//aweme/watch_later_list", false, 2, (Object) null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Intent extra;
                if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                    extra.setData(Uri.parse("//aweme/watch_later_list"));
                    return false;
                }
                return false;
            }
        });
        list.add(new IInterceptor() { // from class: X.10p8
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "TheaterFeedShareActivityInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String string;
                Uri uri;
                if (routeIntent == null || (uri = routeIntent.getUri()) == null || (string = uri.toString()) == null) {
                    string = "";
                }
                if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//lvideo_filter", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "aweme_theater%2Fpages%2Fhistory", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//lvideo_page", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//aweme/related_video_detail", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                boolean z;
                String string;
                QLiveData<C23477091s> qLiveDataLc0;
                String string2;
                QLiveData<C23477091s> qLiveDataLc02;
                String string3;
                QLiveData<C23477091s> qLiveDataLc03;
                FragmentActivity fragmentActivity;
                QLiveData<C23477091s> qLiveDataLc04;
                Uri uri;
                String string4;
                if ((context instanceof InterfaceC19404810p9) && ((InterfaceC19404810p9) context).K3()) {
                    FragmentActivity fragmentActivity2 = null;
                    String string5 = null;
                    FragmentActivity fragmentActivity3 = null;
                    FragmentActivity fragmentActivity4 = null;
                    if (routeIntent != null && (uri = routeIntent.getUri()) != null && (string4 = uri.toString()) != null && StringsKt__StringsKt.contains$default((CharSequence) string4, (CharSequence) "aweme_theater%2Fpages%2Fhistory", false, 2, (Object) null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        IRelatedVideoService iRelatedVideoService = IRelatedVideoService.Companion.get();
                        if (context instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) context;
                        } else {
                            fragmentActivity = null;
                        }
                        InterfaceC23475091q interfaceC23475091qLJIILIIL = iRelatedVideoService.LJIILIIL(fragmentActivity, "livesdk_co_play");
                        if (interfaceC23475091qLJIILIIL != null && (qLiveDataLc04 = interfaceC23475091qLJIILIIL.Lc0()) != null) {
                            Uri uri2 = routeIntent.getUri();
                            if (uri2 != null) {
                                string5 = uri2.toString();
                            }
                            qLiveDataLc04.postValue(new C23477091s(2, string5));
                        }
                        return true;
                    }
                    if (routeIntent != null) {
                        Uri uri3 = routeIntent.getUri();
                        if (uri3 != null && (string3 = uri3.toString()) != null && StringsKt__StringsKt.contains$default((CharSequence) string3, (CharSequence) "//lvideo_filter", false, 2, (Object) null)) {
                            IRelatedVideoService iRelatedVideoService2 = IRelatedVideoService.Companion.get();
                            if (context instanceof FragmentActivity) {
                                fragmentActivity3 = (FragmentActivity) context;
                            }
                            InterfaceC23475091q interfaceC23475091qLJIILIIL2 = iRelatedVideoService2.LJIILIIL(fragmentActivity3, "livesdk_co_play");
                            if (interfaceC23475091qLJIILIIL2 != null && (qLiveDataLc03 = interfaceC23475091qLJIILIIL2.Lc0()) != null) {
                                qLiveDataLc03.postValue(new C23477091s(3, routeIntent.getUri()));
                            }
                            return true;
                        }
                        Uri uri4 = routeIntent.getUri();
                        if (uri4 != null && (string2 = uri4.toString()) != null && StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "//lvideo_page", false, 2, (Object) null)) {
                            IRelatedVideoService iRelatedVideoService3 = IRelatedVideoService.Companion.get();
                            if (context instanceof FragmentActivity) {
                                fragmentActivity4 = (FragmentActivity) context;
                            }
                            InterfaceC23475091q interfaceC23475091qLJIILIIL3 = iRelatedVideoService3.LJIILIIL(fragmentActivity4, "livesdk_co_play");
                            if (interfaceC23475091qLJIILIIL3 != null && (qLiveDataLc02 = interfaceC23475091qLJIILIIL3.Lc0()) != null) {
                                qLiveDataLc02.postValue(new C23477091s(4, routeIntent.getUri()));
                            }
                            return true;
                        }
                        Uri uri5 = routeIntent.getUri();
                        if (uri5 != null && (string = uri5.toString()) != null && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//aweme/related_video_detail", false, 2, (Object) null)) {
                            IRelatedVideoService iRelatedVideoService4 = IRelatedVideoService.Companion.get();
                            if (context instanceof FragmentActivity) {
                                fragmentActivity2 = (FragmentActivity) context;
                            }
                            InterfaceC23475091q interfaceC23475091qLJIILIIL4 = iRelatedVideoService4.LJIILIIL(fragmentActivity2, "livesdk_co_play");
                            if (interfaceC23475091qLJIILIIL4 != null && (qLiveDataLc0 = interfaceC23475091qLJIILIIL4.Lc0()) != null) {
                                qLiveDataLc0.postValue(new C23477091s(6, routeIntent.getUri()));
                            }
                            return true;
                        }
                    }
                }
                return false;
            }
        });
        list.add(new HangoutWidgetGuideLaunchInterceptor());
        list.add(new ToastInterceptor());
        list.add(new IInterceptor() { // from class: X.1CwD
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
                if (routeIntent != null) {
                    host = routeIntent.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, "nearby") && Intrinsics.areEqual(routeIntent.getPath(), "/ugc/feed")) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Object objCreateFailure;
                NearbyUgcDetailBizType nearbyUgcDetailBizType;
                Object objCreateFailure2;
                Object objCreateFailure3;
                Object objCreateFailure4;
                NearbyUgcDetailFeedParam nearbyUgcDetailFeedParam = new NearbyUgcDetailFeedParam();
                if (routeIntent != null) {
                    String strLIZJ = C161B.LIZJ(routeIntent, "enter_from");
                    if (strLIZJ != null) {
                        nearbyUgcDetailFeedParam.setEnterFrom(strLIZJ);
                    }
                    String strLIZJ2 = C161B.LIZJ(routeIntent, "biz_type");
                    if (strLIZJ2 != null) {
                        try {
                            int i = Integer.parseInt(strLIZJ2);
                            if (i != 1) {
                                if (i != 2) {
                                    nearbyUgcDetailBizType = NearbyUgcDetailBizType.COMMON;
                                } else {
                                    nearbyUgcDetailBizType = NearbyUgcDetailBizType.UGC_HOT_DEPLOY;
                                }
                            } else {
                                nearbyUgcDetailBizType = NearbyUgcDetailBizType.UGC_HOT_RANK;
                            }
                            nearbyUgcDetailFeedParam.setBizType(nearbyUgcDetailBizType);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.ugcfeed.ba.NearbyUgcDetailInterceptor", "ointrou", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    String strLIZJ3 = C161B.LIZJ(routeIntent, "scene_type");
                    if (strLIZJ3 != null) {
                        try {
                            nearbyUgcDetailFeedParam.setNearbySceneType(Integer.parseInt(strLIZJ3));
                            objCreateFailure2 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.ugcfeed.ba.NearbyUgcDetailInterceptor", "ointrou", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Result.m1865boximpl(objCreateFailure2);
                    }
                    String strLIZJ4 = C161B.LIZJ(routeIntent, "aweme_id");
                    if (strLIZJ4 != null) {
                        nearbyUgcDetailFeedParam.setAid(strLIZJ4);
                    }
                    String strLIZJ5 = C161B.LIZJ(routeIntent, "extra_params");
                    if (strLIZJ5 != null) {
                        nearbyUgcDetailFeedParam.setExtraParams(strLIZJ5);
                    }
                    String strLIZJ6 = C161B.LIZJ(routeIntent, "initial_cursor");
                    if (strLIZJ6 != null) {
                        try {
                            nearbyUgcDetailFeedParam.setInitCursor(Integer.parseInt(strLIZJ6));
                            objCreateFailure3 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.bi.ugcfeed.ba.NearbyUgcDetailInterceptor", "ointrou", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Result.m1865boximpl(objCreateFailure3);
                    }
                    String strLIZJ7 = C161B.LIZJ(routeIntent, "count");
                    if (strLIZJ7 != null) {
                        try {
                            nearbyUgcDetailFeedParam.setNearbyPageSize(Integer.parseInt(strLIZJ7));
                            objCreateFailure4 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure4);
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.bi.ugcfeed.ba.NearbyUgcDetailInterceptor", "ointrou", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure4 = ResultKt.createFailure(th4);
                            Result.m1866constructorimpl(objCreateFailure4);
                        }
                        Result.m1865boximpl(objCreateFailure4);
                    }
                    String strLIZJ8 = C161B.LIZJ(routeIntent, "tracker_data");
                    if (strLIZJ8 != null) {
                        nearbyUgcDetailFeedParam.setTrackerData(strLIZJ8);
                    }
                }
                if (context != null) {
                    Intent intent = new Intent(context, (Class<?>) NearbyUgcDetailActivity.class);
                    SmartRoute smartRoute = new SmartRoute(context);
                    smartRoute.withUrl("//nearby/ugc/feed/inner");
                    smartRoute.withParam(intent);
                    smartRoute.withParam("key_detail_feed_param", nearbyUgcDetailFeedParam);
                    smartRoute.withParam(DetailFeedMobExtension.class.getCanonicalName(), NearbyUgcDetailMobExtension.class);
                    smartRoute.withParam(DetailFeedUIExtension.class.getCanonicalName(), NearbyUgcDetailUIExtension.class);
                    smartRoute.withParam(DetailFeedDataExtension.class.getCanonicalName(), NearbyUgcDetailDataExtension.class);
                    List<Aweme> awemeList = nearbyUgcDetailFeedParam.getAwemeList();
                    if (awemeList != null) {
                        Intrinsics.checkNotNull(smartRoute);
                        C0M2K.LIZJ(smartRoute, "key_detail_feed_data_inject", awemeList);
                    }
                    smartRoute.open();
                }
                return true;
            }
        });
        list.add(new IInterceptor() { // from class: X.0cX1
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
                String originUrl;
                List<String> channelList;
                Bundle extras;
                String string;
                if (routeIntent != null && (originUrl = routeIntent.getOriginUrl()) != null) {
                    String host = routeIntent.getHost();
                    if (host == null) {
                        host = "";
                    }
                    if (!Intrinsics.areEqual(host, "lynxview") && !Intrinsics.areEqual(host, "lynxview_popup") && !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "lynxview", false, 2, (Object) null)) {
                        return false;
                    }
                    Map<String, String> mapSliceUrlParams = Util.sliceUrlParams(originUrl);
                    if (mapSliceUrlParams.get("bid") != null || mapSliceUrlParams.get("bizID") != null) {
                        return false;
                    }
                    Intent extra = routeIntent.getExtra();
                    if (extra != null && (extras = extra.getExtras()) != null && (string = extras.getString("bid")) != null && string.length() > 0) {
                        return false;
                    }
                    String str = mapSliceUrlParams.get("channel");
                    ChannelConfig channelConfig = GuessLikeJoinUpSetting.LIZ;
                    ChannelConfig channelConfig2 = (ChannelConfig) GuessLikeJoinUpSetting.LIZIZ.getValue();
                    if (channelConfig2 != null && (channelList = channelConfig2.getChannelList()) != null && CollectionsKt___CollectionsKt.contains(channelList, str)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String url;
                Bundle extras;
                if (routeIntent != null) {
                    Intent extra = routeIntent.getExtra();
                    if (extra != null && (extras = extra.getExtras()) != null) {
                        extras.putString("bid", "life_service");
                        extras.putString("bizID", "life_service");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(routeIntent.getUrl());
                    sb.append("&bid=life_service&bizID=life_service");
                    routeIntent.setUrl(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInterceptRoute: ");
                if (routeIntent != null) {
                    url = routeIntent.getUrl();
                } else {
                    url = null;
                }
                sb2.append(url);
                StringBuilderCache.release(sb2);
                return false;
            }
        });
        list.add(new NearbyEnterWithUndertakeInterceptor());
        list.add(new IInterceptor() { // from class: X.0cMC
            public String a = "homepage_fresh_subpage";

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "NearbyFullScreenInterceptor";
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
                if (Intrinsics.areEqual(host, "nearby") && Intrinsics.areEqual(routeIntent.getPath(), "/full_screen")) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String str;
                Intent extra;
                String str2 = "";
                String str3 = "homepage_hot";
                String str4 = "bottom_bar";
                if (routeIntent == null || (extra = routeIntent.getExtra()) == null) {
                    str = "";
                } else {
                    String stringExtra = extra.getStringExtra(Scene.SCENE_SERVICE);
                    if (stringExtra == null) {
                        stringExtra = "homepage_fresh_subpage";
                    }
                    this.a = stringExtra;
                    String stringExtra2 = extra.getStringExtra("to_secondary_video_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    String stringExtra3 = extra.getStringExtra("enter_from");
                    if (stringExtra3 != null) {
                        str3 = stringExtra3;
                    }
                    String stringExtra4 = extra.getStringExtra("enter_method");
                    if (stringExtra4 != null) {
                        str4 = stringExtra4;
                    }
                    String stringExtra5 = extra.getStringExtra("from_nearby_trans_extra");
                    if (stringExtra5 != null) {
                        str2 = stringExtra5;
                    }
                    str = str2;
                    str2 = stringExtra2;
                }
                if (context != null) {
                    if (Intrinsics.areEqual("homepage_fresh_subpage", this.a)) {
                        HashMap map = new HashMap();
                        map.put("enter_from", str3);
                        map.put("enter_method", str4);
                        C1002310c54.LIZJ("enter_homepage_fresh_subpage", map);
                    }
                    Bundle bundle = new Bundle();
                    HashMap map2 = new HashMap();
                    map2.put("to_secondary_video_id", str2);
                    map2.put("from_nearby_trans_extra", str);
                    bundle.putSerializable("feed_param_extra", map2);
                    bundle.putInt("nearby_sub_enter_from", 4);
                    bundle.putString(Scene.SCENE_SERVICE, this.a);
                    bundle.putString("video_from", this.a);
                    bundle.putString("refer", "homepage_fresh");
                    bundle.putInt("page_type", 7);
                    if (C1012950cME.LIZ("homepage_fresh")) {
                        Activity activityLIZ = C0VVO.LIZ(context);
                        if (activityLIZ != null) {
                            DetailFeedServiceImpl.LIZ().launchActivityUseScaleAnimForLive(activityLIZ, bundle, null);
                            return true;
                        }
                        return true;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.open();
                    return true;
                }
                return true;
            }
        });
        list.add(new IInterceptor() { // from class: X.0cOj
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "NearbyPushCompactInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
                return Intrinsics.areEqual("//deeplink/nearbyVideos", Util.getRealRouteUrl(routeIntent.getOriginUrl()));
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String strGroup;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
                String str = "";
                try {
                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("videoDetail=aweme://aweme/detail/\\d+").matcher(Uri.decode(routeIntent.getOriginUrl()));
                    if (!matcher.find() || (strGroup = matcher.group(0)) == null) {
                        strGroup = "";
                    }
                    if (!TextUtils.isEmpty(strGroup)) {
                        Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d+").matcher(strGroup);
                        if (matcher2.find()) {
                            String strGroup2 = matcher2.group(0);
                            if (strGroup2 != null) {
                                strGroup = strGroup2;
                            }
                            if (!TextUtils.isEmpty(strGroup)) {
                                str = strGroup;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.int2.nea161", "extviid", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                String str2 = String.format("sslocal://aweme/detail?id=%s&back_to=sslocal://nearby/main?feed_type=7&enter_from=push&is_from_push=true", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                Intent intentBuildIntent = SmartRouter.buildRoute(context, str2).buildIntent();
                if (intentBuildIntent == null) {
                    return false;
                }
                if (!(context instanceof Activity)) {
                    intentBuildIntent.addFlags(268435456);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentBuildIntent);
                return true;
            }
        });
        list.add(new IInterceptor() { // from class: X.0bUO
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "NearbyPushDialogInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Intent extra;
                Bundle extras;
                String string;
                Integer intOrNull;
                if (routeIntent == null || (extra = routeIntent.getExtra()) == null || (extras = extra.getExtras()) == null || (string = extras.getString("nearby_undertake")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) == null || intOrNull.intValue() != 1) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String string;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String originUrl;
                NearbyHalfScreenStruct nearbyHalfScreenStructCopy;
                Intent extra;
                Bundle extras;
                Intent extra2;
                Bundle extras2;
                Intent extra3;
                Bundle extras3;
                Intent extra4;
                Bundle extras4;
                Intent extra5;
                Bundle extras5;
                Intent extra6;
                Bundle extras6;
                Intent extra7;
                Bundle extras7;
                Intent extra8;
                Bundle extras8;
                if (routeIntent == null || (extra8 = routeIntent.getExtra()) == null || (extras8 = extra8.getExtras()) == null || (string = extras8.getString("guide_type")) == null) {
                    string = "";
                }
                if (routeIntent == null || (extra7 = routeIntent.getExtra()) == null || (extras7 = extra7.getExtras()) == null || (string2 = extras7.getString("guide_context")) == null) {
                    string2 = "";
                }
                if (routeIntent == null || (extra6 = routeIntent.getExtra()) == null || (extras6 = extra6.getExtras()) == null || (string3 = extras6.getString("float_back_info")) == null) {
                    string3 = "";
                }
                if (routeIntent == null || (extra5 = routeIntent.getExtra()) == null || (extras5 = extra5.getExtras()) == null || (string4 = extras5.getString("diamond_update_info")) == null) {
                    string4 = "";
                }
                if (routeIntent == null || (extra4 = routeIntent.getExtra()) == null || (extras4 = extra4.getExtras()) == null || (string5 = extras4.getString("enter_from")) == null) {
                    string5 = "";
                }
                if (routeIntent == null || (extra3 = routeIntent.getExtra()) == null || (extras3 = extra3.getExtras()) == null || (string6 = extras3.getString("feed_trans_info")) == null) {
                    string6 = "";
                }
                if (routeIntent == null || (extra2 = routeIntent.getExtra()) == null || (extras2 = extra2.getExtras()) == null || (string7 = extras2.getString("page_type")) == null) {
                    string7 = "";
                }
                if (routeIntent == null || (extra = routeIntent.getExtra()) == null || (extras = extra.getExtras()) == null || (string8 = extras.getString("extra_log")) == null) {
                    string8 = "";
                }
                try {
                    NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) C09E0.LIZ().fromJson(string2, NearbyBottomDialogStruct.class);
                    if (routeIntent != null) {
                        originUrl = routeIntent.getOriginUrl();
                    } else {
                        originUrl = null;
                    }
                    Uri uri = Uri.parse(originUrl);
                    Intrinsics.checkNotNull(uri);
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "nearby_undertake");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "guide_type");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "guide_context");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "float_back_info");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "diamond_update_info");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "feed_trans_info");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "page_type");
                    SchemaUtilsKt.removeQueryParameterSafely(uri, "extra_log");
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.appendQueryParameter("extra_header_height", String.valueOf(8));
                    builderBuildUpon.appendQueryParameter("extra_flatten", String.valueOf(0));
                    Uri uriBuild = builderBuildUpon.build();
                    NearbyHalfScreenStruct halfScreen = nearbyBottomDialogStruct.getHalfScreen();
                    if (halfScreen != null) {
                        nearbyHalfScreenStructCopy = halfScreen.copy(uriBuild.toString(), halfScreen.nativeViewType, halfScreen.originHeightPercent, halfScreen.maxHeightPercent, 1, halfScreen.id, halfScreen.requestSource, halfScreen.fixHeight, halfScreen.arrowXOffset, halfScreen.fullScreenEnable, halfScreen.arrowColor, halfScreen.nativeCloseBtn, halfScreen.groupId, halfScreen.nativeCloseStyle, halfScreen.diamondCardHeight, halfScreen.sendViewAppeared, halfScreen.needHighlightFeed, halfScreen.sendBackEvent, halfScreen.halfClosedAction, halfScreen.halfShowedAction, halfScreen.arrowStyleconfig, halfScreen.bubbleGuideScene, halfScreen.appendCommonParams, halfScreen.forceDragBarStyle, halfScreen.gesturesInfo, halfScreen.paddingTop, halfScreen.windowHeightConfig, halfScreen.trackParams, halfScreen.moduleId, halfScreen.containerType);
                    } else {
                        nearbyHalfScreenStructCopy = null;
                    }
                    NearbyBottomDialogStruct nearbyBottomDialogStructCopy = nearbyBottomDialogStruct.copy(nearbyHalfScreenStructCopy);
                    Uri.Builder builderBuildUpon2 = Uri.parse("aweme://nearby/enter_nearby_with_undertake").buildUpon();
                    builderBuildUpon2.appendQueryParameter("guide_type", string);
                    builderBuildUpon2.appendQueryParameter("guide_context", C09E0.LIZ().toJson(nearbyBottomDialogStructCopy));
                    builderBuildUpon2.appendQueryParameter("float_back_info", string3);
                    builderBuildUpon2.appendQueryParameter("diamond_update_info", string4);
                    builderBuildUpon2.appendQueryParameter("enter_from", string5);
                    builderBuildUpon2.appendQueryParameter("enter_method", "auto_landing");
                    builderBuildUpon2.appendQueryParameter("feed_trans_info", string6);
                    builderBuildUpon2.appendQueryParameter("page_type", string7);
                    builderBuildUpon2.appendQueryParameter("extra_log", string8);
                    SmartRouter.buildRoute(context, builderBuildUpon2.build().toString()).open();
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.int2.nea78", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.router.IInterceptorInitializer
    public void initSafeInterceptors(List<IInterceptor> list) {
    }
}
