package com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview;

import X.C1729090uzI;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final /* synthetic */ class ViewScrollPreload$onSrollerScan$11 extends FunctionReferenceImpl implements Function1<Map<Integer, ? extends Integer>, Map<Integer, ? extends Integer>> {
    public ViewScrollPreload$onSrollerScan$11(Object obj) {
        super(1, obj, C1729090uzI.class, "applyItemTypeConfig", "applyItemTypeConfig(Ljava/util/Map;)Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Map<Integer, ? extends Integer> invoke(Map<Integer, ? extends Integer> map) {
        return invoke2((Map<Integer, Integer>) map);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Map<Integer, Integer> invoke2(Map<Integer, Integer> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C1729090uzI) this.receiver).LJFF(p0);
    }
}
