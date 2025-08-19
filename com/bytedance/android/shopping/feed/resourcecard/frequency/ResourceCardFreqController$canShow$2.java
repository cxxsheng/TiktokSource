package com.bytedance.android.shopping.feed.resourcecard.frequency;

import X.C0DI4;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes53.dex */
public /* synthetic */ class ResourceCardFreqController$canShow$2 extends FunctionReferenceImpl implements Function1<Integer, List<String>> {
    public ResourceCardFreqController$canShow$2(Object obj) {
        super(1, obj, C0DI4.class, "getECInflowResourceCardClickRecord", "getECInflowResourceCardClickRecord(I)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<String> invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final List<String> invoke(int i) {
        this.receiver.getClass();
        return C0DI4.LIZ(i);
    }
}
