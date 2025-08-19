package com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview;

import X.C1729090uzI;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final /* synthetic */ class ViewScrollPreload$onSrollerScan$9 extends FunctionReferenceImpl implements Function1<List<? extends Integer>, Map<Integer, ? extends Integer>> {
    public ViewScrollPreload$onSrollerScan$9(Object obj) {
        super(1, obj, C1729090uzI.class, "calculateMaxRequest", "calculateMaxRequest(Ljava/util/List;)Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Map<Integer, ? extends Integer> invoke(List<? extends Integer> list) {
        return invoke2((List<Integer>) list);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Map<Integer, Integer> invoke2(List<Integer> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C1729090uzI) this.receiver).LJI(p0);
    }
}
