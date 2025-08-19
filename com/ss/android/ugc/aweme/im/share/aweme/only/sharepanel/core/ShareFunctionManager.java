package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.core;

import X.AbstractC1089880eMJ;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareFunctionManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(528));

    public static AbstractC1089880eMJ LIZ(String functionKey) {
        Constructor constructor;
        Intrinsics.checkNotNullParameter(functionKey, "functionKey");
        Class cls = (Class) ((Map) LIZ.getValue()).get(functionKey);
        if (cls == null || (constructor = cls.getConstructor(new Class[0])) == null) {
            return null;
        }
        return (AbstractC1089880eMJ) constructor.newInstance(new Object[0]);
    }
}
