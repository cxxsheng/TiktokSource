package com.ss.android.ugc.aweme.comment.service.embed;

import X.C1035290cwG;
import X.C1041440d6B;
import X.C1044620dBJ;
import X.C1050350dKY;
import X.C1050790dLG;
import X.C1050820dLJ;
import X.C1051840dMx;
import X.C1053220dPB;
import X.C1054590dRO;
import X.C1054640dRT;
import X.C10W6;
import X.C2025607pr;
import X.C2025707ps;
import X.InterfaceC1041550d6M;
import X.InterfaceC1050870dLO;
import X.InterfaceC1052390dNq;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEmbedDiggBuryHandler implements InterfaceC1052390dNq, InterfaceC1050870dLO {
    public final C1051840dMx LIZ;
    public final Comment LIZIZ;
    public final FragmentActivity LIZJ;
    public final RecyclerView LIZLLL;
    public final boolean LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC1050870dLO
    public final void LIZLLL() {
        Comment comment = this.LIZIZ;
        comment.setUserBuried(!comment.getUserBuried());
        if (comment.getUserDigged() == 1) {
            comment.setUserDigged(0);
            comment.setDiggCount(comment.getDiggCount() - 1);
        }
        InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) this.LJFF.getValue();
        if (interfaceC1041550d6M != null) {
            interfaceC1041550d6M.LJJIIJ();
        }
    }

    @Override // X.InterfaceC1052390dNq
    public final void LIZ() {
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Comment comment = this.LIZIZ;
        C1050790dLG.LIZLLL(this.LIZ).getAuthorUid();
        commentServiceLLLL.LLLII(comment);
        if (this.LIZIZ.isUserDigged()) {
            this.LIZIZ.setUserBuried(false);
        }
        InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) this.LJFF.getValue();
        if (interfaceC1041550d6M != null) {
            interfaceC1041550d6M.LJJIIJ();
        }
        if (this.LJ) {
            LJI(this.LIZIZ, true);
        } else {
            C1054590dRO.LJII(new C1054640dRT(C1050790dLG.LIZIZ(this.LIZ), C1050820dLJ.LIZ(this.LIZ.LIZJ), this.LIZIZ, C1050790dLG.LIZLLL(this.LIZ), null, false, null, String.valueOf(this.LIZIZ.getGroupId()), 112));
        }
    }

    @Override // X.InterfaceC1052390dNq
    public final void LIZJ() {
        InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) this.LJFF.getValue();
        if (interfaceC1041550d6M != null) {
            interfaceC1041550d6M.LJJIIJ();
        }
        if (this.LJ) {
            LJI(this.LIZIZ, false);
        } else {
            C1054590dRO.LJII(new C1054640dRT(C1050790dLG.LIZIZ(this.LIZ), C1050820dLJ.LIZ(this.LIZ.LIZJ), this.LIZIZ, C1050790dLG.LIZLLL(this.LIZ), "review_tab", false, null, String.valueOf(this.LIZIZ.getGroupId()), 96));
        }
    }

    public final void LJ() {
        boolean zIsUserDigged = this.LIZIZ.isUserDigged();
        if (this.LIZJ == null) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivity = this.LIZJ;
        C1041440d6B c1041440d6B = new C1041440d6B();
        c1041440d6B.LIZLLL = this.LIZIZ.getAwemeId();
        c1041440d6B.LIZIZ = this.LIZIZ.getCid();
        c1041440d6B.LIZ = C1050790dLG.LIZIZ(this.LIZ);
        c1041440d6B.LJIIJ = String.valueOf(this.LIZIZ.getGroupId());
        c1041440d6B.LJIIJJI = this.LIZ.LIZLLL;
        c1041440d6B.LJIIL = ProfileManager.VERSION;
        commentServiceLLLL.LLIZ(fragmentActivity, zIsUserDigged, new C1050350dKY(c1041440d6B), this);
    }

    public final void LJFF() {
        if (this.LIZJ == null) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivity = this.LIZJ;
        boolean z = this.LJ;
        C1041440d6B c1041440d6B = new C1041440d6B();
        c1041440d6B.LIZLLL = this.LIZIZ.getAwemeId();
        c1041440d6B.LIZIZ = this.LIZIZ.getCid();
        c1041440d6B.LIZ = C1050790dLG.LIZIZ(this.LIZ);
        c1041440d6B.LJIIJ = String.valueOf(this.LIZIZ.getGroupId());
        c1041440d6B.LJIIJJI = this.LIZ.LIZLLL;
        c1041440d6B.LJIIL = ProfileManager.VERSION;
        commentServiceLLLL.LJJJLL(fragmentActivity, z, new C1050350dKY(c1041440d6B), this);
    }

    @Override // X.InterfaceC1050870dLO
    public final void LIZIZ(Exception exc) {
        InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) this.LJFF.getValue();
        if (interfaceC1041550d6M != null) {
            interfaceC1041550d6M.LJJIIJ();
        }
    }

    public CommentEmbedDiggBuryHandler(Comment comment, C1051840dMx commentEmbedParam) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = comment;
        this.LIZJ = commentEmbedParam.LIZ.getActivity();
        this.LIZLLL = commentEmbedParam.LIZIZ;
        this.LJ = comment.getUserDigged() != 1;
        comment.getUserBuried();
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 338));
    }

    public final void LJI(Comment comment, boolean z) {
        User user;
        Aweme aweme = this.LIZ.LIZJ;
        if (comment != null && (user = comment.getUser()) != null && aweme != null) {
            String strLJIIIZ = C1044620dBJ.LJIIIZ(comment);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", C1050790dLG.LIZIZ(this.LIZ));
            Object groupId = comment.getGroupId();
            String str = "";
            if (groupId == null) {
                groupId = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            String authorUid = aweme.getAuthorUid();
            if (authorUid != null) {
                str = authorUid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            eventMapBuilderNewBuilder.appendParam("comment_category", strLJIIIZ);
            eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(aweme.getAuthorUid()) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("comment_relation_tag", C1035290cwG.LIZIZ(user));
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("one_level_comment_id", C1044620dBJ.LJIIZILJ(comment));
            eventMapBuilderNewBuilder.appendParam("parent_comment_id", C1044620dBJ.LJIJ(comment));
            eventMapBuilderNewBuilder.appendParam("comment_user_id", user.getUid());
            eventMapBuilderNewBuilder.appendParam("contain_audio", C1044620dBJ.LJ(comment));
            eventMapBuilderNewBuilder.appendParam("review_id", comment.getGroupId());
            eventMapBuilderNewBuilder.appendParam("sort_tags", comment.getSortTags());
            C1044620dBJ.LIZ("parent_sort_tags", comment.getParentSortTags(), eventMapBuilderNewBuilder);
            SchoolService schoolService = SchoolService.INSTANCE;
            C2025607pr c2025607pr = new C2025607pr();
            c2025607pr.LIZIZ = C1050790dLG.LIZJ(this.LIZ);
            c2025607pr.LIZ = C1050790dLG.LIZIZ(this.LIZ);
            schoolService.LJ(aweme, new C2025707ps(c2025607pr), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 21));
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, C1050790dLG.LIZLLL(this.LIZ).getCommentTrackNode(), SupportedCmtTrackChainEvents.LIKE_COMMENT);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("like_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDiggBuryHandler", "com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDiggBuryHandler", "mobDigg", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;Z)V", "0");
        }
    }
}
