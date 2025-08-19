package com.ss.android.ugc.aweme.toolbar.optimize;

import X.C0RDW;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizedRecordToolbarCreator$buildComponentConf$componentConf$3 extends FunctionReferenceImpl implements Function1<C0RDW, Boolean> {
    public OptimizedRecordToolbarCreator$buildComponentConf$componentConf$3(Object obj) {
        super(1, obj, OptimizedRecordToolbarCreator.class, "enabledBySettings", "enabledBySettings(Lcom/ss/android/ugc/aweme/toolbar/ToolbarLocalPosition;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(C0RDW p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((OptimizedRecordToolbarCreator) this.receiver).LJFF(p0));
    }
}
