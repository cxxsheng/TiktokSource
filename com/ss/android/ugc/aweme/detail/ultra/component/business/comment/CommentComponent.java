package com.ss.android.ugc.aweme.detail.ultra.component.business.comment;

import X.AbstractC1054300dQv;
import X.C0LOB;
import X.C1043940dAD;
import X.C1050820dLJ;
import X.C1051100dLl;
import X.C1289540jYL;
import X.C16EO;
import X.C20846816b9;
import X.C21629419e5;
import X.C546000LMt;
import X.C546190LNm;
import X.C546330LOa;
import X.C549580LaD;
import X.InterfaceC1054920dRv;
import X.InterfaceC551280Lcx;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class CommentComponent extends C0LOB implements InterfaceC1054920dRv, InterfaceC551280Lcx {
    public int b;
    public boolean c;
    public boolean d;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC1054920dRv
    public final AbstractC1054300dQv getPublishService() {
        return null;
    }

    @Override // X.InterfaceC1054920dRv
    public final Comment getReplyComment() {
        return null;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC1054920dRv
    public final BravoInputConfig vb() {
        return null;
    }

    @Override // X.InterfaceC1054920dRv
    public final Object Em() {
        return LJIILL().R90().feedPlayerContext();
    }

    @Override // X.InterfaceC1054920dRv
    public final String getEventType() {
        return C549580LaD.LIZ(LJIILL());
    }

    @Override // X.InterfaceC1054920dRv
    public final FeedParam h8() {
        return LJIILL().LJJIL();
    }

    @Override // X.InterfaceC1054920dRv
    public final CommentRoot<?> LJIIJJI() {
        return C1050820dLJ.LIZ(LJIILL().Iw().LJIJJ());
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL().LJJLJ(LJIILL().getActivity());
    }

    @Override // X.InterfaceC1054920dRv
    public final boolean fB() {
        if (!(LJIILL().getConfig().LIZ.LJ instanceof C546330LOa) && !CommercializeFeedServiceImpl.LJJJJZI().LJJJJLL(LJIILL().Iw().LJIJJ(), C549580LaD.LIZ(LJIILL()))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1054920dRv
    public final VideoCommentPageParam ZA() {
        String eventType;
        String aid;
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        if (!TextUtils.isEmpty(h8().getJumpEnterFrom())) {
            eventType = h8().getJumpEnterFrom();
        } else {
            eventType = getEventType();
        }
        if (awemeLJIJJ != null) {
            aid = awemeLJIJJ.getAid();
        } else {
            aid = null;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, eventType, h8().getPageType(), CommentListScene.DETAIL_PAGE);
        videoCommentPageParam.setLocatePageType(1);
        return FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), awemeLJIJJ, videoCommentPageParam, null);
    }

    @Override // X.InterfaceC1054920dRv
    public final void a9(int i) {
        this.b = i;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJIILL().Fu0().LJJI(new ALambdaS950S0100000_13(this, 17));
    }

    @Subscribe
    public final void onHideCommentInputFragmentEvent(C546000LMt hideCommentInputFragment) {
        Intrinsics.checkNotNullParameter(hideCommentInputFragment, "hideCommentInputFragment");
        if (hideCommentInputFragment.LIZIZ == LJIILL().getActivity().hashCode() && !hideCommentInputFragment.LIZ) {
            LJIILL().kV().LJIJJLI().update();
        }
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIILL().getActivity().isFinishing()) {
            return;
        }
        if (event.LIZJ != LJIILL().getActivity().hashCode()) {
            return;
        }
        C546190LNm c546190LNmR90 = LJIILL().R90();
        boolean z2 = false;
        if (event.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        c546190LNmR90.setCommentDialogShowing(z);
        C546190LNm c546190LNmR902 = LJIILL().R90();
        if (event.LIZ == 1) {
            z2 = true;
        }
        c546190LNmR902.handleCommentDialogShow(z2);
        if (event.LIZ != 1) {
            LJIILL().kV().LJIJJLI().update();
        }
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        Aweme awemeLJIJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3) {
            Object obj = event.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            if (((Object[]) obj)[1] != null && (awemeLJIJJ = LJIILL().Iw().LJIJJ()) != null) {
                IStarListApi iStarListApi = StarListHelper.LIZ;
                StarListHelper.LIZ(h8(), awemeLJIJJ, new C20846816b9(3, h8().getChallengeId(), "", awemeLJIJJ.getAid(), awemeLJIJJ.getAuthorUid(), ""));
            }
        }
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.d) {
            if (LJIILL().Iw().LJIJJ() != null) {
                Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
                if (awemeLJIJJ != null) {
                    aid = awemeLJIJJ.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, LJIILL().LJJIL().getAid()) && !this.c) {
                    if (LJIILL().LJJIL().getCommentUnvisible() == 1) {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1116bc).show();
                    } else {
                        CommentService.LIZ.getClass();
                        if (CommentServiceImpl.LLLL().LJLLLLLL(Integer.valueOf(LJIILL().LJJIL().getCommentListTab()))) {
                            Aweme awemeLJIJJ2 = LJIILL().Iw().LJIJJ();
                            Intrinsics.checkNotNull(awemeLJIJJ2);
                            int commentListTab = LJIILL().LJJIL().getCommentListTab();
                            String refId = LJIILL().LJJIL().getRefId();
                            if (refId == null) {
                                refId = "";
                            }
                            LJIJJ(refId, commentListTab, 0, awemeLJIJJ2);
                            this.c = true;
                        }
                    }
                }
            }
            this.d = false;
        }
    }

    @Override // X.InterfaceC1054920dRv, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 event) {
        PublishMobParam publishMobParam;
        int currentItem;
        Aweme aweme;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 11) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentComponent  onInternalEvent  ");
            sb.append(event);
            String info = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(info, "info");
            if (!NetworkUtils.isNetworkAvailable(LJIILL().getActivity())) {
                DmtToast.makeNegativeToast(LJIILL().getActivity(), R.string.network_unavailable).show();
                return;
            }
            IFeedViewHolder curFeedViewHolderExcludeLive = LJIILL().R90().getCurFeedViewHolderExcludeLive();
            Object obj = event.LIZIZ;
            if ((obj instanceof PublishMobParam) && (publishMobParam = (PublishMobParam) obj) != null && curFeedViewHolderExcludeLive != null && curFeedViewHolderExcludeLive.getAweme() != null) {
                C1289540jYL c1289540jYL = new C1289540jYL();
                c1289540jYL.LIZIZ("enter_from", C549580LaD.LIZ(LJIILL()));
                c1289540jYL.LIZIZ("author_id", curFeedViewHolderExcludeLive.getAweme().getAuthorUid());
                if (!TextUtils.isEmpty(C16EO.LJJIFFI(curFeedViewHolderExcludeLive.getAweme()))) {
                    c1289540jYL.LIZIZ("poi_id", C16EO.LJJIFFI(curFeedViewHolderExcludeLive.getAweme()));
                }
                if (C16EO.LJJJJJ(C549580LaD.LIZ(LJIILL()))) {
                    c1289540jYL.LIZIZ("city_info", C16EO.LJI());
                    c1289540jYL.LIZIZ("distance_info", C16EO.LJIIIZ(curFeedViewHolderExcludeLive.getAweme()));
                    c1289540jYL.LIZIZ("poi_type", C16EO.LJJII(curFeedViewHolderExcludeLive.getAweme()));
                    c1289540jYL.LIZIZ("poi_channel", "");
                }
                MobClickHelper.onEvent(LJIILL().getActivity(), UGCMonitor.EVENT_COMMENT, C549580LaD.LIZ(LJIILL()), C16EO.LIZIZ(curFeedViewHolderExcludeLive.getAweme()), 0L, c1289540jYL.LIZJ());
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", C549580LaD.LIZ(LJIILL()));
                eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(curFeedViewHolderExcludeLive.getAweme()));
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(UGCMonitor.EVENT_COMMENT, mapBuilder, "com.ss.android.ugc.aweme.detail.ultra.component.business.comment.CommentComponent", "com.ss.android.ugc.aweme.detail.ultra.component.business.comment.CommentComponent", "mobDetailComment", "(Lcom/ss/android/ugc/aweme/feed/adapter/IFeedViewHolder;Lcom/ss/android/ugc/aweme/comment/param/PublishMobParam;)V", "0");
                String strLIZ = C549580LaD.LIZ(LJIILL());
                IFeedViewHolder curFeedViewHolderExcludeLive2 = LJIILL().R90().getCurFeedViewHolderExcludeLive();
                if (curFeedViewHolderExcludeLive2 != null) {
                    aweme = curFeedViewHolderExcludeLive2.getAweme();
                } else {
                    List<Aweme> listLJIJJLI = LJIILL().Fu0().LJIJJLI();
                    VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
                    if (verticalViewPagerLJIL != null) {
                        currentItem = verticalViewPagerLJIL.getCurrentItem();
                    } else {
                        currentItem = 0;
                    }
                    aweme = listLJIJJLI.get(currentItem);
                }
                if (aweme != null && aweme.commentFeedOuterComment != null) {
                    publishMobParam.LJJLIIIJ = "inflow_quick_reply";
                } else if (TextUtils.isEmpty(publishMobParam.LJII())) {
                    publishMobParam.LJJLIIIJ = "click_bottom_comment_tab";
                }
                publishMobParam.LJ = curFeedViewHolderExcludeLive.getAweme();
                publishMobParam.LJIIJJI = strLIZ;
                publishMobParam.LJIIZILJ = this.b;
                publishMobParam.LJJLIIIJJIZ = h8().getFromGroupId();
                publishMobParam.LJJLIL = h8().getScene();
                publishMobParam.LJJLIIIJLLLLLLLZ = h8().getPreviousPage();
                publishMobParam.LJJLIIJ = h8().getPreviousPagePosition();
                if ((C16EO.LJJJ(strLIZ) || C16EO.LJJJIL(strLIZ, h8().getPreviousPage())) && (map = h8().logExtra) != null) {
                    for (String str : map.keySet()) {
                        publishMobParam.LJJZ.put(str, map.get(str));
                    }
                }
                if (h8().logExtra != null) {
                    publishMobParam.LJJZ.put("sort_method", h8().logExtra.get("sort_method"));
                }
            }
        }
    }

    public final void LJIJJ(String str, int i, int i2, Aweme aweme) {
        String string;
        String string2;
        String string3;
        Bundle arguments;
        FeedParam feedParamLJJIL = LJIILL().LJJIL();
        if (LJIILL().Iw().LJIL() != null || i2 >= 3) {
            String jumpEnterFrom = feedParamLJJIL.getJumpEnterFrom();
            if (jumpEnterFrom == null) {
                jumpEnterFrom = C549580LaD.LIZ(LJIILL());
            }
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), jumpEnterFrom, feedParamLJJIL.getPageType(), CommentListScene.DETAIL_PAGE);
            videoCommentPageParam.setLocatePageType(i);
            videoCommentPageParam.setCanShowTimeComment(true);
            String strReplace$default = "";
            if (i <= 1) {
                videoCommentPageParam.setLabelTracking(feedParamLJJIL.getCommentLabelTracking());
                videoCommentPageParam.setCommentFromMe(feedParamLJJIL.isCommentFromMe());
                videoCommentPageParam.setLocatePageType(1);
                videoCommentPageParam.setFanNumFiveThousands(feedParamLJJIL.isFanNumFiveThousands());
                videoCommentPageParam.setShowReplyWithInsert(true);
                videoCommentPageParam.setFirstOpenByAuto(true);
                if (LJIILL().LJJIL().getCommentLabelType() != -1 && !TextUtils.isEmpty(LJIILL().LJJIL().getCommentLabelText())) {
                    videoCommentPageParam.setLabelText(feedParamLJJIL.getCommentLabelText());
                    videoCommentPageParam.setLabelType(feedParamLJJIL.getCommentLabelType());
                }
                if (TextUtils.equals(feedParamLJJIL.extra.get("send_enter_comment_event_by_outer"), "true")) {
                    videoCommentPageParam.setExtra("send_enter_comment_event_by_outer", Boolean.TRUE);
                }
                String str2 = feedParamLJJIL.getLogExtra().get("account_type");
                if (!TextUtils.isEmpty(str2)) {
                    videoCommentPageParam.setExtra("account_type", str2);
                }
                if (!TextUtils.isEmpty(feedParamLJJIL.getCommentUriEnterMethod())) {
                    videoCommentPageParam.setEnterMethod(feedParamLJJIL.getCommentUriEnterMethod());
                }
                FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), aweme, videoCommentPageParam, feedParamLJJIL.getCid());
                videoCommentPageParam.setForceOpenReply(feedParamLJJIL.isCommentForceOpenReply());
                if (TextUtils.equals(feedParamLJJIL.extra.get("enter_from"), "is_comment_image_publish")) {
                    return;
                }
                String str3 = feedParamLJJIL.extra.get("im_group_share_to_comment");
                if (!TextUtils.isEmpty(str3)) {
                    videoCommentPageParam.setExtra("im_group_share_to_comment", str3);
                }
                Fragment fragment = LJIILL().getFragment();
                if (fragment != null && (arguments = fragment.getArguments()) != null) {
                    videoCommentPageParam.setUriStr(arguments.getString("uri_string", ""));
                }
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLIILZL(LJIILL().getActivity(), aweme, videoCommentPageParam);
                CommentServiceImpl.LLLL().LJJJJ(LJIILL().getActivity(), aweme, videoCommentPageParam);
                return;
            }
            if (i == 3) {
                List<String> browseUserList = feedParamLJJIL.getBrowseUserList();
                if (browseUserList != null && (string3 = browseUserList.toString()) != null) {
                    strReplace$default = string3;
                }
                videoCommentPageParam.setInsertBrowseUserIds(strReplace$default);
                FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), aweme, videoCommentPageParam, null);
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJJJJ(LJIILL().getActivity(), aweme, videoCommentPageParam);
                return;
            }
            if (i == 2) {
                List<String> userList = feedParamLJJIL.getUserList();
                if (userList == null || (string = userList.toString()) == null) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(string, " ", "", false, 4, (Object) null);
                } else {
                    List<String> likeUserList = feedParamLJJIL.getLikeUserList();
                    if (likeUserList != null && (string2 = likeUserList.toString()) != null) {
                        strReplace$default = string2;
                    }
                    if (!TextUtils.isEmpty(strReplace$default)) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, " ", "", false, 4, (Object) null);
                    }
                }
                videoCommentPageParam.setInsertLikeUserIds(strReplace$default);
                FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), aweme, videoCommentPageParam, null);
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJJJJ(LJIILL().getActivity(), aweme, videoCommentPageParam);
                return;
            }
            if (i == 5) {
                videoCommentPageParam.setInsertRefId(str);
                videoCommentPageParam.setInsertProductCids(feedParamLJJIL.getCid());
                FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), aweme, videoCommentPageParam, null);
                if (CommerceService.createICommerceServicebyMonsterPlugin(false).needShowProductCommentFragment(aweme) && feedParamLJJIL.getCommentDeleted() != 1) {
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJJJ(LJIILL().getActivity(), aweme, videoCommentPageParam);
                    return;
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11162f).show();
                    return;
                }
            }
            if (i == 12) {
                String collectUserIdStr = feedParamLJJIL.getCollectUserIdStr();
                if (collectUserIdStr != null) {
                    strReplace$default = collectUserIdStr;
                }
                videoCommentPageParam.setCollectUserIds(strReplace$default);
                FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), aweme, videoCommentPageParam, null);
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJJJJ(LJIILL().getActivity(), aweme, videoCommentPageParam);
                return;
            }
            videoCommentPageParam.setInsertRefId(str);
            FeedCommentDialogParam.LIZ(LJIILL().getFragment(), LJIILL().R90(), aweme, videoCommentPageParam, null);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJ(LJIILL().getActivity(), aweme, videoCommentPageParam);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJIILL().LLJIJIL(), null, null, new CommentComponent$makeSureViewHolderCreatedAndShowFragment$1(this, aweme, i, str, i2, null), 3, null);
    }
}
