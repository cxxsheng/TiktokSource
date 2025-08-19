package com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview;

import X.C1729090uzI;
import X.C962480b2p;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final /* synthetic */ class ViewScrollPreload$onSrollerScan$12 extends FunctionReferenceImpl implements Function1<Map<Integer, ? extends Integer>, List<? extends C962480b2p>> {
    public ViewScrollPreload$onSrollerScan$12(Object obj) {
        super(1, obj, C1729090uzI.class, "calculatePreloadRequest", "calculatePreloadRequest(Ljava/util/Map;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends C962480b2p> invoke(Map<Integer, ? extends Integer> map) {
        return invoke2((Map<Integer, Integer>) map);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final List<C962480b2p> invoke2(Map<Integer, Integer> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C1729090uzI) this.receiver).LJII(p0);
    }
}
