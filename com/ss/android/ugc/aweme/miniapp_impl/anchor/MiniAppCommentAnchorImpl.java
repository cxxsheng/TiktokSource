package com.ss.android.ugc.aweme.miniapp_impl.anchor;

import X.C1028800cln;
import X.C1031970cqu;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C12EV;
import X.C1979107iM;
import X.C19818112Zc;
import X.C19868312hi;
import X.C19L0;
import X.InterfaceC1028780cll;
import X.InterfaceC1028790clm;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppAnchorSubtitle;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniAppCommentAnchorImpl implements ICommentAnchorService {
    public static volatile MiniAppCommentAnchorImpl LIZ;

    public static MiniAppCommentAnchorImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (MiniAppCommentAnchorImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppCommentAnchorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.MICRO_APP;
    }

    public final VideoCommentPageParam LJIILL(InterfaceC1028790clm interfaceC1028790clm) {
        if (interfaceC1028790clm instanceof VideoCommentPageParam) {
            return (VideoCommentPageParam) interfaceC1028790clm;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            X.1IUN r3 = X.C1IUN.LIZJ
            java.lang.String r1 = r3.E()
            if (r1 == 0) goto L12
            java.lang.String r0 = "search_keyword"
            r4.put(r0, r1)
        L12:
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r3.r()
            if (r0 == 0) goto L5a
            boolean r1 = r0.LJJIJL
            r0 = 1
            if (r1 != r0) goto L5a
        L1d:
            java.lang.String r2 = ""
            if (r0 == 0) goto L3e
            java.lang.String r1 = r6.getAid()
            if (r1 != 0) goto L28
        L27:
            r1 = r2
        L28:
            java.lang.String r0 = "search_result_id"
            r4.put(r0, r1)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r3.r()
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.LJIIL
            if (r0 == 0) goto L38
            r2 = r0
        L38:
            java.lang.String r0 = "search_id"
            r4.put(r0, r2)
            return r4
        L3e:
            r3.r()
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r6.getMixInfo()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r6.getMixInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.mixId
            if (r1 != 0) goto L28
            goto L27
        L53:
            java.lang.String r1 = r6.getAid()
            if (r1 != 0) goto L28
            goto L27
        L5a:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppCommentAnchorImpl.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LIZLLL(serviceParam, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LIZ(serviceParam, anchorInfo);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LIZIZ(serviceParam, anchorInfo);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LIZJ(serviceParam, anchorInfo);
        return null;
    }

    public final String LJIILIIL(VideoCommentPageParam videoCommentPageParam, String eventType) {
        int currentIndex;
        FeedPlayerContext feedPlayerContext;
        C1979107iM c1979107iM;
        BaseListFragmentPanel baseListFragmentPanel;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Object feedPlayerContext2 = null;
        if (videoCommentPageParam != null) {
            feedPlayerContext2 = videoCommentPageParam.getFeedPlayerContext();
        }
        if ((feedPlayerContext2 instanceof FeedPlayerContext) && (feedPlayerContext = (FeedPlayerContext) feedPlayerContext2) != null && (c1979107iM = feedPlayerContext.LIZ) != null && (baseListFragmentPanel = c1979107iM.LIZ) != null) {
            currentIndex = baseListFragmentPanel.getCurrentIndex();
        } else {
            currentIndex = -1;
        }
        if (Intrinsics.areEqual(eventType, "homepage_square") && currentIndex == 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LJIIJ(EventMapBuilder builder, Aweme aweme) {
        String logExtra;
        AnchorInfo anchorInfo;
        String logExtra2;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            HashMap map = new HashMap();
            String str = "";
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                logExtra = "";
            }
            HashMap map2 = (HashMap) GsonUtil.fromJson(logExtra, (Class) new HashMap().getClass());
            if (map2 != null) {
                map.putAll(map2);
            }
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra2 = anchorInfo.getLogExtra()) != null) {
                str = logExtra2;
            }
            HashMap map3 = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
            if (map3 != null) {
                map.putAll(map3);
            }
            if (!map.isEmpty()) {
                String json = GsonUtil.toJson(map);
                builder.appendParam("log_extra", json);
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                            builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.an.min36", "apanclex", "java/lang/ClassCastException", ProfileManager.VERSION);
                    C1053000dOp.LJFF("CommentHeaderWidgetV2:" + e + "  " + json);
                }
            }
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.an.min36", "apanclex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1053000dOp.LJFF("CommentHeaderWidgetV2 , parse json error " + e2);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.an.min36", "apanclex", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJFF("CommentHeaderWidgetV2:" + e3);
        }
    }

    public final Map LJIIL(InterfaceC1028790clm interfaceC1028790clm, Aweme aweme, String str) {
        MicroAppInfo microAppInfo;
        String enterFrom;
        String extra;
        boolean z;
        String strOptString;
        boolean z2;
        String str2;
        String type;
        String showNumberType;
        if (aweme != null && (microAppInfo = aweme.getMicroAppInfo()) != null) {
            String str3 = Scene.FEED_COMMENT_DETAIL;
            VideoCommentPageParam videoCommentPageParamLJIILL = LJIILL(interfaceC1028790clm);
            String str4 = "";
            if (videoCommentPageParamLJIILL == null || (enterFrom = videoCommentPageParamLJIILL.getEnterFrom()) == null) {
                enterFrom = "";
            }
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            MiniAppAnchorSubtitle miniAppAnchorSubtitle = null;
            if (anchorInfo != null) {
                extra = anchorInfo.getExtra();
            } else {
                extra = null;
            }
            boolean z3 = true;
            if (extra != null && extra.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!(!z)) {
                extra = null;
            }
            if (extra != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(extra).optJSONObject(MiPushMessage.KEY_EXTRA);
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("sub_title", "");
                    } else {
                        strOptString = null;
                    }
                    if (strOptString != null && strOptString.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!(!z2)) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        miniAppAnchorSubtitle = (MiniAppAnchorSubtitle) GsonUtil.fromJson(strOptString, MiniAppAnchorSubtitle.class);
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.an.min36", "pamiappsub2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("position", "comment_page");
            eventMapBuilderNewBuilder.appendParam("launch_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("location", "comment_page");
            eventMapBuilderNewBuilder.appendParam(com.bytedance.scene.Scene.SCENE_SERVICE, str3);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IOpenPlatformDevelopModeService iOpenPlatformDevelopModeService = (IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class));
            if (iOpenPlatformDevelopModeService == null || !iOpenPlatformDevelopModeService.isSandboxMpInDevelopMode(microAppInfo.getAppId())) {
                z3 = false;
            }
            if (z3) {
                str2 = "sandbox";
            } else if (microAppInfo.isApp()) {
                str2 = "micro_app";
            } else {
                str2 = "micro_game";
            }
            eventMapBuilderNewBuilder.appendParam("_param_for_special", str2);
            eventMapBuilderNewBuilder.appendParam("mp_id", microAppInfo.getAppId());
            eventMapBuilderNewBuilder.appendParam("mp_name", microAppInfo.getName());
            eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", enterFrom);
            eventMapBuilderNewBuilder.appendParam("enter_position", "comment_page");
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJIIJ(eventMapBuilderNewBuilder, aweme);
            AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("is_outer", LJIILIIL(LJIILL(interfaceC1028790clm), str));
            if (miniAppAnchorSubtitle == null || (type = miniAppAnchorSubtitle.getType()) == null) {
                type = "";
            }
            eventMapBuilderNewBuilder.appendParam("info_type", type);
            if (miniAppAnchorSubtitle != null && (showNumberType = miniAppAnchorSubtitle.getShowNumberType()) != null) {
                str4 = showNumberType;
            }
            eventMapBuilderNewBuilder.appendParam("show_number_type", str4);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            return mapBuilder;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C1031970cqu r28, com.ss.ugc.aweme.CommonAnchorStruct r29, boolean r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppCommentAnchorImpl.LJI(X.0cqu, com.ss.ugc.aweme.CommonAnchorStruct, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) throws JSONException {
        Aweme awemeLIZIZ;
        MicroAppInfo microAppInfo;
        String eventType;
        String str;
        String enterFrom;
        String channelName;
        String enterFrom2;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (awemeLIZIZ == null || (microAppInfo = awemeLIZIZ.getMicroAppInfo()) == null) {
            return false;
        }
        VideoCommentPageParam videoCommentPageParamLJIILL = LJIILL(serviceParam.LIZJ);
        String str2 = "";
        if (videoCommentPageParamLJIILL == null || (eventType = videoCommentPageParamLJIILL.getEventType()) == null) {
            eventType = "";
        }
        String strBuildSchema = BdpApiUtils.buildSchema(microAppInfo);
        Intrinsics.checkNotNull(strBuildSchema);
        String strLIZIZ = C12EV.LIZIZ(awemeLIZIZ, strBuildSchema);
        if (StringUtilsKt.isNonNullOrEmpty(eventType)) {
            str = eventType;
        } else {
            str = "video_page";
        }
        String str3 = Scene.FEED_COMMENT_DETAIL;
        VideoCommentPageParam videoCommentPageParamLJIILL2 = LJIILL(serviceParam.LIZJ);
        if (videoCommentPageParamLJIILL2 == null || (enterFrom = videoCommentPageParamLJIILL2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(str);
        builder.position("comment_page");
        builder.groupId(awemeLIZIZ.getAid());
        builder.scene(str3);
        ExtraParams extraParamsBuild = builder.build();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", str);
        jSONObject.put("launch_from", enterFrom);
        jSONObject.put("location", "comment_page");
        jSONObject.put(com.bytedance.scene.Scene.SCENE_SERVICE, str3);
        jSONObject.put("position", "comment_page");
        jSONObject.put("entrance_form", UGCMonitor.TYPE_VIDEO);
        jSONObject.put("enter_from_merge", enterFrom);
        jSONObject.put("enter_position", "comment_page");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
        if (awemeRawAdLIZIZ == null || (channelName = awemeRawAdLIZIZ.getChannelName()) == null) {
            channelName = "natural";
        }
        jSONObject.put("is_ad_channel", channelName);
        if (!TextUtils.isEmpty(awemeLIZIZ.getAuthorUid())) {
            jSONObject.put("author_id", awemeLIZIZ.getAuthorUid());
        }
        jSONObject.put("impr_id", awemeLIZIZ.getRequestId());
        jSONObject.put("is_outer", LJIILIIL(LJIILL(serviceParam.LIZJ), eventType));
        String strSchemaAppendEntranceParams = BdpApiUtils.schemaAppendEntranceParams(strLIZIZ, jSONObject);
        IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
        Intrinsics.checkNotNull(str3);
        com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi(str3, "comment_page", enterFrom, UGCMonitor.TYPE_VIDEO, enterFrom, "comment_page", DistributeType.NATIVE));
        aVarLIZIZ.LIZ = strSchemaAppendEntranceParams;
        aVarLIZIZ.LIZIZ = extraParamsBuild;
        aVarLIZIZ.LIZJ = LJIILJJIL(awemeLIZIZ);
        if (aVarLIZIZ.LIZ(serviceParam.LIZIZ, null)) {
            anchorAction.LIZ();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", (Map<String, String>) LJIIL(serviceParam.LIZJ, awemeLIZIZ, eventType), "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppCommentAnchorImpl", "com.ss.android.ugc.aweme.miniapp_impl.anchor.MiniAppCommentAnchorImpl", "onAnchorClick", "(Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorServiceParam;Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorViewTag;Lcom/ss/ugc/aweme/CommonAnchorStruct;Lcom/ss/android/ugc/aweme/comment/services/header/IAnchorActionForBusiness;)Z", "0");
        CommentDependService.Companion.getClass();
        C19L0 commentHeaderManager = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager();
        if (commentHeaderManager.LIZ(awemeLIZIZ)) {
            String str4 = null;
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("anchor", AwemeRawAdExtensions.LIZIZ(awemeLIZIZ), "click", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
            Context context = serviceParam.LIZIZ;
            VideoCommentPageParam videoCommentPageParamLJIILL3 = LJIILL(serviceParam.LIZJ);
            if (videoCommentPageParamLJIILL3 != null && (enterFrom2 = videoCommentPageParamLJIILL3.getEnterFrom()) != null) {
                str2 = enterFrom2;
            }
            if (TextUtils.equals(str2, "general_search")) {
                str4 = "comment_first_ad";
            }
            commentHeaderManager.LIZIZ(context, awemeLIZIZ, str4);
            return true;
        }
        return true;
    }
}
