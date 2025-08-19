package com.ss.android.ugc.aweme.mix.publish;

import X.C20843316aa;
import X.C554370Lhw;
import androidx.recyclerview.widget.DiffUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final /* synthetic */ class CollectionListFragment$initViewModel$2$5 extends FunctionReferenceImpl implements Function1<C554370Lhw<MixStruct>, Unit> {
    public CollectionListFragment$initViewModel$2$5(Object obj) {
        super(1, obj, CollectionListFragment.class, "onDataUpdate", "onDataUpdate(Lcom/ss/android/ugc/aweme/feed/viewmodel/FlowDataSet;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C554370Lhw<MixStruct> c554370Lhw) {
        invoke2(c554370Lhw);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C554370Lhw<MixStruct> p0) {
        CompilationCollectionListFlow compilationCollectionListFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CollectionListFragment collectionListFragment = (CollectionListFragment) this.receiver;
        AddCompilationViewModel addCompilationViewModel = collectionListFragment.k;
        if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (aVar = compilationCollectionListFlow.f10126t) != null && BaseDataFlowViewModel.this.q) {
            SmartRefreshLayout smartRefreshLayout = collectionListFragment.e;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.LIZIZ(true);
            }
        } else {
            SmartRefreshLayout smartRefreshLayout2 = collectionListFragment.e;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.LJIIL(0);
            }
            SmartRefreshLayout smartRefreshLayout3 = collectionListFragment.e;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.LIZIZ(false);
            }
        }
        C20843316aa c20843316aa = (C20843316aa) collectionListFragment.l.getValue();
        List<MixStruct> newCollections = p0.LIZIZ;
        c20843316aa.getClass();
        Intrinsics.checkNotNullParameter(newCollections, "newCollections");
        final List<? extends MixStruct> listEmptyList = c20843316aa.h;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        final ArrayList arrayList = new ArrayList(newCollections);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.090N
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return arrayList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return listEmptyList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                MixStruct mixStruct = (MixStruct) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i);
                MixStruct mixStruct2 = (MixStruct) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                if (mixStruct != null && mixStruct2 != null) {
                    return Intrinsics.areEqual(mixStruct.mixId, mixStruct2.mixId);
                }
                return Intrinsics.areEqual(mixStruct, mixStruct2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        c20843316aa.h = CollectionsKt___CollectionsKt.toList(arrayList);
        diffResultCalculateDiff.dispatchUpdatesTo(c20843316aa);
    }
}
