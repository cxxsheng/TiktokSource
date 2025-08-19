package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action;

import X.C08TW;
import X.C1032360crX;
import X.C1041110d5e;
import X.C1041120d5f;
import X.C1042140d7J;
import X.C1042320d7b;
import X.C1042830d8Q;
import X.C1043910dAA;
import X.C1044480dB5;
import X.C1044770dBY;
import X.C1045050dC0;
import X.C1045060dC1;
import X.C1045110dC6;
import X.C1045200dCF;
import X.C1045360dCV;
import X.C1045370dCW;
import X.C1045450dCe;
import X.C1045460dCf;
import X.C1045560dCp;
import X.C1045760dD9;
import X.C1045830dDG;
import X.C1045850dDI;
import X.C1046170dDo;
import X.C1046630dEY;
import X.C1047690dGG;
import X.C1048150dH0;
import X.C1052020dNF;
import X.C1056400dUJ;
import X.C471440ITz;
import X.InterfaceC1040120d43;
import X.InterfaceC1044450dB2;
import X.InterfaceC1044810dBc;
import X.InterfaceC1045600dCt;
import X.InterfaceC1045840dDH;
import X.InterfaceC1046640dEZ;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cmtmanager.CmtReplyDetailActivity;
import com.ss.android.ugc.aweme.cmtmanager.CommentManagerActivity;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class DeleteCommentEventHandler implements InterfaceC1045600dCt {
    public static String LIZLLL;
    public final CommentListRecyclerViewModel LIZ;
    public final CommentListVMData LIZIZ;
    public final String LIZJ;

    public final CommentListModuleState LIZIZ() {
        return this.LIZ.bl1();
    }

    public final void LIZJ(C1045050dC0 c1045050dC0) {
        Integer numLJ;
        Object next;
        CommentPublishTipsItem commentPublishTipsItem;
        Integer numLIZJ;
        String cid;
        if (!CommentFeatureSettingsForPublishTips.LIZ()) {
            return;
        }
        Comment comment = c1045050dC0.LIZJ;
        Iterator<T> it = LIZIZ().LIZ.iterator();
        while (true) {
            numLJ = null;
            if (it.hasNext()) {
                next = it.next();
                ICommentItem iCommentItem = (ICommentItem) next;
                if (iCommentItem instanceof CommentPublishTipsItem) {
                    Comment commentLIZ = ((CommentPublishTipsItem) iCommentItem).LIZ();
                    if (commentLIZ != null) {
                        cid = commentLIZ.getCid();
                    } else {
                        cid = null;
                    }
                    if (Intrinsics.areEqual(cid, comment.getCid())) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        if ((next instanceof CommentPublishTipsItem) && (commentPublishTipsItem = (CommentPublishTipsItem) next) != null) {
            CommentPublishTipsItem commentPublishTipsItemNl1 = this.LIZ.nl1();
            VideoCommentPageParam videoCommentPageParamLJII = this.LIZIZ.LJII();
            CommentRoot<?> commentRootLJFF = this.LIZIZ.LJFF();
            String str = c1045050dC0.LIZLLL;
            if (commentPublishTipsItemNl1 != null) {
                numLJ = commentPublishTipsItemNl1.LJ();
                numLIZJ = commentPublishTipsItemNl1.LIZJ();
            } else {
                numLIZJ = null;
            }
            C1032360crX.LIZIZ(videoCommentPageParamLJII, commentRootLJFF, comment, str, numLJ, numLIZJ);
            this.LIZ.ll1(new ALambdaS497S0200000_24(this, commentPublishTipsItem, 35));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    @Override // X.InterfaceC1045600dCt
    public final void LIZ(C08TW event) {
        ICommentItem iCommentItem;
        C1044480dB5 c1044480dB5;
        CommentReplyButtonStruct next;
        int size;
        C1044480dB5 c1044480dB52;
        CommentReplyButtonStruct next2;
        Intrinsics.checkNotNullParameter(event, "event");
        CommentReplyButtonStruct commentReplyButtonStruct = null;
        if (event instanceof C1045360dCV) {
            C1045360dCV c1045360dCV = (C1045360dCV) event;
            C1045200dCF c1045200dCF = c1045360dCV.LIZJ;
            Comment comment = c1045360dCV.LIZIZ;
            LIZLLL(comment, c1045200dCF);
            boolean z = C1044770dBY.LIZ;
            C1041110d5e c1041110d5e = InterfaceC1044450dB2.D2;
            LifecycleOwner lifecycleOwner = this.LIZIZ.LJIILLIIL;
            c1041110d5e.getClass();
            InterfaceC1044450dB2 interfaceC1044450dB2 = (InterfaceC1044450dB2) C1056400dUJ.LIZ(InterfaceC1044450dB2.class, lifecycleOwner);
            CommentViewDelegate commentViewDelegateLJI = this.LIZIZ.LJI();
            String cid = comment.getCid();
            if (C1044770dBY.LIZ) {
                if (interfaceC1044450dB2 != null) {
                    interfaceC1044450dB2.x01(cid);
                }
            } else if (commentViewDelegateLJI != null && (c1044480dB52 = commentViewDelegateLJI.f9016m) != null) {
                c1044480dB52.LJII(cid);
            }
            int i = c1045360dCV.LIZLLL;
            if (c1045200dCF == null) {
                Log.i(this.LIZJ, "commentTreeNode is null");
                this.LIZ.ll1(new ALambdaS497S0200000_24(this, comment, 36));
            } else {
                Iterator it = LIZIZ().LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        ICommentItem iCommentItem2 = (ICommentItem) next2;
                        if ((iCommentItem2 instanceof CommentReplyButtonStruct) && Intrinsics.areEqual(((CommentReplyButtonStruct) iCommentItem2).LJI(), c1045200dCF.LIZ.getCid())) {
                            break;
                        }
                    } else {
                        next2 = 0;
                        break;
                    }
                }
                if (next2 instanceof CommentReplyButtonStruct) {
                    commentReplyButtonStruct = next2;
                }
                String str = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replyButtonStruct is ");
                sb.append(commentReplyButtonStruct);
                sb.append(" commentTreeNode ");
                sb.append(c1045200dCF.LIZ);
                sb.append(" commentTreeNode replyComments ");
                sb.append(c1045200dCF.LIZIZ.size());
                Log.i(str, StringBuilderCache.release(sb));
                if (commentReplyButtonStruct != null) {
                    if (i < commentReplyButtonStruct.LJIILIIL()) {
                        commentReplyButtonStruct.LJJIFFI(commentReplyButtonStruct.LJIILIIL() - 1);
                    }
                    commentReplyButtonStruct.LJIJI(commentReplyButtonStruct.LJ() - 1);
                    commentReplyButtonStruct.LJJ(c1045200dCF.LIZ.getReplyCommentTotal() - 1);
                }
                Comment comment2 = c1045200dCF.LIZ;
                comment2.setReplyCommentTotal(comment2.getReplyCommentTotal() - 1);
                this.LIZ.ll1(new ALambdaS102S0400000_24(this, comment, commentReplyButtonStruct, c1045200dCF, 1));
            }
            if (CommentFeatureSettingsForPublishTips.LIZ()) {
                LIZJ(new C1045050dC0(this.LIZIZ.LJFF(), comment, "delete_reply"));
            }
            if (C1044770dBY.LIZ) {
                C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
                LifecycleOwner lifecycleOwner2 = this.LIZIZ.LJIILLIIL;
                c1041120d5f.getClass();
                InterfaceC1044810dBc interfaceC1044810dBc = (InterfaceC1044810dBc) C1056400dUJ.LIZ(InterfaceC1044810dBc.class, lifecycleOwner2);
                if (interfaceC1044810dBc != null) {
                    interfaceC1044810dBc.R6(comment.getCid());
                    return;
                }
                return;
            }
            CommentViewDelegate commentViewDelegateLJI2 = this.LIZIZ.LJI();
            if (commentViewDelegateLJI2 == null) {
                return;
            }
            commentViewDelegateLJI2.LJII(comment.getCid());
            return;
        }
        if (!(event instanceof C1045450dCe)) {
            if (event instanceof C1045370dCW) {
                C1045370dCW c1045370dCW = (C1045370dCW) event;
                C1045200dCF c1045200dCF2 = c1045370dCW.LIZJ;
                if (c1045200dCF2 == null) {
                    return;
                }
                LIZLLL(c1045370dCW.LIZIZ, c1045200dCF2);
                boolean z2 = C1044770dBY.LIZ;
                C1041110d5e c1041110d5e2 = InterfaceC1044450dB2.D2;
                LifecycleOwner lifecycleOwner3 = this.LIZIZ.LJIILLIIL;
                c1041110d5e2.getClass();
                InterfaceC1044450dB2 interfaceC1044450dB22 = (InterfaceC1044450dB2) C1056400dUJ.LIZ(InterfaceC1044450dB2.class, lifecycleOwner3);
                CommentViewDelegate commentViewDelegateLJI3 = this.LIZIZ.LJI();
                String cid2 = c1045370dCW.LIZIZ.getCid();
                if (C1044770dBY.LIZ) {
                    if (interfaceC1044450dB22 != null) {
                        interfaceC1044450dB22.x01(cid2);
                    }
                    C1041120d5f c1041120d5f2 = InterfaceC1044810dBc.J2;
                    LifecycleOwner lifecycleOwner4 = this.LIZIZ.LJIILLIIL;
                    c1041120d5f2.getClass();
                    InterfaceC1044810dBc interfaceC1044810dBc2 = (InterfaceC1044810dBc) C1056400dUJ.LIZ(InterfaceC1044810dBc.class, lifecycleOwner4);
                    if (interfaceC1044810dBc2 != null) {
                        interfaceC1044810dBc2.R6(c1045370dCW.LIZIZ.getCid());
                    }
                } else {
                    if (commentViewDelegateLJI3 != null && (c1044480dB5 = commentViewDelegateLJI3.f9016m) != null) {
                        c1044480dB5.LJII(cid2);
                    }
                    CommentViewDelegate commentViewDelegateLJI4 = this.LIZIZ.LJI();
                    if (commentViewDelegateLJI4 != null) {
                        commentViewDelegateLJI4.LJII(c1045370dCW.LIZIZ.getCid());
                    }
                }
                Comment comment3 = c1045370dCW.LIZIZ;
                Ref.IntRef intRef = new Ref.IntRef();
                Iterator<ICommentItem> it2 = LIZIZ().LIZ.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(C1043910dAA.LIZIZ(it2.next()), C1042140d7J.LJ(comment3))) {
                        if (i2 >= 0) {
                            intRef.element = i2;
                            Iterator it3 = LIZIZ().LIZ.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    ICommentItem iCommentItem3 = (ICommentItem) next;
                                    if ((iCommentItem3 instanceof CommentReplyButtonStruct) && Intrinsics.areEqual(((CommentReplyButtonStruct) iCommentItem3).LJI(), c1045200dCF2.LIZ.getCid())) {
                                        break;
                                    }
                                } else {
                                    next = 0;
                                    break;
                                }
                            }
                            if (next instanceof CommentReplyButtonStruct) {
                                commentReplyButtonStruct = next;
                            }
                            Ref.IntRef intRef2 = new Ref.IntRef();
                            intRef2.element = 1;
                            if (commentReplyButtonStruct != null) {
                                size = commentReplyButtonStruct.LJ() + 1;
                            } else {
                                size = c1045200dCF2.LIZIZ.size();
                            }
                            intRef2.element = size + 1;
                            if (C1042320d7b.LIZ()) {
                                if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(LIZIZ().LIZ, intRef.element + intRef2.element))) {
                                    intRef2.element++;
                                }
                                if ((intRef.element + intRef2.element >= LIZIZ().LIZ.size() || C1045560dCp.LIZIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(LIZIZ().LIZ, intRef.element + intRef2.element))) && C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(LIZIZ().LIZ, intRef.element - 1))) {
                                    intRef.element--;
                                    intRef2.element++;
                                }
                            }
                            this.LIZ.ll1(new ALambdaS247S0300000_24(this, intRef, intRef2, 12));
                            if (CommentFeatureSettingsForPublishTips.LIZ()) {
                                LIZJ(new C1045050dC0(this.LIZIZ.LJFF(), comment3, "delete_comment"));
                            }
                        }
                    } else {
                        i2++;
                    }
                }
                if (C1044770dBY.LIZ) {
                    C1041120d5f c1041120d5f3 = InterfaceC1044810dBc.J2;
                    LifecycleOwner lifecycleOwner5 = this.LIZIZ.LJIILLIIL;
                    c1041120d5f3.getClass();
                    InterfaceC1044810dBc interfaceC1044810dBc3 = (InterfaceC1044810dBc) C1056400dUJ.LIZ(InterfaceC1044810dBc.class, lifecycleOwner5);
                    if (interfaceC1044810dBc3 == null) {
                        return;
                    }
                    interfaceC1044810dBc3.Vi0();
                    return;
                }
                CommentViewDelegate commentViewDelegateLJI5 = this.LIZIZ.LJI();
                if (commentViewDelegateLJI5 == null) {
                    return;
                }
                commentViewDelegateLJI5.LJIILIIL();
                return;
            }
            if (event instanceof C1045460dCf) {
                event.getClass();
                return;
            }
            if (event instanceof C1045760dD9) {
                this.LIZ.ll1(AFLambdaS382S0000000_24.get$arr$(30));
                return;
            }
            if (event instanceof C1045060dC1) {
                C1045060dC1 c1045060dC1 = (C1045060dC1) event;
                Iterator<ICommentItem> it4 = LIZIZ().LIZ.iterator();
                int i3 = 0;
                while (it4.hasNext()) {
                    if (it4.next().getViewType() == c1045060dC1.LIZIZ) {
                        if (i3 < 0) {
                            return;
                        }
                        if (C1042320d7b.LIZ() && (iCommentItem = (ICommentItem) CollectionsKt___CollectionsKt.getOrNull(LIZIZ().LIZ, i3 + 1)) != null && C1045560dCp.LIZ(iCommentItem)) {
                            this.LIZ.ll1(new ALambdaS38S0001000_24(i3, 7));
                        } else {
                            this.LIZ.ll1(new ALambdaS38S0001000_24(i3, 8));
                        }
                        this.LIZ.h.v6(c1045060dC1);
                        if (!C1042320d7b.LIZ() || c1045060dC1.LIZIZ != 501 || i3 <= 0 || i3 >= LIZIZ().LIZ.size() - 1) {
                            return;
                        }
                        this.LIZ.ll1(new ALambdaS38S0001000_24(i3, 9));
                        return;
                    }
                    i3++;
                }
                return;
            }
            if (event instanceof C471440ITz) {
                this.LIZ.ll1(new ALambdaS497S0200000_24(this, (C471440ITz) event, 37));
                return;
            }
            if (event instanceof C1045110dC6) {
                C1045110dC6 c1045110dC6 = (C1045110dC6) event;
                CommentGuideInfo commentGuideInfo = c1045110dC6.LIZJ;
                Comment comment4 = c1045110dC6.LIZIZ;
                CommentListVMData commentListVMData = this.LIZIZ;
                commentListVMData.LJIL = commentGuideInfo;
                C1046630dEY c1046630dEY = commentListVMData.LJIIL;
                if (c1046630dEY == null) {
                    return;
                }
                C1045830dDG c1045830dDG = new C1045830dDG(commentGuideInfo, comment4, LIZIZ().LIZ);
                InterfaceC1046640dEZ<InterfaceC1045840dDH> interfaceC1046640dEZ = c1046630dEY.c.get(0);
                if (interfaceC1046640dEZ == null || !interfaceC1046640dEZ.LIZ(c1045830dDG, c1046630dEY.h)) {
                    return;
                }
                interfaceC1046640dEZ.LJ();
                return;
            }
            if (!(event instanceof C1045050dC0)) {
                return;
            }
            LIZJ((C1045050dC0) event);
            return;
        }
        event.getClass();
        LIZLLL(null, null);
        throw null;
    }

    public DeleteCommentEventHandler(CommentListRecyclerViewModel commentListViewModel, CommentListVMData commentListVMData) {
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        Intrinsics.checkNotNullParameter(commentListVMData, "commentListVMData");
        this.LIZ = commentListViewModel;
        this.LIZIZ = commentListVMData;
        this.LIZJ = "RF_DeleteCommentByIDAction";
    }

    public final void LIZLLL(Comment comment, C1045200dCF c1045200dCF) {
        Long lValueOf;
        Object next;
        int replyCommentTotal;
        C1046170dDo c1046170dDo;
        MutableLiveData<Long> mutableLiveData;
        FragmentActivity fragmentActivity;
        String replyId;
        MutableLiveData<Long> mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3;
        Long value;
        Object next2;
        CommentReplyButtonStruct commentReplyButtonStruct;
        List<Comment> list;
        int size;
        Comment comment2;
        String cid = comment.getCid();
        if (cid == null) {
            return;
        }
        CommentListRecyclerViewModel commentListRecyclerViewModel = this.LIZ;
        commentListRecyclerViewModel.getClass();
        Iterator<T> it = commentListRecyclerViewModel.bl1().LIZ.iterator();
        while (true) {
            lValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), cid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ICommentItem iCommentItem = (ICommentItem) next;
        int i = 1;
        if (iCommentItem != null && (iCommentItem instanceof InterfaceC1040120d43) && (comment2 = ((InterfaceC1040120d43) iCommentItem).getComment()) != null) {
            replyCommentTotal = ((int) comment2.getReplyCommentTotal()) + 1;
        } else {
            replyCommentTotal = 0;
        }
        long j = replyCommentTotal;
        if (j <= 0) {
            return;
        }
        CommentListVMData commentListVMData = this.LIZIZ;
        Fragment fragment = commentListVMData.LJJI;
        if (fragment == null) {
            C1047690dGG c1047690dGG = commentListVMData.LJIIZILJ;
            if (c1047690dGG != null) {
                fragment = c1047690dGG.e;
            } else {
                fragment = null;
            }
        }
        if ((fragment instanceof CommentListFragment) && !Intrinsics.areEqual(LIZLLL, cid)) {
            C1048150dH0.LJII(this.LIZIZ.LJFF(), -j);
            LIZLLL = cid;
        }
        if (!(this.LIZIZ.LJ() instanceof CmtReplyDetailActivity) && !(this.LIZIZ.LJ() instanceof CommentManagerActivity)) {
            if (fragment instanceof ReplyTreeListFragment) {
                Context context = fragment.getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(fragmentActivity);
                if (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) {
                    if (comment.getCommentType() == 306) {
                        replyId = comment.getReplyToReplyId();
                    } else {
                        replyId = comment.getReplyId();
                    }
                    if (replyId == null) {
                        return;
                    }
                    if (comment.getCommentType() != 306) {
                        CommentListRecyclerViewModel commentListRecyclerViewModel2 = this.LIZ;
                        commentListRecyclerViewModel2.getClass();
                        Iterator<T> it2 = commentListRecyclerViewModel2.bl1().LIZ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                ICommentItem iCommentItem2 = (ICommentItem) next2;
                                if ((iCommentItem2 instanceof CommentReplyButtonStruct) && Intrinsics.areEqual(((CommentReplyButtonStruct) iCommentItem2).LJI(), replyId)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        if (next2 instanceof CommentReplyButtonStruct) {
                            commentReplyButtonStruct = (CommentReplyButtonStruct) next2;
                        } else {
                            commentReplyButtonStruct = null;
                        }
                        if (c1045200dCF != null) {
                            list = c1045200dCF.LIZIZ;
                        } else {
                            list = null;
                        }
                        if (commentReplyButtonStruct != null) {
                            size = commentReplyButtonStruct.LJ();
                        } else if (list != null) {
                            size = list.size();
                        }
                        i = 1 + size;
                    }
                    C1045850dDI c1045850dDI = (C1045850dDI) this.LIZIZ.LJJII.getValue();
                    if (c1045850dDI != null && (mutableLiveData2 = c1045850dDI.n) != null) {
                        C1045850dDI c1045850dDI2 = (C1045850dDI) this.LIZIZ.LJJII.getValue();
                        if (c1045850dDI2 != null && (mutableLiveData3 = c1045850dDI2.n) != null && (value = mutableLiveData3.getValue()) != null) {
                            lValueOf = Long.valueOf(value.longValue() - i);
                        }
                        mutableLiveData2.setValue(lValueOf);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        long jLJFF = C1052020dNF.LJFF(this.LIZIZ.LJFF());
        if (!Intrinsics.areEqual(LIZLLL, cid) && jLJFF >= 0) {
            long j2 = jLJFF - j;
            if (j2 > 0) {
                C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
                C1048150dH0.LJFF(this.LIZIZ.LJFF(), Long.valueOf(j2));
            }
            CmtModel cmtModel = (CmtModel) this.LIZIZ.LJJIFFI.getValue();
            if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (mutableLiveData = c1046170dDo.LJIIJ) != null) {
                mutableLiveData.setValue(Long.valueOf(-j));
            }
            LIZLLL = cid;
        }
    }
}
