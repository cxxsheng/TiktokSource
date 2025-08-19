package com.ss.android.ugc.aweme.mix.profile;

import X.C10P5;
import X.C407400FrT;
import X.C554370Lhw;
import X.C554760LiZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public /* synthetic */ class CompilationTabFragment$vm$2$5 extends FunctionReferenceImpl implements Function1<C554370Lhw<C407400FrT>, Unit> {
    public CompilationTabFragment$vm$2$5(Object obj) {
        super(1, obj, CompilationTabFragment.class, "onDataUpdate", "onDataUpdate(Lcom/ss/android/ugc/aweme/feed/viewmodel/FlowDataSet;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C554370Lhw<C407400FrT> c554370Lhw) {
        invoke2(c554370Lhw);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C554370Lhw<C407400FrT> p0) {
        Fragment parentFragment;
        User user;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CompilationTabFragment compilationTabFragment = (CompilationTabFragment) this.receiver;
        if (BaseDataFlowViewModel.this.q) {
            SmartRefreshLayout smartRefreshLayout = compilationTabFragment.l;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.LIZIZ(true);
            }
        } else {
            SmartRefreshLayout smartRefreshLayout2 = compilationTabFragment.l;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.LJIIL(0);
            }
            SmartRefreshLayout smartRefreshLayout3 = compilationTabFragment.l;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.LIZIZ(false);
            }
            C10P5 c10p5 = compilationTabFragment.o;
            if ((c10p5 == null || (user = c10p5.LIZIZ) == null || user.getMixCount() != ((ArrayList) p0.LIZIZ).size()) && (parentFragment = compilationTabFragment.getParentFragment()) != null && parentFragment.isAdded()) {
                ((C554760LiZ) new ViewModelProvider(parentFragment).get(C554760LiZ.class)).b.setValue(Integer.valueOf(((ArrayList) p0.LIZIZ).size()));
            }
        }
        compilationTabFragment.p.LLLLL(p0.LIZIZ);
    }
}
