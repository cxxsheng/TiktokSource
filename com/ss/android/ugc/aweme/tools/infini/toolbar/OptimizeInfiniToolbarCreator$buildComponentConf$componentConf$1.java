package com.ss.android.ugc.aweme.tools.infini.toolbar;

import X.C729640Scx;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizeInfiniToolbarCreator$buildComponentConf$componentConf$1 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public OptimizeInfiniToolbarCreator$buildComponentConf$componentConf$1(Object obj) {
        super(1, obj, C729640Scx.class, "calHasMore", "calHasMore(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Boolean invoke(int i) {
        this.receiver.getClass();
        boolean z = false;
        if (C729640Scx.LIZIZ && i > 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
