package com.ss.android.ugc.aweme.discover.discuss.comment;

import X.C03B7;
import X.C0YCE;
import X.C0YQ7;
import X.C0YSH;
import X.C0YWN;
import X.C0Z14;
import X.C0ZHL;
import X.C1048150dH0;
import X.C1052570dO8;
import X.C1054560dRL;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1061970ddI;
import X.C1062000ddL;
import X.C1062030ddO;
import X.C1181120gjT;
import X.C553640Lgl;
import X.InterfaceC1051350dMA;
import X.InterfaceC1062040ddP;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotFlowDetail;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.discover.discuss.ui.panel.PanelHeaderViewDependency;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.DcmInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentJumpUtils {
    public static final WeakHashMap<Fragment, Observer<AwemeCommentCount>> LIZ = new WeakHashMap<>();
    public static final WeakHashMap<Fragment, Observer<AwemeCommentCount>> LIZIZ = new WeakHashMap<>();
    public static final ArrayList<InterfaceC1062040ddP> LIZJ = new ArrayList<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(293));

    public static final class CommentTrackNode implements InterfaceC1051350dMA {
        public Map<String, ? extends Object> a;

        public CommentTrackNode() {
            this(null);
        }

        @Override // X.InterfaceC1051350dMA
        public final InterfaceC1051350dMA SE() {
            return null;
        }

        @Override // X.InterfaceC1051350dMA
        public final ITrackContext mh() {
            return null;
        }

        @Override // X.InterfaceC1051350dMA
        public final InterfaceC1051350dMA referrerTrackNode() {
            return null;
        }

        public CommentTrackNode(Object obj) {
            this.a = null;
        }

        @Override // X.InterfaceC1051350dMA
        public final void nh(C03B7 params, String eventName) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (this.a == null) {
                return;
            }
            C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, this, 55));
            c1060860dbVLIZ.LIZIZ = eventName;
            c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_LIKE_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.ENTER_PERSONAL_DETAIL);
        }
    }

    public static SearchResultParam LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Fragment fragmentFindFragment = FragmentManager.findFragment(view);
            Intrinsics.checkNotNullExpressionValue(fragmentFindFragment, "findFragment(...)");
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragmentFindFragment);
            if (c0z14LIZ != null) {
                SearchResultParam searchResultParam = c0z14LIZ.a;
                if (searchResultParam != null) {
                    return searchResultParam;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.com4.com155", "gsearespar", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return C0YWN.LIZ(context);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.dis5.com4.com155", "gsearespar", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Map LIZ(C0YCE c0yce) {
        DcmInfo dcmInfo;
        Map<String, Object> dcmExtra;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ItemMobParam itemMobParam = c0yce.c;
        Map map = null;
        if (itemMobParam != null && (dcmInfo = itemMobParam.LJJZZIII) != null && (dcmExtra = dcmInfo.getDcmExtra()) != null) {
            linkedHashMap.putAll(dcmExtra);
            linkedHashMap.put("log_pb", itemMobParam.LJIILLIIL);
            String imprId = itemMobParam.LJIILL.getImprId();
            if (imprId == null) {
                imprId = "";
            }
            linkedHashMap.put("impr_id", imprId);
            linkedHashMap.put("rank", Integer.valueOf(itemMobParam.LJIIZILJ));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(dcmExtra);
            Object obj2 = dcmExtra.get("hotspot_params");
            if (obj2 instanceof Map) {
                map = (Map) obj2;
            }
            if (map != null && (obj = map.get("trending_topic")) != null) {
                linkedHashMap2.put("trending_topic", obj);
            }
            if (obj2 != null) {
                linkedHashMap.put("hotspot_params", FormatExtensionKtKt.toJSONString(obj2));
            }
            linkedHashMap.put("search_params", FormatExtensionKtKt.toJSONString(linkedHashMap2));
        }
        return linkedHashMap;
    }

    public static CommentRoot LIZIZ(View view, Comment comment) {
        String keyword;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(comment, "comment");
        String str = "";
        if (Intrinsics.areEqual(String.valueOf(comment.getServiceId()), "101")) {
            SearchResultParam searchResultParamLIZLLL = LIZLLL(view);
            if (searchResultParamLIZLLL != null) {
                keyword = searchResultParamLIZLLL.getKeyword();
            } else {
                keyword = null;
            }
            HotFlowDetail hotFlowDetail = new HotFlowDetail();
            hotFlowDetail.setSentence(keyword);
            hotFlowDetail.setSentenceId(comment.getGroupIdStr());
            String awemeId = comment.getAwemeId();
            if (awemeId != null) {
                str = awemeId;
            }
            HotSpotCardGroupData hotSpotCardGroupData = new HotSpotCardGroupData(comment, hotFlowDetail, str);
            CommentRoot commentRoot = new CommentRoot(hotSpotCardGroupData.getGroupId(), String.valueOf(comment.getServiceId()));
            commentRoot.setGroupData(hotSpotCardGroupData);
            commentRoot.setGroupDataAccessor(hotSpotCardGroupData.createGroupDataAccessor());
            return commentRoot;
        }
        String groupIdStr = comment.getGroupIdStr();
        if (groupIdStr != null) {
            str = groupIdStr;
        }
        C1062030ddO c1062030ddO = new C1062030ddO(str);
        CommentRoot commentRoot2 = new CommentRoot(c1062030ddO.LIZ, String.valueOf(comment.getServiceId()));
        commentRoot2.setGroupData(c1062030ddO);
        commentRoot2.setGroupDataAccessor(new C1061970ddI(c1062030ddO, comment));
        return commentRoot2;
    }

    public static void LJI(View view, C0ZHL c0zhl, boolean z) {
        WeakHashMap<Fragment, Observer<AwemeCommentCount>> weakHashMap;
        Fragment fragment;
        if (view == null && (c0zhl == null || (fragment = c0zhl.LIZIZ) == null || (view = fragment.getView()) == null)) {
            return;
        }
        Fragment fragmentFindFragment = FragmentManager.findFragment(view);
        Intrinsics.checkNotNullExpressionValue(fragmentFindFragment, "findFragment(...)");
        if (z) {
            weakHashMap = LIZ;
        } else {
            weakHashMap = LIZIZ;
        }
        if (weakHashMap.containsKey(fragmentFindFragment)) {
            return;
        }
        weakHashMap.put(fragmentFindFragment, new Observer<AwemeCommentCount>() { // from class: X.0ddK
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C1061970ddI c1061970ddI;
                Comment comment;
                CommentRoot<?> commentRoot;
                CommentRoot<?> commentRoot2;
                GroupDataAccessor<?> groupDataAccessor;
                AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
                if (awemeCommentCount != null && (commentRoot2 = awemeCommentCount.getCommentRoot()) != null && (groupDataAccessor = commentRoot2.getGroupDataAccessor()) != null) {
                    groupDataAccessor.setCommentCount(awemeCommentCount.LIZIZ);
                }
                GroupDataAccessor<?> groupDataAccessor2 = null;
                if (awemeCommentCount != null && (commentRoot = awemeCommentCount.getCommentRoot()) != null) {
                    groupDataAccessor2 = commentRoot.getGroupDataAccessor();
                }
                if ((groupDataAccessor2 instanceof C1061970ddI) && (c1061970ddI = (C1061970ddI) groupDataAccessor2) != null && (comment = c1061970ddI.LIZIZ) != null) {
                    Iterator<InterfaceC1062040ddP> it = CommentJumpUtils.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().LLLL(comment);
                    }
                }
            }
        });
        Observer<AwemeCommentCount> observer = weakHashMap.get(fragmentFindFragment);
        if (observer != null) {
            if (z) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLJ();
                C1048150dH0.LIZ.LIZJ(fragmentFindFragment, observer);
            } else {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLJ();
                C1048150dH0.LIZ.LIZLLL(fragmentFindFragment, observer);
            }
        }
    }

    public static void LJ(View view, C0YCE discussParams, boolean z, String enterMethod) {
        Comment commentLIZ;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(discussParams, "discussParams");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C0YQ7 c0yq7 = discussParams.a;
        if (c0yq7 != null && (commentLIZ = c0yq7.LIZ()) != null) {
            Map mapLIZ = LIZ(discussParams);
            ItemMobParam itemMobParam = discussParams.c;
            if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
                str = "";
            }
            VideoCommentPageParam videoCommentPageParamLIZJ = LIZJ(view, null, commentLIZ, z, enterMethod, str, mapLIZ, null);
            if (videoCommentPageParamLIZJ == null) {
                return;
            }
            LJFF(view, null, videoCommentPageParamLIZJ, commentLIZ);
        }
    }

    public static void LJFF(View view, C0ZHL c0zhl, VideoCommentPageParam videoCommentPageParam, Comment comment) {
        Context context;
        ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
        if (view == null || (context = view.getContext()) == null) {
            if (c0zhl != null) {
                context = c0zhl.LIZ;
            } else {
                return;
            }
        }
        Activity activityByContext = activityUtilActivity.getActivityByContext(context);
        if (Intrinsics.areEqual(String.valueOf(comment.getServiceId()), "101")) {
            String cid = comment.getCid();
            if (cid == null) {
                return;
            }
            CommentRoot commentRootLIZ = C1062000ddL.LIZ(comment, cid, String.valueOf(comment.getServiceId()));
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIILJJIL(activityByContext, videoCommentPageParam, commentRootLIZ);
            LJI(view, c0zhl, true);
            return;
        }
        CommentRoot commentRootLIZ2 = C1062000ddL.LIZ(comment, String.valueOf(comment.getGroupId()), String.valueOf(comment.getServiceId()));
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLIIIL(activityByContext, comment, commentRootLIZ2, videoCommentPageParam);
        LJI(view, c0zhl, false);
    }

    public static VideoCommentPageParam LIZJ(View view, C0ZHL c0zhl, Comment comment, boolean z, String str, String str2, Map map, String str3) {
        String str4;
        String uid;
        Context context;
        Fragment fragment;
        String strValueOf = String.valueOf(comment.getServiceId());
        if (Intrinsics.areEqual(strValueOf, "101")) {
            str4 = "trending_page";
        } else if (Intrinsics.areEqual(strValueOf, "148")) {
            str4 = "search_discussion";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown service id: ");
            sb.append(comment.getServiceId());
            C1181120gjT.LIZJ("CommentJumpUtils", StringBuilderCache.release(sb), null);
            return null;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(comment.getCid(), str4, 42100, CommentListScene.SEARCH);
        videoCommentPageParam.setForceOpenReply(z);
        videoCommentPageParam.setForceHideKeyboard(!z);
        videoCommentPageParam.setEnterMethod(str);
        videoCommentPageParam.setEnterFullScreen(false);
        videoCommentPageParam.setEnterFrom(str2);
        if (str3 != null) {
            videoCommentPageParam.setInsertCids(str3, false, false);
        }
        videoCommentPageParam.setOpenFromType(2);
        User user = comment.getUser();
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        videoCommentPageParam.setAuthorUid(uid);
        videoCommentPageParam.setEnableComment(true);
        videoCommentPageParam.setAdCommentStruct(null);
        videoCommentPageParam.setCommentClose(false);
        videoCommentPageParam.setCommentLimited(false);
        videoCommentPageParam.setCustomColorMode(CommentColorMode.MODE_LIGHT);
        videoCommentPageParam.setCommentCount(comment.getReplyCommentTotal());
        AhaUtil.Companion.getClass();
        if (view == null || (context = view.getContext()) == null) {
            if (c0zhl == null) {
                return null;
            }
            context = c0zhl.LIZ;
        }
        videoCommentPageParam.setCustomHeight(Long.valueOf((long) (C553640Lgl.LIZ(context) * 0.73d)));
        String cid = videoCommentPageParam.getCid();
        if (cid != null) {
            videoCommentPageParam.setInsertCids(cid, false, false);
        }
        videoCommentPageParam.setScene(C1052570dO8.LIZ(CommentPublishScene.SEARCH));
        if (view == null && (c0zhl == null || (fragment = c0zhl.LIZIZ) == null || (view = fragment.getView()) == null)) {
            return null;
        }
        Fragment fragmentFindFragment = FragmentManager.findFragment(view);
        Intrinsics.checkNotNullExpressionValue(fragmentFindFragment, "findFragment(...)");
        videoCommentPageParam.setHeaderDependency(new PanelHeaderViewDependency(fragmentFindFragment, comment));
        videoCommentPageParam.setLongPressSupportShareIm(false);
        videoCommentPageParam.setLongPanelStrategy("custom");
        videoCommentPageParam.setCustomLongPanelConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"copy", "delete"}));
        Lazy lazy = LIZLLL;
        ((CommentTrackNode) lazy.getValue()).a = map;
        C1054560dRL.LIZ(videoCommentPageParam, (CommentTrackNode) lazy.getValue());
        return videoCommentPageParam;
    }
}
