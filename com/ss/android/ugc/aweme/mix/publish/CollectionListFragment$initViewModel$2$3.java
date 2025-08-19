package com.ss.android.ugc.aweme.mix.publish;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public final /* synthetic */ class CollectionListFragment$initViewModel$2$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CollectionListFragment$initViewModel$2$3(Object obj) {
        super(1, obj, CollectionListFragment.class, "onRefreshFail", "onRefreshFail(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CollectionListFragment collectionListFragment = (CollectionListFragment) this.receiver;
        if (z) {
            SmartRefreshLayout smartRefreshLayout = collectionListFragment.e;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
            }
            DmtStatusView dmtStatusView = collectionListFragment.g;
            if (dmtStatusView != null) {
                dmtStatusView.showError(true);
                return;
            }
            return;
        }
        collectionListFragment.getClass();
    }
}
