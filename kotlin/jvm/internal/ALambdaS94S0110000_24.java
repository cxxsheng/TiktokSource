package kotlin.jvm.internal;

import X.C1030620coj;
import X.C1036370cy0;
import X.C1055690dTA;
import X.C1060390dak;
import X.C1060500dav;
import X.C1061950ddG;
import X.C1061960ddH;
import X.C1063180dfF;
import X.C1063190dfG;
import X.C1064060dgf;
import X.InterfaceC1049550dJG;
import Y.ACallableS411S0100000_24;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.inputpanel.JsbInputControllerBravo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnStyle;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.commerce.sdk.feed.video.CommerceInnerVideoListModel;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AggregatedTerm;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AnchorTab;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.CommentList;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.SpuCommentsResponse;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPPauseTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS94S0110000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(EmojiGifModule emojiGifModule, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = emojiGifModule;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(CmtDialogViewModel cmtDialogViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = cmtDialogViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(DPPFollowTitleBarPresenter dPPFollowTitleBarPresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = dPPFollowTitleBarPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(boolean z, LPPDanmakuSwitchModule lPPDanmakuSwitchModule, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = lPPDanmakuSwitchModule;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        ((EmojiGifModule) aLambdaS94S0110000_24.l0).LJJJIL((List) obj, aLambdaS94S0110000_24.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        ((CommerceInnerVideoListModel) aLambdaS94S0110000_24.l0).LJIILIIL(aLambdaS94S0110000_24.z1, (C1030620coj) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS94S0110000_24.z1) {
            ((LPPDanmakuSwitchModule) aLambdaS94S0110000_24.l0).LJJIZ();
        } else {
            ((LPPDanmakuSwitchModule) aLambdaS94S0110000_24.l0).LJJJIL(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        RecommendToFriendsAction recommendToFriendsAction = (RecommendToFriendsAction) aLambdaS94S0110000_24.l0;
        recommendToFriendsAction.i = aLambdaS94S0110000_24.z1;
        recommendToFriendsAction.LIZIZ(v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        C1060390dak updateViewState = (C1060390dak) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return C1060390dak.LIZ(updateViewState, (PublishBtnStyle) aLambdaS94S0110000_24.l0, null, new C1060500dav(aLambdaS94S0110000_24.z1), updateViewState.LIZLLL + 1, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        ((CommerceInnerVideoListModel) aLambdaS94S0110000_24.l0).LJIILIIL(aLambdaS94S0110000_24.z1, null);
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        ((Boolean) obj).booleanValue();
        C1061950ddG.LIZ(new C1061960ddH("commentPanelJSBEvent", "keyboard", ((JsbInputControllerBravo) aLambdaS94S0110000_24.l0).LIZ.LIZIZ.getCommentGroupData().getItemID(), "shown", null, null, null, null, null, Integer.valueOf(aLambdaS94S0110000_24.z1 ? 1 : 0), null, 1520));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        Fragment fragmentLJJJJLL;
        FragmentActivity activity;
        String aid;
        Aweme aweme;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        DPPSCTitleBarPresenter dPPSCTitleBarPresenter = (DPPSCTitleBarPresenter) aLambdaS94S0110000_24.l0;
        boolean z = aLambdaS94S0110000_24.z1;
        DetailPagePanelParams detailPagePanelParams = dPPSCTitleBarPresenter.q;
        if (detailPagePanelParams != null && (fragmentLJJJJLL = dPPSCTitleBarPresenter.LJJJJLL()) != null && (activity = fragmentLJJJJLL.getActivity()) != null) {
            Aweme awemeLLIIL = detailPagePanelParams.LLIIL();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//search");
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            smartRouteBuildRoute.withParam("enter_from", detailPagePanelParams.getEventType());
            String aid2 = awemeLLIIL.getAid();
            String str = "";
            if (aid2 == null) {
                aid2 = "";
            }
            smartRouteBuildRoute.withParam("group_id", aid2);
            String authorUid = awemeLLIIL.getAuthorUid();
            if (authorUid != null) {
                str = authorUid;
            }
            smartRouteBuildRoute.withParam("author_id", str);
            smartRouteBuildRoute.withParam("gs_touch_prefetch", z);
            smartRouteBuildRoute.withParam("previous_page", "recommend_page");
            VideoItemParams videoItemParams = detailPagePanelParams.b;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            smartRouteBuildRoute.withParam("from_group_id", aid);
            smartRouteBuildRoute.withParam("intermediate_prefetch", z);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            str = "click_agree";
        } else {
            str = "click_cancel";
        }
        C1063180dfF.LIZ("mention_to_group_check", ((C1063190dfG) aLambdaS94S0110000_24.l0).LIZIZ, str, "share_to_group");
        if (Intrinsics.areEqual(bool, bool2)) {
            C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
            C1055690dTA c1055690dTA = ((C1063190dfG) aLambdaS94S0110000_24.l0).LJIIIIZZ;
            c1036370cy0.getClass();
            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
            if (interfaceC1049550dJGLIZ != null) {
                interfaceC1049550dJGLIZ.openKeyboard(true, 300L, true);
            }
        } else {
            C1064060dgf.LIZLLL(((C1063190dfG) aLambdaS94S0110000_24.l0).LJIIIIZZ, aLambdaS94S0110000_24.z1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS94S0110000_24 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.services.composer.feature.album.FeatureAlbumDSL r3 = (com.ss.android.ugc.aweme.services.composer.feature.album.FeatureAlbumDSL) r3
            java.lang.String r0 = "$this$feature"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r1 = (com.ss.android.ugc.aweme.comment.constants.CommentColorMode) r1
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_DARK
            if (r1 != r0) goto L3e
            com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor r0 = com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor.BLACK
        L11:
            r3.setAlbumColor(r0)
            boolean r0 = r2.z1
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r1 = 1
            r0 = 0
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r0, r1, r0)
            X.0JX0 r0 = r0.albumService()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = r0.isDeviceSupportLivePhoto(r1)
            if (r0 == 0) goto L35
            r3.setAddLivePhotoTab(r1)
            r3.setEnableLivePhoto(r1)
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.setAddLivePhotoTab(r0)
            r3.setEnableLivePhoto(r0)
            goto L32
        L3e:
            com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor r0 = com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor.WHITE
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS94S0110000_24.invoke$4(kotlin.jvm.internal.ALambdaS94S0110000_24, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        Fragment fragmentLJJJJLL;
        FragmentActivity activity;
        String aid;
        Aweme aweme;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        DPPPauseTitleBarPresenter dPPPauseTitleBarPresenter = (DPPPauseTitleBarPresenter) aLambdaS94S0110000_24.l0;
        boolean z = aLambdaS94S0110000_24.z1;
        DetailPagePanelParams detailPagePanelParams = dPPPauseTitleBarPresenter.q;
        if (detailPagePanelParams != null && (fragmentLJJJJLL = dPPPauseTitleBarPresenter.LJJJJLL()) != null && (activity = fragmentLJJJJLL.getActivity()) != null) {
            Aweme awemeLLIIL = detailPagePanelParams.LLIIL();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//search");
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            smartRouteBuildRoute.withParam("enter_from", detailPagePanelParams.getEventType());
            String aid2 = awemeLLIIL.getAid();
            String str = "";
            if (aid2 == null) {
                aid2 = "";
            }
            smartRouteBuildRoute.withParam("group_id", aid2);
            String authorUid = awemeLLIIL.getAuthorUid();
            if (authorUid != null) {
                str = authorUid;
            }
            smartRouteBuildRoute.withParam("author_id", str);
            smartRouteBuildRoute.withParam("gs_touch_prefetch", z);
            smartRouteBuildRoute.withParam("previous_page", "recommend_page");
            VideoItemParams videoItemParams = detailPagePanelParams.b;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            smartRouteBuildRoute.withParam("from_group_id", aid);
            smartRouteBuildRoute.withParam("intermediate_prefetch", z);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        long jLongValue;
        Boolean hasMore;
        Long cursor;
        Long total;
        List<String> comments;
        Object objCreateFailure;
        List<AggregatedTerm> aggregatedTerms;
        List<AnchorTab> tabs;
        SpuCommentsResponse res = (SpuCommentsResponse) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        ((CmtDialogViewModel) aLambdaS94S0110000_24.l0).a = res.getSpuID();
        CmtDialogViewModel cmtDialogViewModel = (CmtDialogViewModel) aLambdaS94S0110000_24.l0;
        String passThrough = res.getPassThrough();
        if (passThrough == null) {
            passThrough = "";
        }
        cmtDialogViewModel.j = passThrough;
        boolean zBooleanValue = false;
        if (!((CmtDialogViewModel) aLambdaS94S0110000_24.l0).f && (aggregatedTerms = res.getAggregatedTerms()) != null && !aggregatedTerms.isEmpty() && (tabs = res.getTabs()) != null && !tabs.isEmpty() && res.getHeaderLabel() != null && res.getParticipantCount() != null) {
            ((CmtDialogViewModel) aLambdaS94S0110000_24.l0).h.postValue(res);
        }
        CmtDialogViewModel cmtDialogViewModel2 = (CmtDialogViewModel) aLambdaS94S0110000_24.l0;
        CommentList commentList = res.getCommentList();
        cmtDialogViewModel2.getClass();
        CommentItemList commentItemList = new CommentItemList();
        ArrayList arrayList = null;
        if (commentList != null && (comments = commentList.getComments()) != null) {
            Iterator<T> it = comments.iterator();
            while (it.hasNext()) {
                try {
                    objCreateFailure = (Comment) GsonUtil.fromJson((String) it.next(), Comment.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.vie1.CmtDialogViewModel", "convertCommentList", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(objCreateFailure);
                }
            }
        }
        commentItemList.items = arrayList;
        long jLongValue2 = 0;
        if (commentList != null && (total = commentList.getTotal()) != null) {
            jLongValue = total.longValue();
        } else {
            jLongValue = 0;
        }
        commentItemList.total = jLongValue;
        if (commentList != null && (cursor = commentList.getCursor()) != null) {
            jLongValue2 = cursor.longValue();
        }
        commentItemList.cursor = jLongValue2;
        if (commentList != null && (hasMore = commentList.getHasMore()) != null) {
            zBooleanValue = hasMore.booleanValue();
        }
        commentItemList.hasMore = zBooleanValue;
        commentItemList.LLFFF();
        return commentItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS94S0110000_24 aLambdaS94S0110000_24, Object obj) {
        Fragment fragmentLJJJJLL;
        FragmentActivity activity;
        String aid;
        Aweme aweme;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        DPPFollowTitleBarPresenter dPPFollowTitleBarPresenter = (DPPFollowTitleBarPresenter) aLambdaS94S0110000_24.l0;
        boolean z = aLambdaS94S0110000_24.z1;
        DetailPagePanelParams detailPagePanelParams = dPPFollowTitleBarPresenter.q;
        if (detailPagePanelParams != null && (fragmentLJJJJLL = dPPFollowTitleBarPresenter.LJJJJLL()) != null && (activity = fragmentLJJJJLL.getActivity()) != null) {
            Aweme awemeLLIIL = detailPagePanelParams.LLIIL();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//search");
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            smartRouteBuildRoute.withParam("enter_from", detailPagePanelParams.getEventType());
            String aid2 = awemeLLIIL.getAid();
            String str = "";
            if (aid2 == null) {
                aid2 = "";
            }
            smartRouteBuildRoute.withParam("group_id", aid2);
            String authorUid = awemeLLIIL.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            smartRouteBuildRoute.withParam("author_id", authorUid);
            smartRouteBuildRoute.withParam("gs_touch_prefetch", z);
            smartRouteBuildRoute.withParam("previous_page", "recommend_page");
            VideoItemParams videoItemParams = detailPagePanelParams.b;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            smartRouteBuildRoute.withParam("from_group_id", aid);
            smartRouteBuildRoute.withParam("intermediate_prefetch", z);
            SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
            if (searchEntranceService.getSearchC2VariableCollector().isEnable()) {
                JSONObject jSONObjectLJJJZ = DPPFollowTitleBarPresenter.LJJJZ();
                smartRouteBuildRoute.withParam("video_info_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJJZ));
                smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                if (searchEntranceService.getSearchC2VariableCollector().LJII(jSONObjectLJJJZ)) {
                    String strLJIIIIZZ = searchEntranceService.getSearchC2VariableCollector().LJIIIIZZ(C2Scene.FEED_RECOMMEND_PAGE.getValue());
                    if (strLJIIIIZZ != null) {
                        str = strLJIIIIZZ;
                    }
                    smartRouteBuildRoute.withParam("group_id", str);
                }
            }
            smartRouteBuildRoute.open();
            Task.callInBackground(new ACallableS411S0100000_24(dPPFollowTitleBarPresenter, 13));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(CommentColorMode commentColorMode, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = commentColorMode;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(RecommendToFriendsAction recommendToFriendsAction, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendToFriendsAction;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(DPPSCTitleBarPresenter dPPSCTitleBarPresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = dPPSCTitleBarPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(CommerceInnerVideoListModel commerceInnerVideoListModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = commerceInnerVideoListModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(DPPPauseTitleBarPresenter dPPPauseTitleBarPresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = dPPPauseTitleBarPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(PublishBtnStyle publishBtnStyle, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishBtnStyle;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(C1063190dfG c1063190dfG, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1063190dfG;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0110000_24(JsbInputControllerBravo jsbInputControllerBravo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = jsbInputControllerBravo;
        this.z1 = z;
    }
}
