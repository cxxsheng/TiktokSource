package com.ss.android.ugc.aweme.toolbar.optimize;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizedRecordToolbarCreator$buildComponentConf$componentConf$2 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public OptimizedRecordToolbarCreator$buildComponentConf$componentConf$2(Object obj) {
        super(1, obj, OptimizedRecordToolbarCreator.class, "calHasMore", "calHasMore(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Boolean invoke(int i) {
        boolean z = false;
        if (!((OptimizedRecordToolbarCreator) this.receiver).LJIIIZ() && i > 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
