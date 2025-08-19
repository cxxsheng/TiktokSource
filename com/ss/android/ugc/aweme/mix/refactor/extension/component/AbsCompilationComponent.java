package com.ss.android.ugc.aweme.mix.refactor.extension.component;

import X.C1699210uD6;
import X.C1699660uDp;
import X.C2002107m4;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class AbsCompilationComponent extends AbsDetailFeedComponent<CompilationPageParam> {
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public void LIZIZ() {
    }

    public final Aweme LIZJ() {
        FragmentActivity fragmentActivityLIZ = LIZ();
        if (fragmentActivityLIZ != null) {
            return C2002107m4.al1(fragmentActivityLIZ);
        }
        return null;
    }

    public final C1699210uD6 LIZLLL() {
        return (C1699210uD6) this.b.getValue();
    }

    public final C1699660uDp LJFF() {
        return (C1699660uDp) this.d.getValue();
    }

    public final MixVideoParam LJI() {
        CompilationPageParam compilationPageParamLJII = LJII();
        if (compilationPageParamLJII != null) {
            return compilationPageParamLJII.getMixParam();
        }
        return null;
    }

    public final FragmentActivity LIZ() {
        try {
            return getDetailFeedContext().getActivity();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.ext1.com3.abs28", "acnul", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final CompilationInnerPageFragment LJ() {
        Fragment fragmentP = getDetailFeedContext().getFeedContext().getFragmentP();
        if (fragmentP instanceof CompilationInnerPageFragment) {
            return (CompilationInnerPageFragment) fragmentP;
        }
        return null;
    }

    public final CompilationPageParam LJII() {
        try {
            return (CompilationPageParam) getDetailFeedContext().LJJIL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.ext1.com3.abs28", "parnul", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityPause() {
        FragmentActivity fragmentActivityLIZ = LIZ();
        if (fragmentActivityLIZ != null && fragmentActivityLIZ.isFinishing()) {
            LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCompilationComponent(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(detailFeedContext, (IDetailFeedContext<CompilationPageParam>) 585));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(detailFeedContext, (IDetailFeedContext<CompilationPageParam>) 584));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(detailFeedContext, (IDetailFeedContext<CompilationPageParam>) 586));
    }
}
