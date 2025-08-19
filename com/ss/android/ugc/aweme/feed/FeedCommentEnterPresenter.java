package com.ss.android.ugc.aweme.feed;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.C1025120cfr;
import X.C1041870d6s;
import X.C1067010dlQ;
import X.C1067130dlc;
import X.C10YG;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.C877750YOs;
import X.InterfaceC1067190dli;
import X.InterfaceC1077550e2Q;
import X.InterfaceC1669210tQi;
import X.ViewOnTouchListenerC1362840lSZ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.experiment.FeedQuickCommentExperiment;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedCommentEnterPresenter extends C1348700l5l {
    public final C1067130dlc u = new AbstractC1055390dSg() { // from class: X.0dlc
        @Override // X.AbstractC1055390dSg
        public final InterfaceC1052840dOZ LIZ() {
            return null;
        }

        @Override // X.AbstractC1055390dSg
        public final Integer LIZJ() {
            return 23;
        }

        @Override // X.AbstractC1055390dSg
        public final String LJ() {
            return this.LIZ.i;
        }

        @Override // X.AbstractC1055390dSg
        public final CommentRoot<?> LIZLLL() {
            return C1050820dLJ.LIZ(this.LIZ.h);
        }
    };
    public final FeedCommentEnterPresenter$commentExtendEvent$1 v = new InterfaceC1077550e2Q() { // from class: com.ss.android.ugc.aweme.feed.FeedCommentEnterPresenter$commentExtendEvent$1
        public final Lazy LIZ;

        @Override // X.InterfaceC1077550e2Q
        public boolean interceptClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1077550e2Q
        public void onClickAfterShowCommentList() {
        }

        @Override // X.InterfaceC1077550e2Q
        public void onClickBeforeShowCommentList() {
        }

        @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return new LinkedHashMap();
        }

        public final InterfaceC1067190dli getUiListenerProvider() {
            return (InterfaceC1067190dli) this.LIZ.getValue();
        }

        {
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this.LIZIZ, 458));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1077550e2Q
        public boolean interceptLongClick(View view) {
            boolean z;
            LongTouchListener longTouchListenerLIZ;
            VideoControl videoControl;
            Aweme aweme = this.LIZIZ.h;
            int iAreEqual = 0;
            if (aweme != null && aweme.getVideoControl() != null && (videoControl = this.LIZIZ.h.getVideoControl()) != null && videoControl.timerStatus == 0) {
                DmtToast.makeNeutralToast(this.LIZIZ.getQContext().context(), R.string.__res_0x7f11b732).show();
                return true;
            }
            if (C1041870d6s.LIZJ()) {
                C1041870d6s.LIZLLL();
            }
            if (((Number) FeedQuickCommentExperiment.LIZ.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            LongTouchListener longTouchListenerLIZIZ = null;
            if (z) {
                FeedCommentEnterPresenter feedCommentEnterPresenter = this.LIZIZ;
                if (feedCommentEnterPresenter.h != null && feedCommentEnterPresenter.g != null) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    FeedCommentEnterPresenter feedCommentEnterPresenter2 = this.LIZIZ;
                    CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(feedCommentEnterPresenter2.g.fragment, feedCommentEnterPresenter2.u, CommentPublishScene.COMMENT_QUICKLY, null);
                    this.LIZIZ.LJJJJ(commentInputManagerLLJLLIL);
                    commentInputManagerLLJLLIL.LJII(null, null, null);
                    FeedCommentEnterPresenter feedCommentEnterPresenter3 = this.LIZIZ;
                    C1067010dlQ.LIZIZ(feedCommentEnterPresenter3.i, feedCommentEnterPresenter3.h.getGroupIdForMob(), this.LIZIZ.h.getAuthorUid(), C10YG.LIZ(this.LIZIZ.h.getAuthor()));
                    return true;
                }
            }
            if (FeedQuickCommentExperiment.LIZ()) {
                FeedCommentEnterPresenter feedCommentEnterPresenter4 = this.LIZIZ;
                if (feedCommentEnterPresenter4.h != null && feedCommentEnterPresenter4.g != null) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                    FeedCommentEnterPresenter feedCommentEnterPresenter5 = this.LIZIZ;
                    CommentInputManager commentInputManagerLLJLLIL2 = commentServiceLLLL2.LLJLLIL(feedCommentEnterPresenter5.g.fragment, feedCommentEnterPresenter5.u, CommentPublishScene.COMMENT_QUICKLY, null);
                    this.LIZIZ.LJJJJ(commentInputManagerLLJLLIL2);
                    FragmentActivity fragmentActivityActivity = this.LIZIZ.getQContext().activity();
                    Fragment fragment = this.LIZIZ.g.fragment;
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = new ViewOnTouchListenerC1362840lSZ(fragmentActivityActivity, fragment, commentInputManagerLLJLLIL2);
                    InterfaceC1067190dli uiListenerProvider = getUiListenerProvider();
                    if (uiListenerProvider != null) {
                        longTouchListenerLIZ = uiListenerProvider.LIZ();
                    } else {
                        longTouchListenerLIZ = null;
                    }
                    InterfaceC1067190dli uiListenerProvider2 = getUiListenerProvider();
                    if (uiListenerProvider2 != null) {
                        longTouchListenerLIZIZ = uiListenerProvider2.LIZIZ();
                    }
                    if ((longTouchListenerLIZ instanceof LongTouchListener) && longTouchListenerLIZ != null) {
                        longTouchListenerLIZ.n = viewOnTouchListenerC1362840lSZ;
                    }
                    if ((longTouchListenerLIZIZ instanceof LongTouchListener) && longTouchListenerLIZIZ != null) {
                        longTouchListenerLIZIZ.n = viewOnTouchListenerC1362840lSZ;
                    }
                    if (view != null) {
                        viewOnTouchListenerC1362840lSZ.LJI(view);
                    }
                    if (this.LIZIZ.h.getAuthorUid() != null) {
                        iAreEqual = Intrinsics.areEqual(this.LIZIZ.h.getAuthorUid(), AccountProxyService.userService().getCurUser().getUid());
                    }
                    FeedCommentEnterPresenter feedCommentEnterPresenter6 = this.LIZIZ;
                    C1067010dlQ.LIZ(iAreEqual, feedCommentEnterPresenter6.i, C877750YOs.LIZ(this.LIZIZ.h), feedCommentEnterPresenter6.h.getGroupIdForMob(), this.LIZIZ.h.getAuthorUid(), C10YG.LIZ(this.LIZIZ.h.getAuthor()));
                    return true;
                }
            }
            return false;
        }
    };
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 459));

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        InterfaceC1669210tQi interfaceC1669210tQiLJJJIL = LJJJIL(this.g);
        if (interfaceC1669210tQiLJJJIL != null) {
            interfaceC1669210tQiLJJJIL.LIZLLL(InterfaceC1077550e2Q.class, this.v);
        }
    }

    public final InterfaceC1669210tQi LJJJIL(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return C1328480kZ9.LIZ(c1025120cfr);
        }
        return null;
    }

    public final void LJJJJ(ICommentInputManager iCommentInputManager) {
        iCommentInputManager.LJIILJJIL().build();
        final Context context = getQContext().context();
        iCommentInputManager.LIZJ(new AbstractC1054300dQv() { // from class: X.0dlZ
            @Override // X.AbstractC1054300dQv
            public final void LIZIZ(PublishMobParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                param.LJIIJJI = this.LIZ.i;
                param.LJJLIIIJ = "long_press_comment";
                param.LJIIZILJ = EmojiViewHelper.LJIIJ(param.LJIJI);
            }

            @Override // X.AbstractC1054300dQv
            public final void LJFF(CommentResponse commentResponse) {
                String cid;
                if (commentResponse.comment != null) {
                    InterfaceC1067110dla interfaceC1067110dla = (InterfaceC1067110dla) this.LIZ.w.getValue();
                    if (interfaceC1067110dla != null) {
                        Comment comment = commentResponse.comment;
                        if (comment != null) {
                            cid = comment.getCid();
                        } else {
                            cid = null;
                        }
                        interfaceC1067110dla.LIZ(cid);
                    }
                    if (C01AX.LIZ) {
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LLJJJJLIIL(this.LIZ.getQContext().activity());
                    }
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJIIZ(this.LIZ.getQContext().activity(), commentResponse);
                    if (FeedQuickCommentExperiment.LIZ()) {
                        Context context2 = context;
                        DuxToast.showText(context2, context2.getString(R.string.__res_0x7f111a1a));
                    }
                }
            }

            @Override // X.AbstractC1054300dQv
            public final void LIZLLL(Exception exc, int i, Comment comment) {
                if (exc instanceof NetworkNotAvailabeException) {
                    Context context2 = context;
                    DuxToast.showText(context2, context2.getString(R.string.__res_0x7f116154));
                } else {
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJIIZILJ(context, exc, R.string.__res_0x7f111649, false);
                }
            }
        });
        iCommentInputManager.LJIILL(new ICmtInputManagerParam() { // from class: X.0dlf
            @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
            public final void updateParam(CommentInputParam commentInputParam) {
                C1054510dRG c1054510dRG;
                if (commentInputParam != null && this.LIZ.g.LJJ() != null && (c1054510dRG = commentInputParam.LJFF) != null) {
                    FeedParam feedParamLJJ = this.LIZ.g.LJJ();
                    if (feedParamLJJ.getEnterFrom() != null) {
                        c1054510dRG.LIZ = feedParamLJJ.getEnterFrom();
                    }
                    if (feedParamLJJ.getPreviousPage() != null) {
                        c1054510dRG.LIZIZ = feedParamLJJ.getPreviousPage();
                    }
                }
            }
        });
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        InterfaceC1669210tQi interfaceC1669210tQiLJJJIL = LJJJIL(videoItemParams);
        if (interfaceC1669210tQiLJJJIL != null) {
            interfaceC1669210tQiLJJJIL.LIZIZ(InterfaceC1077550e2Q.class, this.v);
        }
    }
}
