package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist;

import X.C1037100czB;
import X.C1037980d0b;
import X.C1041120d5f;
import X.C1041290d5w;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044620dBJ;
import X.C1044640dBL;
import X.C1044670dBO;
import X.C1044770dBY;
import X.C1046460dEH;
import X.C1047100dFJ;
import X.C1048340dHJ;
import X.C1052020dNF;
import X.C1054680dRX;
import X.C1054690dRY;
import X.C1062810dee;
import X.C1364110lUc;
import X.C1748690vUu;
import X.C501470Jeo;
import X.C508420Jq1;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044680dBP;
import X.InterfaceC1044810dBc;
import X.InterfaceC1051350dMA;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentLabel;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.ReplyRequestType;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.experiment.CommentReplyAnimationConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentListReplyDataFetchHelper {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final LifecycleOwner LIZJ;
    public final C1043750d9u LIZLLL;
    public CommentRoot<?> LJ;
    public VideoCommentPageParam LJFF;
    public final CommentListReplyDataFetchHelper$commentReplyListView$1 LJI;
    public CommentReplyListPresenter LJII;

    public final VideoCommentPageParam LIZIZ() {
        VideoCommentPageParam videoCommentPageParam = this.LJFF;
        if (videoCommentPageParam == null) {
            return this.LIZLLL.b.getValue();
        }
        return videoCommentPageParam;
    }

    public final InterfaceC1044810dBc LIZLLL() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.LIZ;
        }
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(lifecycleOwner);
    }

    public final InterfaceC1043310d9C LIZJ() {
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            LifecycleOwner lifecycleOwner = this.LIZIZ;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.LIZ;
            }
            c1043210d92.getClass();
            return C1043210d92.LIZIZ(lifecycleOwner);
        }
        CommentViewDelegate commentViewDelegate = this.LIZLLL.F;
        if (commentViewDelegate != null) {
            return commentViewDelegate.d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CommentReplyListPresenter LIZ() {
        String groupId;
        Integer numValueOf;
        String insertCids;
        String secUid;
        User userLIZIZ;
        User userLIZIZ2;
        String eventType;
        CommentReplyListPresenter commentReplyListPresenter = this.LJII;
        if (commentReplyListPresenter == null) {
            VideoCommentPageParam videoCommentPageParamLIZIZ = LIZIZ();
            Aweme awemeLIZIZ = null;
            if (videoCommentPageParamLIZIZ != null) {
                groupId = videoCommentPageParamLIZIZ.getGroupId();
            } else {
                groupId = null;
            }
            String str = "";
            if (groupId == null) {
                groupId = "";
            }
            VideoCommentPageParam videoCommentPageParamLIZIZ2 = LIZIZ();
            if (videoCommentPageParamLIZIZ2 != null && (eventType = videoCommentPageParamLIZIZ2.getEventType()) != null) {
                str = eventType;
            }
            commentReplyListPresenter = new CommentReplyListPresenter(groupId, str);
            CommentRoot<?> commentRoot = this.LJ;
            if (commentRoot != null && (userLIZIZ2 = commentRoot.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(userLIZIZ2.getFollowerCount());
            } else {
                numValueOf = null;
            }
            commentReplyListPresenter.j = numValueOf;
            commentReplyListPresenter.k = Integer.valueOf(C1047100dFJ.LIZLLL(this.LJ) ? 1 : 0);
            InterfaceC1043310d9C interfaceC1043310d9CLIZJ = LIZJ();
            if (interfaceC1043310d9CLIZJ != null) {
                commentReplyListPresenter.d = interfaceC1043310d9CLIZJ;
                CommentFetchModel commentFetchModel = (CommentFetchModel) commentReplyListPresenter.getModel();
                if (commentFetchModel != null) {
                    commentFetchModel.f = interfaceC1043310d9CLIZJ;
                }
            }
            commentReplyListPresenter.f = this.LJ;
            VideoCommentPageParam videoCommentPageParamLIZIZ3 = LIZIZ();
            if (videoCommentPageParamLIZIZ3 != null) {
                insertCids = videoCommentPageParamLIZIZ3.getInsertCids();
            } else {
                insertCids = null;
            }
            commentReplyListPresenter.e = insertCids;
            CommentRoot<?> commentRoot2 = this.LJ;
            if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
                secUid = userLIZIZ.getSecUid();
            } else {
                secUid = null;
            }
            commentReplyListPresenter.h = secUid;
            CommentListReplyDataFetchHelper$commentReplyListView$1 commentReplyListView = this.LJI;
            Intrinsics.checkNotNullParameter(commentReplyListView, "commentReplyListView");
            commentReplyListPresenter.a = commentReplyListView;
            commentReplyListPresenter.l = C1047100dFJ.LJII(this.LJ);
            CommentRoot<?> commentRoot3 = this.LJ;
            if (commentRoot3 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3);
            }
            commentReplyListPresenter.i = C1046460dEH.LIZ(awemeLIZIZ);
            this.LJII = commentReplyListPresenter;
        }
        return commentReplyListPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListReplyDataFetchHelper$commentReplyListView$1] */
    public CommentListReplyDataFetchHelper(FragmentActivity activity, Fragment fragment) {
        FragmentActivity fragmentActivity;
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        if (fragment != 0) {
            fragmentActivity = fragment;
        } else {
            fragmentActivity = activity;
        }
        this.LIZJ = fragmentActivity;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.LIZLLL = c1043750d9uLIZIZ;
        c1043750d9uLIZIZ.a.observe(fragmentActivity, new C508420Jq1(new ALambdaS908S0100000_24(this, 176)));
        c1043750d9uLIZIZ.b.observe(fragmentActivity, new C508420Jq1(new ALambdaS908S0100000_24(this, 177)));
        c1043750d9uLIZIZ.k.observe(fragmentActivity, new C508420Jq1(new ALambdaS908S0100000_24(this, 178)));
        c1043750d9uLIZIZ.f2845m.observe(fragmentActivity, new C508420Jq1(new ALambdaS908S0100000_24(this, 179)));
        c1043750d9uLIZIZ.l.observe(fragmentActivity, new C508420Jq1(new ALambdaS908S0100000_24(this, 180)));
        c1043750d9uLIZIZ.n.observe(fragmentActivity, new C508420Jq1(new ALambdaS908S0100000_24(this, 181)));
        this.LJI = new InterfaceC1044680dBP() { // from class: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListReplyDataFetchHelper$commentReplyListView$1
            @Override // X.InterfaceC1044680dBP
            public final void LIZ(String str, List<ICommentItem> list, boolean z) {
                String strLJI;
                Comment commentLJFF;
                boolean z2;
                String groupId;
                Comment commentLJFF2;
                Comment commentLJFF3;
                String enterFrom;
                RecyclerView.ItemAnimator itemAnimator;
                final C1364110lUc c1364110lUc;
                long jLongValue;
                InterfaceC1051350dMA commentTrackNode = null;
                if (C1748690vUu.LIZIZ(list) && CommentReplyAnimationConfig.LIZ()) {
                    boolean z3 = C1044770dBY.LIZ;
                    RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(this.LIZ.LIZLLL(), this.LIZ.LIZLLL.F);
                    if (recyclerViewLJFF != null) {
                        itemAnimator = recyclerViewLJFF.getItemAnimator();
                    } else {
                        itemAnimator = null;
                    }
                    if ((itemAnimator instanceof C1364110lUc) && (c1364110lUc = (C1364110lUc) itemAnimator) != null) {
                        Lazy lazy = CommentReplyAnimationConfig.LIZIZ;
                        Long lLIZJ = ((C1044640dBL) lazy.getValue()).LIZJ();
                        long jLongValue2 = 0;
                        if (lLIZJ != null) {
                            jLongValue = lLIZJ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long lLIZ = ((C1044640dBL) lazy.getValue()).LIZ();
                        if (lLIZ != null) {
                            jLongValue2 = lLIZ.longValue();
                        }
                        C1044670dBO c1044670dBO = new C1044670dBO();
                        c1044670dBO.LIZ = jLongValue2;
                        c1044670dBO.LIZIZ = jLongValue;
                        c1364110lUc.LJIIJJI = c1044670dBO;
                        TimonTransmit.android_view_View_postDelayed(recyclerViewLJFF, new Runnable() { // from class: X.0dBM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1364110lUc.LJIIJJI = null;
                            }
                        }, jLongValue + 30);
                    }
                }
                boolean z4 = C1044770dBY.LIZ;
                CommentListReplyDataFetchHelper commentListReplyDataFetchHelper = this.LIZ;
                commentListReplyDataFetchHelper.getClass();
                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                LifecycleOwner lifecycleOwner = commentListReplyDataFetchHelper.LIZIZ;
                if (lifecycleOwner == null) {
                    lifecycleOwner = commentListReplyDataFetchHelper.LIZ;
                }
                c1043210d92.getClass();
                CommentReplyButtonStruct commentReplyButtonStructLJII = C1044770dBY.LJII(C1043210d92.LIZ(lifecycleOwner), this.LIZ.LIZLLL.F, str, list);
                String str2 = "";
                if (commentReplyButtonStructLJII == null) {
                    strLJI = "";
                } else {
                    strLJI = commentReplyButtonStructLJII.LJI();
                }
                if (commentReplyButtonStructLJII != null) {
                    commentLJFF = commentReplyButtonStructLJII.LJFF();
                } else {
                    commentLJFF = null;
                }
                CommentLabel commentLabelLIZ = C1037100czB.LIZ(commentLJFF);
                if (commentLabelLIZ != null && commentLabelLIZ.getType() == 21) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!TextUtils.isEmpty(strLJI)) {
                    VideoCommentPageParam videoCommentPageParamLIZIZ = this.LIZ.LIZIZ();
                    if (videoCommentPageParamLIZIZ != null && (enterFrom = videoCommentPageParamLIZIZ.getEnterFrom()) != null) {
                        str2 = enterFrom;
                    }
                    VideoCommentPageParam videoCommentPageParamLIZIZ2 = this.LIZ.LIZIZ();
                    if (videoCommentPageParamLIZIZ2 != null) {
                        groupId = videoCommentPageParamLIZIZ2.getGroupId();
                    } else {
                        groupId = null;
                    }
                    if (commentReplyButtonStructLJII != null) {
                        commentLJFF2 = commentReplyButtonStructLJII.LJFF();
                    } else {
                        commentLJFF2 = null;
                    }
                    Integer numValueOf = Integer.valueOf(C1044620dBJ.LJ(commentLJFF2));
                    if (commentReplyButtonStructLJII != null) {
                        commentLJFF3 = commentReplyButtonStructLJII.LJFF();
                    } else {
                        commentLJFF3 = null;
                    }
                    boolean zLJJIJIL = C1044620dBJ.LJJIJIL(commentLJFF3);
                    VideoCommentPageParam videoCommentPageParamLIZIZ3 = this.LIZ.LIZIZ();
                    if (videoCommentPageParamLIZIZ3 != null) {
                        commentTrackNode = videoCommentPageParamLIZIZ3.getCommentTrackNode();
                    }
                    C1062810dee.LJ(str2, groupId, strLJI, z, z2, numValueOf, zLJJIJIL ? 1 : 0, commentTrackNode);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
            @Override // X.InterfaceC1044680dBP
            public final void LIZIZ(String str, final Comment comment, List<ICommentItem> list, final boolean z, Integer num) {
                final String strLJI;
                Comment commentLJFF;
                Comment commentLJFF2;
                final boolean z2;
                CommentReplyButtonStruct commentReplyButtonStruct;
                final String strYk1;
                final Boolean boolValueOf;
                final ReplyRequestType replyRequestTypeLJIIIIZZ;
                T tValueOf;
                int size;
                RecyclerView.ItemAnimator itemAnimator;
                final C1364110lUc c1364110lUc;
                long jLongValue;
                long jLongValue2;
                final Integer numValueOf = num;
                long jLIZLLL = 0;
                if (C1748690vUu.LIZIZ(list) && CommentReplyAnimationConfig.LIZ()) {
                    boolean z3 = C1044770dBY.LIZ;
                    RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(this.LIZ.LIZLLL(), this.LIZ.LIZLLL.F);
                    if (recyclerViewLJFF != null) {
                        itemAnimator = recyclerViewLJFF.getItemAnimator();
                    } else {
                        itemAnimator = null;
                    }
                    if ((itemAnimator instanceof C1364110lUc) && (c1364110lUc = (C1364110lUc) itemAnimator) != null) {
                        Lazy lazy = CommentReplyAnimationConfig.LIZIZ;
                        Long lLIZIZ = ((C1044640dBL) lazy.getValue()).LIZIZ();
                        if (lLIZIZ != null) {
                            jLongValue = lLIZIZ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long lLIZ = ((C1044640dBL) lazy.getValue()).LIZ();
                        if (lLIZ != null) {
                            jLongValue2 = lLIZ.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        C1044670dBO c1044670dBO = new C1044670dBO();
                        c1044670dBO.LIZ = jLongValue2;
                        c1044670dBO.LIZIZ = jLongValue;
                        c1364110lUc.LJIIJJI = c1044670dBO;
                        TimonTransmit.android_view_View_postDelayed(recyclerViewLJFF, new Runnable() { // from class: X.0dBN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1364110lUc.LJIIJJI = null;
                            }
                        }, jLongValue + 30);
                    }
                }
                boolean z4 = C1044770dBY.LIZ;
                CommentListReplyDataFetchHelper commentListReplyDataFetchHelper = this.LIZ;
                commentListReplyDataFetchHelper.getClass();
                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                LifecycleOwner lifecycleOwner = commentListReplyDataFetchHelper.LIZIZ;
                if (lifecycleOwner == null) {
                    lifecycleOwner = commentListReplyDataFetchHelper.LIZ;
                }
                c1043210d92.getClass();
                final CommentReplyButtonStruct commentReplyButtonStructLJII = C1044770dBY.LJII(C1043210d92.LIZ(lifecycleOwner), this.LIZ.LIZLLL.F, str, list);
                if (commentReplyButtonStructLJII != null) {
                    strLJI = commentReplyButtonStructLJII.LJI();
                } else {
                    strLJI = "";
                }
                if (commentReplyButtonStructLJII != null) {
                    commentLJFF = commentReplyButtonStructLJII.LJFF();
                } else {
                    commentLJFF = null;
                }
                final Integer numLJIILIIL = C1044620dBJ.LJIILIIL(commentLJFF);
                if (commentReplyButtonStructLJII != null) {
                    commentLJFF2 = commentReplyButtonStructLJII.LJFF();
                } else {
                    commentLJFF2 = null;
                }
                CommentLabel commentLabelLIZ = C1037100czB.LIZ(commentLJFF2);
                if (commentLabelLIZ != null && commentLabelLIZ.getType() == 21) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z) {
                    if (commentReplyButtonStructLJII != null) {
                        int iLJ = commentReplyButtonStructLJII.LJ();
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        numValueOf = Integer.valueOf(iLJ - size);
                    } else {
                        numValueOf = null;
                    }
                }
                if (!TextUtils.isEmpty(strLJI)) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    if (!z) {
                        if (commentReplyButtonStructLJII != null) {
                            jLIZLLL = commentReplyButtonStructLJII.LIZLLL();
                        }
                        objectRef.element = Integer.valueOf(((int) jLIZLLL) / 10);
                        if (commentReplyButtonStructLJII != null) {
                            tValueOf = Integer.valueOf(commentReplyButtonStructLJII.LJIILIIL());
                        } else {
                            tValueOf = 0;
                        }
                        objectRef2.element = tValueOf;
                    }
                    C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                    if (c1048340dHJLIZ != null) {
                        strYk1 = c1048340dHJLIZ.Yk1();
                    } else {
                        strYk1 = null;
                    }
                    if (commentReplyButtonStructLJII != null) {
                        boolValueOf = Boolean.valueOf(commentReplyButtonStructLJII.LJIILL());
                        replyRequestTypeLJIIIIZZ = commentReplyButtonStructLJII.LJIIIIZZ();
                    } else {
                        boolValueOf = null;
                        replyRequestTypeLJIIIIZZ = null;
                    }
                    final CommentListReplyDataFetchHelper commentListReplyDataFetchHelper2 = this.LIZ;
                    commentReplyButtonStruct = commentReplyButtonStructLJII;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListReplyDataFetchHelper$commentReplyListView$1$onExpandReplyList$action$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String enterFrom;
                            String groupId;
                            Integer num2;
                            String strLJIIJJI;
                            String uid;
                            String uid2;
                            String creativeId;
                            Boolean boolValueOf2;
                            Comment commentLJFF3;
                            Comment commentLJFF4;
                            String sortTags;
                            Comment commentLJFF5;
                            String strLJI2;
                            InterfaceC1051350dMA commentTrackNode;
                            Long lValueOf;
                            Integer numValueOf2;
                            Integer numValueOf3;
                            Integer value;
                            String text;
                            Integer numValueOf4;
                            List<CommentLabel> labelList;
                            CommentLabel commentLabel;
                            List<CommentLabel> labelList2;
                            CommentLabel commentLabel2;
                            List<Comment> listFc0;
                            Comment commentLJFF6;
                            Comment commentLJFF7;
                            User user;
                            Comment commentLJFF8;
                            User user2;
                            VideoCommentPageParam videoCommentPageParamLIZIZ = commentListReplyDataFetchHelper2.LIZIZ();
                            if (videoCommentPageParamLIZIZ == null || (enterFrom = videoCommentPageParamLIZIZ.getEnterFrom()) == null) {
                                enterFrom = "";
                            }
                            VideoCommentPageParam videoCommentPageParamLIZIZ2 = commentListReplyDataFetchHelper2.LIZIZ();
                            if (videoCommentPageParamLIZIZ2 != null) {
                                groupId = videoCommentPageParamLIZIZ2.getGroupId();
                            } else {
                                groupId = null;
                            }
                            String str2 = strLJI;
                            if (C1047100dFJ.LJII(commentListReplyDataFetchHelper2.LJ)) {
                                num2 = 1;
                            } else {
                                num2 = null;
                            }
                            boolean z5 = z2;
                            CommentReplyButtonStruct commentReplyButtonStruct2 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct2 != null) {
                                strLJIIJJI = commentReplyButtonStruct2.LJIIJJI();
                            } else {
                                strLJIIJJI = null;
                            }
                            Integer num3 = numLJIILIIL;
                            CommentReplyButtonStruct commentReplyButtonStruct3 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct3 != null && (commentLJFF8 = commentReplyButtonStruct3.LJFF()) != null && (user2 = commentLJFF8.getUser()) != null) {
                                uid = user2.getUid();
                            } else {
                                uid = null;
                            }
                            String curUserId = AccountProxyService.userService().getCurUserId();
                            CommentReplyButtonStruct commentReplyButtonStruct4 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct4 != null && (commentLJFF7 = commentReplyButtonStruct4.LJFF()) != null && (user = commentLJFF7.getUser()) != null) {
                                uid2 = user.getUid();
                            } else {
                                uid2 = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(curUserId, uid2);
                            VideoCommentPageParam videoCommentPageParamLIZIZ3 = commentListReplyDataFetchHelper2.LIZIZ();
                            Integer num4 = objectRef.element;
                            Integer num5 = objectRef2.element;
                            String str3 = strYk1;
                            VideoCommentPageParam videoCommentPageParamLIZIZ4 = commentListReplyDataFetchHelper2.LIZIZ();
                            if (videoCommentPageParamLIZIZ4 != null) {
                                creativeId = videoCommentPageParamLIZIZ4.getCreativeId();
                            } else {
                                creativeId = null;
                            }
                            CommentReplyButtonStruct commentReplyButtonStruct5 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct5 != null && (commentLJFF6 = commentReplyButtonStruct5.LJFF()) != null) {
                                boolValueOf2 = Boolean.valueOf(commentLJFF6.isVisitorFirstCmt());
                            } else {
                                boolValueOf2 = null;
                            }
                            CommentReplyButtonStruct commentReplyButtonStruct6 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct6 != null) {
                                commentLJFF3 = commentReplyButtonStruct6.LJFF();
                            } else {
                                commentLJFF3 = null;
                            }
                            Integer numValueOf5 = Integer.valueOf(C1044620dBJ.LJ(commentLJFF3));
                            CommentReplyButtonStruct commentReplyButtonStruct7 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct7 != null) {
                                commentLJFF4 = commentReplyButtonStruct7.LJFF();
                            } else {
                                commentLJFF4 = null;
                            }
                            boolean zLJJIJIL = C1044620dBJ.LJJIJIL(commentLJFF4);
                            Comment comment2 = comment;
                            if (comment2 != null) {
                                sortTags = comment2.getSortTags();
                            } else {
                                sortTags = null;
                            }
                            CommentReplyButtonStruct commentReplyButtonStruct8 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct8 != null) {
                                commentLJFF5 = commentReplyButtonStruct8.LJFF();
                            } else {
                                commentLJFF5 = null;
                            }
                            String strLIZLLL = C1044620dBJ.LIZLLL(commentLJFF5);
                            CommentReplyButtonStruct commentReplyButtonStruct9 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct9 != null) {
                                strLJI2 = commentReplyButtonStruct9.LJI();
                            } else {
                                strLJI2 = null;
                            }
                            VideoCommentPageParam videoCommentPageParamLIZIZ5 = commentListReplyDataFetchHelper2.LIZIZ();
                            if (videoCommentPageParamLIZIZ5 != null) {
                                commentTrackNode = videoCommentPageParamLIZIZ5.getCommentTrackNode();
                            } else {
                                commentTrackNode = null;
                            }
                            Comment comment3 = comment;
                            if (comment3 != null) {
                                lValueOf = Long.valueOf(comment3.getReplyCommentTotal());
                            } else {
                                lValueOf = null;
                            }
                            InterfaceC1043310d9C interfaceC1043310d9CLIZJ = commentListReplyDataFetchHelper2.LIZJ();
                            if (interfaceC1043310d9CLIZJ != null && (listFc0 = interfaceC1043310d9CLIZJ.Fc0()) != null) {
                                numValueOf2 = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends Comment>) listFc0, comment));
                            } else {
                                numValueOf2 = null;
                            }
                            Integer num6 = numValueOf;
                            CommentReplyButtonStruct commentReplyButtonStruct10 = commentReplyButtonStructLJII;
                            if (commentReplyButtonStruct10 != null) {
                                numValueOf3 = Integer.valueOf((int) commentReplyButtonStruct10.LIZLLL());
                            } else {
                                numValueOf3 = null;
                            }
                            Integer numValueOf6 = Integer.valueOf(!z ? 1 : 0);
                            Integer numValueOf7 = Integer.valueOf(Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 1 : 0);
                            ReplyRequestType replyRequestType = replyRequestTypeLJIIIIZZ;
                            if (replyRequestType != null) {
                                value = replyRequestType.getValue();
                            } else {
                                value = null;
                            }
                            Comment comment4 = comment;
                            if (comment4 != null && (labelList2 = comment4.getLabelList()) != null && (commentLabel2 = (CommentLabel) CollectionsKt___CollectionsKt.getOrNull(labelList2, 0)) != null) {
                                text = commentLabel2.getText();
                            } else {
                                text = null;
                            }
                            Comment comment5 = comment;
                            if (comment5 != null && (labelList = comment5.getLabelList()) != null && (commentLabel = (CommentLabel) CollectionsKt___CollectionsKt.getOrNull(labelList, 0)) != null) {
                                numValueOf4 = Integer.valueOf(commentLabel.getType());
                            } else {
                                numValueOf4 = null;
                            }
                            C1054680dRX.LJIIIZ(new C1054690dRY(enterFrom, groupId, str2, num2, z5, strLJIIJJI, num3, uid, zAreEqual, videoCommentPageParamLIZIZ3, num4, num5, str3, null, creativeId, boolValueOf2, numValueOf5, zLJJIJIL ? 1 : 0, sortTags, strLIZLLL, strLJI2, commentTrackNode, lValueOf, numValueOf2, num6, numValueOf3, numValueOf6, numValueOf7, value, text, numValueOf4, commentListReplyDataFetchHelper2.LJ, 8192));
                            return Unit.INSTANCE;
                        }
                    };
                    if (CommentListQualityOptExp.LIZJ()) {
                        C501470Jeo.LIZ(new ALambdaS855S0100000_24(function0, 287));
                    } else {
                        function0.invoke();
                    }
                } else {
                    commentReplyButtonStruct = commentReplyButtonStructLJII;
                }
                if (commentReplyButtonStruct != null) {
                    commentReplyButtonStruct.LJIJJLI(false);
                    commentReplyButtonStruct.LJIL(null);
                }
            }
        };
    }
}
