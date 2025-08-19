package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IMMsgDaoSplitDelegate$sam$java_util_Comparator$0 implements Comparator {
    public final /* synthetic */ Function2 a;

    public IMMsgDaoSplitDelegate$sam$java_util_Comparator$0(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return ((Number) this.a.invoke(obj, obj2)).intValue();
    }
}
