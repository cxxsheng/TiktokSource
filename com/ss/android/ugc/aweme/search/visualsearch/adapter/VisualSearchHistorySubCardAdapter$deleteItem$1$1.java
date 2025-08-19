package com.ss.android.ugc.aweme.search.visualsearch.adapter;

import X.C0UYS;
import X.C1033580ctV;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public /* synthetic */ class VisualSearchHistorySubCardAdapter$deleteItem$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public VisualSearchHistorySubCardAdapter$deleteItem$1$1(Object obj) {
        super(0, obj, C1033580ctV.class, "notifyDeleteItemInfo", "notifyDeleteItemInfo()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C1033580ctV c1033580ctV = (C1033580ctV) this.receiver;
        VisualSearchHistoryViewModel visualSearchHistoryViewModel = c1033580ctV.e;
        if (visualSearchHistoryViewModel != null) {
            String id = c1033580ctV.g;
            int i = c1033580ctV.h;
            Intrinsics.checkNotNullParameter(id, "id");
            visualSearchHistoryViewModel.b.setValue(new C0UYS(id, i));
        }
        if (c1033580ctV.d) {
            c1033580ctV.a.remove(c1033580ctV.getCount() - 1);
            c1033580ctV.d = false;
        }
    }
}
