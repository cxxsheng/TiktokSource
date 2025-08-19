package com.ss.android.ugc.aweme.comment.ui.page;

import X.AbstractC1056970dVE;
import X.C08TW;
import X.C1037980d0b;
import X.C1038350d1C;
import X.C1047950dGg;
import X.C1048390dHO;
import X.C1050390dKc;
import X.C1053800dQ7;
import X.C1053820dQ9;
import X.C1056850dV2;
import X.C1056900dV7;
import X.C1056910dV8;
import X.C1056960dVD;
import X.C1057030dVK;
import X.C1057070dVO;
import X.C1057150dVW;
import X.C1057310dVm;
import X.C1057490dW4;
import X.C1058840dYF;
import X.C1063240dfL;
import X.C1289380jY5;
import X.C1351460lAD;
import X.C16EO;
import X.C2082707z4;
import X.C564380Ly5;
import X.C961850b1o;
import X.InterfaceC1037470czm;
import X.InterfaceC1048380dHN;
import X.InterfaceC1051180dLt;
import X.InterfaceC1057470dW2;
import Y.AObjectS162S0100000_24;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.manager.CommentBubbleManager;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.popview.rightguidepopview.OnCommentRightGuidTrigger;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPageViewModel extends C1038350d1C<C961850b1o> {
    public final C1057070dVO g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1057470dW2() { // from class: X.0dVr
            @Override // X.InterfaceC1057470dW2
            public final C1057070dVO h20() {
                return this.a.g;
            }
        };
    }

    @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1047950dGg) {
            kl1(event);
            return;
        }
        if (event instanceof C1056960dVD) {
            ml1((AbstractC1056970dVE) event);
            return;
        }
        if (event instanceof C1056900dV7) {
            ml1((AbstractC1056970dVE) event);
            return;
        }
        if (event instanceof C1057030dVK) {
            ml1((AbstractC1056970dVE) event);
            return;
        }
        if (event instanceof C1056850dV2) {
            ml1((AbstractC1056970dVE) event);
            return;
        }
        if (!(event instanceof C1056910dV8)) {
            return;
        }
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        C1058840dYF c1058840dYF = this.g.LIZLLL;
        c1048390dHO.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
        if (interfaceC1048380dHNLIZ != null) {
            interfaceC1048380dHNLIZ.onShow();
        }
        FragmentActivity fragmentActivity = this.g.LIZJ;
        if (fragmentActivity == null) {
            return;
        }
        ((C564380Ly5) this.h.getValue()).LIZ(R.id.eaf, (ViewGroup) fragmentActivity.findViewById(android.R.id.content));
    }

    public final void ml1(AbstractC1056970dVE abstractC1056970dVE) {
        Function1<C2082707z4, Unit> function1LL;
        Long lValueOf;
        MutableLiveData<Boolean> mutableLiveData;
        int iHashCode;
        kl1(abstractC1056970dVE);
        if (Intrinsics.areEqual(abstractC1056970dVE, C1056900dV7.LIZ)) {
            FragmentActivity fragmentActivity = this.g.LIZJ;
            int i = 1;
            if (fragmentActivity != null) {
                C1053820dQ9 c1053820dQ9LIZ = C1053800dQ7.LIZ(fragmentActivity);
                c1053820dQ9LIZ.b = 0L;
                c1053820dQ9LIZ.e = true;
                C1053820dQ9 c1053820dQ9LIZ2 = C1053800dQ7.LIZ(fragmentActivity);
                c1053820dQ9LIZ2.c = 0L;
                c1053820dQ9LIZ2.d = 0L;
                c1053820dQ9LIZ2.f = true;
                c1053820dQ9LIZ2.g = true;
            }
            ((C564380Ly5) this.h.getValue()).LIZIZ();
            OnCommentRightGuidTrigger onCommentRightGuidTrigger = OnCommentRightGuidTrigger.LIZ;
            if (!PopViewManager.LJI(onCommentRightGuidTrigger).isEmpty()) {
                PopViewManager.LIZ(onCommentRightGuidTrigger);
            }
            CommentBubbleManager.LIZIZ();
            C1057070dVO c1057070dVO = this.g;
            VideoCommentPageParam pageParam = c1057070dVO.LIZIZ;
            FragmentActivity fragmentActivity2 = c1057070dVO.LIZJ;
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            if (!C16EO.LJJJI(pageParam.getEnterFrom()) && !C1057490dW4.LIZ(fragmentActivity2, pageParam)) {
                if (!(this.g.LIZJ instanceof IMainActivity)) {
                    i = 2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommonListPageFragment mask on hide, feed from = ");
                sb.append(i);
                CrashlyticsWrapper.log(4, "DislikeAwemeEvent", StringBuilderCache.release(sb));
                FragmentActivity fragmentActivity3 = this.g.LIZJ;
                if (fragmentActivity3 != null) {
                    iHashCode = fragmentActivity3.hashCode();
                } else {
                    iHashCode = 0;
                }
                EventBusWrapper.post(new C1351460lAD(false, i, 9, iHashCode));
            }
            FragmentActivity fragmentActivity4 = this.g.LIZJ;
            if (fragmentActivity4 != null) {
                C1037980d0b.LIZIZ(fragmentActivity4).z.setValue(Boolean.TRUE);
            }
            C1057310dVm c1057310dVmLIZ = C1057150dVW.LIZ(this.g.LIZLLL);
            if (c1057310dVmLIZ != null && (mutableLiveData = c1057310dVmLIZ.c) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            InterfaceC1051180dLt externalAbility = this.g.LIZIZ.getExternalAbility();
            if (externalAbility != null && (function1LL = externalAbility.LL()) != null) {
                CommentRoot<?> commentRoot = this.g.LIZ;
                if (commentRoot != null) {
                    lValueOf = Long.valueOf(CommentRoot.LIZ(commentRoot));
                } else {
                    lValueOf = null;
                }
                function1LL.invoke(new C2082707z4(lValueOf));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(abstractC1056970dVE, C1056850dV2.class)) {
            return;
        }
        C1289380jY5.LJ(0, "like", UGCMonitor.EVENT_COMMENT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPageViewModel(C1057070dVO cmtContext, C961850b1o initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = cmtContext;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(210));
        FragmentActivity fragmentActivity = cmtContext.LIZJ;
        if (fragmentActivity != null) {
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            C1058840dYF c1058840dYF = cmtContext.LIZLLL;
            AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(fragmentActivity, 47);
            c1050390dKcLIZ.getClass();
            if (c1058840dYF != null) {
                c1050390dKcLIZ.l.observe(c1058840dYF, aObjectS162S0100000_24);
            }
        }
    }
}
