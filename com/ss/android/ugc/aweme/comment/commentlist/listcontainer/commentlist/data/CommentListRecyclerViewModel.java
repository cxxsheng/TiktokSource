package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data;

import X.AbstractC1041430d6A;
import X.AbstractC1045160dCB;
import X.C08TW;
import X.C1037980d0b;
import X.C1041400d67;
import X.C1043750d9u;
import X.C1043910dAA;
import X.C1044720dBT;
import X.C1045120dC7;
import X.C1045130dC8;
import X.C1045200dCF;
import X.C1045740dD7;
import X.C1045760dD9;
import X.C1046630dEY;
import X.C1047690dGG;
import X.C20224513y4;
import X.C23454090v;
import X.C471440ITz;
import X.InterfaceC1040120d43;
import X.InterfaceC1043310d9C;
import X.InterfaceC1045500dCj;
import X.InterfaceC1045600dCt;
import X.InterfaceC1045610dCu;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.BuryAction$buryTypes$2;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.CommentFieldChangeEventHandler;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.CommentUpdateEventHandler;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.DeleteCommentEventHandler;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.DiggAction;
import com.ss.android.ugc.aweme.comment.helper.CommentBuryHelper;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentControlInfo;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentHintInfo;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.param.DiggStage;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.SurveyViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS639S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CommentListRecyclerViewModel extends StateViewModel<CommentListModuleState> implements InterfaceC1043310d9C {
    public final CommentListVMData g;
    public final AbstractC1045160dCB h;
    public final C1041400d67 i;
    public final List<InterfaceC1045600dCt> j;

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final void db0() {
    }

    @Override // X.InterfaceC1044930dBo
    public final CommentListVMData Fx() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final AbstractC1045160dCB Tc1() {
        return this.h;
    }

    @Override // X.InterfaceC1044930dBo
    public final AbstractC1045160dCB s50() {
        return this.h;
    }

    @Override // X.InterfaceC1044930dBo
    public final List<Comment> Fc0() {
        return this.h.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final String Mu() {
        return this.g.LJ;
    }

    @Override // X.InterfaceC1044930dBo
    public final void PW0() {
        v6(C1045740dD7.LIZIZ);
    }

    @Override // X.InterfaceC1044930dBo
    public final CommentControlInfo Rj0() {
        return this.g.LJIJJ;
    }

    @Override // X.InterfaceC1044930dBo
    public final CommentGuideInfo Rw() {
        return this.g.LJIL;
    }

    @Override // X.InterfaceC1044930dBo
    public final CommentHintInfo ZD() {
        return this.g.LJIJJLI;
    }

    @Override // X.InterfaceC1044930dBo
    public final SurveyViewModel fS() {
        return this.g.LJIIJJI;
    }

    @Override // X.InterfaceC1044930dBo
    public final C1046630dEY gI() {
        return this.g.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final List<Comment> yk1() {
        return this.g.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final void eM0() {
        AbstractC1045160dCB abstractC1045160dCB = this.h;
        C1045760dD9 event = C1045760dD9.LIZIZ;
        abstractC1045160dCB.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        abstractC1045160dCB.LIZJ(event);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final List<ICommentItem> getAdapterData() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) bl1().LIZ);
    }

    @Override // X.InterfaceC1044930dBo
    public final List<ICommentItem> im() {
        return bl1().LIZ;
    }

    @Override // X.InterfaceC1044930dBo
    public final Integer xP() {
        C1043750d9u c1043750d9u = this.g.LJIILL;
        if (c1043750d9u != null) {
            return c1043750d9u.Z;
        }
        return null;
    }

    @Override // X.InterfaceC1044930dBo
    public final List<Comment> Gz() {
        InterfaceC1040120d43 interfaceC1040120d43;
        Comment comment;
        ArrayList arrayList = new ArrayList();
        for (ICommentItem iCommentItem : bl1().LIZ) {
            if ((iCommentItem instanceof InterfaceC1040120d43) && (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem) != null && (comment = interfaceC1040120d43.getComment()) != null) {
                arrayList.add(comment);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1044930dBo
    public final boolean JY() {
        CommentListVMData commentListVMData = this.g;
        if (!commentListVMData.LIZIZ) {
            return false;
        }
        boolean z = true;
        for (CommentReplyButtonStruct commentReplyButtonStruct : commentListVMData.LIZ) {
            if (commentReplyButtonStruct.LIZIZ() == 0 || commentReplyButtonStruct.LIZIZ() == 1) {
                z = false;
            }
        }
        return z;
    }

    @Override // X.InterfaceC1044930dBo
    public final boolean ew() {
        List<ICommentItem> list = bl1().LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (ICommentItem iCommentItem : list) {
                if (iCommentItem.getViewType() == 1 || iCommentItem.getViewType() == 0 || iCommentItem.getViewType() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final CommentPublishTipsItem nl1() {
        Object next;
        Iterator<T> it = bl1().LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ICommentItem) next).getViewType() == 508) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CommentPublishTipsItem)) {
            return null;
        }
        return (CommentPublishTipsItem) next;
    }

    @Override // X.InterfaceC1044930dBo
    public final int LG0() {
        List<ICommentItem> list = bl1().LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ICommentItem iCommentItem = (ICommentItem) obj;
            if (iCommentItem.getViewType() == 501 || iCommentItem.getViewType() == 1) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((ICommentItem) it.next()).getViewType() != 501) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC1047410dFo
    public final void initAction() {
        final C1041400d67 c1041400d67 = this.i;
        ((ArrayList) c1041400d67.LIZIZ).clear();
        List<AbstractC1041430d6A> list = c1041400d67.LIZIZ;
        FragmentActivity fragmentActivityLJ = c1041400d67.LIZ.Fx().LJ();
        CommentListVMData commentListVMDataFx = c1041400d67.LIZ.Fx();
        Fragment fragment = commentListVMDataFx.LJJI;
        final Fragment fragment2 = null;
        if (fragment == null) {
            C1047690dGG c1047690dGG = commentListVMDataFx.LJIIZILJ;
            if (c1047690dGG != null) {
                fragment = c1047690dGG.e;
            } else {
                fragment = null;
            }
        }
        ((ArrayList) list).add(new DiggAction(fragment, fragmentActivityLJ, c1041400d67));
        List<AbstractC1041430d6A> list2 = c1041400d67.LIZIZ;
        final FragmentActivity fragmentActivityLJ2 = c1041400d67.LIZ.Fx().LJ();
        CommentListVMData commentListVMDataFx2 = c1041400d67.LIZ.Fx();
        Fragment fragment3 = commentListVMDataFx2.LJJI;
        if (fragment3 == null) {
            C1047690dGG c1047690dGG2 = commentListVMDataFx2.LJIIZILJ;
            if (c1047690dGG2 != null) {
                fragment2 = c1047690dGG2.e;
            }
        } else {
            fragment2 = fragment3;
        }
        ((ArrayList) list2).add(new AbstractC1041430d6A(fragment2, fragmentActivityLJ2, c1041400d67) { // from class: X.0d63
            public final Lazy LIZLLL;

            @Override // X.AbstractC1041430d6A
            public final List<Integer> LJIILIIL() {
                return (List) this.LIZLLL.getValue();
            }

            @Override // X.AbstractC1041430d6A
            public final void LJIIJJI(C1041380d65 event) throws JSONException {
                CommentViewDelegate commentViewDelegate;
                C1044480dB5 c1044480dB5;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(event, "event");
                Comment comment = event.LIZIZ;
                C1043750d9u c1043750d9uLJ = LJ();
                if (c1043750d9uLJ != null) {
                    c1043750d9uLJ.al1(event.LIZIZ.getCid(), new C1032790csE(new ALambdaS639S0200000_24(this, comment, 0), 1), this.LIZJ.LJIILIIL());
                }
                if (C1037560czv.LIZ(event.LIZLLL.LIZLLL)) {
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (!CommentBuryHelper.LIZ(curUserId) && !Intrinsics.areEqual(event.LIZIZ.getCid(), "10")) {
                        DmtToast.makeNeutralToast(this.LIZ, R.string.__res_0x7f110937, 1).show();
                        CommentBuryHelper.LIZIZ(curUserId);
                    }
                }
                if (C1044770dBY.LIZ) {
                    C1041110d5e c1041110d5e = InterfaceC1044450dB2.D2;
                    LifecycleOwner lifecycleOwnerLJIILIIL = this.LIZJ.LJIILIIL();
                    c1041110d5e.getClass();
                    InterfaceC1044450dB2 interfaceC1044450dB2LIZ = C1041110d5e.LIZ(lifecycleOwnerLJIILIIL);
                    if (interfaceC1044450dB2LIZ != null) {
                        interfaceC1044450dB2LIZ.KH(event.LIZIZ.getCid());
                    }
                } else {
                    C1043750d9u c1043750d9uLJ2 = LJ();
                    if (c1043750d9uLJ2 != null && (commentViewDelegate = c1043750d9uLJ2.F) != null && (c1044480dB5 = commentViewDelegate.f9016m) != null) {
                        c1044480dB5.LJI(event.LIZIZ.getCid());
                    }
                }
                InterfaceC1051350dMA commentTrackNode = null;
                if (LJII(event.LIZLLL.LIZLLL) && event.LJFF != DiggStage.Sync) {
                    new C1041370d64(event.LIZLLL, event.LIZ).LIZIZ();
                    Object[] objArr = new Object[4];
                    objArr[0] = event.LIZIZ.getCid();
                    objArr[1] = Integer.valueOf(event.LIZLLL.LIZLLL);
                    CommentRoot<?> commentRootLJFF = LJFF();
                    if (commentRootLJFF != null) {
                        str2 = commentRootLJFF.LIZ;
                    } else {
                        str2 = null;
                    }
                    objArr[2] = str2;
                    objArr[3] = this.LIZ;
                    EventBusWrapper.post(new C1051100dLl(9, objArr));
                    C1043800d9z.LIZ(event.LIZLLL.LIZLLL, event.LIZIZ.getCid());
                }
                if (comment.getUserBuried()) {
                    str = "cell_buried_tap";
                } else {
                    str = "cell_buried_tap_list";
                }
                C1041850d6q c1041850d6q = new C1041850d6q(str, C0O3W.LIZIZ(this.LIZIZ), LJFF(), comment, true, 96);
                VideoCommentPageParam videoCommentPageParamLJI = LJI();
                if (videoCommentPageParamLJI != null) {
                    commentTrackNode = videoCommentPageParamLJI.getCommentTrackNode();
                }
                C1041840d6p.LIZ(c1041850d6q, commentTrackNode);
            }

            @Override // X.AbstractC1041430d6A
            public final void LJIIIIZZ(C1041380d65 event, RecyclerView.ViewHolder holder) {
                int i;
                AbstractC1040100d41 abstractC1040100d41;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(holder, "holder");
                if ((holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
                    abstractC1040100d41.LJJIIJ();
                }
                if (LJII(event.LIZLLL.LIZLLL)) {
                    if (C1037560czv.LIZ(event.LIZLLL.LIZLLL)) {
                        i = R.string.__res_0x7f110ea9;
                    } else {
                        i = R.string.__res_0x7f11b4dc;
                    }
                    C819590Vyk.LJFF(this.LIZ, event.LJII, i);
                }
            }

            @Override // X.AbstractC1041430d6A
            public final void LJIIJ(C1041470d6E event, int i) {
                String strYk1;
                Intrinsics.checkNotNullParameter(event, "event");
                if (LJII(event.LIZLLL.LIZLLL)) {
                    C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                    String eventType = null;
                    if (c1048340dHJLIZ != null) {
                        strYk1 = c1048340dHJLIZ.Yk1();
                    } else {
                        strYk1 = null;
                    }
                    boolean zLIZ = C1037560czv.LIZ(event.LIZLLL.LIZLLL);
                    VideoCommentPageParam videoCommentPageParamLJI = LJI();
                    if (videoCommentPageParamLJI != null) {
                        eventType = videoCommentPageParamLJI.getEventType();
                    }
                    C1054590dRO.LJIIIIZZ(zLIZ, eventType, LJFF(), event.LIZIZ, LJI(), strYk1);
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1041400d67, "dependency");
                Intrinsics.checkNotNullParameter(fragmentActivityLJ2, "activity");
                this.LIZLLL = LazyKt__LazyJVMKt.lazy((BuryAction$buryTypes$2) new Function0<List<Integer>>() { // from class: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.BuryAction$buryTypes$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ List<Integer> invoke() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(3);
                        arrayList.add(4);
                        return arrayList;
                    }
                });
            }

            @Override // X.AbstractC1041430d6A
            public final void LJIIIZ(C1041380d65 event, RecyclerView.ViewHolder holder, int i) {
                AbstractC1040360d4R abstractC1040360d4R;
                BuryComponent buryComponent;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(holder, "holder");
                BuryView2 buryView2 = null;
                if ((holder instanceof AbstractC1040100d41) && (abstractC1040360d4R = (AbstractC1040360d4R) holder) != null && (buryComponent = (BuryComponent) abstractC1040360d4R.h2(BuryComponent.class)) != null) {
                    BuryView2 buryView22 = buryComponent.LJI;
                    if (buryView22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
                    } else {
                        buryView2 = buryView22;
                    }
                    buryView2.LIZJ(0L, C1037560czv.LIZ(i), true);
                }
            }

            @Override // X.AbstractC1041430d6A
            public final void LJIIL(C1041380d65 event, RecyclerView.ViewHolder holder, int i) {
                AbstractC1040100d41 abstractC1040100d41;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.LJIIL(event, holder, i);
                Integer numLIZJ = LIZJ(event);
                if (numLIZJ != null) {
                    numLIZJ.intValue();
                    if ((holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
                        abstractC1040100d41.l2(event.LIZIZ);
                    }
                }
                LJIIJJI(event);
            }
        });
    }

    @Override // X.InterfaceC1047410dFo
    public final void A1(CommentRoot<?> commentRoot) {
        this.g.LJJIIJ.LJIJ(commentRoot);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final void qk0(int i) {
        this.g.LJFF = i;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final Comment Ba0(String str) {
        C1045200dCF c1045200dCFLJFF;
        if (str == null || (c1045200dCFLJFF = this.h.LJFF(str)) == null) {
            return null;
        }
        return c1045200dCFLJFF.LIZ;
    }

    @Override // X.InterfaceC1044930dBo
    public final void Sk(int i) {
        cl1(new C471440ITz(i));
    }

    @Override // X.InterfaceC1044930dBo
    public final int Uu(String parentCommentId) {
        Intrinsics.checkNotNullParameter(parentCommentId, "parentCommentId");
        return this.h.LJIIJ(parentCommentId);
    }

    @Override // X.InterfaceC1044930dBo
    public final void tD(CommentListModuleState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ll1(new ALambdaS908S0100000_24(state, 183));
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final int wU0(String parentCid) {
        Intrinsics.checkNotNullParameter(parentCid, "parentCid");
        return this.h.LJI(parentCid);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final void yq(String str) {
        CommentListVMData commentListVMData = this.g;
        if (str == null) {
            str = "";
        }
        commentListVMData.LJ = str;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel$2", f = "CommentListRecyclerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CommentChangeEvent, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = CommentListRecyclerViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CommentChangeEvent commentChangeEvent, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(commentChangeEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CommentListRecyclerViewModel.this.cl1((CommentChangeEvent) this.L$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final List<Comment> QH(String parentCommentId) {
        Intrinsics.checkNotNullParameter(parentCommentId, "parentCommentId");
        List<Comment> listLJIIJJI = this.h.LJIIJJI(parentCommentId);
        if (listLJIIJJI != null) {
            return CollectionsKt___CollectionsKt.toMutableList((Collection) listLJIIJJI);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.j.iterator();
        while (it.hasNext()) {
            ((InterfaceC1045600dCt) it.next()).LIZ(event);
        }
    }

    @Override // X.InterfaceC1044930dBo
    public final int Cr0(String str) {
        if (str == null) {
            return -1;
        }
        Iterator<ICommentItem> it = bl1().LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(C1043910dAA.LIZ(it.next()), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final int L21(String str) {
        Iterator<ICommentItem> it = bl1().LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(C1043910dAA.LIZ(it.next()), str)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC1044930dBo
    public final int fR(String fakeId) {
        String fakeId2;
        Intrinsics.checkNotNullParameter(fakeId, "fakeId");
        int i = 0;
        for (ICommentItem iCommentItem : bl1().LIZ) {
            if (iCommentItem instanceof InterfaceC1040120d43) {
                Comment comment = ((InterfaceC1040120d43) iCommentItem).getComment();
                if (comment != null) {
                    fakeId2 = comment.getFakeId();
                } else {
                    fakeId2 = null;
                }
                if (Intrinsics.areEqual(fakeId2, fakeId)) {
                    return i;
                }
            }
            i++;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final ICommentItem fw(String str) {
        Object next;
        Iterator<T> it = bl1().LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (ICommentItem) next;
    }

    public final CommentReplyButtonStruct ml1(String str) {
        Object next;
        Iterator<T> it = bl1().LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                ICommentItem iCommentItem = (ICommentItem) next;
                if (iCommentItem.getViewType() == 11 && Intrinsics.areEqual(C1043910dAA.LIZ(iCommentItem), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ICommentItem iCommentItem2 = (ICommentItem) next;
        if (!(iCommentItem2 instanceof CommentReplyButtonStruct)) {
            return null;
        }
        return (CommentReplyButtonStruct) iCommentItem2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentListRecyclerViewModel(CommentListModuleState initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        CommentListVMData commentListVMData = new CommentListVMData();
        this.g = commentListVMData;
        AbstractC1045160dCB abstractC1045160dCB = commentListVMData.LJJIIJ;
        this.h = abstractC1045160dCB;
        InterfaceC1045500dCj<CommentChangeEvent> interfaceC1045500dCj = new InterfaceC1045500dCj<CommentChangeEvent>() { // from class: X.0dCg
            @Override // X.InterfaceC1045500dCj
            public final void LIZ(C08TW e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.LIZ.cl1(e);
            }
        };
        abstractC1045160dCB.getClass();
        C20224513y4.LIZ(interfaceC1045500dCj, abstractC1045160dCB.c);
        C23454090v.LIZ(abstractC1045160dCB.b, null, null, new AnonymousClass2(null), 2);
        String commentRegion = initialState.LJIIIZ;
        Intrinsics.checkNotNullParameter(commentRegion, "commentRegion");
        abstractC1045160dCB.e = commentRegion;
        abstractC1045160dCB.LJIILLIIL(commentRegion);
        C1041400d67 c1041400d67 = new C1041400d67(this);
        this.i = c1041400d67;
        this.j = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1045600dCt[]{c1041400d67, new InterfaceC1045600dCt(this) { // from class: X.0dCd
            public final InterfaceC1045630dCw LIZ;

            @Override // X.InterfaceC1045600dCt
            public final void LIZ(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.LIZ(event);
            }

            {
                Intrinsics.checkNotNullParameter(this, "recyclerAbility");
                this.LIZ = C1045340dCT.LIZ(this.h.e).LIZIZ(InterfaceC1045630dCw.class, this);
            }
        }, new C1045120dC7(this, commentListVMData), new CommentFieldChangeEventHandler(this, commentListVMData), new CommentUpdateEventHandler(this, commentListVMData), new C1045130dC8(this, commentListVMData), new DeleteCommentEventHandler(this, commentListVMData)});
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0dCn] */
    public final void ol1(C1047690dGG cmtContext) {
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        final CommentListVMData commentListVMData = this.g;
        commentListVMData.LJIIZILJ = cmtContext;
        C1043750d9u c1043750d9u = null;
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            commentListVMData.LJIILLIIL = fragment;
            C1043750d9u c1043750d9uLIZ = C1037980d0b.LIZ(fragment);
            if (c1043750d9uLIZ != null) {
                c1043750d9u = c1043750d9uLIZ;
            }
        }
        commentListVMData.LJIILL = c1043750d9u;
        C1047690dGG c1047690dGG = commentListVMData.LJIIZILJ;
        if (c1047690dGG != null && commentListVMData.LJIIJJI == null) {
            Fragment fragment2 = c1047690dGG.e;
            FragmentActivity fragmentActivity = c1047690dGG.b;
            Intrinsics.checkNotNull(fragmentActivity);
            commentListVMData.LJIIJJI = new SurveyViewModel(fragment2, fragmentActivity, new InterfaceC1045610dCu() { // from class: X.0dCn
                @Override // X.InterfaceC1045610dCu
                public final void LIZ() {
                    commentListVMData.LJIJI = null;
                }

                @Override // X.InterfaceC1045610dCu
                public final SurveyInfo LIZIZ() {
                    return commentListVMData.LJIJI;
                }
            });
        }
        C1047690dGG c1047690dGG2 = commentListVMData.LJIIZILJ;
        if (c1047690dGG2 != null && commentListVMData.LJIIL == null) {
            commentListVMData.LJIIL = new C1046630dEY(c1047690dGG2.b, c1047690dGG2.e);
        }
        initAction();
    }

    @Override // X.InterfaceC1044930dBo
    public final Map VP(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iHt = ht(501, str);
        int i = 0;
        int i2 = 0;
        for (int i3 = iHt - 1; i3 >= 0 && i2 < 3; i3--) {
            ICommentItem iCommentItem = bl1().LIZ.get(i3);
            if (iCommentItem.getViewType() == 2 || iCommentItem.getViewType() == 1) {
                i2++;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("top");
                sb.append(i2);
                sb.append("_comment_id");
                linkedHashMap.put(StringBuilderCache.release(sb), C1043910dAA.LIZ(iCommentItem));
            }
        }
        for (int i4 = iHt + 1; i4 > -1 && i4 < bl1().LIZ.size() && i < 3; i4++) {
            ICommentItem iCommentItem2 = bl1().LIZ.get(i4);
            if (iCommentItem2.getViewType() == 2 || iCommentItem2.getViewType() == 1) {
                i++;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bottom");
                sb2.append(i);
                sb2.append("_comment_id");
                linkedHashMap.put(StringBuilderCache.release(sb2), C1043910dAA.LIZ(iCommentItem2));
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final void u40(int i, String str) {
        CommentListVMData commentListVMData = this.g;
        commentListVMData.LJII = i;
        commentListVMData.LJIIJ = str;
    }

    @Override // X.InterfaceC1044930dBo
    public final void YV0(int i, ICommentItem iCommentItem) {
        cl1(new C1044720dBT(i, iCommentItem));
    }

    @Override // com.ss.android.ugc.aweme.comment.list.IReplyCommentDataManager
    public final boolean Bt(String insertCid, String parentCommentId) {
        Intrinsics.checkNotNullParameter(insertCid, "insertCid");
        Intrinsics.checkNotNullParameter(parentCommentId, "parentCommentId");
        return this.h.LJIIL(insertCid, parentCommentId);
    }

    @Override // X.InterfaceC1044930dBo
    public final CommentReplyButtonStruct LQ0(String str, List<? extends ICommentItem> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            return ml1(str);
        }
        return null;
    }

    @Override // X.InterfaceC1044930dBo
    public final CommentReplyButtonStruct Sk1(String str, List<? extends ICommentItem> list) {
        if (str.length() != 0 && list != null && !list.isEmpty()) {
            return ml1(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // X.InterfaceC1047410dFo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zi0(androidx.fragment.app.FragmentActivity r3, androidx.fragment.app.Fragment r4) {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r1 = r2.g
            if (r4 == 0) goto Lc
            r1.LJIILLIIL = r4
            X.0d9u r0 = X.C1037980d0b.LIZ(r4)
            if (r0 != 0) goto L14
        Lc:
            if (r3 == 0) goto L17
            r1.LJIILLIIL = r3
            X.0d9u r0 = X.C1037980d0b.LIZIZ(r3)
        L14:
            r1.LJIILL = r0
            return
        L17:
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel.Zi0(androidx.fragment.app.FragmentActivity, androidx.fragment.app.Fragment):void");
    }

    @Override // X.InterfaceC1044930dBo
    public final int ht(int i, String str) {
        int i2 = 0;
        for (ICommentItem iCommentItem : bl1().LIZ) {
            if (iCommentItem.getViewType() == i && Intrinsics.areEqual(C1043910dAA.LIZ(iCommentItem), str)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }
}
