package com.ss.android.ugc.aweme.comment.adapter.vhproviders;

import X.C1040760d55;
import X.C1045080dC3;
import X.C1045850dDI;
import X.C1047100dFJ;
import X.C1052020dNF;
import X.C1059240dYt;
import X.C1059710dZe;
import X.C1068710doA;
import X.InterfaceC1041790d6k;
import X.InterfaceC1043320d9D;
import androidx.arch.core.util.Function;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ViewHolderEventHandlerProvider implements InterfaceC1043320d9D {
    public InterfaceC1041790d6k LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 246));

    public final boolean LJFF() {
        InterfaceC1041790d6k interfaceC1041790d6k = this.LIZ;
        FragmentActivity activity = null;
        if (interfaceC1041790d6k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterContext");
            interfaceC1041790d6k = null;
        }
        VideoCommentPageParam videoCommentPageParamLIZ = interfaceC1041790d6k.LIZ();
        InterfaceC1041790d6k interfaceC1041790d6k2 = this.LIZ;
        if (interfaceC1041790d6k2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterContext");
            interfaceC1041790d6k2 = null;
        }
        Fragment fragment = interfaceC1041790d6k2.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (videoCommentPageParamLIZ != null && !videoCommentPageParamLIZ.isLandscape() && !C1059240dYt.LIZ() && !C1068710doA.LIZIZ() && !C1045080dC3.LIZ(activity) && !(fragment instanceof ReplyTreeListFragment)) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        InterfaceC1041790d6k interfaceC1041790d6k = this.LIZ;
        FragmentActivity activity = null;
        if (interfaceC1041790d6k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterContext");
            interfaceC1041790d6k = null;
        }
        VideoCommentPageParam videoCommentPageParamLIZ = interfaceC1041790d6k.LIZ();
        InterfaceC1041790d6k interfaceC1041790d6k2 = this.LIZ;
        if (interfaceC1041790d6k2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterContext");
            interfaceC1041790d6k2 = null;
        }
        CommentRoot<?> commentRootLJIIJJI = interfaceC1041790d6k2.LJIIJJI();
        if (videoCommentPageParamLIZ != null && !videoCommentPageParamLIZ.isLandscape() && !C1068710doA.LIZIZ()) {
            InterfaceC1041790d6k interfaceC1041790d6k3 = this.LIZ;
            if (interfaceC1041790d6k3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterContext");
                interfaceC1041790d6k3 = null;
            }
            Fragment fragment = interfaceC1041790d6k3.getFragment();
            if (fragment != null) {
                activity = fragment.getActivity();
            }
            if (!C1045080dC3.LIZ(activity)) {
                C1045850dDI c1045850dDI = (C1045850dDI) this.LIZIZ.getValue();
                if ((c1045850dDI == null || !c1045850dDI.f) && commentRootLJIIJJI != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI) && !C1047100dFJ.LJII(commentRootLJIIJJI)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1043320d9D
    public final void LIZLLL(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC1043320d9D
    public final void LJ(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1059710dZe.LIZIZ(context.getAdapter(), C1040760d55.class, new Function() { // from class: X.0d4o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:403:0x0539  */
            /* JADX WARN: Removed duplicated region for block: B:417:0x0567  */
            /* JADX WARN: Removed duplicated region for block: B:424:0x0582  */
            /* JADX WARN: Removed duplicated region for block: B:439:0x05ba  */
            /* JADX WARN: Removed duplicated region for block: B:447:0x05d5  */
            @Override // androidx.arch.core.util.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r17) throws java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 1630
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1040590d4o.apply(java.lang.Object):java.lang.Object");
            }
        });
    }
}
