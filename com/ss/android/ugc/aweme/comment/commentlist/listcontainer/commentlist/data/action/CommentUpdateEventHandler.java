package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action;

import X.AbstractC1045160dCB;
import X.C08TW;
import X.C1037030cz4;
import X.C1041110d5e;
import X.C1043750d9u;
import X.C1044480dB5;
import X.C1044500dB7;
import X.C1044510dB8;
import X.C1044520dB9;
import X.C1044530dBA;
import X.C1044540dBB;
import X.C1044560dBD;
import X.C1044570dBE;
import X.C1044770dBY;
import X.C1052020dNF;
import X.C471410ITw;
import X.InterfaceC1040120d43;
import X.InterfaceC1044450dB2;
import X.InterfaceC1045600dCt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.CreateAwemeConfig;
import com.ss.android.ugc.aweme.comment.param.PublishGuideType;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentUpdateEventHandler implements InterfaceC1045600dCt {
    public final CommentListRecyclerViewModel LIZ;
    public final CommentListVMData LIZIZ;
    public final String LIZJ;

    public final CommentListModuleState LIZIZ() {
        return this.LIZ.bl1();
    }

    @Override // X.InterfaceC1045600dCt
    public final void LIZ(C08TW event) {
        String fakeId;
        String cid;
        CommentItemViewState commentItemViewState;
        CreateAwemeConfig createAwemeConfig;
        String fakeId2;
        String fakeId3;
        String cid2;
        String fakeId4;
        C1044480dB5 c1044480dB5;
        String fakeId5;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1044510dB8) {
            C1044510dB8 c1044510dB8 = (C1044510dB8) event;
            Comment comment = c1044510dB8.LIZIZ;
            List<ICommentItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            int i = 0;
            for (ICommentItem iCommentItem : mutableList) {
                if (iCommentItem instanceof InterfaceC1040120d43) {
                    Comment comment2 = ((InterfaceC1040120d43) iCommentItem).getComment();
                    if (comment2 != null) {
                        fakeId5 = comment2.getFakeId();
                    } else {
                        fakeId5 = null;
                    }
                    if (Intrinsics.areEqual(fakeId5, comment.getFakeId())) {
                        if (i >= 0) {
                            String str = this.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("handleUpdateComment cid:");
                            sb.append(c1044510dB8.LIZIZ.getCid());
                            sb.append(" fakeId:");
                            sb.append(c1044510dB8.LIZIZ.getFakeId());
                            ALog.d(str, StringBuilderCache.release(sb));
                            LIZJ(comment, i, mutableList, c1044510dB8.LIZJ, false);
                            AbstractC1045160dCB abstractC1045160dCB = this.LIZ.h;
                            abstractC1045160dCB.getClass();
                            abstractC1045160dCB.LIZJ(c1044510dB8);
                            return;
                        }
                        return;
                    }
                }
                i++;
            }
            return;
        }
        if (event instanceof C1044520dB9) {
            C1044520dB9 c1044520dB9 = (C1044520dB9) event;
            Comment comment3 = c1044520dB9.LIZIZ.comment;
            if (comment3 == null) {
                return;
            }
            List<ICommentItem> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            int i2 = 0;
            for (ICommentItem iCommentItem2 : mutableList2) {
                if (iCommentItem2 instanceof InterfaceC1040120d43) {
                    Comment comment4 = ((InterfaceC1040120d43) iCommentItem2).getComment();
                    if (comment4 != null) {
                        fakeId3 = comment4.getFakeId();
                    } else {
                        fakeId3 = null;
                    }
                    if (Intrinsics.areEqual(fakeId3, comment3.getFakeId())) {
                        if (i2 < 0) {
                            return;
                        }
                        String str2 = this.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handlePublishSuccessComment cid:");
                        Comment comment5 = c1044520dB9.LIZIZ.comment;
                        if (comment5 != null) {
                            cid2 = comment5.getCid();
                        } else {
                            cid2 = null;
                        }
                        sb2.append(cid2);
                        sb2.append(" fakeId:");
                        Comment comment6 = c1044520dB9.LIZIZ.comment;
                        if (comment6 != null) {
                            fakeId4 = comment6.getFakeId();
                        } else {
                            fakeId4 = null;
                        }
                        sb2.append(fakeId4);
                        ALog.d(str2, StringBuilderCache.release(sb2));
                        LIZJ(comment3, i2, mutableList2, c1044520dB9.LIZJ, true);
                        if (C1044770dBY.LIZ) {
                            C1041110d5e c1041110d5e = InterfaceC1044450dB2.D2;
                            LifecycleOwner lifecycleOwner = this.LIZIZ.LJIILLIIL;
                            c1041110d5e.getClass();
                            InterfaceC1044450dB2 interfaceC1044450dB2LIZ = C1041110d5e.LIZ(lifecycleOwner);
                            if (interfaceC1044450dB2LIZ != null) {
                                interfaceC1044450dB2LIZ.Ah0(i2, comment3, c1044520dB9.LIZIZ);
                            }
                        } else {
                            CommentViewDelegate commentViewDelegateLJI = this.LIZIZ.LJI();
                            if (commentViewDelegateLJI != null && (c1044480dB5 = commentViewDelegateLJI.f9016m) != null) {
                                CommentResponse response = c1044520dB9.LIZIZ;
                                Intrinsics.checkNotNullParameter(response, "response");
                                if (!C1044500dB7.LIZ(response, comment3)) {
                                    if (!c1044480dB5.LIZJ() && response.LJJLJ() != null && c1044480dB5.LIZ(comment3)) {
                                        if (Intrinsics.areEqual(comment3.getReplyToReplyId(), "0") && Intrinsics.areEqual(comment3.getReplyId(), "0")) {
                                            c1044480dB5.LIZIZ(i2, response.LJJLJ(), "post_comment", comment3);
                                        } else {
                                            c1044480dB5.LIZIZ(i2, response.LJJLJ(), "reply_comment", comment3);
                                        }
                                        CommentIntentionStruct commentIntentionStruct = c1044480dB5.LIZLLL;
                                        if (commentIntentionStruct != null) {
                                            commentIntentionStruct.setStatus(1);
                                            CommentIntentionStruct commentIntentionStruct2 = c1044480dB5.LIZLLL;
                                            if (commentIntentionStruct2 != null) {
                                                commentIntentionStruct2.setCid(comment3.getCid());
                                            }
                                            CommentIntentionStruct commentIntentionStruct3 = c1044480dB5.LIZLLL;
                                            if (commentIntentionStruct3 != null) {
                                                commentIntentionStruct3.setReplayCid(comment3.getReplyId());
                                            }
                                        }
                                    }
                                    if (Intrinsics.areEqual(comment3.getImageChallengeEnterMethod(), "cmt_popuplink")) {
                                        c1044480dB5.LIZIZ.JI(502);
                                        c1044480dB5.LJFF("post_pic_cmt", comment3.getCid());
                                        c1044480dB5.LIZLLL = null;
                                    }
                                }
                            }
                        }
                        if (Intrinsics.areEqual(comment3.getImageChallengeEnterMethod(), "pic_challenge_icon")) {
                            CommentListVMData commentListVMData = this.LIZIZ;
                            C1044770dBY.LJIIJ(commentListVMData.LJIILLIIL, commentListVMData.LJI(), 503);
                        }
                        AbstractC1045160dCB abstractC1045160dCB2 = this.LIZ.h;
                        abstractC1045160dCB2.getClass();
                        abstractC1045160dCB2.LIZJ(c1044520dB9);
                        return;
                    }
                }
                i2++;
            }
            return;
        }
        if (event instanceof C471410ITw) {
            event.getClass();
            for (ICommentItem iCommentItem3 : CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ)) {
                if (iCommentItem3 instanceof InterfaceC1040120d43) {
                    Comment comment7 = ((InterfaceC1040120d43) iCommentItem3).getComment();
                    if (comment7 != null) {
                        comment7.getFakeId();
                        throw null;
                    }
                    throw null;
                }
            }
            return;
        }
        if (event instanceof C1044560dBD) {
            Comment comment8 = ((C1044560dBD) event).LIZIZ;
            List<ICommentItem> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            int i3 = 0;
            for (ICommentItem iCommentItem4 : mutableList3) {
                if (iCommentItem4 instanceof InterfaceC1040120d43) {
                    Comment comment9 = ((InterfaceC1040120d43) iCommentItem4).getComment();
                    if (comment9 != null) {
                        fakeId2 = comment9.getFakeId();
                    } else {
                        fakeId2 = null;
                    }
                    if (Intrinsics.areEqual(fakeId2, comment8.getFakeId())) {
                        if (i3 < 0) {
                            return;
                        }
                        mutableList3.set(i3, new CommentItemViewState(comment8));
                        this.LIZ.ll1(new ALambdaS126S0101000_24(mutableList3, (List<ICommentItem>) i3, 7));
                        AbstractC1045160dCB abstractC1045160dCB3 = this.LIZ.h;
                        C1044510dB8 c1044510dB82 = new C1044510dB8(comment8);
                        abstractC1045160dCB3.getClass();
                        abstractC1045160dCB3.LIZJ(c1044510dB82);
                        return;
                    }
                }
                i3++;
            }
            return;
        }
        if (event instanceof C1044540dBB) {
            C1044540dBB c1044540dBB = (C1044540dBB) event;
            List<ICommentItem> mutableList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            int i4 = 0;
            for (ICommentItem iCommentItem5 : mutableList4) {
                if (iCommentItem5 instanceof InterfaceC1040120d43) {
                    Comment comment10 = ((InterfaceC1040120d43) iCommentItem5).getComment();
                    if (comment10 != null) {
                        cid = comment10.getCid();
                    } else {
                        cid = null;
                    }
                    if (Intrinsics.areEqual(cid, c1044540dBB.LIZIZ.LIZIZ())) {
                        if (i4 < 0) {
                            return;
                        }
                        Object orNull = CollectionsKt___CollectionsKt.getOrNull(mutableList4, i4);
                        if ((orNull instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) orNull) != null) {
                            Comment comment11 = commentItemViewState.getComment();
                            CreateAwemeConfig createAwemeConfigLIZJ = c1044540dBB.LIZIZ.LIZJ();
                            if (createAwemeConfigLIZJ != null && comment11 != null && (createAwemeConfig = comment11.getCreateAwemeConfig()) != null) {
                                createAwemeConfig.setText(createAwemeConfigLIZJ.getText());
                                createAwemeConfig.setContent(createAwemeConfigLIZJ.getContent());
                                createAwemeConfig.setTextExtra(createAwemeConfigLIZJ.getTextExtra());
                                createAwemeConfig.setTextPrefixEnd(createAwemeConfigLIZJ.getTextPrefixEnd());
                                createAwemeConfig.setTitle(createAwemeConfigLIZJ.getTitle());
                            }
                            commentItemViewState.LJJIZ(true);
                            commentItemViewState.LJJJIL(c1044540dBB.LIZIZ.LIZLLL());
                            C1044530dBA c1044530dBA = PublishGuideType.Companion;
                            String strValueOf = String.valueOf(c1044540dBB.LIZIZ.LJ());
                            c1044530dBA.getClass();
                            commentItemViewState.LJJJJ(C1044530dBA.LIZ(strValueOf));
                        }
                        this.LIZ.ll1(new ALambdaS126S0101000_24(mutableList4, (List<ICommentItem>) i4, 6));
                        return;
                    }
                }
                i4++;
            }
            return;
        }
        if (!(event instanceof C1044570dBE)) {
            return;
        }
        C1044570dBE c1044570dBE = (C1044570dBE) event;
        String str3 = this.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleUpdateVideoComment cid:");
        sb3.append(c1044570dBE.LIZIZ.getCid());
        sb3.append(" fakeId:");
        sb3.append(c1044570dBE.LIZIZ.getFakeId());
        ALog.d(str3, StringBuilderCache.release(sb3));
        Comment comment12 = c1044570dBE.LIZIZ;
        List<ICommentItem> mutableList5 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
        int i5 = 0;
        for (ICommentItem iCommentItem6 : mutableList5) {
            if (iCommentItem6 instanceof InterfaceC1040120d43) {
                Comment comment13 = ((InterfaceC1040120d43) iCommentItem6).getComment();
                if (comment13 != null) {
                    fakeId = comment13.getFakeId();
                } else {
                    fakeId = null;
                }
                if (Intrinsics.areEqual(fakeId, comment12.getFakeId())) {
                    if (i5 < 0) {
                        return;
                    }
                    mutableList5.set(i5, new CommentItemViewState(comment12));
                    this.LIZ.ll1(new ALambdaS126S0101000_24(mutableList5, (List<ICommentItem>) i5, 8));
                    AbstractC1045160dCB abstractC1045160dCB4 = this.LIZ.h;
                    C1044510dB8 c1044510dB83 = new C1044510dB8(c1044570dBE.LIZIZ);
                    abstractC1045160dCB4.getClass();
                    abstractC1045160dCB4.LIZJ(c1044510dB83);
                    return;
                }
            }
            i5++;
        }
    }

    public CommentUpdateEventHandler(CommentListRecyclerViewModel commentListViewModel, CommentListVMData commentListVMData) {
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        Intrinsics.checkNotNullParameter(commentListVMData, "commentListVMData");
        this.LIZ = commentListViewModel;
        this.LIZIZ = commentListVMData;
        this.LIZJ = "RF_CommentUpdateEventHandler";
    }

    public final void LIZJ(final Comment comment, final int i, final List<ICommentItem> list, boolean z, final boolean z2) {
        CommentRoot<?> value;
        String uid;
        User user;
        MutableLiveData<CommentRoot<?>> mutableLiveData;
        C1043750d9u c1043750d9u = this.LIZIZ.LJIILL;
        String authorUid = null;
        if (c1043750d9u != null && (mutableLiveData = c1043750d9u.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        CommentItemViewState commentItemViewState = new CommentItemViewState(comment);
        boolean z3 = true;
        commentItemViewState.LJJIL(true);
        list.set(i, commentItemViewState);
        Comment comment2 = commentItemViewState.getComment();
        if (comment2 != null && (user = comment2.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(value);
        if (awemeLIZIZ != null) {
            authorUid = awemeLIZIZ.getAuthorUid();
        }
        if (Intrinsics.areEqual(uid, authorUid) || !z) {
            z3 = false;
        }
        commentItemViewState.LJJIJIIJIL(z3);
        this.LIZ.ll1(new Function1<CommentListModuleState, CommentListModuleState>() { // from class: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.CommentUpdateEventHandler$handleUpdateAndPublishComment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CommentListModuleState invoke(CommentListModuleState commentListModuleState) {
                List<CommentImageStruct> imageList;
                CommentListModuleState updateViewState = commentListModuleState;
                Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
                List list2 = CollectionsKt___CollectionsKt.toList(list);
                updateViewState.getClass();
                CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(list2);
                boolean z4 = z2;
                Comment comment3 = comment;
                int i2 = i;
                commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.CHANGED);
                if (z4 && C1037030cz4.LIZ() && (imageList = comment3.getImageList()) != null && imageList.size() > 1) {
                    commentListModuleStateLIZ.LJ = CmtVhUiUpdateEvent.MULTI_PUBLISH_SUCCESS;
                }
                commentListModuleStateLIZ.LIZJ = i2;
                commentListModuleStateLIZ.LIZLLL = 1;
                return commentListModuleStateLIZ;
            }
        });
    }
}
