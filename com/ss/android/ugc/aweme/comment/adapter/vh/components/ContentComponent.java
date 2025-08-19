package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.C1035680cwt;
import X.C1037960d0Z;
import X.C1038390d1G;
import X.C1039460d2z;
import X.C1039470d30;
import X.C1039670d3K;
import X.C1041180d5l;
import X.C1042140d7J;
import X.C1044620dBJ;
import X.C10W6;
import X.C644350P9a;
import X.C846490X2m;
import X.InterfaceC1038370d1E;
import X.InterfaceC1039280d2h;
import X.InterfaceC1042280d7X;
import X.InterfaceC961310b0w;
import X.RunnableC1038550d1W;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ContentComponent extends BaseContentComponent {
    public List<TextExtraStruct> LJIILIIL;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final void LJJIJIL() {
        CommentItemViewState commentItemViewState;
        Comment comment;
        CommentViewHolderParam commentViewHolderParam;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
            commentViewHolderParam.setFolded(Boolean.FALSE);
            commentViewHolderParam.setOnSpanClick(new ALambdaS855S0100000_24(this, 216));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final String LJJIFFI() {
        Comment comment;
        boolean z;
        boolean z2;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        CommentItemViewState commentItemViewState2;
        Comment comment3;
        C1037960d0Z c1037960d0Z;
        CommentItemViewState commentItemViewState3;
        Comment comment4;
        CommentItemViewState commentItemViewState4;
        C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z2 != null && (commentItemViewState4 = c1037960d0Z2.LIZ) != null) {
            comment = commentItemViewState4.getComment();
        } else {
            comment = null;
        }
        if (CommentHelper.LJI(comment) && ((c1037960d0Z = (C1037960d0Z) this.LIZLLL) == null || (commentItemViewState3 = c1037960d0Z.LIZ) == null || (comment4 = commentItemViewState3.getComment()) == null || comment4.getEmoji() == null)) {
            z = true;
        } else {
            z = false;
        }
        C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null && (comment3 = commentItemViewState2.getComment()) != null && comment3.isVisitorFirstCmt()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z4 == null || (commentItemViewState = c1037960d0Z4.LIZ) == null || (comment2 = commentItemViewState.getComment()) == null) {
            return null;
        }
        return C1042140d7J.LJI(comment2, false, z, z2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            boolean r3 = r6.LJJIL()
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r6)
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.LJJIIZI()
            if (r0 == 0) goto L84
            boolean r0 = r0.getHideFirstCmtLabel()
            if (r0 != r4) goto L84
            r0 = 1
        L19:
            r2 = 0
            if (r0 != 0) goto L82
            S extends X.0b0w r0 = r6.LIZLLL
            X.0d0Z r0 = (X.C1037960d0Z) r0
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r0.LIZ
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r0.getComment()
        L2a:
            S extends X.0b0w r0 = r6.LIZLLL
            X.0d0Z r0 = (X.C1037960d0Z) r0
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r0.LIZ
        L32:
            boolean r0 = X.C1039390d2s.LIZ(r0)
            if (r0 == 0) goto L82
            if (r1 == 0) goto L82
            com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r1.getEmoji()
            if (r0 != 0) goto L82
            if (r1 == 0) goto L82
            boolean r0 = X.C1044620dBJ.LJJIJIIJI(r1)
            if (r0 != 0) goto L82
            boolean r0 = X.C1044620dBJ.LJJJJL(r1)
            if (r0 != 0) goto L82
            boolean r0 = X.C1044620dBJ.LJJI(r1)
            if (r0 != 0) goto L82
        L54:
            X.0dFP r1 = X.C1047160dFP.LIZ
            S extends X.0b0w r0 = r6.LIZLLL
            X.0d0Z r0 = (X.C1037960d0Z) r0
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r0.LIZ
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.getComment()
        L64:
            boolean r0 = r1.isDuringPosting(r0)
            if (r0 == 0) goto L86
            S extends X.0b0w r0 = r6.LIZLLL
            X.0d0Z r0 = (X.C1037960d0Z) r0
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r0.LIZ
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.comment.model.Comment r2 = r0.getComment()
        L78:
            r6.LJJJ(r2, r3, r5)
            return
        L7c:
            r0 = r2
            goto L64
        L7e:
            r0 = r2
            goto L32
        L80:
            r1 = r2
            goto L2a
        L82:
            r4 = 0
            goto L54
        L84:
            r0 = 0
            goto L19
        L86:
            S extends X.0b0w r0 = r6.LIZLLL
            X.0d0Z r0 = (X.C1037960d0Z) r0
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = r0.LIZ
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.comment.model.Comment r2 = r0.getComment()
        L94:
            r6.LJJJ(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent.LIZ():void");
    }

    public final boolean LJJIL() {
        CommentItemViewState commentItemViewState;
        Comment comment;
        CommentItemViewState commentItemViewState2;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        Comment comment2;
        CommentItemViewState commentItemViewState5;
        Comment comment3;
        List<CommentImageStruct> imageList;
        CommentItemViewState commentItemViewState6;
        Comment comment4;
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (!C1039470d30.LIZJ(LJIIJJI())) {
            return false;
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        Comment comment5 = null;
        if (c1037960d0Z != null) {
            commentItemViewState = c1037960d0Z.LIZ;
        } else {
            commentItemViewState = null;
        }
        if (!CommentHelper.LJFF(commentItemViewState)) {
            return false;
        }
        C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z2 != null && (commentItemViewState6 = c1037960d0Z2.LIZ) != null && (comment4 = commentItemViewState6.getComment()) != null && comment4.getEmoji() != null) {
            return false;
        }
        C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z3 != null && (commentItemViewState5 = c1037960d0Z3.LIZ) != null && (comment3 = commentItemViewState5.getComment()) != null && (imageList = comment3.getImageList()) != null && !imageList.isEmpty()) {
            return false;
        }
        C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z4 != null && (commentItemViewState4 = c1037960d0Z4.LIZ) != null && (comment2 = commentItemViewState4.getComment()) != null && comment2.getAliasAweme() != null) {
            return false;
        }
        C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z5 != null && (commentItemViewState3 = c1037960d0Z5.LIZ) != null) {
            comment = commentItemViewState3.getComment();
        } else {
            comment = null;
        }
        if (C1044620dBJ.LJJJJIZL(comment)) {
            return false;
        }
        C1037960d0Z c1037960d0Z6 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z6 != null && (commentItemViewState2 = c1037960d0Z6.LIZ) != null) {
            comment5 = commentItemViewState2.getComment();
        }
        if (C1044620dBJ.LJJI(comment5)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final void LJJIJIIJI(CommentTextView commentTextView) {
        ViewGroup.LayoutParams layoutParams;
        if (commentTextView != null) {
            layoutParams = commentTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = Constants.LJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commentTextView, layoutParams);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        User user;
        Comment comment;
        Comment comment2;
        String strLJJIIJZLJL;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        Comment comment3 = null;
        if (commentItemViewState != null && (comment2 = commentItemViewState.getComment()) != null) {
            user = comment2.getUser();
            if (user != null && user.isAdFake()) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ != null) {
                    strLJJIIJZLJL = vHSharedDataComponentLIZIZ.LJJIIJZLJL();
                } else {
                    strLJJIIJZLJL = null;
                }
                Aweme awemeLIZ = C1039460d2z.LIZ(strLJJIIJZLJL);
                if (awemeLIZ != null) {
                    user = awemeLIZ.getAuthor();
                }
            }
        } else {
            user = null;
        }
        LIZ();
        CommentItemViewState commentItemViewState2 = state.LIZ;
        if (commentItemViewState2 != null) {
            comment = commentItemViewState2.getComment();
        } else {
            comment = null;
        }
        LJJIIZI(user, comment);
        CommentItemViewState commentItemViewState3 = state.LIZ;
        if (commentItemViewState3 != null) {
            comment3 = commentItemViewState3.getComment();
        }
        LJJIZ(user, comment3);
    }

    public static void LJJIJLIJ(ContentComponent contentComponent) {
        C644350P9a c644350P9a;
        Comment comment;
        Comment comment2;
        String uid;
        String strLJJIFFI;
        String cid;
        String strLJJIIJZLJL;
        Comment comment3;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        Comment comment4;
        CommentViewHolderParam commentViewHolderParam;
        InterfaceC1039280d2h interfaceC1039280d2h;
        InterfaceC1038370d1E interfaceC1038370d1ELJFF;
        contentComponent.getClass();
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(contentComponent);
        CommentRoot<?> commentRootLJJIII = null;
        if (vHSharedDataComponentLIZIZ != null) {
            c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
        } else {
            c644350P9a = null;
        }
        C1039670d3K.LIZ(c644350P9a);
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(contentComponent);
        if (vHSharedDataComponentLIZIZ2 != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ2.LJII) != null && (interfaceC1038370d1ELJFF = interfaceC1039280d2h.LJFF()) != null) {
            interfaceC1038370d1ELJFF.mi(contentComponent.LJIIJJI().getAdapterPosition(), true);
        }
        if (contentComponent.LJII != null) {
            C1037960d0Z c1037960d0Z = (C1037960d0Z) contentComponent.LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState4 = c1037960d0Z.LIZ) != null && (comment4 = commentItemViewState4.getComment()) != null && (commentViewHolderParam = comment4.getCommentViewHolderParam()) != null) {
                commentViewHolderParam.setFolded(Boolean.TRUE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS855S0100000_24(contentComponent, 213));
            }
            contentComponent.LIZ();
        }
        User userLIZJ = C10W6.LIZJ();
        C1037960d0Z c1037960d0Z2 = (C1037960d0Z) contentComponent.LIZLLL;
        if (c1037960d0Z2 != null && (commentItemViewState3 = c1037960d0Z2.LIZ) != null) {
            comment = commentItemViewState3.getComment();
        } else {
            comment = null;
        }
        contentComponent.LJJIZ(userLIZJ, comment);
        User userLIZJ2 = C10W6.LIZJ();
        C1037960d0Z c1037960d0Z3 = (C1037960d0Z) contentComponent.LIZLLL;
        if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null) {
            comment2 = commentItemViewState2.getComment();
        } else {
            comment2 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (userLIZJ2 != null) {
            uid = userLIZJ2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_id", uid);
        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(contentComponent);
        if (vHSharedDataComponentLIZIZ3 != null) {
            strLJJIFFI = vHSharedDataComponentLIZIZ3.LJJIFFI();
        } else {
            strLJJIFFI = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", strLJJIFFI);
        if (comment2 != null) {
            cid = comment2.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(contentComponent);
        if (vHSharedDataComponentLIZIZ4 != null) {
            strLJJIIJZLJL = vHSharedDataComponentLIZIZ4.LJJIIJZLJL();
        } else {
            strLJJIIJZLJL = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", strLJJIIJZLJL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_less_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "sendCommentShowLessButtonClickEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        C1037960d0Z c1037960d0Z4 = (C1037960d0Z) contentComponent.LIZLLL;
        if (c1037960d0Z4 != null && (commentItemViewState = c1037960d0Z4.LIZ) != null) {
            comment3 = commentItemViewState.getComment();
        } else {
            comment3 = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(contentComponent);
        if (vHSharedDataComponentLIZIZ5 != null) {
            videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ5.LJJIIZI();
        } else {
            videoCommentPageParamLJJIIZI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(contentComponent);
        if (vHSharedDataComponentLIZIZ6 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ6.LJJIII();
        }
        C1035680cwt.LIZ(comment3, videoCommentPageParamLJJIIZI, commentRootLJJIII, "fold");
        contentComponent.LJJ("cell_longtext_fold_tap");
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent, X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        LJJIII((CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content));
    }

    public static boolean LJJIJL(TextExtraStruct textExtraStruct, String str) {
        int length;
        if (textExtraStruct.getStart() < 0) {
            return false;
        }
        int end = textExtraStruct.getEnd();
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        if (end > length || textExtraStruct.getStart() > textExtraStruct.getEnd()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final void LJJIIZI(User user, Comment comment) {
        CommentViewHolderParam commentViewHolderParam;
        String uid;
        String strLJJIFFI;
        if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null && Intrinsics.areEqual(commentViewHolderParam.isFolded(), Boolean.FALSE)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String strLJJIIJZLJL = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("user_id", uid);
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIFFI = vHSharedDataComponentLIZIZ.LJJIFFI();
            } else {
                strLJJIFFI = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", strLJJIFFI);
            eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null) {
                strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", strLJJIIJZLJL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_less_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "sendCommentShowLessButtonShowEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent
    public final void LJJIJ(User user, Comment comment) {
        String uid;
        String strLJJIFFI;
        String cid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLJJIIJZLJL = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_id", uid);
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null) {
            strLJJIFFI = vHSharedDataComponentLIZIZ.LJJIFFI();
        } else {
            strLJJIFFI = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", strLJJIFFI);
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null) {
            strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", strLJJIIJZLJL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_more_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "sendCommentShowMoreButtonClickEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
    }

    public final void LJJIZ(User user, Comment comment) {
        CommentViewHolderParam commentViewHolderParam;
        String uid;
        String strLJJIFFI;
        String cid;
        if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null && Intrinsics.areEqual(commentViewHolderParam.isFolded(), Boolean.TRUE)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String strLJJIIJZLJL = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("user_id", uid);
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIFFI = vHSharedDataComponentLIZIZ.LJJIFFI();
            } else {
                strLJJIFFI = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", strLJJIFFI);
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            eventMapBuilderNewBuilder.appendParam("comment_id", cid);
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null) {
                strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", strLJJIIJZLJL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_more_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent", "sendCommentShowMoreButtonShowEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        }
    }

    public final void LJJJ(Comment comment, boolean z, boolean z2) throws Resources.NotFoundException {
        String text;
        final String strLJI;
        String strLJJIIJ;
        CommentTextView commentTextView;
        ALambdaS855S0100000_24 aLambdaS855S0100000_24;
        CommentTextView commentTextView2;
        ViewGroup.LayoutParams layoutParams;
        List<TextExtraStruct> textExtra;
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZIZ(LJIIJJI())) {
            if (comment != null) {
                textExtra = comment.getTextExtra();
            } else {
                textExtra = null;
            }
            ArrayList arrayList = new ArrayList();
            if (textExtra != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : textExtra) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                    if (textExtraStruct.getType() == 21 && StringUtilsKt.isNonNullOrEmpty(textExtraStruct.getSearchText()) && LJJIJL(textExtraStruct, comment.getText())) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            this.LJIILIIL = arrayList;
        }
        if (comment != null) {
            text = comment.getText();
        } else {
            text = null;
        }
        new C1041180d5l(comment, text, this.LJII, LJJII(), this.LJIILIIL, z, z2, 0, false, null, 1792).LIZIZ(false);
        if (comment != null) {
            strLJI = C1042140d7J.LJI(comment, false, z, z2, false);
        } else {
            strLJI = null;
        }
        CommentTextView commentTextView3 = this.LJII;
        if (commentTextView3 != null) {
            commentTextView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLJI)) {
            CommentTextView commentTextView4 = this.LJII;
            if (commentTextView4 != null) {
                commentTextView4.setText(strLJI);
            }
            CommentTextView commentTextView5 = this.LJII;
            if (commentTextView5 != null && (layoutParams = commentTextView5.getLayoutParams()) != null) {
                layoutParams.height = -2;
            }
            CommentTextView commentTextView6 = this.LJII;
            if (commentTextView6 != null) {
                commentTextView6.requestLayout();
            }
            CommentTextView commentTextView7 = this.LJII;
            if (commentTextView7 != null) {
                TimonTransmit.android_view_View_postDelayed(commentTextView7, new RunnableC1038550d1W(this), 500L);
            }
            CommentTextView commentTextView8 = this.LJII;
            if (commentTextView8 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(commentTextView8) > 0 && (commentTextView2 = this.LJII) != null) {
                commentTextView2.setScrollY(0);
            }
            CommentTextView commentTextView9 = this.LJII;
            if (commentTextView9 != null) {
                commentTextView9.setVisibility(0);
            }
            CommentTextView commentTextView10 = this.LJII;
            CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
            if (commentColorModeLIZ == null) {
                commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
            }
            C846490X2m.LIZ(commentTextView10, commentColorModeLIZ, this.LJIIJ);
        } else {
            CommentTextView commentTextView11 = this.LJII;
            if (commentTextView11 != null) {
                commentTextView11.setVisibility(8);
            }
        }
        CommentTextView commentTextView12 = this.LJII;
        if (commentTextView12 != null) {
            commentTextView12.setImportantForAccessibility(2);
        }
        if (comment != null) {
            LJJIJIIJIL(strLJI);
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                Boolean boolIsFolded = commentViewHolderParam.isFolded();
                if (Intrinsics.areEqual(boolIsFolded, Boolean.TRUE)) {
                    aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 214);
                } else if (Intrinsics.areEqual(boolIsFolded, Boolean.FALSE)) {
                    aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 215);
                } else {
                    aLambdaS855S0100000_24 = null;
                }
                commentViewHolderParam.setOnSpanClick(aLambdaS855S0100000_24);
            }
            CommentColorMode commentColorModeLIZ2 = C1038390d1G.LIZ(this);
            if (commentColorModeLIZ2 == null) {
                commentColorModeLIZ2 = CommentColorMode.MODE_LIGHT;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
            } else {
                strLJJIIJ = null;
            }
            List<TextExtraStruct> listLJIIIZ = C1042140d7J.LJIIIZ(comment, true, z, commentColorModeLIZ2, false, strLJJIIJ, z2, C1042140d7J.LIZ);
            CommentTextView commentTextView13 = this.LJII;
            if (commentTextView13 != null) {
                commentTextView13.setSpanShowListener(new InterfaceC1042280d7X() { // from class: X.0d5I
                    @Override // X.InterfaceC1042280d7X
                    public final void LIZ(TextExtraStruct textExtraStruct2) {
                        int start;
                        int end;
                        int length;
                        int length2;
                        CharSequence charSequenceSubSequence;
                        Integer numValueOf;
                        String strLJJIIJZLJL;
                        String strLJJIFFI;
                        String strLJJIIJ2;
                        CommentItemViewState commentItemViewState;
                        ICommentSpanDelegate iCommentSpanDelegateLIZ;
                        ContentComponent contentComponent = this.LIZ;
                        String str = strLJI;
                        contentComponent.getClass();
                        if (textExtraStruct2 != null && (iCommentSpanDelegateLIZ = C800202xh.LIZ(textExtraStruct2.getType())) != null) {
                            iCommentSpanDelegateLIZ.LIZ(contentComponent.LJJIIJZLJL(textExtraStruct2, str));
                        }
                        int subtype = 0;
                        if (textExtraStruct2 != null) {
                            start = textExtraStruct2.getStart();
                            end = textExtraStruct2.getEnd();
                        } else {
                            start = 0;
                            end = 0;
                        }
                        if (start >= 0 && end >= 0) {
                            if (str != null) {
                                length = str.length();
                            } else {
                                length = 0;
                            }
                            if (start <= length) {
                                if (str != null) {
                                    length2 = str.length();
                                } else {
                                    length2 = 0;
                                }
                                if (end <= length2 && end >= start) {
                                    if (textExtraStruct2 != null && (textExtraStruct2.getType() == 65281 || textExtraStruct2.getType() == 65282)) {
                                        return;
                                    }
                                    Comment comment2 = null;
                                    if (str != null) {
                                        charSequenceSubSequence = str.subSequence(start, end);
                                    } else {
                                        charSequenceSubSequence = null;
                                    }
                                    String strValueOf = String.valueOf(charSequenceSubSequence);
                                    if (textExtraStruct2 != null) {
                                        subtype = textExtraStruct2.getSubtype();
                                    }
                                    if (textExtraStruct2 != null) {
                                        numValueOf = Integer.valueOf(textExtraStruct2.getType());
                                    } else {
                                        numValueOf = null;
                                    }
                                    String strValueOf2 = String.valueOf(numValueOf);
                                    String strValueOf3 = String.valueOf(subtype);
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(contentComponent);
                                    if (vHSharedDataComponentLIZIZ2 != null) {
                                        strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
                                    } else {
                                        strLJJIIJZLJL = null;
                                    }
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(contentComponent);
                                    if (vHSharedDataComponentLIZIZ3 != null) {
                                        strLJJIFFI = vHSharedDataComponentLIZIZ3.LJJIFFI();
                                    } else {
                                        strLJJIFFI = null;
                                    }
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(contentComponent);
                                    if (vHSharedDataComponentLIZIZ4 != null) {
                                        strLJJIIJ2 = vHSharedDataComponentLIZIZ4.LJJIIJ();
                                    } else {
                                        strLJJIIJ2 = null;
                                    }
                                    C1037960d0Z c1037960d0Z = (C1037960d0Z) contentComponent.LIZLLL;
                                    if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
                                        comment2 = commentItemViewState.getComment();
                                    }
                                    C1048920dIF.LJ(strValueOf2, strValueOf3, strValueOf, strLJJIIJZLJL, strLJJIFFI, strLJJIIJ2, comment2);
                                }
                            }
                        }
                    }
                });
            }
            LJJIIJ(strLJI, listLJIIIZ);
            List<Integer> list2 = VHSharedDataComponent.LJIILJJIL;
            if (C1039470d30.LIZIZ(LJIIJJI())) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((ArrayList) listLJIIIZ).iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    TextExtraStruct textExtraStruct2 = (TextExtraStruct) next;
                    if (textExtraStruct2.getType() == 21 && StringUtilsKt.isNonNullOrEmpty(textExtraStruct2.getSearchText())) {
                        arrayList3.add(next);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    TextExtraStruct textExtraStruct3 = (TextExtraStruct) it3.next();
                    textExtraStruct3.setClickable(false);
                    if (LJJIJL(textExtraStruct3, strLJI)) {
                        textExtraStruct3.setCustomSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f0600fd)));
                    }
                }
            }
            CommentTextView commentTextView14 = this.LJII;
            if (commentTextView14 != null) {
                CommentDependService.Companion.getClass();
                commentTextView14.setTextExtraList(listLJIIIZ, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()));
            }
            CommentTextView commentTextView15 = this.LJII;
            if (commentTextView15 != null && commentTextView15.getHasClickSpan() && (commentTextView = this.LJII) != null) {
                commentTextView.setImportantForAccessibility(1);
            }
        }
    }
}
