package com.ss.android.ugc.gamora.editor.toolbar.optimize;

import X.C721840SDb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizeEditToolbarCreator$buildComponentConf$componentConf$2 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public OptimizeEditToolbarCreator$buildComponentConf$componentConf$2(Object obj) {
        super(1, obj, C721840SDb.class, "calHasMore", "calHasMore(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Boolean invoke(int i) {
        this.receiver.getClass();
        boolean z = false;
        if (C721840SDb.LIZJ && i > 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
