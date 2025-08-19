package com.bytedance.ies.nleeditor;

import X.C0SRH;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes30.dex */
public /* synthetic */ class NLE$loadLibraryWrapper$newLoader$1$onLoadNativeLibs$1 extends FunctionReferenceImpl implements Function1<List<? extends String>, Boolean> {
    public NLE$loadLibraryWrapper$newLoader$1$onLoadNativeLibs$1(Object obj) {
        super(1, obj, C0SRH.class, "onLoadNativeLibs", "onLoadNativeLibs(Ljava/util/List;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(List<? extends String> list) {
        return invoke2((List<String>) list);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(List<String> list) {
        return Boolean.valueOf(((C0SRH) this.receiver).LIZ(list));
    }
}
