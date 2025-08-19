package com.ss.android.ugc.aweme.mix.profile;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class CompilationTabFragment$vm$2$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CompilationTabFragment$vm$2$4(Object obj) {
        super(1, obj, CompilationTabFragment.class, "onRefreshSuccess", "onRefreshSuccess(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CompilationTabFragment compilationTabFragment = (CompilationTabFragment) this.receiver;
        if (z) {
            if (!((ArrayList) compilationTabFragment.IV().b.nl1()).isEmpty()) {
                SmartRefreshLayout smartRefreshLayout = compilationTabFragment.l;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.setVisibility(0);
                }
                DmtStatusView dmtStatusView = compilationTabFragment.n;
                if (dmtStatusView != null) {
                    dmtStatusView.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        compilationTabFragment.getClass();
    }
}
