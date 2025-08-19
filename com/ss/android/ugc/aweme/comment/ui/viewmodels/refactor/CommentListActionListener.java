package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C0O3W;
import X.C0VSS;
import X.C1037980d0b;
import X.C1043750d9u;
import X.C1044620dBJ;
import X.C1045080dC3;
import X.C1047160dFP;
import X.C1052540dO5;
import X.C1052590dOA;
import X.C1053000dOp;
import X.C1053220dPB;
import X.C1056400dUJ;
import X.C1062810dee;
import X.C16EO;
import X.C21629419e5;
import X.C508530JqC;
import X.InterfaceC1035280cwF;
import X.InterfaceC1039690d3M;
import X.InterfaceC1039720d3P;
import X.InterfaceC1046730dEi;
import X.InterfaceC1047300dFd;
import X.InterfaceC1051350dMA;
import X.InterfaceC2238708j8;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.monitor.Business;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListActionListener implements InterfaceC1039690d3M, InterfaceC1035280cwF, InterfaceC1039720d3P {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1043750d9u c;
    public final Lazy d;
    public CommentRoot<?> e;
    public VideoCommentPageParam f;
    public InterfaceC1046730dEi g;
    public InterfaceC2238708j8<C21629419e5> h;

    @Override // X.InterfaceC1039690d3M
    public final void LJJIFFI(Comment comment, CommentMobParameters commentMobParameters, View view) {
    }

    public final VideoCommentPageParam LJJIIZ() {
        VideoCommentPageParam videoCommentPageParam = this.f;
        if (videoCommentPageParam == null) {
            return this.c.b.getValue();
        }
        return videoCommentPageParam;
    }

    @Override // X.InterfaceC1035280cwF
    public final void LJIILL(Comment comment, CommentMobParameters commentMobParameters) {
        CommentVHHelper.LIZIZ(this.b);
        if (LJJIIZ() == null || C1047160dFP.LIZ.isDuringPosting(comment)) {
            return;
        }
        C1043750d9u c1043750d9u = this.c;
        c1043750d9u.getClass();
        c1043750d9u.L = "click_text_bar_shortcut";
        LJJIIZI(comment, commentMobParameters);
        CommentVHHelper.LIZ("cell_guidance_tap", C0O3W.LIZIZ(this.b), this.e, comment, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListActionListener(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.c = c1043750d9uLIZIZ;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 387));
        activity = fragment != 0 ? fragment : activity;
        c1043750d9uLIZIZ.a.observe(activity, new C508530JqC(new ALambdaS908S0100000_24(this, 290)));
        c1043750d9uLIZIZ.b.observe(activity, new C508530JqC(new ALambdaS908S0100000_24(this, 291)));
    }

    @Override // X.InterfaceC1039720d3P
    public final void LJIJJ(Comment comment, CommentMobParameters commentMobParameters) {
        String enterFrom;
        String uid;
        CommentVHHelper.LIZIZ(this.b);
        if (comment == null || LJJIIZ() == null || C1047160dFP.LIZ.isDuringPosting(comment)) {
            return;
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
        String groupId = null;
        if (videoCommentPageParamLJJIIZ != null) {
            enterFrom = videoCommentPageParamLJJIIZ.getEnterFrom();
        } else {
            enterFrom = null;
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ2 != null) {
            groupId = videoCommentPageParamLJJIIZ2.getGroupId();
        }
        CommentRoot<?> commentRoot = this.e;
        EventMapBuilder eventMapBuilderLIZ = C1062810dee.LIZ(enterFrom, groupId);
        eventMapBuilderLIZ.appendParam("comment_id", comment.getCid());
        User user = comment.getUser();
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderLIZ.appendParam("to_user_id", uid);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderLIZ.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderLIZ.appendParam("comment_category", C1044620dBJ.LJIJI(comment));
        C1053220dPB.LIZ(eventMapBuilderLIZ, commentMobParameters.getCommentTrackNode(), SupportedCmtTrackChainEvents.CLICK_REPLY_ICON);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_reply_icon", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendTapCommentReplyEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/ss/android/ugc/aweme/comment/statistics/CommentMobParameters;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;)V", "0");
        C1043750d9u c1043750d9u = this.c;
        c1043750d9u.getClass();
        c1043750d9u.L = "click_reply_icon";
        LJJIIZI(comment, commentMobParameters);
    }

    @Override // X.InterfaceC1039690d3M
    public final void LJJI(Comment comment, CommentMobParameters commentMobParameters) {
        String groupId;
        CommentListPanelConfig commentListPanelConfig;
        CommentVHHelper.LIZIZ(this.b);
        String enterFrom = null;
        InterfaceC1051350dMA commentTrackNode = null;
        if (comment != null && LJJIIZ() != null) {
            VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
            if ((videoCommentPageParamLJJIIZ != null && (commentListPanelConfig = videoCommentPageParamLJJIIZ.getCommentListPanelConfig()) != null && !commentListPanelConfig.isCanItemClick()) || C1047160dFP.LIZ.isDuringPostingAndRetryOrToast(comment, this.a, new ALambdaS549S0200000_24(comment, this, 36))) {
                return;
            }
            C1043750d9u c1043750d9u = this.c;
            c1043750d9u.getClass();
            c1043750d9u.L = "click_text";
            LJJIIZI(comment, commentMobParameters);
            VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ2 != null) {
                commentTrackNode = videoCommentPageParamLJJIIZ2.getCommentTrackNode();
            }
            CommentVHHelper.LIZ("cell_tap", C0O3W.LIZIZ(this.b), this.e, comment, true, commentTrackNode);
            return;
        }
        C1052540dO5 c1052540dO5 = new C1052540dO5(Business.PUBLISH, "arg_has_null", "CommentListVHActionViewModel", "onCommentItemClick");
        Pair[] pairArr = new Pair[2];
        if (commentMobParameters != null) {
            groupId = commentMobParameters.getGroupId();
        } else {
            groupId = null;
        }
        pairArr[0] = TuplesKt.to("group_id", groupId);
        if (commentMobParameters != null) {
            enterFrom = commentMobParameters.getEnterFrom();
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        C1052590dOA.LIZ(c1052540dO5, true, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void LJJIIZI(final Comment comment, final CommentMobParameters commentMobParameters) {
        InterfaceC1047300dFd interfaceC1047300dFd;
        boolean z;
        String eventType;
        String groupId;
        if (C1047160dFP.LIZ.isDuringPosting(comment)) {
            C1053000dOp.LJI("Cannot comment because it is during posting");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String string = this.a.getString(R.string.__res_0x7f111618);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            FragmentActivity fragmentActivity = this.a;
            VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
            if (videoCommentPageParamLJJIIZ == null || (eventType = videoCommentPageParamLJJIIZ.getEventType()) == null) {
                eventType = "";
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
            String groupId2 = null;
            if (videoCommentPageParamLJJIIZ2 != null) {
                groupId = videoCommentPageParamLJJIIZ2.getGroupId();
            } else {
                groupId = null;
            }
            c0vss.LIZ.putString("group_id", groupId);
            VideoCommentPageParam videoCommentPageParamLJJIIZ3 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ3 != null) {
                groupId2 = videoCommentPageParamLJJIIZ3.getGroupId();
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(groupId2));
            AccountProxyService.showLogin(fragmentActivity, eventType, "reply_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0dGn
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "CommentListActionListener$tryToReply$1_onResultOK");
                    final CommentListActionListener commentListActionListener = this.a;
                    final Comment comment2 = comment;
                    final CommentMobParameters commentMobParameters2 = commentMobParameters;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0dGo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            commentListActionListener.LJJIIZI(comment2, commentMobParameters2);
                        }
                    }, 500L);
                }
            });
            return;
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.h;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(20));
        }
        if (C1045080dC3.LIZ(this.a) && !(this.b instanceof ReplyTreeListFragment)) {
            InterfaceC1046730dEi interfaceC1046730dEi = this.g;
            if (interfaceC1046730dEi != null) {
                interfaceC1046730dEi.rj(comment, commentMobParameters);
                return;
            }
            return;
        }
        Fragment fragment = this.b;
        if (fragment == null || (interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment)) == null) {
            return;
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ4 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ4 != null && videoCommentPageParamLJJIIZ4.getShowInDialog()) {
            z = true;
        } else {
            z = false;
        }
        interfaceC1047300dFd.CB0(comment, commentMobParameters, false, false, false, z);
    }
}
