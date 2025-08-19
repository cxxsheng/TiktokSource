package com.ss.android.ugc.aweme.familiar.multitab.service;

import X.C01B6;
import X.C0RID;
import X.C1023980ce1;
import X.C1024440cel;
import X.C1025600cgd;
import X.C1025610cge;
import X.C1025630cgg;
import X.C119Z;
import X.C158P;
import X.C1682400tlz;
import X.C19333310dc;
import X.C19386610mD;
import X.C19873912ic;
import X.C1BT7;
import X.C1D4M;
import X.C20611715eK;
import X.C20612315eQ;
import X.C20637215iR;
import X.C21420618lV;
import X.C2248911CtS;
import X.C2253911D3q;
import X.C2254141D4n;
import X.C986103ma;
import X.InterfaceC1655660t4r;
import X.InterfaceC19330310d8;
import X.InterfaceC19351910gc;
import X.InterfaceC20637815iX;
import X.InterfaceC21338618Vx;
import X.InterfaceC2253761D3b;
import X.InterfaceC816190VtG;
import X.InterfaceC987703mq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.notice.service.FamiliarDotServiceImpl;
import com.ss.android.ugc.aweme.familiar.performance.exp.FamiliarInflaterFixOpt;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.ISocialSceneService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideView;
import com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.FamiliarGroupIdStruct;
import com.ss.android.ugc.aweme.feed.model.FamiliarGroupStruct;
import com.ss.android.ugc.aweme.feed.preload.service.FamiliarCachePreloadServiceImpl;
import com.ss.android.ugc.aweme.feed.publish.PromotePublishShareToDailyManager;
import com.ss.android.ugc.aweme.feed.quick.presenter.FTVideoInteractionPresenter;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class FamiliarTabServiceImpl implements IFamiliarTabService {
    public static volatile FamiliarTabServiceImpl LIZ;

    public static FamiliarTabServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FamiliarTabServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarTabServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final IFamiliarTabBaseService baseService() {
        return C1025600cgd.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC21338618Vx cornerExtensionsService() {
        return C20611715eK.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final PublishCallback createPromotePublishCallback() {
        return PromotePublishShareToDailyManager.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final C158P dotService() {
        return FamiliarDotServiceImpl.a;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC19351910gc getFamiliarFeedNonVideoContentControlManager() {
        return C1682400tlz.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC1655660t4r getFamiliarGroupAwemeService() {
        return new InterfaceC1655660t4r() { // from class: X.0t4u
            @Override // X.InterfaceC1655660t4r
            public final void LIZ(C1655630t4o param) {
                String authorUid;
                String string;
                String str;
                String folderId;
                String aid;
                String str2;
                FamiliarGroupStruct familiarGroup;
                List<FamiliarGroupIdStruct> idList;
                String string2;
                FamiliarGroupStruct familiarGroup2;
                User author;
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.LIZ == null || param.LIZIZ == null) {
                    return;
                }
                HashMap map = new HashMap();
                Aweme aweme = param.LIZIZ;
                String str3 = "";
                if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                    authorUid = "";
                }
                map.put("author_id", authorUid);
                map.put("enter_from", param.LJ);
                Aweme aweme2 = param.LIZIZ;
                if (aweme2 == null || (author = aweme2.getAuthor()) == null || (string = Integer.valueOf(author.getFollowStatus()).toString()) == null) {
                    string = "";
                }
                map.put("relation_tag", string);
                Aweme aweme3 = param.LIZIZ;
                if (aweme3 != null && aweme3.isFamiliar()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_familiar", str);
                Aweme aweme4 = param.LIZ;
                if (aweme4 == null || (familiarGroup2 = aweme4.getFamiliarGroup()) == null || (folderId = familiarGroup2.getFolderId()) == null) {
                    folderId = "";
                }
                map.put("folder_id", folderId);
                Aweme aweme5 = param.LIZIZ;
                if (aweme5 == null || (aid = aweme5.getAid()) == null) {
                    aid = "";
                }
                map.put("group_id", aid);
                if (param.LIZJ < param.LIZLLL) {
                    str2 = "slide_left";
                } else {
                    str2 = "slide_right";
                }
                map.put("slide_direction", str2);
                map.put("enter_method", param.LJFF);
                Aweme aweme6 = param.LIZ;
                if (aweme6 != null && (familiarGroup = aweme6.getFamiliarGroup()) != null && (idList = familiarGroup.getIdList()) != null && (string2 = Integer.valueOf(idList.size()).toString()) != null) {
                    str3 = string2;
                }
                map.put("content_cnt", str3);
                map.put("current_index", String.valueOf(param.LIZJ + 1));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_folder_slide", map, "com.ss.android.ugc.aweme.feed.group.FamiliarGroupAwemeServiceImpl", "com.ss.android.ugc.aweme.feed.group.FamiliarGroupAwemeServiceImpl", "mobVideoFolderSlide", "(Lcom/ss/android/ugc/aweme/familiar/param/FolderSlideMobParam;)V", "0");
            }

            @Override // X.InterfaceC1655660t4r
            public final boolean LIZIZ(Aweme aweme, boolean z) {
                Boolean boolValueOf;
                if (aweme != null) {
                    boolValueOf = Boolean.valueOf(aweme.isFamiliarGroup());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf) && z) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC2253761D3b getFamiliarTabStatics() {
        return C2254141D4n.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final IFamiliarLandingService getLandingService() {
        return C2248911CtS.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC816190VtG getLastReadDataManager() {
        return C1024440cel.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC987703mq getNewFriendDotHelper() {
        return C119Z.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final InterfaceC19330310d8 getRecommendDotHelper() {
        return C19386610mD.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final ISocialSceneService getSocialSceneService() {
        return C21420618lV.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final C0RID getSocialShootSceneUtils() {
        return C21420618lV.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final C1BT7 redEnvelopeService() {
        return new C1BT7() { // from class: X.1D3p
            @Override // X.C1BT7
            public final void LIZ() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final IFamiliarRepetitionService repetitionService() {
        return FamiliarRepetitionService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final HashMap<String, Integer> getAwemeImprIdMap() {
        FamiliarFeedModel.Companion.getClass();
        return FamiliarFeedModel.AWEME_IMPR_ID_MAP;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final HashMap<String, String> getRecommendReasonMap() {
        FamiliarFeedModel.Companion.getClass();
        return FamiliarFeedModel.RECOMMEND_REASON_MAP;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final boolean isStoryFlowCacheFilterReadEnable() {
        return StoryExpService.INSTANCE.isNewStoryListEnable();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void resetFeedDrawStatistics() {
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final QIPresenter getFTVideoInteractionPresenter() {
        if (FTPortraitExp.LIZ()) {
            return new FTVideoInteractionPresenter();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final int getFeedFamiliarTopSearchIvId() {
        if (C1025630cgg.LIZ()) {
            return R.id.jxa;
        }
        return R.id.h_k_res_0x7f0a3906;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final List<String> getSortedFamiliarFeedComponentIds() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.feed.ui.comps.Familiar1", "com.ss.android.ugc.aweme.feed.ui.comps.Familiar11"});
    }

    public static IFamiliarTabService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarTabService.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarTabService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final IFamiliarCachePreloadService cachePreloadService() {
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceLIZ;
        if (FamiliarInflaterFixOpt.LIZ() > 0) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarCachePreloadService.class, false);
            if (serviceFromMap != null) {
                iFamiliarCachePreloadServiceLIZ = (IFamiliarCachePreloadService) serviceFromMap;
            } else {
                iFamiliarCachePreloadServiceLIZ = FamiliarCachePreloadServiceImpl.LIZ();
            }
            Intrinsics.checkNotNull(iFamiliarCachePreloadServiceLIZ);
            return iFamiliarCachePreloadServiceLIZ;
        }
        return new FamiliarCachePreloadServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final Integer getFriendCount() {
        C1025610cge c1025610cge = C1025610cge.LIZ;
        c1025610cge.getClass();
        return StringsKt__StringNumberConversionsKt.toIntOrNull(C1025610cge.LJFF.LIZ(c1025610cge, C1025610cge.LIZIZ[0]));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void refreshTopBar() {
        C20612315eQ c20612315eQ;
        InterfaceC20637815iX interfaceC20637815iX;
        WeakReference<InterfaceC20637815iX> weakReference = C20637215iR.LIZIZ;
        if (weakReference != null && (interfaceC20637815iX = weakReference.get()) != null) {
            interfaceC20637815iX.J0();
        }
        WeakReference<C20612315eQ> weakReference2 = C20637215iR.LIZJ;
        if (weakReference2 != null && (c20612315eQ = weakReference2.get()) != null) {
            C20637215iR.LIZIZ = new WeakReference<>(C20637215iR.LIZJ(c20612315eQ));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final String getForceInsertIds(boolean z) {
        FamiliarFeedModelUtils.INSTANCE.getClass();
        return FamiliarFeedModelUtils.LIZJ(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final int getFamiliarVideoPlayType(String str) {
        if (Intrinsics.areEqual("homepage_familiar", str) && C2253911D3q.LIZ == 0) {
            C2253911D3q.LIZ = 1;
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final boolean isAwemeFromRecommend(Aweme aweme) {
        Integer numValueOf;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getSource());
        } else {
            numValueOf = null;
        }
        return C1023980ce1.LIZIZ(numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void setHistoryType(Integer num) {
        int iIntValue;
        C19873912ic c19873912ic = C19873912ic.LIZ;
        c19873912ic.getClass();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        C19873912ic.LIZJ.LIZIZ(c19873912ic, C19873912ic.LIZIZ[0], iIntValue);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void updateFriendCount(String friendCount) {
        Intrinsics.checkNotNullParameter(friendCount, "friendCount");
        C1025610cge c1025610cge = C1025610cge.LIZ;
        c1025610cge.getClass();
        C1025610cge.LJFF.LIZIZ(c1025610cge, C1025610cge.LIZIZ[0], friendCount);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final int getCurrentAwemeUnreadType(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1D4M c1d4m = C1D4M.LIZ;
        c1d4m.getClass();
        if (!C1023980ce1.LIZIZ(Integer.valueOf(aweme.getSource()))) {
            return -1;
        }
        if (aweme.getCreateTime() > C1D4M.LJ.LIZ(c1d4m, C1D4M.LIZIZ[2])) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void dismissCornerExtensionsView(ViewGroup parent) {
        CornerExtensionsView cornerExtensionsView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.on1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.on1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof CornerExtensionsView) {
                cornerExtensionsView = (CornerExtensionsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            } else {
                return;
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.h9d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() != 0) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.h9d);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof CornerExtensionsView)) {
                return;
            } else {
                cornerExtensionsView = (CornerExtensionsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }
        }
        if (cornerExtensionsView != null && cornerExtensionsView.d && cornerExtensionsView.getPopupWindow().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(cornerExtensionsView.getPopupWindow());
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void logFamiliarTab(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C986103ma.LIZ(tag, msg);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final void setForceInsertIds(String str, String str2) {
        FamiliarFeedModelUtils.INSTANCE.getClass();
        FamiliarFeedModelUtils.LJIILL(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public final View feedFamiliarEmptyGuideView(Context context, C19333310dc param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        if (C01B6.LIZ()) {
            return new FeedFamiliarEmptyGuideViewNew(context, param);
        }
        return new FeedFamiliarEmptyGuideView(context, param);
    }
}
