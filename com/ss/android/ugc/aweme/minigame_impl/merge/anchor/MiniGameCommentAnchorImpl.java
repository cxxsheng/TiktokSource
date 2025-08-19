package com.ss.android.ugc.aweme.minigame_impl.merge.anchor;

import X.C1028800cln;
import X.C1031970cqu;
import X.C1052020dNF;
import X.C12EV;
import X.C1975207hj;
import X.C1979107iM;
import X.C19818112Zc;
import X.C19868312hi;
import X.C19L0;
import X.InterfaceC1028780cll;
import X.InterfaceC1028790clm;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.experiment.CommentPreloadMicroGameExperiment;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.a;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniGameCommentAnchorImpl implements ICommentAnchorService {
    public static volatile MiniGameCommentAnchorImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(552));

    public static MiniGameCommentAnchorImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (MiniGameCommentAnchorImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniGameCommentAnchorImpl();
                }
            }
        }
        return LIZIZ;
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
        return CommentAnchorType.MINI_GAME;
    }

    public final String LJIILIIL(C1031970cqu c1031970cqu) {
        VideoCommentPageParam videoCommentPageParam;
        String enterFrom;
        InterfaceC1028790clm interfaceC1028790clm = c1031970cqu.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    public final String LJIILJJIL(C1031970cqu c1031970cqu) {
        VideoCommentPageParam videoCommentPageParam;
        String eventType;
        InterfaceC1028790clm interfaceC1028790clm = c1031970cqu.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null || (eventType = videoCommentPageParam.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    public static String LJIIJJI(CommonAnchorStruct commonAnchorStruct) {
        Object next;
        String str;
        List<AnchorSceneInfo> list = commonAnchorStruct.anchorSceneInfoList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorSceneInfo) next).sceneType == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) next;
            if (anchorSceneInfo != null && (str = anchorSceneInfo.tracerInfo) != null) {
                return str;
            }
        }
        return "";
    }

    public static HashMap LJIIL(CommonAnchorStruct commonAnchorStruct) {
        String str;
        String str2;
        AnchorTextInfo anchorTextInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_type", "micro_game");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct != null) {
            str = commonAnchorBasicInfoStruct.id;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", str);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct2 != null && (anchorTextInfo = commonAnchorBasicInfoStruct2.desc) != null) {
            str2 = anchorTextInfo.content;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_name", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        if (!(mapBuilder instanceof HashMap)) {
            return null;
        }
        return (HashMap) mapBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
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
            java.lang.String r2 = ""
            if (r6 == 0) goto L27
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r3.r()
            if (r0 == 0) goto L3e
            boolean r1 = r0.LJJIJL
            r0 = 1
            if (r1 != r0) goto L3e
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
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r6.getMixInfo()
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.mixId
            if (r1 != 0) goto L28
            goto L27
        L52:
            java.lang.String r1 = r6.getAid()
            if (r1 != 0) goto L28
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameCommentAnchorImpl.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZLLL(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIL(anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIL(anchorInfo);
    }

    public final String LJIILL(VideoCommentPageParam videoCommentPageParam, String str) {
        int currentIndex;
        FeedPlayerContext feedPlayerContext;
        C1979107iM c1979107iM;
        BaseListFragmentPanel baseListFragmentPanel;
        Object feedPlayerContext2 = null;
        if (videoCommentPageParam != null) {
            feedPlayerContext2 = videoCommentPageParam.getFeedPlayerContext();
        }
        if ((feedPlayerContext2 instanceof FeedPlayerContext) && (feedPlayerContext = (FeedPlayerContext) feedPlayerContext2) != null && (c1979107iM = feedPlayerContext.LIZ) != null && (baseListFragmentPanel = c1979107iM.LIZ) != null) {
            currentIndex = baseListFragmentPanel.getCurrentIndex();
        } else {
            currentIndex = -1;
        }
        if (Intrinsics.areEqual(str, "homepage_square") && currentIndex == 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIILLIIL(X.C1031970cqu r18, com.ss.ugc.aweme.CommonAnchorStruct r19) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameCommentAnchorImpl.LJIILLIIL(X.0cqu, com.ss.ugc.aweme.CommonAnchorStruct):java.util.Map");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        String str;
        String schema;
        AnchorAction anchorAction;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        if (z && CommentPreloadMicroGameExperiment.INSTANCE.getEnable()) {
            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(serviceParam.LIZ);
            String strLJIILJJIL = LJIILJJIL(serviceParam);
            MiniGameEventUtils miniGameEventUtils = MiniGameEventUtils.INSTANCE;
            String FEED_COMMENT_DETAIL = Scene.FEED_COMMENT_DETAIL;
            Intrinsics.checkNotNullExpressionValue(FEED_COMMENT_DETAIL, "FEED_COMMENT_DETAIL");
            String miniGameScene = miniGameEventUtils.getMiniGameScene(awemeLIZIZ, FEED_COMMENT_DETAIL);
            String miniGameLocation = miniGameEventUtils.getMiniGameLocation(awemeLIZIZ, "", strLJIILJJIL, "comment_page");
            String miniGameLaunchFrom = miniGameEventUtils.getMiniGameLaunchFrom(awemeLIZIZ, LJIILIIL(serviceParam));
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
                str = anchorAction.schema;
            } else {
                str = null;
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("entrance_form", UGCMonitor.TYPE_VIDEO);
                if (strLJIILJJIL.length() == 0) {
                    strLJIILJJIL = "video_page";
                }
                jSONObject.put("enter_from_merge", strLJIILJJIL);
                jSONObject.put("enter_position", "comment_page");
                jSONObject.put(com.bytedance.scene.Scene.SCENE_SERVICE, FEED_COMMENT_DETAIL);
                jSONObject.put("launch_from", miniGameLaunchFrom);
                Result.m1866constructorimpl(jSONObject.put("location", miniGameLocation));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.an.min29", "premiga", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            builder.bdpLog(jSONObject);
            builder.scene(miniGameScene);
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                schema = schemaInfoBuild.toSchema();
            } else {
                schema = null;
            }
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            if (service != null) {
                service.preloadMiniApp(schema);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", LJIILLIIL(serviceParam, anchorInfo), "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameCommentAnchorImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameCommentAnchorImpl", "onAnchorShow", "(Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorServiceParam;Lcom/ss/ugc/aweme/CommonAnchorStruct;Z)V", "0");
        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(serviceParam.LIZ);
        if (C1975207hj.LIZ(awemeLIZIZ2)) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("anchor", AwemeRawAdExtensions.LIZIZ(awemeLIZIZ2), "othershow", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) throws JSONException {
        String str;
        boolean z;
        String str2;
        String aid;
        String channelName;
        String authorUid;
        String requestId;
        VideoCommentPageParam videoCommentPageParam;
        String authorUid2;
        AnchorAction anchorAction2;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(serviceParam.LIZ);
        String strLJIILIIL = LJIILIIL(serviceParam);
        String strLJIILJJIL = LJIILJJIL(serviceParam);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
        if (commonAnchorBasicInfoStruct == null || (anchorAction2 = commonAnchorBasicInfoStruct.action) == null || (str = anchorAction2.schema) == null) {
            str = "";
        }
        String strLIZIZ = C12EV.LIZIZ(awemeLIZIZ, str);
        MiniGameEventUtils miniGameEventUtils = MiniGameEventUtils.INSTANCE;
        if (strLJIILJJIL.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "video_page";
        if (z) {
            str2 = "video_page";
        } else {
            str2 = strLJIILJJIL;
        }
        String miniGameEnterFrom = miniGameEventUtils.getMiniGameEnterFrom(awemeLIZIZ, str2);
        String miniGamePosition = miniGameEventUtils.getMiniGamePosition(awemeLIZIZ, "", strLJIILJJIL, "comment_page");
        String FEED_COMMENT_DETAIL = Scene.FEED_COMMENT_DETAIL;
        Intrinsics.checkNotNullExpressionValue(FEED_COMMENT_DETAIL, "FEED_COMMENT_DETAIL");
        String miniGameScene = miniGameEventUtils.getMiniGameScene(awemeLIZIZ, FEED_COMMENT_DETAIL);
        String miniGameLocation = miniGameEventUtils.getMiniGameLocation(awemeLIZIZ, "", strLJIILJJIL, "comment_page");
        String miniGameLaunchFrom = miniGameEventUtils.getMiniGameLaunchFrom(awemeLIZIZ, strLJIILIIL);
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(miniGameEnterFrom);
        builder.position(miniGamePosition);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        builder.groupId(aid);
        builder.scene(miniGameScene);
        ExtraParams extraParamsBuild = builder.build();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", miniGameEnterFrom);
            jSONObject.put("launch_from", miniGameLaunchFrom);
            jSONObject.put("location", miniGameLocation);
            jSONObject.put(com.bytedance.scene.Scene.SCENE_SERVICE, miniGameScene);
            jSONObject.put("position", miniGamePosition);
            jSONObject.put("entrance_form", UGCMonitor.TYPE_VIDEO);
            if (strLJIILJJIL.length() != 0) {
                str3 = strLJIILJJIL;
            }
            jSONObject.put("enter_from_merge", str3);
            jSONObject.put("enter_position", "comment_page");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
            if (awemeRawAdLIZIZ == null || (channelName = awemeRawAdLIZIZ.getChannelName()) == null) {
                channelName = "natural";
            }
            jSONObject.put("is_ad_channel", channelName);
            if (awemeLIZIZ == null) {
                authorUid = null;
            } else {
                authorUid = awemeLIZIZ.getAuthorUid();
            }
            if (!TextUtils.isEmpty(authorUid)) {
                if (awemeLIZIZ != null) {
                    authorUid2 = awemeLIZIZ.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                jSONObject.put("author_id", authorUid2);
            }
            if (awemeLIZIZ != null) {
                requestId = awemeLIZIZ.getRequestId();
            } else {
                requestId = null;
            }
            jSONObject.put("impr_id", requestId);
            InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
            if (interfaceC1028790clm instanceof VideoCommentPageParam) {
                videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm;
            } else {
                videoCommentPageParam = null;
            }
            Result.m1866constructorimpl(jSONObject.put("is_outer", LJIILL(videoCommentPageParam, strLJIILJJIL)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.an.min29", "oanccl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        for (Map.Entry<String, String> entry : MiniGameEventUtils.INSTANCE.getMiniGameAdParams(awemeLIZIZ).entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJIIZILJ(awemeLIZIZ);
        for (String str4 : linkedHashMap.keySet()) {
            Object obj = linkedHashMap.get(str4);
            if (obj == null) {
                obj = "";
            }
            jSONObject.put(str4, obj);
        }
        String strSchemaAppendEntranceParams = BdpApiUtils.schemaAppendEntranceParams(strLIZIZ, jSONObject);
        a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(miniGameScene, miniGameLocation, miniGameLaunchFrom, UGCMonitor.TYPE_VIDEO, miniGameLaunchFrom, "comment_page", DistributeType.NATIVE));
        aVarLIZIZ.LIZ = strSchemaAppendEntranceParams;
        aVarLIZIZ.LIZIZ = extraParamsBuild;
        aVarLIZIZ.LIZJ = LJIIZILJ(awemeLIZIZ);
        if (aVarLIZIZ.LIZ(serviceParam.LIZIZ, null)) {
            anchorAction.LIZ();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", LJIILLIIL(serviceParam, anchorInfo), "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameCommentAnchorImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameCommentAnchorImpl", "onAnchorClick", "(Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorServiceParam;Lcom/ss/android/ugc/aweme/comment/services/header/CommentAnchorViewTag;Lcom/ss/ugc/aweme/CommonAnchorStruct;Lcom/ss/android/ugc/aweme/comment/services/header/IAnchorActionForBusiness;)Z", "0");
        if (((C19L0) this.LIZ.getValue()).LIZ(awemeLIZIZ)) {
            String str5 = null;
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("anchor", AwemeRawAdExtensions.LIZIZ(awemeLIZIZ), "click", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
            C19L0 c19l0 = (C19L0) this.LIZ.getValue();
            Context context = serviceParam.LIZIZ;
            if (TextUtils.equals(strLJIILIIL, "general_search")) {
                str5 = "comment_first_ad";
            }
            c19l0.LIZIZ(context, awemeLIZIZ, str5);
            return true;
        }
        return true;
    }
}
