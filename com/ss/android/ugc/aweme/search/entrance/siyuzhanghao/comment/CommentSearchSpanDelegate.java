package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment;

import X.C0G0D;
import X.C1042100d7F;
import X.C1052020dNF;
import X.C1167410gNM;
import X.C1167420gNN;
import X.C19818112Zc;
import X.C1IUN;
import X.C21400218iD;
import X.C21579419Qn;
import X.C2401111IsM;
import X.InterfaceC1039280d2h;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.experiment.PredictExp;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfSettings;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.utils.NearbyPageSourceHelper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.partshow.JumpEntranceInfo;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentSearchSpanDelegate implements ICommentSpanDelegate {
    public static volatile CommentSearchSpanDelegate LIZIZ;
    public String LIZ;

    public static CommentSearchSpanDelegate LJIIJ() {
        if (LIZIZ == null) {
            synchronized (CommentSearchSpanDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentSearchSpanDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
    public static String LJI(String str) throws JSONException {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (str != null) {
            try {
                String strOptString = new JSONObject(str).optString("qrec_for_search");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("qrec_for_search", strOptString);
                ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
                objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.siy.com4.com282", "bucliengex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        TextExtraStruct textExtraStruct = param.LIZJ;
        if (textExtraStruct != null && !param.LJFF) {
            EventMapBuilder eventMapBuilderLJII = LJII(param);
            Map<String, String> mapBuilder = null;
            if (eventMapBuilderLJII != null) {
                if (CommentOptForCommentTrack.LIZ()) {
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJI(eventMapBuilderLJII, param.LJIIZILJ, SupportedCmtTrackChainEvents.TRENDING_WORDS_SHOW);
                }
                mapBuilder = eventMapBuilderLJII.builder();
            }
            if (!textExtraStruct.isHideSearchWords()) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", mapBuilder, "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentSearchSpanDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentSearchSpanDelegate", "checkAndMobSearchSpan", "(Lcom/ss/android/ugc/aweme/comment/param/SpanDelegateParam;)V", "0");
                CommentRoot<?> commentRoot = param.LJI;
                if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAd()) {
                    LJIIJJI(awemeLIZIZ, textExtraStruct, false);
                    return;
                }
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show_masked", mapBuilder, "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentSearchSpanDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentSearchSpanDelegate", "checkAndMobSearchSpan", "(Lcom/ss/android/ugc/aweme/comment/param/SpanDelegateParam;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZJ(C1042100d7F param) {
        Map<String, String> mapBuilder;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        TextExtraStruct textExtraStruct = param.LIZJ;
        if (textExtraStruct == null) {
            return;
        }
        EventMapBuilder eventMapBuilderLJII = LJII(param);
        if (eventMapBuilderLJII != null) {
            if (CommentOptForCommentTrack.LIZ()) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJJI(eventMapBuilderLJII, param.LJIIZILJ, SupportedCmtTrackChainEvents.TRENDING_WORDS_CLICK);
            }
            mapBuilder = eventMapBuilderLJII.builder();
        } else {
            mapBuilder = null;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", mapBuilder, "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentSearchSpanDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentSearchSpanDelegate", "onClick", "(Lcom/ss/android/ugc/aweme/comment/param/SpanDelegateParam;)V", "0");
        CommentRoot<?> commentRoot = param.LJI;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAd()) {
            LJIIJJI(awemeLIZIZ, textExtraStruct, true);
        }
        if (AppMonitor.INSTANCE.getCurrentActivity() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String str = "c03161.d9173_i" + (param.LJIIJJI + 1);
            PageFinder pageFinderVia = PageFinder.via(param.LIZ);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmSDK.createJumpSourceBtmToken(str, pageFinderVia, null);
            Pair pairLJIIIIZZ = LJIIIIZZ(param, null);
            if (pairLJIIIIZZ != null) {
                ((SmartRoute) pairLJIIIIZZ.getFirst()).open();
                param.LJIILJJIL.invoke(String.valueOf(textExtraStruct.getType()), pairLJIIIIZZ.getSecond(), textExtraStruct, param.LIZLLL);
            }
        }
    }

    public static EventMapBuilder LJII(C1042100d7F c1042100d7F) {
        String cid;
        String sortTags;
        String parentSortTags;
        Fragment fragment;
        Aweme awemeLIZIZ;
        PlayProgressStruct playProgressStruct;
        TextExtraStruct textExtraStruct = c1042100d7F.LIZJ;
        Long lValueOf = null;
        if (textExtraStruct == null) {
            return null;
        }
        String str = c1042100d7F.LJIIIIZZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "comment_named_entity");
        eventMapBuilderNewBuilder.appendParam("words_position", textExtraStruct.getSearchRank());
        eventMapBuilderNewBuilder.appendParam("words_content", textExtraStruct.getSearchText());
        Comment comment = c1042100d7F.LJ;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", c1042100d7F.LJII);
        eventMapBuilderNewBuilder.appendParam("group_id", textExtraStruct.getSearchQueryId());
        eventMapBuilderNewBuilder.appendParam("impr_id", c1042100d7F.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("search_position", str);
        Comment comment2 = c1042100d7F.LJ;
        if (comment2 != null) {
            sortTags = comment2.getSortTags();
        } else {
            sortTags = null;
        }
        eventMapBuilderNewBuilder.appendParam("sort_tags", sortTags);
        Comment comment3 = c1042100d7F.LJ;
        if (comment3 != null) {
            parentSortTags = comment3.getParentSortTags();
        } else {
            parentSortTags = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("parent_sort_tags", parentSortTags);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        InterfaceC1039280d2h interfaceC1039280d2h = c1042100d7F.LJIILLIIL;
        if (interfaceC1039280d2h != null) {
            fragment = interfaceC1039280d2h.getFragment();
        } else {
            fragment = null;
        }
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("a1128.b3565.c03854.d0", pageFinderVia).entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        SearchEntrancePoiConfig searchEntrancePoiConfig = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(str);
        if (searchEntrancePoiConfig != null && !NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(str)) {
            String innerStreamSelfEnterFrom = searchEntrancePoiConfig.getInnerStreamSelfEnterFrom();
            if (innerStreamSelfEnterFrom == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_video_detail");
                innerStreamSelfEnterFrom = StringBuilderCache.release(sb);
            }
            String strLJIJI = C2401111IsM.LIZIZ.LJIJI();
            if (!searchEntrancePoiConfig.getInnerStreamShouldAppendEnterFromSecond() || strLJIJI == null || strLJIJI.length() == 0) {
                strLJIJI = "video_detail";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", innerStreamSelfEnterFrom);
            eventMapBuilderNewBuilder.appendParam("enter_from_second", strLJIJI);
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        CommentRoot<?> commentRoot = c1042100d7F.LJI;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && (playProgressStruct = awemeLIZIZ.playProgress) != null) {
            lValueOf = Long.valueOf(playProgressStruct.playProgress);
        }
        eventMapBuilderNewBuilder.appendParam("video_play_duration", lValueOf);
        return eventMapBuilderNewBuilder;
    }

    public static Uri.Builder LJIIIZ(String str, String str2) {
        return new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", str2).appendQueryParameter("search_from", "comment_named_entity_search").appendQueryParameter("enter_from", str);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJFF(C1042100d7F param, List<? extends TextExtraStruct> structs) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(structs, "structs");
        boolean z = false;
        for (TextExtraStruct textExtraStruct : structs) {
            if (textExtraStruct.getType() == 5) {
                ISearchService.LIZ.getClass();
                if (ISearchService.Companion.LIZIZ() == null || param.LJFF) {
                    textExtraStruct.setClickable(false);
                }
                z = true;
            }
        }
        CommentTextView commentTextView = param.LIZIZ;
        if (commentTextView != null && z && !param.LJFF) {
            C1IUN c1iun = C1IUN.LIZJ;
            Context context = commentTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CharSequence text = commentTextView.getText();
            boolean z2 = !param.LJIIJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("group_id", param.LJII);
            c1iun.LLJZIJLIL(context, text, structs, z2, linkedHashMap);
        }
    }

    public static Pair LJIIIIZZ(C1042100d7F c1042100d7F, String str) {
        String innerStreamSelfEnterFrom;
        String strLJIJI;
        Uri uriBuild;
        FragmentActivity fragmentActivity;
        String cid;
        Integer numValueOf;
        long jCurrentTimeMillis;
        Aweme awemeLIZIZ;
        String aid;
        Aweme awemeLIZIZ2;
        TextExtraStruct textExtraStruct;
        String str2;
        JSONObject jSONObjectOrNull;
        Integer numValueOf2;
        Aweme awemeLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme awemeLIZIZ5;
        TextExtraStruct textExtraStruct2 = c1042100d7F.LIZJ;
        String aid2 = null;
        if (textExtraStruct2 == null) {
            return null;
        }
        String str3 = c1042100d7F.LIZLLL;
        if (TextUtils.equals(c1042100d7F.LJIIIIZZ, "homepage_fresh")) {
            innerStreamSelfEnterFrom = C2401111IsM.LIZIZ.LJJIIJZLJL();
        } else {
            innerStreamSelfEnterFrom = c1042100d7F.LJIIIIZZ;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity != null) {
            strLJIJI = currentActivity.getClass().getSimpleName();
        } else {
            strLJIJI = null;
        }
        String str4 = "";
        if (strLJIJI == null) {
            strLJIJI = "";
        }
        SearchEntrancePoiConfig searchEntrancePoiConfig = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(c1042100d7F.LJIIIIZZ);
        boolean z = false;
        if (searchEntrancePoiConfig != null && !NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(c1042100d7F.LJIIIIZZ)) {
            strLJIJI = C2401111IsM.LIZIZ.LJIJI();
            innerStreamSelfEnterFrom = searchEntrancePoiConfig.getInnerStreamSelfEnterFrom();
            if (innerStreamSelfEnterFrom == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1042100d7F.LJIIIIZZ);
                sb.append("_video_detail");
                innerStreamSelfEnterFrom = StringBuilderCache.release(sb);
            }
            if (!searchEntrancePoiConfig.getInnerStreamShouldAppendEnterFromSecond() || strLJIJI == null || strLJIJI.length() == 0) {
                strLJIJI = "video_detail";
            }
        }
        Uri.Builder builderLJIIIZ = LJIIIZ(innerStreamSelfEnterFrom, textExtraStruct2.getSearchText());
        if (builderLJIIIZ != null) {
            uriBuild = builderLJIIIZ.build();
        } else {
            uriBuild = null;
        }
        String strValueOf = String.valueOf(uriBuild);
        String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", innerStreamSelfEnterFrom), TuplesKt.to("search_enter_method", "comment_named_entity_search"), TuplesKt.to("search_group_id", c1042100d7F.LJII), TuplesKt.to("search_author_id", c1042100d7F.LJIIL)));
        Activity currentActivity2 = appMonitor.getCurrentActivity();
        if (currentActivity2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity2;
        } else {
            fragmentActivity = null;
        }
        CommentRoot<?> commentRoot = c1042100d7F.LJI;
        if (commentRoot != null && (awemeLIZIZ5 = C1052020dNF.LIZIZ(commentRoot)) != null) {
            aid2 = awemeLIZIZ5.getAid();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), strValueOf);
        smartRouteBuildRoute.withParam("last_previous_page", c1042100d7F.LJIILIIL);
        smartRouteBuildRoute.withParam("group_id", c1042100d7F.LJII);
        smartRouteBuildRoute.withParam("comment_text", str3);
        smartRouteBuildRoute.withParam("is_entity", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("is_anchor", ProfileManager.VERSION);
        Comment comment = c1042100d7F.LJ;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        smartRouteBuildRoute.withParam("enter_comment_id", cid);
        smartRouteBuildRoute.withParam("previous_page", innerStreamSelfEnterFrom);
        smartRouteBuildRoute.withParam("enter_from_second", strLJIJI);
        smartRouteBuildRoute.withParam("comment_word_query_id", textExtraStruct2.getSearchQueryId());
        smartRouteBuildRoute.withParam("search_qrec_impr_id", c1042100d7F.LJIIIZ);
        smartRouteBuildRoute.withParam("entrance_log", json);
        smartRouteBuildRoute.withParam("client_engine_extra", LJI(textExtraStruct2.searchExtra));
        smartRouteBuildRoute.withParam("aweme_id", aid2);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (aid2 != null) {
            str4 = aid2;
        }
        smartRouteBuildRoute.withParam("danmu_is_show", iDanmakuServiceLIZ.isAnyDanmakuShown(str4));
        if (str != null) {
            z = true;
        }
        smartRouteBuildRoute.withParam("is_predict", z);
        if (z) {
            smartRouteBuildRoute.withParam("predict_id", str);
            smartRouteBuildRoute.withParam("predict_type", "press");
        }
        CommentRoot<?> commentRoot2 = c1042100d7F.LJI;
        if (commentRoot2 != null && (awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot2)) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ4)) != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getProductType());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > 0) {
            CommentRoot<?> commentRoot3 = c1042100d7F.LJI;
            if (commentRoot3 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3)) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ3)) != null) {
                numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ.getProductType());
            } else {
                numValueOf2 = null;
            }
            smartRouteBuildRoute.withParam("product_type", numValueOf2);
        }
        if (AppContextManager.INSTANCE.isLegou() && (textExtraStruct = c1042100d7F.LIZJ) != null && (str2 = textExtraStruct.searchExtra) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str2)) != null && jSONObjectOrNull.optInt("jump_goods") == 1) {
            smartRouteBuildRoute.withParam("type", "goods");
        }
        SearchPartShowService searchPartShowServiceD = C1IUN.LIZJ.D();
        if (searchPartShowServiceD != null) {
            String str5 = c1042100d7F.LJIIIIZZ;
            CommentRoot<?> commentRoot4 = c1042100d7F.LJI;
            if (commentRoot4 != null) {
                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot4);
            } else {
                awemeLIZIZ2 = null;
            }
            Bundle partShowParam = searchPartShowServiceD.getPartShowParam(new JumpEntranceInfo(fragmentActivity, "entrance_comment_entity", str5, awemeLIZIZ2), textExtraStruct2.searchExtra);
            if (partShowParam != null) {
                smartRouteBuildRoute.withParam(partShowParam);
            }
        }
        if (fragmentActivity != null) {
            CommentRoot<?> commentRoot5 = c1042100d7F.LJI;
            if (commentRoot5 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot5)) != null && (aid = awemeLIZIZ.getAid()) != null) {
                boolean z2 = C1167410gNM.LIZ;
                jCurrentTimeMillis = C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(fragmentActivity).get(C1167420gNN.class)).Zk1(aid));
            } else {
                boolean z3 = C1167410gNM.LIZ;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            smartRouteBuildRoute.withParam("feed_play_duration_for_total", jCurrentTimeMillis);
        }
        return new Pair(smartRouteBuildRoute, strValueOf);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZLLL(C1042100d7F param, MotionEvent event) {
        SmartRoute smartRoute;
        String innerStreamSelfEnterFrom;
        String strLJIJI;
        FragmentActivity fragmentActivity;
        String aid;
        String cid;
        Integer numValueOf;
        long jCurrentTimeMillis;
        Aweme awemeLIZIZ;
        String aid2;
        Aweme awemeLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme awemeLIZIZ4;
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        Integer numValueOf2 = null;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (str = this.LIZ) != null) {
                    C21579419Qn.LIZ(str, "slide");
                    this.LIZ = null;
                    return;
                }
                return;
            }
            this.LIZ = null;
            return;
        }
        String strLIZJ = C21579419Qn.LIZJ();
        this.LIZ = strLIZJ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            if (PredictExp.LIZ()) {
                TextExtraStruct textExtraStruct = param.LIZJ;
                if (textExtraStruct != null) {
                    String str2 = param.LIZLLL;
                    if (TextUtils.equals(param.LJIIIIZZ, "homepage_fresh")) {
                        innerStreamSelfEnterFrom = C2401111IsM.LIZIZ.LJJIIJZLJL();
                    } else {
                        innerStreamSelfEnterFrom = param.LJIIIIZZ;
                    }
                    Uri.Builder builderLJIIIZ = LJIIIZ(innerStreamSelfEnterFrom, textExtraStruct.getSearchText());
                    String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", innerStreamSelfEnterFrom), TuplesKt.to("search_enter_method", "comment_named_entity_search"), TuplesKt.to("search_group_id", param.LJII), TuplesKt.to("search_author_id", param.LJIIL)));
                    Activity currentActivity = appMonitor.getCurrentActivity();
                    if (currentActivity != null) {
                        strLJIJI = currentActivity.getClass().getSimpleName();
                    } else {
                        strLJIJI = null;
                    }
                    String str3 = "";
                    if (strLJIJI == null) {
                        strLJIJI = "";
                    }
                    SearchEntrancePoiConfig searchEntrancePoiConfig = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(param.LJIIIIZZ);
                    if (searchEntrancePoiConfig != null && !NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(param.LJIIIIZZ)) {
                        strLJIJI = C2401111IsM.LIZIZ.LJIJI();
                        innerStreamSelfEnterFrom = searchEntrancePoiConfig.getInnerStreamSelfEnterFrom();
                        if (innerStreamSelfEnterFrom == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(param.LJIIIIZZ);
                            sb.append("_video_detail");
                            innerStreamSelfEnterFrom = StringBuilderCache.release(sb);
                        }
                        if (!searchEntrancePoiConfig.getInnerStreamShouldAppendEnterFromSecond() || strLJIJI == null || strLJIJI.length() == 0) {
                            strLJIJI = "video_detail";
                        }
                    }
                    Activity currentActivity2 = appMonitor.getCurrentActivity();
                    if (currentActivity2 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) currentActivity2;
                    } else {
                        fragmentActivity = null;
                    }
                    CommentRoot<?> commentRoot = param.LJI;
                    if (commentRoot != null && (awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot)) != null) {
                        aid = awemeLIZIZ4.getAid();
                    } else {
                        aid = null;
                    }
                    if (builderLJIIIZ != null) {
                        builderLJIIIZ.appendQueryParameter("last_previous_page", param.LJIILIIL);
                        builderLJIIIZ.appendQueryParameter("group_id", param.LJII);
                        builderLJIIIZ.appendQueryParameter("comment_text", str2);
                        builderLJIIIZ.appendQueryParameter("is_entity", ProfileManager.VERSION);
                        builderLJIIIZ.appendQueryParameter("needBack2Origin", ProfileManager.VERSION);
                        builderLJIIIZ.appendQueryParameter("is_anchor", ProfileManager.VERSION);
                        Comment comment = param.LJ;
                        if (comment != null) {
                            cid = comment.getCid();
                        } else {
                            cid = null;
                        }
                        builderLJIIIZ.appendQueryParameter("enter_comment_id", cid);
                        builderLJIIIZ.appendQueryParameter("previous_page", innerStreamSelfEnterFrom);
                        builderLJIIIZ.appendQueryParameter("enter_from_second", strLJIJI);
                        builderLJIIIZ.appendQueryParameter("comment_word_query_id", textExtraStruct.getSearchQueryId());
                        builderLJIIIZ.appendQueryParameter("search_qrec_impr_id", param.LJIIIZ);
                        builderLJIIIZ.appendQueryParameter("entrance_log", json);
                        builderLJIIIZ.appendQueryParameter("client_engine_extra", LJI(textExtraStruct.searchExtra));
                        builderLJIIIZ.appendQueryParameter("aweme_id", aid);
                        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                        if (aid != null) {
                            str3 = aid;
                        }
                        builderLJIIIZ.appendQueryParameter("danmu_is_show", String.valueOf(iDanmakuServiceLIZ.isAnyDanmakuShown(str3)));
                        if (strLIZJ != null) {
                            builderLJIIIZ.appendQueryParameter("predict_id", strLIZJ);
                            builderLJIIIZ.appendQueryParameter("predict_type", "press");
                        }
                        CommentRoot<?> commentRoot2 = param.LJI;
                        if (commentRoot2 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot2)) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ3)) != null) {
                            numValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getProductType());
                        } else {
                            numValueOf = null;
                        }
                        if (C0G0D.LJI(numValueOf) > 0) {
                            CommentRoot<?> commentRoot3 = param.LJI;
                            if (commentRoot3 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot3)) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ2)) != null) {
                                numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ.getProductType());
                            }
                            builderLJIIIZ.appendQueryParameter("product_type", String.valueOf(numValueOf2));
                        }
                        if (fragmentActivity != null) {
                            CommentRoot<?> commentRoot4 = param.LJI;
                            if (commentRoot4 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot4)) != null && (aid2 = awemeLIZIZ.getAid()) != null) {
                                boolean z = C1167410gNM.LIZ;
                                jCurrentTimeMillis = C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(fragmentActivity).get(C1167420gNN.class)).Zk1(aid2));
                            } else {
                                boolean z2 = C1167410gNM.LIZ;
                                jCurrentTimeMillis = System.currentTimeMillis();
                            }
                            builderLJIIIZ.appendQueryParameter("feed_play_duration_for_total", String.valueOf(jCurrentTimeMillis));
                        }
                        Uri uriBuild = builderLJIIIZ.build();
                        if (uriBuild != null) {
                            C1IUN.LIZJ.LL().LIZ(uriBuild);
                        }
                    }
                }
            } else {
                Pair pairLJIIIIZZ = LJIIIIZZ(param, strLIZJ);
                if (pairLJIIIIZZ != null && (smartRoute = (SmartRoute) pairLJIIIIZZ.getFirst()) != null) {
                    smartRoute.open();
                }
            }
        }
        C1IUN.LIZJ.LLLLZLLLI();
    }

    public static void LJIIJJI(Aweme aweme, TextExtraStruct textExtraStruct, boolean z) {
        String str;
        int i;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        if (z) {
            str = "otherclick";
        } else {
            str = "othershow";
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLIZIZ.onAdEventWithRefer("draw_ad", str, AwemeRawAdExtensions.LIZIZ(aweme), "comments_search");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            i = 1;
        } else {
            i = 0;
        }
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(i ^ 1), "aweme_dou_plus");
        c19818112ZcOnAdEventWithRefer.LIZJ(textExtraStruct.getSearchText(), "keyword");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }
}
