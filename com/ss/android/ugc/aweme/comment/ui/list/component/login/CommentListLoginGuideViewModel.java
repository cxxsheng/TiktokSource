package com.ss.android.ugc.aweme.comment.ui.list.component.login;

import X.C08TW;
import X.C1038850d20;
import X.C1043430d9O;
import X.C1047690dGG;
import X.C1048690dHs;
import X.C1052760dOR;
import X.C1052960dOl;
import X.C1053940dQL;
import X.C1056400dUJ;
import X.C1056650dUi;
import X.C1057280dVj;
import X.C1058830dYE;
import X.C1059960da3;
import X.InterfaceC1041800d6l;
import X.InterfaceC1060040daB;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.list.component.login.CommentListLoginGuideViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListLoginGuideViewModel extends C1038850d20 {
    public final C1047690dGG g;
    public final VideoCommentPageParam h;
    public C1052760dOR i;
    public C1056650dUi j;

    public final void nl1() {
        CommentNestedLayout commentNestedLayoutLIZ = C1048690dHs.LIZ(this.g.b);
        if (commentNestedLayoutLIZ != null) {
            commentNestedLayoutLIZ.setInterceptTouchDelegate(null);
        }
        C1052960dOl.LJI("CommentListFragment: removeNestedLayoutInterceptListener");
    }

    @Override // X.C1038850d20, X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C1057280dVj) && (videoCommentPageParam = this.h) != null && videoCommentPageParam.getNotLoginParam().isShowLoginGuide()) {
            ml1(this.h);
            if (this.i == null) {
                C1052760dOR c1052760dOR = new C1052760dOR(this);
                AccountProxyService.get().addLoginOrLogoutListener(c1052760dOR);
                this.i = c1052760dOR;
                C1052960dOl.LJI("CommentListFragment: initLoginListener");
            }
        }
    }

    public final void ml1(VideoCommentPageParam videoCommentPageParam) {
        FragmentActivity fragmentActivity = this.g.b;
        C1056650dUi c1056650dUi = this.j;
        if (c1056650dUi == null) {
            this.j = new C1056650dUi(fragmentActivity, videoCommentPageParam);
        } else if (videoCommentPageParam != null) {
            c1056650dUi.LIZIZ = videoCommentPageParam;
        }
        CommentNestedLayout commentNestedLayoutLIZ = C1048690dHs.LIZ(fragmentActivity);
        if (commentNestedLayoutLIZ != null) {
            commentNestedLayoutLIZ.setInterceptTouchDelegate(this.j);
        }
        C1052960dOl.LJI("CommentListFragment: addNestedLayoutInterceptListener");
    }

    public CommentListLoginGuideViewModel(C1047690dGG cmtContext) {
        InterfaceC1060040daB interfaceC1060040daB;
        InterfaceC1041800d6l interfaceC1041800d6l;
        C1043430d9O c1043430d9OZd;
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.g = cmtContext;
        this.h = cmtContext.h;
        Fragment fragment = cmtContext.e;
        if (fragment != null && (interfaceC1041800d6l = (InterfaceC1041800d6l) C1056400dUJ.LIZ(InterfaceC1041800d6l.class, fragment)) != null && (c1043430d9OZd = interfaceC1041800d6l.zd()) != null) {
            CustomEventDispatcherKt.LIZIZ(c1043430d9OZd, C1053940dQL.class, fragment, new Consumer() { // from class: X.0dPf
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CommentListLoginGuideViewModel commentListLoginGuideViewModel = this.LIZ;
                    VideoCommentPageParam videoCommentPageParam = ((C1053940dQL) obj).LIZ;
                    commentListLoginGuideViewModel.getClass();
                    C1052960dOl.LJI("CommentListFragmentNewProxy: updateNestedLayoutInterceptListener");
                    if (videoCommentPageParam != null) {
                        NotLoginParam notLoginParam = videoCommentPageParam.getNotLoginParam();
                        if (notLoginParam != null && notLoginParam.isShowLoginGuide()) {
                            commentListLoginGuideViewModel.ml1(videoCommentPageParam);
                            if (commentListLoginGuideViewModel.i == null) {
                                C1052760dOR c1052760dOR = new C1052760dOR(commentListLoginGuideViewModel);
                                AccountProxyService.get().addLoginOrLogoutListener(c1052760dOR);
                                commentListLoginGuideViewModel.i = c1052760dOR;
                                C1052960dOl.LJI("CommentListFragment: initLoginListener");
                                return;
                            }
                            return;
                        }
                        NotLoginParam notLoginParam2 = videoCommentPageParam.getNotLoginParam();
                        if (notLoginParam2 == null || notLoginParam2.isShowLoginGuide()) {
                            return;
                        }
                        commentListLoginGuideViewModel.nl1();
                    }
                }
            });
        }
        ActivityResultCaller activityResultCaller = cmtContext.e;
        if ((activityResultCaller instanceof InterfaceC1060040daB) && (interfaceC1060040daB = (InterfaceC1060040daB) activityResultCaller) != null) {
            C1059960da3.LIZLLL(interfaceC1060040daB, C1058830dYE.class, new ALambdaS908S0100000_24(this, 264));
        }
    }
}
