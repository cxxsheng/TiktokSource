package com.bytedance.android.livesdk.schema;

import O.O;
import X.C0CUP;
import X.C0E5W;
import X.C1408660meT;
import X.C1429120nBT;
import X.C1449390niA;
import X.C1449410niC;
import X.C1449420niD;
import X.C1449430niE;
import X.C1449460niH;
import X.C1486070ofK;
import X.C14NB;
import X.C1713006gX;
import X.C1IE6;
import X.C281090AtE;
import X.C299160BhH;
import X.C635910OqA;
import X.C914980ZoD;
import X.C915130ZoS;
import X.C918490Zts;
import X.C925520a5D;
import X.C941030aUE;
import Y.AConsumerS187S0000000_30;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.schema.IHybridSchemaHandlerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dispatch.DispatchActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.IHandlerWithCallback;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.tabs.HorizonXTabActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.report.ReportCommitData;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class LiveActionHandlerImpl implements ILiveActionHandler {
    public HorizonXTabActionHandler horizonXTabActionHandler;
    public RoomActionHandler roomActionHandler;
    public C1449390niA schemaMonitor;
    public UserProfileActionHandler userProfileActionHandler;
    public final List<C1429120nBT> schemaHandlerDataList = new ArrayList();
    public final Map<String, C1429120nBT> schemaHandlerDataHashMap = new HashMap();
    public volatile boolean isInit = false;

    private void initSchemaHandlerData() {
        initSchemaHandlerDataHashMap();
        initSchemaHandlerDataList();
    }

    private void lazyInit() {
        if (!this.isInit) {
            realInit();
        }
    }

    public LiveActionHandlerImpl() {
        if (!LiveInitAssistant.INSTANCE.optimizeConfig().LIZ()) {
            realInit();
        }
        ServiceManager.registerService(ILiveActionHandler.class, this);
    }

    private void initSchemaHandlerDataList() {
        registerSchemaHandlerDataList(new InRoomActionHandler());
        registerSchemaHandlerDataList(((IHybridSchemaHandlerService) ServiceManager.LJIIJ(IHybridSchemaHandlerService.class)).getCommerceWebViewSchemaHandler(), BaseSchemaModel.class);
        registerSchemaHandlerDataList(new RevActionHandler());
    }

    private void realInit() {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("action_handler_init_duration");
        this.roomActionHandler = new RoomActionHandler();
        this.userProfileActionHandler = new UserProfileActionHandler();
        this.horizonXTabActionHandler = new HorizonXTabActionHandler();
        initSchemaHandlerData();
        this.isInit = true;
        liveInitAssistant.markTimeEnd("action_handler_init_duration");
    }

    private void initSchemaHandlerDataHashMap() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add("webcast_room");
        arrayList.add("live");
        arrayList.add("xigua_live");
        arrayList.add("room");
        arrayList.add("buzz");
        ArrayList arrayList2 = new ArrayList(2);
        arrayList2.add("webcast_vs_room");
        arrayList2.add("webcast_vs_draw");
        ArrayList arrayList3 = new ArrayList(2);
        arrayList3.add("webcast_vs_webview");
        arrayList3.add("webcast_vs_lynxview");
        ArrayList arrayList4 = new ArrayList(3);
        arrayList4.add("webcast_return_third_app");
        arrayList4.add("webcast_open_third_app");
        arrayList4.add("webcast_open_mall");
        registerSchemaHandlerMap(arrayList, this.roomActionHandler);
        registerSchemaHandlerMap(arrayList2, new VSRoomActionHandler());
        registerSchemaHandlerMap(arrayList3, new VSOpenPanelActionHandler());
        registerSchemaHandlerMap(arrayList4, new ThirdAppSchemaHandler());
        registerSchemaHandlerMap("webcast_profile", this.userProfileActionHandler);
        if (C635910OqA.LIZ()) {
            registerSchemaHandlerMap("webcast_dispatch", new DispatchActionHandler());
        }
        registerSchemaHandlerMap("webcast_horizon_xtab", this.horizonXTabActionHandler);
        registerSchemaHandlerMap("webcast_lynxview", ((IHybridSchemaHandlerService) ServiceManager.LJIIJ(IHybridSchemaHandlerService.class)).getLynxViewSchemaHandler(), BaseSchemaModel.class);
        registerSchemaHandlerMap("webcast_webview", ((IHybridSchemaHandlerService) ServiceManager.LJIIJ(IHybridSchemaHandlerService.class)).getWebViewSchemaHandler(), BaseSchemaModel.class);
        registerSchemaHandlerMap("webcast_fast_live", new FastStartLiveActionHandler());
        registerSchemaHandlerMap("webcast_open_live", new OpenLiveTakePageActionHandler());
        LivePluginSPIManager livePluginSPIManager = LivePluginSPIManager.LJFF;
        C14NB c14nb = new C14NB() { // from class: X.0niB
            @Override // X.C14NB
            public final void LIZ() {
                this.LIZ.registerSchemaHandlerMap("webcast_open_live_visible_page", ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getOpenLiveVisiblePageActionHandler());
            }
        };
        livePluginSPIManager.getClass();
        LivePluginSPIManager.LJ(c14nb);
        registerSchemaHandlerMap("webcast_open_mini_game_app", new MiniGameAppActionHandler());
        registerSchemaHandlerMap("webcast_gamecp_audience_detail", new AudienceGamePromoteDetailActionHandler());
        registerSchemaHandlerMap("webcast_gamecp_audience_recommend", new AudienceGamePromoteRecommendActionHandler());
        registerSchemaHandlerMap("webcast_gamelive_discovery", new LiveGameDiscoverActionHandler());
        registerSchemaHandlerMap("webcast_group", new LiveGroupActionHandler());
        registerSchemaHandlerMap("cjpay", new CjWithdrawSchemaHandler());
        registerSchemaHandlerMap("webcast_withdraw", new WithdrawSchemaHandler());
        registerSchemaHandlerMap("webcast_ad_popup", new LiveAdComponentHandler());
        registerSchemaHandlerMap("webcast_official_channel_live", new OfficialChannelRoomActionHandler());
        registerSchemaHandlerMap("webcast_cj_modal_webview", new CJH5ModalViewActionHandler());
        registerSchemaHandlerMap("webcast_room_draw", new LiveRoomDrawActionHandler());
        registerSchemaHandlerMap("webcast_vs_show_topic_detail", new VSShowTopicDetailActionHandler());
        registerSchemaHandlerMap("webcast_vs_auto_next_live_room", new VSAutoNextLiveRoomActionHandler());
        registerSchemaHandlerMap("webcast_redirect", ((IHybridSchemaHandlerService) ServiceManager.LJIIJ(IHybridSchemaHandlerService.class)).getRedirectSchemaHandler());
        registerSchemaHandlerMap("webcast_interaction_apply", new LiveInteractApplySchemaHandler());
        registerSchemaHandlerMap("webcast_category", new LiveCategoryActionHandler());
        registerSchemaHandlerMap("webcast_fast_match", new FastMatchRoomActionHandler());
        registerSchemaHandlerMap("webcast_open_ktv_challenge", new OpenKtvChallengeActionHandler());
        registerSchemaHandlerMap("webcast_open_real_time_chorus", new LiveOpenRealtimeChorusActionHandler());
        registerSchemaHandlerMap("webcast_open_video_chorus", new LiveOpenVideoChorusActionHandler());
        registerSchemaHandlerMap("webcast_switch_scene", new MultiLinkBroadcastOrSwtSceneActionHandler());
        registerSchemaHandlerMap("webcast_open_multi_link_panel", new MultiLinkOpenPanelActionHandler());
        registerSchemaHandlerMap("webcast_fast_ktv_live", new FastStartKtvVideoSchemaHandler());
        registerSchemaHandlerMap("webcast_start_self_discipline", new FastStartSelfDisciplineActionHandler());
        registerSchemaHandlerMap("webcast_open_star_wish", new FastStartStarWishActionHandler());
        registerSchemaHandlerMap("webcast_open_emoji_dialog", new LiveOpenEmojiDialogActionHandler());
        registerSchemaHandlerMap("webcast_open_play_mode_panel", new OpenPlayModePanelActionHandler());
        registerSchemaHandlerMap("webcast_open_hight_score", new OpenHighScoreActionHandler());
        registerSchemaHandlerMap("webcast_start_multi_order_sing", new FastStartInteractiveSongActionHandler());
        registerSchemaHandlerMap("webcast_live_cert", new LiveCertActionHandler());
        registerSchemaHandlerMap("webcast_start_ktv_selected_order_tab", new StartKtvOrderTabActionHandler());
        registerSchemaHandlerMap("webcast_start_talkroom_match", new StartTalkRoomMatchActionHandler());
        registerSchemaHandlerMap("webcast_mute_emoji_sound", new LiveMuteEmojiSoundHandler());
        registerSchemaHandlerMap("webcast_music_effect", new LiveMusicEffectHandler());
        registerSchemaHandlerMap("webcast_restart_live", new RestartLiveActionHandler());
        registerSchemaHandlerMap("webcast_open_live_effect_panel", new OpenEffectPanelHandler());
        registerSchemaHandlerMap("webcast_pic_preview", new PreviewPicActionHandler());
        registerSchemaHandlerMap("webcast_start_themed_competition", new FastStartThemedCompetitionActionHandler());
        if (C1408660meT.LIZ.getValue().booleanValue()) {
            registerSchemaHandlerMap("webcast_inroom_share", new LiveInRoomShareActionHandler());
        }
        registerSchemaHandlerMap("webcast_linkmic_dynamic_event", new LinkMicDynamicEventActionHandler());
        registerSchemaHandlerMap("webcast_open_pk_panel", new OpenPkPanelActionHandler());
        registerSchemaHandlerMap("webcast_report_room", new WordAssociateReportHandler());
        registerSchemaHandlerMap("webcast_audience_clarity", new WordAssociateClarityHandler());
        registerSchemaHandlerMap("webcast_audio_report", new WordAssociateAudioReportHandler());
        registerSchemaHandlerMap("webcast_enter_solo_ktv", new SoloKtvSchemaActionHandler());
        registerSchemaHandlerMap("webcast_public_screen_featured_area", new PSSelectedMessageShowHandler());
        registerSchemaHandlerMap("webcast_gift_face_effect_setting", new GiftEffectConfigrationDialogHandler());
        registerSchemaHandlerMap("webcast_open_danmu_game", new OpenDanmuGameActionHandler());
        registerSchemaHandlerMap("webcast_live_mg", new LiveMicroGameHandler());
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean canHandle(Uri uri) {
        if (getHandlerData(uri) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public IBaseSchemaHandler getHandler(Uri uri) {
        C1429120nBT handlerData = getHandlerData(uri);
        if (handlerData != null) {
            return handlerData.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler
    public boolean showUserProfile(String str) {
        lazyInit();
        return this.userProfileActionHandler.handleUserProfile(null, str, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$postReportReason$0(C941030aUE c941030aUE) {
        T t2;
        if (c941030aUE != null && (t2 = c941030aUE.data) != 0 && !TextUtils.isEmpty(((ReportCommitData) t2).desc)) {
            ToastUtil.centerToast(((ReportCommitData) c941030aUE.data).desc);
        }
    }

    public static /* synthetic */ void lambda$postReportReason$1(Throwable th) {
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getErrorMsg());
            Logger.throwException(th);
        }
    }

    public static Activity tryGetActivity(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private void registerSchemaHandlerDataList(IBaseSchemaHandler iBaseSchemaHandler) {
        Class cls;
        if (!(iBaseSchemaHandler instanceof IHandlerWithCallback)) {
            cls = (Class) ((ParameterizedType) iBaseSchemaHandler.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
        } else {
            cls = null;
        }
        this.schemaHandlerDataList.add(new C1429120nBT(iBaseSchemaHandler, cls));
    }

    private void startTime(Uri uri) {
        C1449390niA c1449390niALIZ = C281090AtE.LIZ();
        this.schemaMonitor = c1449390niALIZ;
        if (c1449390niALIZ != null) {
            String host = uri.getHost();
            String string = uri.toString();
            if (LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue()) {
                c1449390niALIZ.LJFF = null;
                c1449390niALIZ.LIZJ = false;
                c1449390niALIZ.LJ = host;
                c1449390niALIZ.LIZLLL = string;
                c1449390niALIZ.LIZLLL("HANDLE_SCHEMA_START");
            }
        }
    }

    private C1429120nBT getHandlerData(Uri uri) {
        String host;
        String string;
        try {
            lazyInit();
            if (this.schemaHandlerDataHashMap.size() == 0) {
                initSchemaHandlerData();
            }
            C1429120nBT c1429120nBT = this.schemaHandlerDataHashMap.get(uri.getHost());
            if (c1429120nBT != null) {
                if (c1429120nBT.LIZ.canHandle(uri)) {
                    return c1429120nBT;
                }
                return null;
            }
            for (C1429120nBT c1429120nBT2 : this.schemaHandlerDataList) {
                if (c1429120nBT2.LIZ.canHandle(uri)) {
                    return c1429120nBT2;
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sc.liv23", "ghand", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveActionHandlerImpl", th);
            int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
            if (uri != null) {
                host = uri.getHost();
                string = uri.toString();
            } else {
                host = "null";
                string = "uri is null";
            }
            C925520a5D.LIZ(code, "getHandlerData", host, string, th.getMessage());
            return null;
        }
    }

    public static Map<String, Object> getQueryParamsMap(Uri uri) {
        String str;
        if (uri == null) {
            return Collections.EMPTY_MAP;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery != null && !encodedQuery.isEmpty()) {
            HashMap map = new HashMap();
            for (String str2 : encodedQuery.split("&")) {
                String[] strArrSplit = str2.split("=");
                StringBuilder sb = new StringBuilder();
                if (strArrSplit.length == 2) {
                    str = strArrSplit[0];
                    sb.append(strArrSplit[1]);
                } else {
                    str = "";
                }
                if (strArrSplit.length > 2) {
                    str = strArrSplit[0];
                    for (int i = 1; i < strArrSplit.length; i++) {
                        sb.append(strArrSplit[i]);
                        sb.append("=");
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
            return map;
        }
        return Collections.EMPTY_MAP;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean predicateCanHandle(Uri uri) {
        String host;
        String string;
        try {
            lazyInit();
            if (this.schemaHandlerDataHashMap.size() == 0) {
                initSchemaHandlerData();
            }
            if (this.schemaHandlerDataHashMap.get(uri.getHost()) != null) {
                return true;
            }
            Iterator<C1429120nBT> it = this.schemaHandlerDataList.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ.canHandle(uri)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sc.liv23", "pre25canh", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveActionHandlerImpl", th);
            int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
            if (uri != null) {
                host = uri.getHost();
                string = uri.toString();
            } else {
                host = "null";
                string = "uri is null";
            }
            C925520a5D.LIZ(code, "getHandlerData", host, string, th.getMessage());
            return false;
        }
    }

    private C1449460niH rewriteUriSchema(Uri uri) {
        String host;
        String host2;
        C1449460niH c1449460niH = new C1449460niH();
        c1449460niH.LIZIZ = uri;
        try {
            List<String> list = C915130ZoS.LIZ;
            if (new SSettingKey<Boolean>() { // from class: X.0niF
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && uri != null && (host = uri.getHost()) != null && StringsKt__StringsJVMKt.startsWith$default(host, "webcast_", false, 2, null)) {
                List<? extends C0CUP> value = C914980ZoD.LIZ.getValue();
                if (value != null) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        it.next();
                        List<String> list2 = C915130ZoS.LIZ;
                        if (uri != null) {
                            host2 = uri.getHost();
                        } else {
                            host2 = null;
                        }
                        if (Intrinsics.areEqual(host2, (Object) null) && C915130ZoS.LIZIZ(uri, null)) {
                            c1449460niH.LIZ = true;
                            c1449460niH.LIZIZ = uri;
                            return c1449460niH;
                        }
                    }
                }
                Uri uriLIZJ = C915130ZoS.LIZJ(uri);
                c1449460niH.LIZ = false;
                c1449460niH.LIZIZ = uriLIZJ;
                if (uriLIZJ != null) {
                    new StringBuilder();
                    ALogger.i("LiveActionHandlerImpl", O.C("replace uri=", uriLIZJ.toString()));
                    return c1449460niH;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.liv23", "rew1urisc", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveActionHandlerImpl", e);
        }
        return c1449460niH;
    }

    private void registerSchemaHandlerDataList(IBaseSchemaHandler iBaseSchemaHandler, Class cls) {
        this.schemaHandlerDataList.add(new C1429120nBT(iBaseSchemaHandler, cls));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean openRoom(Context context, C1IE6 c1ie6) {
        lazyInit();
        return this.roomActionHandler.handleEnterRoom(context, c1ie6);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean handleWithoutHost(Context context, String str) {
        C1449460niH c1449460niHRewriteUriSchema = rewriteUriSchema(Uri.parse(str));
        if (c1449460niHRewriteUriSchema.LIZ) {
            return true;
        }
        return handleSchemaNew(context, c1449460niHRewriteUriSchema.LIZIZ, false, null, null);
    }

    public void registerSchemaHandlerMap(String str, IBaseSchemaHandler iBaseSchemaHandler) {
        this.schemaHandlerDataHashMap.put(str, new C1429120nBT(iBaseSchemaHandler, (Class) ((ParameterizedType) iBaseSchemaHandler.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0]));
    }

    private void registerSchemaHandlerMap(List<String> list, IBaseSchemaHandler iBaseSchemaHandler) {
        if (list.isEmpty()) {
            return;
        }
        Class cls = (Class) ((ParameterizedType) iBaseSchemaHandler.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.schemaHandlerDataHashMap.put(it.next(), new C1429120nBT(iBaseSchemaHandler, cls));
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean handle(Context context, String str) {
        C1449460niH c1449460niHRewriteUriSchema = rewriteUriSchema(Uri.parse(str));
        if (c1449460niHRewriteUriSchema.LIZ) {
            return true;
        }
        return handleSchemaNew(context, c1449460niHRewriteUriSchema.LIZIZ, true, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean handleSystemSchema(android.content.Context r14, android.net.Uri r15) {
        /*
            r13 = this;
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r2.<init>(r0)
            r2.setData(r15)
            android.content.pm.PackageManager r9 = r14.getPackageManager()
            r5 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            r4 = 1
            r1 = 0
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L6e
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r1] = r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L6e
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r1, r0)
            r0 = -2078864983(0xffffffff841709a9, float:-1.77544E-36)
            r12.setHashTokenValue(r0)
            r12.psm = r1
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L59:
            if (r0 == 0) goto L6d
            int r0 = r0.size()
            if (r0 <= 0) goto L6d
            java.lang.String r1 = "open_url"
            java.lang.String r0 = r15.toString()
            r2.putExtra(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r14, r2)
        L6d:
            return r4
        L6e:
            java.util.List r0 = r9.queryIntentActivities(r2, r3)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.LiveActionHandlerImpl.handleSystemSchema(android.content.Context, android.net.Uri):boolean");
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean handle(Context context, Uri uri) {
        C1449460niH c1449460niHRewriteUriSchema = rewriteUriSchema(uri);
        if (c1449460niHRewriteUriSchema.LIZ) {
            return true;
        }
        return handleSchemaNew(context, c1449460niHRewriteUriSchema.LIZIZ, true, null, null);
    }

    private boolean handleHttpSchema(Context context, Uri uri) {
        boolean z;
        boolean z2;
        boolean z3;
        IFullScreenWebPageBuilder iFullScreenWebPageBuilderBuildFullScreenWebPage = ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(context, uri.toString());
        try {
            String queryParameter = uri.getQueryParameter("request_code");
            Objects.requireNonNull(queryParameter);
            IFullScreenWebPageBuilder requestCode = iFullScreenWebPageBuilderBuildFullScreenWebPage.setRequestCode(Integer.parseInt(queryParameter));
            String queryParameter2 = uri.getQueryParameter("show_back");
            Objects.requireNonNull(queryParameter2);
            boolean z4 = false;
            if (C918490Zts.LIZLLL(queryParameter2) == 1) {
                z = true;
            } else {
                z = false;
            }
            IFullScreenWebPageBuilder showBack = requestCode.setShowBack(z);
            String queryParameter3 = uri.getQueryParameter("enable_share");
            Objects.requireNonNull(queryParameter3);
            if (C918490Zts.LIZLLL(queryParameter3) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            IFullScreenWebPageBuilder enableShare = showBack.setEnableShare(z2);
            String queryParameter4 = uri.getQueryParameter("hide_nav_bar");
            Objects.requireNonNull(queryParameter4);
            if (C918490Zts.LIZLLL(queryParameter4) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            IFullScreenWebPageBuilder hideNavBar = enableShare.setHideNavBar(z3);
            String queryParameter5 = uri.getQueryParameter("hide_status_bar");
            Objects.requireNonNull(queryParameter5);
            if (C918490Zts.LIZLLL(queryParameter5) == 1) {
                z4 = true;
            }
            hideNavBar.setHideStatusBar(z4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.liv23", "hhtsc", "java/lang/Exception", ProfileManager.VERSION);
        }
        iFullScreenWebPageBuilderBuildFullScreenWebPage.jump();
        return true;
    }

    private void registerSchemaHandlerMap(String str, IBaseSchemaHandler iBaseSchemaHandler, Class cls) {
        this.schemaHandlerDataHashMap.put(str, new C1429120nBT(iBaseSchemaHandler, cls));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler, com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public <R> boolean handle(Context context, Uri uri, IBaseCallbackSchemaHandler.SchemaCallback<R> schemaCallback) {
        C1449460niH c1449460niHRewriteUriSchema = rewriteUriSchema(uri);
        if (c1449460niHRewriteUriSchema.LIZ) {
            return true;
        }
        return handleSchemaNew(context, c1449460niHRewriteUriSchema.LIZIZ, true, null, schemaCallback);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        C1449460niH c1449460niHRewriteUriSchema = rewriteUriSchema(uri);
        if (c1449460niHRewriteUriSchema.LIZ) {
            return true;
        }
        return handleSchemaNew(context, c1449460niHRewriteUriSchema.LIZIZ, false, onDismissListener, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler
    public boolean showUserProfile(String str, String str2, Map<String, String> map) {
        lazyInit();
        return this.userProfileActionHandler.handleUserProfile(null, str, str2, map);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public boolean showUserProfileExt(Context context, String str, String str2, Map<String, String> map) {
        lazyInit();
        return this.userProfileActionHandler.handleUserProfile(context, str, str2, map);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler
    public void postReportReason(long j, long j2, long j3, String str) {
        C1713006gX.LIZLLL().getClass();
        ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).postReportReasons(j, j2, j3, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS187S0000000_30(4), new AConsumerS187S0000000_30(5));
    }

    private BaseSchemaModel checkSchemaSecurity(Context context, Uri uri, JSONObject jSONObject, C1429120nBT c1429120nBT, Map<String, Object> map) {
        if (uri == null) {
            return null;
        }
        BaseSchemaModel baseSchemaModel = (BaseSchemaModel) GsonProtectorUtils.fromJson(C0E5W.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), (Class) c1429120nBT.LIZIZ);
        C1449420niD c1449420niD = new SSettingKey<C1449410niC>() { // from class: X.0niD
            {
                new C1449410niC();
                new C1449410niC();
            }
        };
        ArrayList<C1449430niE> arrayListLIZJ = c1449420niD.getValue().LIZJ();
        if (c1449420niD.getValue().LIZ() && arrayListLIZJ != null && uri.getHost() != null) {
            Iterator<C1449430niE> it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                C1449430niE next = it.next();
                if (next != null && next.LIZ() != null && TextUtils.equals(uri.getHost(), next.LIZ())) {
                    if (new SSettingKey<C1449410niC>() { // from class: X.0niD
                        {
                            new C1449410niC();
                            new C1449410niC();
                        }
                    }.getValue().LIZIZ()) {
                        Boolean boolCheckSubSchemeSecurity = ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).checkSubSchemeSecurity(context, uri.toString());
                        ALogger.i("LiveActionHandlerImpl", uri.toString());
                        if (!boolCheckSubSchemeSecurity.booleanValue()) {
                            return null;
                        }
                        Object obj = map.get("is_from_deeplink");
                        String schema = baseSchemaModel.getSchema();
                        if (schema != null && obj != null && (obj instanceof String)) {
                            Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                            builderBuildUpon.appendQueryParameter("is_from_deeplink", obj.toString());
                            Uri uriBuild = builderBuildUpon.build();
                            if (uriBuild != null) {
                                baseSchemaModel.setSchema(uriBuild.toString());
                            }
                        } else {
                            return baseSchemaModel;
                        }
                    } else {
                        Boolean boolCheckSubSchemeSecurity2 = ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).checkSubSchemeSecurity(context, uri.toString());
                        ALogger.i("LiveActionHandlerImpl", uri.toString());
                        if (!boolCheckSubSchemeSecurity2.booleanValue()) {
                            return null;
                        }
                        return baseSchemaModel;
                    }
                }
            }
            return baseSchemaModel;
        }
        if (baseSchemaModel != null) {
        }
        return baseSchemaModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Safety url = ");
        sb.append(baseSchemaModel.getSchema());
        ALogger.i("LiveActionHandlerImpl", StringBuilderCache.release(sb));
        return baseSchemaModel;
    }

    private <R> boolean handleSchemaNew(Context context, Uri uri, boolean z, DialogInterface.OnDismissListener onDismissListener, IBaseCallbackSchemaHandler.SchemaCallback<R> schemaCallback) {
        Context contextTryGetActivity;
        String host;
        String string;
        List<String> list;
        BaseSchemaModel baseSchemaModelCheckSchemaSecurity;
        String scheme;
        boolean zHandle;
        if (!LiveInnerIndependentManager.LIZ.LIZ() || (contextTryGetActivity = tryGetActivity(context)) == null) {
            contextTryGetActivity = context;
        }
        try {
            lazyInit();
            if (uri != null && uri.toString() != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uri", uri.toString());
                    C299160BhH.LIZ("handle_schema", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.liv23", "hscne", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            list = C915130ZoS.LIZ;
            baseSchemaModelCheckSchemaSecurity = null;
            if (uri != null) {
                scheme = uri.getScheme();
            } else {
                scheme = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sc.liv23", "hscne", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveActionHandlerImpl", th);
            int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
            if (uri != null) {
                host = uri.getHost();
                string = uri.toString();
            } else {
                host = "null";
                string = "uri is null";
            }
            C925520a5D.LIZ(code, "handleSchemaNew", host, string, th.getMessage());
        }
        if (CollectionsKt___CollectionsKt.contains(list, scheme)) {
            return handleSystemSchema(contextTryGetActivity, uri);
        }
        startTime(uri);
        String scheme2 = uri.getScheme();
        if (z && (TextUtils.equals(scheme2, "http") || TextUtils.equals(scheme2, "https"))) {
            return handleHttpSchema(contextTryGetActivity, uri);
        }
        C1449390niA c1449390niA = this.schemaMonitor;
        if (c1449390niA != null) {
            c1449390niA.LIZLLL("GET_HANDLER_START");
        }
        C1429120nBT handlerData = getHandlerData(uri);
        C1449390niA c1449390niA2 = this.schemaMonitor;
        if (c1449390niA2 != null) {
            c1449390niA2.LIZLLL("GET_HANDLER_END");
        }
        if (handlerData != null) {
            IBaseSchemaHandler<?> iBaseSchemaHandler = handlerData.LIZ;
            if (iBaseSchemaHandler instanceof IHandlerWithCallback) {
                C1449390niA c1449390niA3 = this.schemaMonitor;
                if (c1449390niA3 != null) {
                    c1449390niA3.LIZLLL("START_HANDLE");
                }
                boolean zHandleAction = ((IHandlerWithCallback) iBaseSchemaHandler).handleAction(contextTryGetActivity, uri, onDismissListener);
                C1449390niA c1449390niA4 = this.schemaMonitor;
                if (c1449390niA4 != null && zHandleAction) {
                    c1449390niA4.LIZLLL("END_HANDLE_METHOD");
                    this.schemaMonitor.LJI();
                }
                return zHandleAction;
            }
            if (handlerData.LIZIZ != null) {
                Map<String, Object> queryParamsMap = getQueryParamsMap(uri);
                baseSchemaModelCheckSchemaSecurity = checkSchemaSecurity(contextTryGetActivity, uri, new JSONObject(queryParamsMap), handlerData, queryParamsMap);
                if (baseSchemaModelCheckSchemaSecurity == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("security false ___ uri = ");
                    sb.append(uri.toString());
                    ALogger.i("LiveActionHandlerImpl", StringBuilderCache.release(sb));
                    return false;
                }
                baseSchemaModelCheckSchemaSecurity.setUri(uri);
            }
            C1449390niA c1449390niA5 = this.schemaMonitor;
            if (c1449390niA5 != null) {
                c1449390niA5.LIZLLL("START_HANDLE");
            }
            if (iBaseSchemaHandler instanceof IBaseCallbackSchemaHandler) {
                zHandle = ((IBaseCallbackSchemaHandler) iBaseSchemaHandler).handle(contextTryGetActivity, baseSchemaModelCheckSchemaSecurity, schemaCallback).booleanValue();
            } else {
                zHandle = iBaseSchemaHandler.handle(contextTryGetActivity, baseSchemaModelCheckSchemaSecurity);
            }
            C1449390niA c1449390niA6 = this.schemaMonitor;
            if (c1449390niA6 != null && zHandle) {
                c1449390niA6.LIZLLL("END_HANDLE_METHOD");
                this.schemaMonitor.LJI();
            }
            return zHandle;
        }
        if (!z || !((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().handleSchema(contextTryGetActivity, uri.toString(), new Bundle())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    public void openUserProfile(Context context, String str, IRoom iRoom, String str2, Long l, Map<String, String> map, Map<String, String> map2) {
        showUserProfileExt(context, str, null, map2);
    }
}
