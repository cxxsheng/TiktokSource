package com.ss.android.ugc.aweme.mix.publish;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public final /* synthetic */ class CollectionListFragment$initViewModel$2$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CollectionListFragment$initViewModel$2$4(Object obj) {
        super(1, obj, CollectionListFragment.class, "onRefreshSuccess", "onRefreshSuccess(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        CollectionListFragment collectionListFragment = (CollectionListFragment) this.receiver;
        if (z) {
            AddCompilationViewModel addCompilationViewModel = collectionListFragment.k;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && (!((ArrayList) listNl1).isEmpty())) {
                SmartRefreshLayout smartRefreshLayout = collectionListFragment.e;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.setVisibility(0);
                }
                DmtStatusView dmtStatusView = collectionListFragment.g;
                if (dmtStatusView != null) {
                    dmtStatusView.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        collectionListFragment.getClass();
    }
}
