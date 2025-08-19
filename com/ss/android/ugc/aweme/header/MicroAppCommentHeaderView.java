package com.ss.android.ugc.aweme.header;

import X.C12EV;
import X.C19818112Zc;
import X.C19868312hi;
import X.C19L0;
import X.C1IUN;
import X.C21564919Ky;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.experiment.MiniAppAnchorPreloadConfigAB;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppAnchorSubtitle;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.a;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MicroAppCommentHeaderView extends AbsCommentHeaderView {
    public MiniAppAnchorSubtitle A;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10333m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10334t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f21;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.MICRO_APP;
    }

    public final RemoteImageView LJJIFFI() {
        return (RemoteImageView) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        if (this.A != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_video_second_info_show", LJJI(), "com.ss.android.ugc.aweme.header.MicroAppCommentHeaderView", "com.ss.android.ugc.aweme.header.MicroAppCommentHeaderView", "reportDoubleLineShow", "()V", "0");
        }
    }

    public final Map<String, String> LJJII() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1IUN c1iun = C1IUN.LIZJ;
        String strE = c1iun.E();
        if (strE != null) {
            linkedHashMap.put("search_keyword", strE);
        }
        linkedHashMap.put("search_result_id", C21564919Ky.LIZJ(LIZLLL()));
        ItemMobParam itemMobParamR = c1iun.r();
        if (itemMobParamR == null || (str = itemMobParamR.LJIIL) == null) {
            str = "";
        }
        linkedHashMap.put("search_id", str);
        return linkedHashMap;
    }

    public final Map<String, String> LJJI() {
        String strLJII;
        String miniGamePosition;
        String miniGameLocation;
        String str;
        String type;
        String showNumberType;
        String openUrl;
        JSONObject bdpLog;
        MicroAppInfo microAppInfo = LIZLLL().getMicroAppInfo();
        if (microAppInfo == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (StringUtilsKt.isNonNullOrEmpty(LJII())) {
            strLJII = LJII();
        } else {
            strLJII = "video_page";
        }
        String miniGameScene = Scene.FEED_COMMENT_DETAIL;
        String strLJI = LJI();
        if (!microAppInfo.isGame()) {
            miniGamePosition = "comment_page";
            miniGameLocation = "comment_page";
        } else {
            MiniGameEventUtils miniGameEventUtils = MiniGameEventUtils.INSTANCE;
            miniGameEventUtils.getMiniGameEnterFrom(LIZLLL(), strLJII);
            miniGamePosition = miniGameEventUtils.getMiniGamePosition(LIZLLL(), "", LJII(), "comment_page");
            Aweme awemeLIZLLL = LIZLLL();
            Intrinsics.checkNotNull(miniGameScene);
            miniGameScene = miniGameEventUtils.getMiniGameScene(awemeLIZLLL, miniGameScene);
            miniGameLocation = miniGameEventUtils.getMiniGameLocation(LIZLLL(), "", LJII(), "comment_page");
            strLJI = miniGameEventUtils.getMiniGameLaunchFrom(LIZLLL(), strLJI);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLJI);
        eventMapBuilderNewBuilder.appendParam("position", miniGamePosition);
        eventMapBuilderNewBuilder.appendParam("launch_from", strLJI);
        eventMapBuilderNewBuilder.appendParam("location", miniGameLocation);
        eventMapBuilderNewBuilder.appendParam(com.bytedance.scene.Scene.SCENE_SERVICE, miniGameScene);
        eventMapBuilderNewBuilder.appendParam("group_id", LIZLLL().getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", LIZLLL().getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("impr_id", LIZLLL().getRequestId());
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IOpenPlatformDevelopModeService iOpenPlatformDevelopModeService = (IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class));
        if (iOpenPlatformDevelopModeService != null && iOpenPlatformDevelopModeService.isSandboxMpInDevelopMode(microAppInfo.getAppId())) {
            str = "sandbox";
        } else if (microAppInfo.isApp()) {
            str = "micro_app";
        } else {
            str = "micro_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
        eventMapBuilderNewBuilder.appendParam("mp_id", microAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", microAppInfo.getName());
        eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", strLJI);
        eventMapBuilderNewBuilder.appendParam("enter_position", "comment_page");
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C21564919Ky.LIZ(eventMapBuilderNewBuilder, LIZLLL());
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(LIZLLL(), eventMapBuilderNewBuilder);
        if (microAppInfo.isGame()) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) MiniGameEventUtils.INSTANCE.getMiniGameAdParams(LIZLLL()));
        }
        eventMapBuilderNewBuilder.appendParam("is_outer", C21564919Ky.LIZIZ(LJIIIZ(), LJII()));
        MiniAppAnchorSubtitle miniAppAnchorSubtitle = this.A;
        if (miniAppAnchorSubtitle == null || (type = miniAppAnchorSubtitle.getType()) == null) {
            type = "";
        }
        eventMapBuilderNewBuilder.appendParam("info_type", type);
        MiniAppAnchorSubtitle miniAppAnchorSubtitle2 = this.A;
        if (miniAppAnchorSubtitle2 == null || (showNumberType = miniAppAnchorSubtitle2.getShowNumberType()) == null) {
            showNumberType = "";
        }
        eventMapBuilderNewBuilder.appendParam("show_number_type", showNumberType);
        if (microAppInfo.isGame()) {
            AnchorInfo anchorInfo = LIZLLL().getAnchorInfo();
            if (anchorInfo != null) {
                openUrl = anchorInfo.getOpenUrl();
            } else {
                openUrl = null;
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            SchemaInfo schemaInfo = SchemaInfo.Companion.parse(openUrl);
            if (schemaInfo != null && (bdpLog = schemaInfo.getBdpLog()) != null) {
                if (bdpLog.has("comm_task_source")) {
                    eventMapBuilderNewBuilder.appendParam("comm_task_source", bdpLog.opt("comm_task_source"));
                }
                if (bdpLog.has("comm_task_id")) {
                    eventMapBuilderNewBuilder.appendParam("comm_task_id", bdpLog.opt("comm_task_id"));
                }
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) LJJII();
            for (String str2 : linkedHashMap.keySet()) {
                String str3 = (String) linkedHashMap.get(str2);
                if (str3 == null) {
                    str3 = "";
                }
                eventMapBuilderNewBuilder.appendParam(str2, str3);
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00de  */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.MicroAppCommentHeaderView.LIZIZ():void");
    }

    public final void LJJ(MicroAppInfo microAppInfo) throws JSONException {
        String strLJII;
        String strBuildSchema;
        UrlModel icon;
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(UIUtils.dip2Px(this.a, 2.0f));
        Intrinsics.checkNotNullExpressionValue(roundingParamsFromCornersRadius, "fromCornersRadius(...)");
        LJJIFFI().getHierarchy().setRoundingParams(roundingParamsFromCornersRadius);
        AnchorInfo anchorInfo = LIZLLL().getAnchorInfo();
        if (anchorInfo != null && (icon = anchorInfo.getIcon()) != null) {
            FrescoHelper.LJIIJJI(icon, LJJIFFI());
        } else {
            FrescoHelper.bindDrawableResource(LJJIFFI(), R.drawable.icon_micro_app_comment);
        }
        String strLJII2 = "video_page";
        if (!StringUtilsKt.isNonNullOrEmpty(LJII())) {
            strLJII = "video_page";
        } else {
            strLJII = LJII();
        }
        if (!MiniAppAnchorPreloadConfigAB.INSTANCE.getCommentAnchorPreloadDisable(strLJII)) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(BdpApiUtils.buildSchema(microAppInfo));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("entrance_form", UGCMonitor.TYPE_VIDEO);
            if (StringUtilsKt.isNonNullOrEmpty(LJII())) {
                strLJII2 = LJII();
            }
            jSONObject.put("enter_from_merge", strLJII2);
            jSONObject.put("enter_position", "comment_page");
            String FEED_COMMENT_DETAIL = Scene.FEED_COMMENT_DETAIL;
            jSONObject.put(com.bytedance.scene.Scene.SCENE_SERVICE, FEED_COMMENT_DETAIL);
            jSONObject.put("launch_from", strLJII);
            jSONObject.put("location", "comment_page");
            builder.bdpLog(jSONObject);
            Intrinsics.checkNotNullExpressionValue(FEED_COMMENT_DETAIL, "FEED_COMMENT_DETAIL");
            builder.scene(FEED_COMMENT_DETAIL);
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild == null || (strBuildSchema = schemaInfoBuild.toSchema()) == null) {
                strBuildSchema = BdpApiUtils.buildSchema(microAppInfo);
            }
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            if (service != null) {
                service.preloadMiniApp(strBuildSchema);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) throws JSONException {
        MicroAppInfo microAppInfo;
        String miniGameEnterFrom;
        String miniGamePosition;
        String miniGameLocation;
        String channelName;
        InterfaceC1057970dWq interfaceC1057970dWq;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!LJIIL() || (microAppInfo = LIZLLL().getMicroAppInfo()) == null) {
            return false;
        }
        String strBuildSchema = BdpApiUtils.buildSchema(microAppInfo);
        Intrinsics.checkNotNull(strBuildSchema);
        String strLIZIZ = C12EV.LIZIZ(LIZLLL(), strBuildSchema);
        if (StringUtilsKt.isNonNullOrEmpty(LJII())) {
            miniGameEnterFrom = LJII();
        } else {
            miniGameEnterFrom = "video_page";
        }
        String element = Scene.FEED_COMMENT_DETAIL;
        String strLJI = LJI();
        if (!microAppInfo.isGame()) {
            miniGamePosition = "comment_page";
            miniGameLocation = "comment_page";
        } else {
            MiniGameEventUtils miniGameEventUtils = MiniGameEventUtils.INSTANCE;
            miniGameEnterFrom = miniGameEventUtils.getMiniGameEnterFrom(LIZLLL(), miniGameEnterFrom);
            miniGamePosition = miniGameEventUtils.getMiniGamePosition(LIZLLL(), "", LJII(), "comment_page");
            Aweme awemeLIZLLL = LIZLLL();
            Intrinsics.checkNotNullExpressionValue(element, "element");
            element = miniGameEventUtils.getMiniGameScene(awemeLIZLLL, element);
            miniGameLocation = miniGameEventUtils.getMiniGameLocation(LIZLLL(), "", LJII(), "comment_page");
            strLJI = miniGameEventUtils.getMiniGameLaunchFrom(LIZLLL(), strLJI);
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(miniGameEnterFrom);
        builder.position(miniGamePosition);
        builder.groupId(LIZLLL().getAid());
        builder.scene(element);
        ExtraParams extraParamsBuild = builder.build();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", miniGameEnterFrom);
        jSONObject.put("launch_from", strLJI);
        jSONObject.put("location", miniGameLocation);
        jSONObject.put(com.bytedance.scene.Scene.SCENE_SERVICE, element);
        jSONObject.put("position", miniGamePosition);
        jSONObject.put("entrance_form", UGCMonitor.TYPE_VIDEO);
        jSONObject.put("enter_from_merge", strLJI);
        jSONObject.put("enter_position", "comment_page");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ == null || (channelName = awemeRawAdLIZIZ.getChannelName()) == null) {
            channelName = "natural";
        }
        jSONObject.put("is_ad_channel", channelName);
        if (!TextUtils.isEmpty(LIZLLL().getAuthorUid())) {
            jSONObject.put("author_id", LIZLLL().getAuthorUid());
        }
        jSONObject.put("impr_id", LIZLLL().getRequestId());
        jSONObject.put("is_outer", C21564919Ky.LIZIZ(LJIIIZ(), LJII()));
        if (microAppInfo.isGame()) {
            for (Map.Entry<String, String> entry : MiniGameEventUtils.INSTANCE.getMiniGameAdParams(LIZLLL()).entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) LJJII();
            for (String str : linkedHashMap.keySet()) {
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put(str, obj);
            }
        }
        String strSchemaAppendEntranceParams = BdpApiUtils.schemaAppendEntranceParams(strLIZIZ, jSONObject);
        IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
        Intrinsics.checkNotNullExpressionValue(element, "element");
        a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi(element, miniGameLocation, strLJI, UGCMonitor.TYPE_VIDEO, strLJI, "comment_page", DistributeType.NATIVE));
        aVarLIZIZ.LIZ = strSchemaAppendEntranceParams;
        aVarLIZIZ.LIZIZ = extraParamsBuild;
        aVarLIZIZ.LIZJ = LJJII();
        String str2 = null;
        if (aVarLIZIZ.LIZ(this.a, null) && (interfaceC1057970dWq = this.c) != null) {
            interfaceC1057970dWq.LIZ();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", LJJI(), "com.ss.android.ugc.aweme.header.MicroAppCommentHeaderView", "com.ss.android.ugc.aweme.header.MicroAppCommentHeaderView", "onItemClick", "(Landroid/view/View;)Z", "0");
        if (LJ().LIZ(LIZLLL())) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("anchor", AwemeRawAdExtensions.LIZIZ(LIZLLL()), "click", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
            C19L0 c19l0LJ = LJ();
            Context context = this.a;
            Aweme awemeLIZLLL2 = LIZLLL();
            if (TextUtils.equals(LJI(), "general_search")) {
                str2 = "comment_first_ad";
            }
            c19l0LJ.LIZIZ(context, awemeLIZLLL2, str2);
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroAppCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 365));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 371));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 372));
        this.f10333m = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 370));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 376));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 368));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 375));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 369));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 373));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 366));
        this.f10334t = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 374));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 367));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 377));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 379));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 381));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 380));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 378));
    }
}
