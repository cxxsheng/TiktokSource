package com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service;

import X.AnonymousClass1463;
import X.C0IIG;
import X.C109X;
import X.C1351460lAD;
import X.C1681970tlI;
import X.C21600419Yp;
import X.C2247711CrW;
import X.C2247721CrX;
import X.C2265841Dff;
import X.InterfaceC2265901Dfl;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MultifacetedCommentSplitServiceImpl implements IMultifacetedCommentSplitService {
    public static volatile MultifacetedCommentSplitServiceImpl LJ;
    public final ArrayList<Integer> LIZ = new ArrayList<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(512));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(591));
    public boolean LIZLLL;

    public static MultifacetedCommentSplitServiceImpl LJIILLIIL() {
        if (LJ == null) {
            synchronized (MultifacetedCommentSplitServiceImpl.class) {
                if (LJ == null) {
                    LJ = new MultifacetedCommentSplitServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final String LIZLLL() {
        if (!SplitSupportMultiApps.LIZ()) {
            return null;
        }
        return "multiscreen_search_bar_view_tag";
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJ() {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJII() {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIIIZZ(boolean z) {
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        this.LIZLLL = z;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final MutableLiveData<Boolean> LJI(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null) {
            return null;
        }
        return interfaceC2265901DflLIZ.mr();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJIIJ(int i) {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        return this.LIZ.contains(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final long LJIILIIL(boolean z) {
        if (!SplitSupportMultiApps.LIZ()) {
            return 0L;
        }
        if (z) {
            return 260L;
        }
        return 160L;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SplitSupportMultiApps.LIZ()) {
            return 0;
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return C2247721CrX.LIZIZ.LIZ(context);
        }
        return C2247711CrW.LIZIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext() instanceof FragmentActivity) {
                    Context baseContext = contextWrapper.getBaseContext();
                    Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    fragmentActivity = (FragmentActivity) baseContext;
                }
            }
            return false;
        }
        if (fragmentActivity != null) {
            if (!C2247711CrW.LIZIZ.LIZIZ(fragmentActivity) && !C2247721CrX.LIZIZ.LIZIZ(fragmentActivity)) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(android.content.Context r3) {
        /*
            r2 = this;
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps.LIZ()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment.LIZ()
            if (r0 != 0) goto Lf
            return r1
        Lf:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 != 0) goto L2a
            boolean r0 = r3 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L36
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            android.content.Context r0 = r3.getBaseContext()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L36
            android.content.Context r3 = r3.getBaseContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
        L2a:
            if (r3 == 0) goto L36
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 != 0) goto L34
            boolean r0 = r3 instanceof X.AnonymousClass1463
            if (r0 == 0) goto L35
        L34:
            r1 = 1
        L35:
            return r1
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service.MultifacetedCommentSplitServiceImpl.LIZJ(android.content.Context):boolean");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final boolean LJFF(Context context) {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if ((!C2247721CrX.LIZIZ.LIZIZ(context) || !IPadMultiScreenDelegate.INSTANCE.LJIIJ(context)) && (!LIZIZ(context) || !IPadCommonServiceDelegate.INSTANCE.LIZIZ())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final View LJIILL(Activity activity) {
        IIMMainProxy imMainProxy;
        IIMXRtcProxy xrtcProxy;
        if (!SplitSupportMultiApps.LIZ() || activity == null) {
            return null;
        }
        if (activity instanceof IMainActivity) {
            return activity.findViewById(R.id.j23);
        }
        if (activity instanceof AnonymousClass1463) {
            return activity.findViewById(R.id.f0o);
        }
        IIMInternalService iIMInternalService = (IIMInternalService) this.LIZIZ.getValue();
        if (iIMInternalService == null || (imMainProxy = iIMInternalService.getImMainProxy()) == null || (xrtcProxy = imMainProxy.getXrtcProxy()) == null || !xrtcProxy.LIZJ(activity)) {
            return null;
        }
        return activity.findViewById(R.id.root_view);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIIZ(int i, boolean z) {
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        if (z) {
            this.LIZ.add(Integer.valueOf(i));
        } else {
            this.LIZ.remove(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIJJI(FragmentActivity fragmentActivity, boolean z) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (SplitSupportMultiApps.LIZ() && (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) != null) {
            interfaceC2265901DflLIZ.Ox(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, C1681970tlI splitStatus) {
        Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        if (fragmentActivity == null) {
            C109X.LIZIZ("MultifacetedCommentSplitServiceImpl", "setInternalSplitStatus activity is null");
        } else {
            C2265841Dff.LIZIZ(fragmentActivity, splitStatus);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IMultifacetedCommentSplitService
    public final void LJIIL(Activity activity, boolean z) {
        int i;
        int iHashCode;
        if (SplitSupportMultiApps.LIZ() && !z) {
            if (activity instanceof IMainActivity) {
                i = 1;
            } else {
                i = 2;
            }
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            EventBusWrapper.post(new C1351460lAD(false, i, 5, iHashCode));
        }
    }
}
