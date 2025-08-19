package com.ss.android.ugc.aweme.mix.profile;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class CompilationTabFragment$vm$2$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CompilationTabFragment$vm$2$3(Object obj) {
        super(1, obj, CompilationTabFragment.class, "onRefreshFail", "onRefreshFail(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CompilationTabFragment compilationTabFragment = (CompilationTabFragment) this.receiver;
        if (z) {
            SmartRefreshLayout smartRefreshLayout = compilationTabFragment.l;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
            }
            DmtStatusView dmtStatusView = compilationTabFragment.n;
            if (dmtStatusView != null) {
                dmtStatusView.showError(true);
                return;
            }
            return;
        }
        compilationTabFragment.getClass();
    }
}
