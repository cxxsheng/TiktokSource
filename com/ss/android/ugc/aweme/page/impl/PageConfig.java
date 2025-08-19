package com.ss.android.ugc.aweme.page.impl;

import X.AbstractC1035080cvv;
import X.AbstractC1035220cw9;
import X.InterfaceC1035130cw0;
import X.InterfaceC1058000dWt;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_api.service.IGameCommentService;
import com.bytedance.android.gamecp_business_impl.service.comment.GameCommentServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentTabServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentTabService;
import com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentApi;
import com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment;
import com.ss.android.ugc.aweme.comment.experiment.CommentEntertainmentTabTemplateExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentGameCpTabTemplateExp;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.enterprise.model.RawCommentData;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.experiment.CommentLifeServiceRateTabTemplateExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment;
import com.ss.android.ugc.aweme.page.LikePage;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PageConfig {
    public final LinkedHashMap<Integer, InterfaceC1035130cw0> LIZ = new LinkedHashMap<>();
    public final Map<Integer, InterfaceC1058000dWt> LIZIZ;
    public final Map<Integer, InterfaceC1058000dWt> LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    public PageConfig() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        this.LIZJ = linkedHashMap;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<List<? extends InterfaceC1035130cw0>>() { // from class: com.ss.android.ugc.aweme.page.impl.PageConfig$defaultPageList$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends InterfaceC1035130cw0> invoke() {
                Collection<InterfaceC1035130cw0> collectionValues = this.this$0.LIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                return CollectionsKt___CollectionsKt.toList(collectionValues);
            }
        });
        LIZ(new AbstractC1035220cw9() { // from class: X.0dFN
            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 1;
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Aweme awemeLIZIZ;
                super.LIZ(commentRoot, videoCommentPageParam, map);
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                } else {
                    awemeLIZIZ = null;
                }
                if (C21629519e6.LJIJI(awemeLIZIZ)) {
                    FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                    if (familiarFeedService.getFamiliar24StoryService().LJIL() && familiarFeedService.shouldHideCommentIcon(awemeLIZIZ)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Object obj;
                boolean zBooleanValue;
                Boolean bool;
                if (map != null) {
                    obj = map.get("CommentPage_isShowTitleKey");
                } else {
                    obj = null;
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                if (commentRoot == null || videoCommentPageParam == null) {
                    return null;
                }
                return C1048690dHs.LIZIZ(videoCommentPageParam, commentRoot, zBooleanValue);
            }
        });
        LIZ(new AbstractC1035220cw9() { // from class: X.0cw8
            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 5;
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                Aweme awemeLIZIZ = null;
                if (iCommerceServiceCreateICommerceServicebyMonsterPlugin == null) {
                    return null;
                }
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                }
                return iCommerceServiceCreateICommerceServicebyMonsterPlugin.getProductCommentFragment(awemeLIZIZ, videoCommentPageParam);
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                String str;
                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin;
                if (!super.LIZ(commentRoot, videoCommentPageParam, map) || CommentFeatureSettingsForCommentMerge.LIZ()) {
                    return false;
                }
                if (videoCommentPageParam == null || !videoCommentPageParam.getUseSingleTab()) {
                    if (commentRoot != null) {
                        str = commentRoot.LIZIZ;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str, "8478") && C1052020dNF.LJIILL(commentRoot) && (iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false)) != null) {
                        return iCommerceServiceCreateICommerceServicebyMonsterPlugin.needShowProductCommentFragment(C1052020dNF.LIZIZ(commentRoot));
                    }
                }
                return false;
            }
        });
        if (((Number) CommentLifeServiceRateTabTemplateExp.LIZ.getValue()).intValue() == 1) {
            LIZ(new AbstractC1035080cvv() { // from class: X.0cw5
                @Override // X.InterfaceC1035130cw0
                public final int getPageType() {
                    return 8;
                }

                @Override // X.AbstractC1035080cvv
                public final boolean LJFF(CommentRoot commentRoot) {
                    return C1035200cw7.LIZ(commentRoot);
                }

                @Override // X.InterfaceC1035130cw0
                public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
                    Aweme awemeLIZIZ = null;
                    if (iPoiCreateInstanceServiceLJJJJIZL == null) {
                        return null;
                    }
                    if (commentRoot != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    }
                    return iPoiCreateInstanceServiceLJJJJIZL.LJI(awemeLIZIZ, true);
                }
            });
        } else {
            LIZ(new AbstractC1035220cw9() { // from class: X.0cw6
                public static final /* synthetic */ int LIZ = 0;

                @Override // X.InterfaceC1035130cw0
                public final int getPageType() {
                    return 8;
                }

                @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
                public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    if (super.LIZ(commentRoot, videoCommentPageParam, map) && C1035200cw7.LIZ(commentRoot)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1035130cw0
                public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
                    Aweme awemeLIZIZ = null;
                    if (iPoiCreateInstanceServiceLJJJJIZL == null) {
                        return null;
                    }
                    if (commentRoot != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    }
                    return iPoiCreateInstanceServiceLJJJJIZL.LJI(awemeLIZIZ, false);
                }
            });
        }
        LIZ(new LikePage());
        LIZ(new AbstractC1035220cw9() { // from class: X.0diu
            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 12;
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Aweme awemeLIZIZ;
                String collectUserIds;
                String eventType;
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                String noticeAccountType = null;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                } else {
                    awemeLIZIZ = null;
                }
                Bundle bundle = new Bundle();
                if (videoCommentPageParam != null) {
                    collectUserIds = videoCommentPageParam.getCollectUserIds();
                } else {
                    collectUserIds = null;
                }
                bundle.putString("key_collect_user_ids", collectUserIds);
                if (videoCommentPageParam != null) {
                    eventType = videoCommentPageParam.getEventType();
                } else {
                    eventType = null;
                }
                bundle.putString("key_previous_page", eventType);
                if (videoCommentPageParam != null) {
                    noticeAccountType = videoCommentPageParam.getNoticeAccountType();
                }
                bundle.putString("key_notice_account_type", noticeAccountType);
                return c19512111Fk.getPostCollectInfoFragment(awemeLIZIZ, bundle);
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                String collectUserIds;
                FriendInteractionInfoStruct friendInteractionInfoStruct;
                if (!super.LIZ(commentRoot, videoCommentPageParam, map)) {
                    return false;
                }
                Aweme awemeLIZIZ = null;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                }
                if (awemeLIZIZ != null && (friendInteractionInfoStruct = awemeLIZIZ.interactiveInfo) != null && friendInteractionInfoStruct.interactionPanelType == 3) {
                    return false;
                }
                FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                if (familiarFeedService.getFamiliar24StoryService().LJIILL(awemeLIZIZ) || familiarFeedService.getFamiliar24StoryService().LJIILIIL(awemeLIZIZ)) {
                    return false;
                }
                if (videoCommentPageParam != null && (collectUserIds = videoCommentPageParam.getCollectUserIds()) != null && collectUserIds.length() != 0) {
                    return C21629519e6.LJJJJLL(awemeLIZIZ);
                }
                if ((C21629519e6.LJJJJLL(awemeLIZIZ) && C21629519e6.LJJIIJ(awemeLIZIZ) && C21629519e6.LJIJI(awemeLIZIZ) && MomentService.INSTANCE.LJJJJZI(awemeLIZIZ)) || !C21629519e6.LJJJJLL(awemeLIZIZ) || ABManager.getInstance().getIntValue(true, "collect_notice_enable", 31744, 0) <= 0) {
                    return false;
                }
                return true;
            }
        });
        LIZ(new AbstractC1035220cw9() { // from class: X.0diw
            public InterfaceC1402090mTs LIZ;

            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 3;
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final void LIZJ(FragmentActivity activity, C1058840dYF containerFragment) {
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(activity, "activity");
                super.LIZJ(activity, containerFragment);
                this.LIZ = C114G.LIZIZ.LJ(activity);
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Aweme awemeLIZIZ;
                long playCount;
                boolean z;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                } else {
                    awemeLIZIZ = null;
                }
                if (videoCommentPageParam == null) {
                    return null;
                }
                if (awemeLIZIZ != null && awemeLIZIZ.getStatistics() != null) {
                    AwemeStatistics statistics = awemeLIZIZ.getStatistics();
                    Intrinsics.checkNotNull(statistics);
                    playCount = statistics.getPlayCount();
                } else {
                    playCount = 0;
                }
                C114G c114g = C114G.LIZIZ;
                String groupId = videoCommentPageParam.getGroupId();
                if (groupId == null) {
                    groupId = "";
                }
                String enterFrom = videoCommentPageParam.getEnterFrom();
                String browseRecordStatus = videoCommentPageParam.getBrowseRecordStatus();
                boolean zIsStory = videoCommentPageParam.isStory();
                String insertBrowseUserIds = videoCommentPageParam.getInsertBrowseUserIds();
                String noticeAccountType = videoCommentPageParam.getNoticeAccountType();
                String browsePanelTitlePre = videoCommentPageParam.getBrowsePanelTitlePre();
                if (!C21629519e6.LJJJZ(awemeLIZIZ) && !C21629519e6.LJIJI(awemeLIZIZ)) {
                    z = false;
                } else {
                    z = true;
                }
                return c114g.LIZIZ(groupId, playCount, enterFrom, browseRecordStatus, zIsStory, insertBrowseUserIds, noticeAccountType, browsePanelTitlePre, z);
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                FriendInteractionInfoStruct friendInteractionInfoStruct;
                FriendInteractionInfoStruct friendInteractionInfoStruct2;
                if (this.LIZ != null && C1052020dNF.LIZIZ(commentRoot) != null && super.LIZ(commentRoot, videoCommentPageParam, map) && videoCommentPageParam != null) {
                    Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    Intrinsics.checkNotNull(awemeLIZIZ);
                    InterfaceC1402090mTs interfaceC1402090mTs = this.LIZ;
                    Intrinsics.checkNotNull(interfaceC1402090mTs);
                    if (C1972807hL.LIZ(awemeLIZIZ, true, null, 4)) {
                        C114G c114g = C114G.LIZIZ;
                        if (!c114g.LJII() || (((friendInteractionInfoStruct = awemeLIZIZ.interactiveInfo) != null && friendInteractionInfoStruct.interactionPanelType == 3) || (C19452010wl.LIZIZ.LJFF().LJIIIIZZ() && (friendInteractionInfoStruct2 = awemeLIZIZ.interactiveInfo) != null && friendInteractionInfoStruct2.viewPanelType == 2))) {
                            return false;
                        }
                        if (((Intrinsics.areEqual("message", videoCommentPageParam.getEventType()) && interfaceC1402090mTs.ig0()) || (C21629519e6.LJJJJLL(awemeLIZIZ) && (!c114g.LJFF(videoCommentPageParam.getEventType()) || Intrinsics.areEqual("push", videoCommentPageParam.getEventType()) || interfaceC1402090mTs.jh0(awemeLIZIZ.getAid())))) && !C112O.LIZJ.getDisableBrowserRecord()) {
                            return true;
                        }
                    }
                }
                return false;
            }
        });
        LIZ(new AbstractC1035220cw9() { // from class: X.0cw1
            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 9;
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                IAdCommentTabService iAdCommentTabServiceLIZJ;
                if (!super.LIZ(commentRoot, videoCommentPageParam, map)) {
                    return false;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCommentTabService.class, false);
                if (serviceFromMap != null) {
                    iAdCommentTabServiceLIZJ = (IAdCommentTabService) serviceFromMap;
                } else {
                    iAdCommentTabServiceLIZJ = AdCommentTabServiceImpl.LIZJ();
                }
                if (!iAdCommentTabServiceLIZJ.LIZIZ(C1052020dNF.LIZIZ(commentRoot))) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Aweme awemeLIZIZ;
                IAdCommentTabService iAdCommentTabServiceLIZJ;
                String eventType = null;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                } else {
                    awemeLIZIZ = null;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCommentTabService.class, false);
                if (serviceFromMap != null) {
                    iAdCommentTabServiceLIZJ = (IAdCommentTabService) serviceFromMap;
                } else {
                    iAdCommentTabServiceLIZJ = AdCommentTabServiceImpl.LIZJ();
                }
                if (videoCommentPageParam != null) {
                    eventType = videoCommentPageParam.getEventType();
                }
                BaseAdCommentFragment baseAdCommentFragmentLIZ = iAdCommentTabServiceLIZJ.LIZ(awemeLIZIZ, eventType);
                Bundle bundle = new Bundle();
                if (videoCommentPageParam != null) {
                    bundle.putSerializable("comment_params", videoCommentPageParam);
                }
                baseAdCommentFragmentLIZ.setArguments(bundle);
                return baseAdCommentFragmentLIZ;
            }
        });
        if (((Number) CommentGameCpTabTemplateExp.LIZ.getValue()).intValue() == 1) {
            LIZ(new AbstractC1035080cvv() { // from class: X.0cvr
                @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC1035130cw0
                public final int getPageType() {
                    return 14;
                }

                @Override // X.AbstractC1035080cvv
                public final boolean LJFF(CommentRoot commentRoot) {
                    AnchorInfo anchorInfo;
                    String extra;
                    String strOptString;
                    if (commentRoot != null) {
                        try {
                            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                            if (awemeLIZIZ != null && (anchorInfo = awemeLIZIZ.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null && (strOptString = new JSONObject(extra).optString("video_game_comment_schema")) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(strOptString)) {
                                return true;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.g.GameCpCommentTabTemplatePage", "showAdditionalCondition", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return false;
                        }
                    }
                    Result.m1866constructorimpl(null);
                    return false;
                }

                @Override // X.InterfaceC1035130cw0
                public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    IGameCommentService iGameCommentServiceLIZIZ;
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGameCommentService.class, false);
                    if (serviceFromMap != null) {
                        iGameCommentServiceLIZIZ = (IGameCommentService) serviceFromMap;
                    } else {
                        iGameCommentServiceLIZIZ = GameCommentServiceImpl.LIZIZ();
                    }
                    Aweme awemeLIZIZ = null;
                    if (iGameCommentServiceLIZIZ == null) {
                        return null;
                    }
                    if (commentRoot != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    }
                    return iGameCommentServiceLIZIZ.LIZ(awemeLIZIZ, videoCommentPageParam);
                }
            });
        } else {
            LIZ(new AbstractC1035220cw9() { // from class: X.0cvw
                @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC1035130cw0
                public final int getPageType() {
                    return 14;
                }

                @Override // X.InterfaceC1035130cw0
                public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    Aweme awemeLIZIZ;
                    if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
                        AbstractC1060640db9 abstractC1060640db9 = new AbstractC1060640db9() { // from class: X.12Ia
                            public static final /* synthetic */ int p = 0;
                            public AnnieXLynxView h;
                            public ConstraintLayout j;
                            public String k;
                            public View l;

                            /* renamed from: m, reason: collision with root package name */
                            public boolean f4005m;
                            public String n;
                            public String o;

                            @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneFullName() {
                                return "com/ss/android/ugc/aweme/comment/gamecp/GameCpCommentFragment";
                            }

                            @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneSimpleName() {
                                return "GameCpCommentFragment";
                            }

                            @Override // X.AbstractC1060640db9
                            public final int uV() {
                                return 14;
                            }

                            @Override // X.InterfaceC1057810dWa
                            public final RecyclerView provideScrollView() {
                                View view = getView();
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                                return AV((ViewGroup) view);
                            }

                            public final String zV() {
                                String aid;
                                Aweme aweme = this.c;
                                if (aweme == null || (aid = aweme.getAid()) == null) {
                                    return "";
                                }
                                return aid;
                            }

                            @Override // X.InterfaceC1057810dWa
                            public final String getTabDisplayTitle() {
                                if (xV().length() == 0) {
                                    return "游戏评价";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("游戏评价 ");
                                sb.append(xV());
                                return StringBuilderCache.release(sb);
                            }

                            public final Pair<String, String> BV() {
                                JSONArray jSONArray;
                                AnchorInfo anchorInfo;
                                String extra;
                                try {
                                    jSONArray = new JSONArray();
                                    Aweme aweme = this.c;
                                    if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null && extra.length() > 0) {
                                        jSONArray = new JSONArray(new JSONObject(extra).optString("simple_game_info_msg", ""));
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.g.gam11", "ggaid", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                if (jSONArray.length() > 0 && jSONArray.length() > 0) {
                                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
                                    return new Pair<>(jSONObject.optString("game_id", ""), new JSONObject(jSONObject.optString("game_attr", "")).optString("game_name", ""));
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                return new Pair<>("", "");
                            }

                            public final JSONArray CV() {
                                JSONArray jSONArray;
                                AnchorInfo anchorInfo;
                                String extra;
                                boolean z;
                                JSONArray jSONArray2 = new JSONArray();
                                try {
                                    Aweme aweme = this.c;
                                    Unit unit = null;
                                    if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                                        if (extra.length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (!z) {
                                            extra = null;
                                        }
                                        if (extra != null) {
                                            jSONArray = new JSONArray(new JSONObject(extra).optString("simple_game_info_msg", ""));
                                            try {
                                                unit = Unit.INSTANCE;
                                                jSONArray2 = jSONArray;
                                            } catch (Throwable th) {
                                                th = th;
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.g.gam11", "ggaiar", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return jSONArray;
                                            }
                                        }
                                    }
                                    Result.m1866constructorimpl(unit);
                                    return jSONArray2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    jSONArray = jSONArray2;
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
                            /* JADX WARN: Removed duplicated region for block: B:39:0x008e A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:4:0x000c, B:6:0x0011, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:16:0x0038, B:18:0x003e, B:19:0x0047, B:21:0x004f, B:23:0x0060, B:24:0x0062, B:26:0x0069, B:37:0x0085, B:39:0x008e, B:41:0x00bb, B:43:0x00c3, B:45:0x00c9, B:46:0x00d0, B:48:0x00d9, B:49:0x00dc, B:50:0x00e4), top: B:55:0x000c }] */
                            @Override // X.AbstractC1060640db9
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void refresh() {
                                /*
                                    r9 = this;
                                    java.lang.String r1 = r9.k
                                    java.lang.String r0 = r9.zV()
                                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                                    if (r0 != 0) goto Lfb
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.c     // Catch: java.lang.Throwable -> Le8
                                    r5 = 0
                                    if (r0 == 0) goto Le4
                                    com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto Le4
                                    java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto Le4
                                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Le8
                                    r1.<init>(r0)     // Catch: java.lang.Throwable -> Le8
                                    java.lang.String r0 = "video_game_comment_schema"
                                    java.lang.String r8 = r1.optString(r0)     // Catch: java.lang.Throwable -> Le8
                                    if (r8 == 0) goto Le4
                                    com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r0 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE     // Catch: java.lang.Throwable -> Le8
                                    boolean r0 = r0.isNotNullOrEmpty(r8)     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto Le4
                                    android.view.View r0 = r9.getView()     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto L77
                                    android.view.View r1 = r0.getRootView()     // Catch: java.lang.Throwable -> Le8
                                    if (r1 == 0) goto L77
                                    r0 = 2131369024(0x7f0a1c40, float:1.8358015E38)
                                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Throwable -> Le8
                                    androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0     // Catch: java.lang.Throwable -> Le8
                                L47:
                                    r9.j = r0     // Catch: java.lang.Throwable -> Le8
                                    android.content.Context r6 = r9.getContext()     // Catch: java.lang.Throwable -> Le8
                                    if (r6 == 0) goto Le4
                                    X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ     // Catch: java.lang.Throwable -> Le8
                                    r0.getClass()     // Catch: java.lang.Throwable -> Le8
                                    com.ss.android.ugc.aweme.comment.services.CommentService r2 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()     // Catch: java.lang.Throwable -> Le8
                                    android.content.Context r1 = r9.getContext()     // Catch: java.lang.Throwable -> Le8
                                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto L75
                                    androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1     // Catch: java.lang.Throwable -> Le8
                                L62:
                                    com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r2.LLIL(r1)     // Catch: java.lang.Throwable -> Le8
                                    r3 = -1
                                    if (r0 == 0) goto L80
                                    int[] r1 = X.C0X2T.LIZ     // Catch: java.lang.Throwable -> Le8
                                    int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> Le8
                                    r1 = r1[r0]     // Catch: java.lang.Throwable -> Le8
                                    r0 = 1
                                    if (r1 == r0) goto L7d
                                    goto L79
                                L75:
                                    r1 = r5
                                    goto L62
                                L77:
                                    r0 = r5
                                    goto L47
                                L79:
                                    r0 = 2
                                    if (r1 != r0) goto L80
                                    goto L83
                                L7d:
                                    java.lang.String r7 = "light"
                                    goto L85
                                L80:
                                    java.lang.String r7 = "auto"
                                    goto L85
                                L83:
                                    java.lang.String r7 = "dark"
                                L85:
                                    r9.HV()     // Catch: java.lang.Throwable -> Le8
                                    com.bytedance.android.gamecp.base.core.service.IGameCPService r4 = com.bytedance.android.gamecp_business_api.GameCPManager.getGameCPService()     // Catch: java.lang.Throwable -> Le8
                                    if (r4 == 0) goto Le4
                                    android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> Le8
                                    android.net.Uri$Builder r2 = r0.buildUpon()     // Catch: java.lang.Throwable -> Le8
                                    java.lang.String r1 = "custom_track_context"
                                    java.lang.String r0 = r9.n     // Catch: java.lang.Throwable -> Le8
                                    android.net.Uri$Builder r0 = r2.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> Le8
                                    android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> Le8
                                    java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Le8
                                    java.lang.String r0 = "toString(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Le8
                                    java.lang.String r0 = "commentColorMode"
                                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)     // Catch: java.lang.Throwable -> Le8
                                    java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)     // Catch: java.lang.Throwable -> Le8
                                    com.bytedance.android.anniex.ui.AnnieXLynxView r2 = r4.W(r6, r1, r0, r5)     // Catch: java.lang.Throwable -> Le8
                                    if (r2 == 0) goto Le4
                                    r9.h = r2     // Catch: java.lang.Throwable -> Le8
                                    com.bytedance.android.gamecp.base.core.service.IGameCPService r0 = com.bytedance.android.gamecp_business_api.GameCPManager.getGameCPService()     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto Ld0
                                    com.bytedance.android.gamecp.base.core.service.ITrackService r1 = r0.LLLILZ()     // Catch: java.lang.Throwable -> Le8
                                    if (r1 == 0) goto Ld0
                                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> Le8
                                    r1.LJJLL(r2, r0)     // Catch: java.lang.Throwable -> Le8
                                Ld0:
                                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams     // Catch: java.lang.Throwable -> Le8
                                    r1.<init>(r3, r3)     // Catch: java.lang.Throwable -> Le8
                                    androidx.constraintlayout.widget.ConstraintLayout r0 = r9.j     // Catch: java.lang.Throwable -> Le8
                                    if (r0 == 0) goto Ldc
                                    r0.addView(r2, r1)     // Catch: java.lang.Throwable -> Le8
                                Ldc:
                                    java.lang.String r0 = r9.zV()     // Catch: java.lang.Throwable -> Le8
                                    r9.k = r0     // Catch: java.lang.Throwable -> Le8
                                    kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Le8
                                Le4:
                                    kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> Le8
                                    return
                                Le8:
                                    r4 = move-exception
                                    java.lang.String r3 = "java/lang/Throwable"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.s.a.u.aw.com4.g.gam11"
                                    java.lang.String r0 = "locom1li"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                                    kotlin.Result.m1866constructorimpl(r0)
                                Lfb:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C19773712Ia.refresh():void");
                            }

                            public final String xV() {
                                JSONObject jSONObject;
                                long jOptLong;
                                boolean z;
                                boolean z2;
                                AnchorInfo anchorInfo;
                                String extra;
                                try {
                                    Aweme aweme = this.c;
                                    if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                                        jSONObject = new JSONObject(extra);
                                    } else {
                                        jSONObject = null;
                                    }
                                    if (jSONObject != null) {
                                        jOptLong = jSONObject.optLong("game_comment_total");
                                    } else {
                                        jOptLong = 0;
                                    }
                                    if (jOptLong == 0) {
                                        return "";
                                    }
                                    if (1 <= jOptLong && jOptLong < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        return String.valueOf(jOptLong);
                                    }
                                    if (ImSdkSlowDbOpCostLimitSettings.DEFAULT <= jOptLong && jOptLong < 100001) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jOptLong / 10000)}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str);
                                        sb.append((char) 19975);
                                        return StringBuilderCache.release(sb);
                                    }
                                    if (jOptLong >= 100000) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append((int) (jOptLong / 10000));
                                        sb2.append((char) 19975);
                                        return StringBuilderCache.release(sb2);
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                    return "";
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.g.gam11", "gcom1cou", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return "";
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:124:0x0236  */
                            /* JADX WARN: Removed duplicated region for block: B:135:0x0260 A[Catch: all -> 0x0274, TryCatch #2 {all -> 0x0274, blocks: (B:133:0x0254, B:135:0x0260, B:136:0x026a), top: B:150:0x0254, outer: #4 }] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void HV() {
                                /*
                                    Method dump skipped, instructions count: 674
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C19773712Ia.HV():void");
                            }

                            @Override // X.AbstractC1060640db9, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
                            public final void setUserVisibleHint(boolean z) {
                                super.setUserVisibleHint(z);
                                GV(z);
                            }

                            public final RecyclerView AV(ViewGroup viewGroup) {
                                RecyclerView recyclerViewAV;
                                if (viewGroup instanceof RecyclerView) {
                                    RecyclerView recyclerView = (RecyclerView) viewGroup;
                                    if (recyclerView.isAttachedToWindow()) {
                                        return recyclerView;
                                    }
                                }
                                int childCount = viewGroup.getChildCount();
                                if (childCount <= 0) {
                                    return null;
                                }
                                int i = 0;
                                do {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) {
                                        RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                        if (recyclerView2.isAttachedToWindow()) {
                                            return recyclerView2;
                                        }
                                    }
                                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (recyclerViewAV = AV((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                                        return recyclerViewAV;
                                    }
                                    i++;
                                } while (i < childCount);
                                return null;
                            }

                            public final void GV(boolean z) {
                                ITrackService iTrackServiceLLLILZ;
                                ITrackService iTrackServiceLLLILZ2;
                                if (this.f4005m) {
                                    if (z) {
                                        IGameCPService gameCPService = GameCPManager.getGameCPService();
                                        if (gameCPService != null && (iTrackServiceLLLILZ2 = gameCPService.LLLILZ()) != null) {
                                            iTrackServiceLLLILZ2.LJJLIIIJL(this);
                                            return;
                                        }
                                        return;
                                    }
                                    IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                                    if (gameCPService2 != null && (iTrackServiceLLLILZ = gameCPService2.LLLILZ()) != null) {
                                        iTrackServiceLLLILZ.LLFF(this);
                                    }
                                    this.f4005m = false;
                                }
                            }

                            @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
                            public final void onTabSelected(String str) {
                                ITrackService iTrackServiceLLLILZ;
                                View view;
                                ITrackService iTrackServiceLLLILZ2;
                                String str2;
                                if (!this.f4005m && (view = this.l) != null) {
                                    HV();
                                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                                    if (gameCPService != null && (iTrackServiceLLLILZ2 = gameCPService.LLLILZ()) != null) {
                                        if (Intrinsics.areEqual(str, "slide")) {
                                            str2 = "draw";
                                        } else {
                                            str2 = "click";
                                        }
                                        iTrackServiceLLLILZ2.LLIIJI(this, view, "video_comment_tab", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_way", str2)), MapsKt__MapsKt.emptyMap(), true, this.n);
                                    }
                                    this.f4005m = true;
                                }
                                IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                                if (gameCPService2 != null && (iTrackServiceLLLILZ = gameCPService2.LLLILZ()) != null) {
                                    iTrackServiceLLLILZ.sendLog("livesdk_game_promote_user_game_comment_tab_click", EV(str));
                                }
                            }

                            public final Map<String, String> EV(String str) {
                                String authorUid;
                                String aid;
                                String eventType;
                                String str2;
                                String requestId;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                Aweme aweme = this.c;
                                String str3 = "";
                                if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                                    authorUid = "";
                                }
                                linkedHashMap2.put("author_id", authorUid);
                                Aweme aweme2 = this.c;
                                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                    aid = "";
                                }
                                linkedHashMap2.put("group_id", aid);
                                linkedHashMap2.put("anchor_type", "game_promote");
                                VideoCommentPageParam videoCommentPageParam2 = this.d;
                                if (videoCommentPageParam2 == null || (eventType = videoCommentPageParam2.getEventType()) == null) {
                                    eventType = "";
                                }
                                linkedHashMap2.put("enter_from", eventType);
                                linkedHashMap2.put("game_id", BV().getFirst());
                                linkedHashMap2.put("game_name", BV().getSecond());
                                JSONObject jSONObject = new JSONObject();
                                Aweme aweme3 = this.c;
                                if (aweme3 != null && (requestId = aweme3.getRequestId()) != null) {
                                    str3 = requestId;
                                }
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("request_id", str3));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                linkedHashMap2.put("log_pb", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                String curUserId = AccountProxyService.get().userService().getCurUserId();
                                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                                linkedHashMap2.put("user_id", curUserId);
                                if (str != null) {
                                    if (Intrinsics.areEqual(str, "slide")) {
                                        str2 = "draw";
                                    } else {
                                        str2 = "click";
                                    }
                                    linkedHashMap2.put("action_way", str2);
                                }
                                return linkedHashMap2;
                            }

                            public final String FV(JSONArray jSONArray) {
                                String str;
                                String str2;
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    if (jSONArray.length() == 0) {
                                        return "";
                                    }
                                    int length = jSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                                        String strOptString = jSONObject2.optString("game_id", "");
                                        String strOptString2 = jSONObject2.optString("biz_id", "");
                                        String strOptString3 = jSONObject2.optString("biz_mode", "");
                                        String strOptString4 = jSONObject2.optString("biz_type", "");
                                        if (!Intrinsics.areEqual(strOptString4, "0") && Intrinsics.areEqual(strOptString4, ProfileManager.VERSION)) {
                                            str = "star";
                                        } else {
                                            str = "douyingame";
                                        }
                                        String strOptString5 = jSONObject2.optString("biz_extra", "");
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("biz_id", strOptString2);
                                        jSONObject3.put("biz_type", str);
                                        jSONObject3.put("biz_mode", strOptString3);
                                        jSONObject3.put("biz_extra", strOptString5);
                                        JSONObject jSONObject4 = new JSONObject(jSONObject2.optString("game_attr", ""));
                                        Iterator<String> itKeys = jSONObject4.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            if (!Intrinsics.areEqual(next, "game_icon_bundler") && !Intrinsics.areEqual(next, "game_images_bundler")) {
                                                jSONObject3.put(next, jSONObject4.opt(next));
                                            }
                                        }
                                        String strOptString6 = jSONObject3.optString("game_platform", "");
                                        if (Intrinsics.areEqual(strOptString6, "2")) {
                                            str2 = "mini";
                                        } else if (Intrinsics.areEqual(strOptString6, "3")) {
                                            str2 = "mini_play";
                                        } else {
                                            str2 = "app";
                                        }
                                        jSONObject3.put("game_platform", str2);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str2);
                                        sb.append('_');
                                        sb.append(strOptString);
                                        jSONObject.put(StringBuilderCache.release(sb), jSONObject3);
                                    }
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.g.gam11", "gtragai", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return "";
                                }
                            }

                            @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
                            public final void onCommentPageDismiss(Activity activity, String clickType) {
                                Intrinsics.checkNotNullParameter(clickType, "clickType");
                                GV(false);
                            }

                            @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
                            public final void onCommentPageShow(Activity activity, Integer num) {
                                ITrackService iTrackServiceLLLILZ;
                                if (!TextUtils.equals(this.k, zV())) {
                                    AnnieXLynxView annieXLynxView = this.h;
                                    if (annieXLynxView != null) {
                                        ViewExtensionsKt.LJIIIZ(annieXLynxView);
                                    }
                                    ICommentListPageContainer iCommentListPageContainer = this.g;
                                    if (iCommentListPageContainer != null) {
                                        iCommentListPageContainer.Lo(this);
                                    }
                                }
                                IGameCPService gameCPService = GameCPManager.getGameCPService();
                                if (gameCPService != null && (iTrackServiceLLLILZ = gameCPService.LLLILZ()) != null) {
                                    iTrackServiceLLLILZ.sendLog("livesdk_game_promote_user_game_comment_tab_show", EV(null));
                                }
                            }

                            @Override // androidx.fragment.app.Fragment
                            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
                                Intrinsics.checkNotNullParameter(inflater, "inflater");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1436, null, false);
                                this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            }
                        };
                        abstractC1060640db9.c = awemeLIZIZ;
                        abstractC1060640db9.d = videoCommentPageParam;
                        return abstractC1060640db9;
                    }
                    return null;
                }

                @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
                public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    AnchorInfo anchorInfo;
                    String extra;
                    String strOptString;
                    super.LIZ(commentRoot, videoCommentPageParam, map);
                    if (commentRoot != null) {
                        try {
                            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                            if (awemeLIZIZ != null && (anchorInfo = awemeLIZIZ.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null && (strOptString = new JSONObject(extra).optString("video_game_comment_schema")) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(strOptString)) {
                                return true;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.g.gam144", "ispagcans", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return false;
                        }
                    }
                    Result.m1866constructorimpl(null);
                    return false;
                }
            });
        }
        if (((Number) CommentEntertainmentTabTemplateExp.LIZ.getValue()).intValue() == 1) {
            LIZ(new AbstractC1035080cvv() { // from class: X.0cvt
                @Override // X.InterfaceC1035130cw0
                public final int getPageType() {
                    return 15;
                }

                @Override // X.AbstractC1035080cvv
                public final List<Integer> LJ() {
                    return CollectionsKt__CollectionsKt.mutableListOf(11);
                }

                @Override // X.AbstractC1035080cvv
                public final boolean LJFF(CommentRoot commentRoot) {
                    return C1035110cvy.LIZ(commentRoot);
                }

                @Override // X.InterfaceC1035130cw0
                public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    if (commentRoot != null && C1052020dNF.LIZIZ(commentRoot) != null) {
                        AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment = new AbsCommentHunterPageItemFragment() { // from class: X.0cwJ
                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneFullName() {
                                return "com/ss/android/ugc/aweme/comment/entertainment/EntertainmentCommentTemplateFragment";
                            }

                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneSimpleName() {
                                return "EntertainmentCommentTemplateFragment";
                            }

                            @Override // X.AbstractC1060640db9
                            public final int uV() {
                                return 15;
                            }

                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                            public final Observable<String> CV() {
                                String id;
                                AnchorInfo anchorInfo;
                                EntertainmentCommentApi.LIZ.getClass();
                                EntertainmentCommentApi entertainmentCommentApiLIZ = C412190FzC.LIZ();
                                Aweme aweme = this.c;
                                if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
                                    id = "";
                                }
                                return entertainmentCommentApiLIZ.getCommentListString(id, "recommend", 2, 10, 2, 0, 1, 0, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                            }

                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                            public final long BV() {
                                String extra;
                                AnchorInfo anchorInfo;
                                long jOptInt = 0;
                                try {
                                    Aweme aweme = this.c;
                                    if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
                                        extra = "";
                                    }
                                    jOptInt = new JSONObject(new JSONObject(extra).optString("ent_comment_tab")).optInt("total");
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                    return jOptInt;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ent3.EntertainmentCommentTemplateFragment", "getTabCount", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return jOptInt;
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                            public final String getTabName() {
                                String extra;
                                AnchorInfo anchorInfo;
                                String str = "";
                                try {
                                    Aweme aweme = this.c;
                                    if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
                                        extra = "";
                                    }
                                    String strOptString = new JSONObject(new JSONObject(extra).optString("ent_comment_tab")).optString(MiPushMessage.KEY_TITLE);
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    try {
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                        return strOptString;
                                    } catch (Throwable th) {
                                        th = th;
                                        str = strOptString;
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ent3.EntertainmentCommentTemplateFragment", "getTabName", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        return str;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
                            /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
                            /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.util.Map<java.lang.String, java.lang.String> EV() {
                                /*
                                    r8 = this;
                                    java.lang.String r5 = "optString(...)"
                                    java.lang.String r4 = ""
                                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L44
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.c     // Catch: java.lang.Throwable -> L44
                                    if (r0 == 0) goto L16
                                    com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()     // Catch: java.lang.Throwable -> L44
                                    if (r0 == 0) goto L16
                                    java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Throwable -> L44
                                    if (r0 != 0) goto L17
                                L16:
                                    r0 = r4
                                L17:
                                    r1.<init>(r0)     // Catch: java.lang.Throwable -> L44
                                    java.lang.String r0 = "ent_comment_tab"
                                    java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> L44
                                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L44
                                    r1.<init>(r2)     // Catch: java.lang.Throwable -> L44
                                    java.lang.String r0 = "title"
                                    java.lang.String r6 = r1.optString(r0)     // Catch: java.lang.Throwable -> L44
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r5)     // Catch: java.lang.Throwable -> L44
                                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
                                    r1.<init>(r2)     // Catch: java.lang.Throwable -> L48
                                    java.lang.String r0 = "media_type"
                                    java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Throwable -> L48
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)     // Catch: java.lang.Throwable -> L48
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L42
                                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L42
                                    goto L5c
                                L42:
                                    r7 = move-exception
                                    goto L4a
                                L44:
                                    r7 = move-exception
                                    r3 = r4
                                    r6 = r4
                                    goto L4a
                                L48:
                                    r7 = move-exception
                                    r3 = r4
                                L4a:
                                    java.lang.String r5 = "java/lang/Throwable"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.s.a.u.aw.com4.ent3.EntertainmentCommentTemplateFragment"
                                    java.lang.String r0 = "schemaQueryParameter"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r5, r2)
                                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
                                    kotlin.Result.m1866constructorimpl(r0)
                                L5c:
                                    r0 = 6
                                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                                    java.lang.String r1 = "enter_from"
                                    java.lang.String r0 = "comment_panel_ysz_tab"
                                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                                    r0 = 0
                                    r2[r0] = r1
                                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r8.d
                                    r5 = 0
                                    if (r0 == 0) goto Lcc
                                    java.lang.String r1 = r0.getEventType()
                                L73:
                                    if (r1 != 0) goto L76
                                    r1 = r4
                                L76:
                                    java.lang.String r0 = "scene"
                                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                                    r0 = 1
                                    r2[r0] = r1
                                    java.lang.String r0 = "ysz_tab_label"
                                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r6)
                                    r0 = 2
                                    r2[r0] = r1
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.c
                                    if (r0 == 0) goto Lca
                                    com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
                                    if (r0 == 0) goto Lca
                                    java.lang.String r1 = r0.getTitle()
                                L96:
                                    if (r1 != 0) goto L99
                                    r1 = r4
                                L99:
                                    java.lang.String r0 = "ysz_name"
                                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                                    r0 = 3
                                    r2[r0] = r1
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.c
                                    if (r0 == 0) goto Lb0
                                    com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
                                    if (r0 == 0) goto Lb0
                                    java.lang.String r5 = r0.getId()
                                Lb0:
                                    if (r5 == 0) goto Lb3
                                    r4 = r5
                                Lb3:
                                    java.lang.String r0 = "ysz_cid"
                                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
                                    r0 = 4
                                    r2[r0] = r1
                                    java.lang.String r0 = "ysz_type"
                                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
                                    r0 = 5
                                    r2[r0] = r1
                                    java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
                                    return r0
                                Lca:
                                    r1 = r5
                                    goto L96
                                Lcc:
                                    r1 = r5
                                    goto L73
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1035320cwJ.EV():java.util.Map");
                            }

                            @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                            public final void onCommentRootChange(CommentRoot<?> commentRoot2) {
                                super.onCommentRootChange(commentRoot2);
                                ICommentListPageContainer iCommentListPageContainer = this.g;
                                if (iCommentListPageContainer != null) {
                                    iCommentListPageContainer.Lo(this);
                                }
                            }
                        };
                        absCommentHunterPageItemFragment.d = videoCommentPageParam;
                        return absCommentHunterPageItemFragment;
                    }
                    return null;
                }
            });
        } else {
            LIZ(new AbstractC1035220cw9() { // from class: X.0cvx
                public static final /* synthetic */ int LIZ = 0;

                @Override // X.InterfaceC1035130cw0
                public final int getPageType() {
                    return 15;
                }

                @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
                public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    super.LIZ(commentRoot, videoCommentPageParam, map);
                    return C1035110cvy.LIZ(commentRoot);
                }

                @Override // X.InterfaceC1035130cw0
                public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                    if (commentRoot != null && C1052020dNF.LIZIZ(commentRoot) != null) {
                        EntertainmentCommentListFragment entertainmentCommentListFragment = new EntertainmentCommentListFragment();
                        entertainmentCommentListFragment.d = videoCommentPageParam;
                        return entertainmentCommentListFragment;
                    }
                    return null;
                }
            });
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LIZ(new AbstractC1035220cw9() { // from class: X.0cw4
            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 111;
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Bundle bundle = new Bundle();
                ReplyTreeListFragment replyTreeListFragment = new ReplyTreeListFragment();
                replyTreeListFragment.setArguments(bundle);
                return replyTreeListFragment;
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Integer withStingType;
                super.LIZ(commentRoot, videoCommentPageParam, map);
                if (videoCommentPageParam != null && (withStingType = videoCommentPageParam.getWithStingType()) != null && withStingType.intValue() == 111) {
                    return true;
                }
                return false;
            }
        });
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        LIZ(new AbstractC1035220cw9() { // from class: X.0cvz
            @Override // X.InterfaceC1035130cw0
            public final int getPageType() {
                return 13;
            }

            @Override // X.InterfaceC1035130cw0
            public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                Aweme awemeLIZIZ;
                if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
                    return EnterpriseServiceImpl.LJJJJLL().LJIIL(awemeLIZIZ);
                }
                return null;
            }

            @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
            public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
                AnchorInfo anchorInfo;
                Integer type;
                String str;
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                if (awemeLIZIZ == null || !super.LIZ(commentRoot, videoCommentPageParam, map) || C21629519e6.LJJJJLL(awemeLIZIZ) || (anchorInfo = awemeLIZIZ.getAnchorInfo()) == null || (type = anchorInfo.getType()) == null || type.intValue() != 10024 || (str = awemeLIZIZ.rawCommentData) == null || str.length() == 0) {
                    return false;
                }
                try {
                    RawCommentData rawCommentData = (RawCommentData) GsonUtil.getGson().fromJson(str, RawCommentData.class);
                    if (rawCommentData == null) {
                        return false;
                    }
                    return rawCommentData.getShowCommentTag();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pag.ser40", "ispagcans", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        });
    }

    public final void LIZ(AbstractC1035220cw9 abstractC1035220cw9) {
        this.LIZ.put(Integer.valueOf(abstractC1035220cw9.getPageType()), abstractC1035220cw9);
    }
}
