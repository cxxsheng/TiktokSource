package com.ss.android.ugc.aweme.plugin.v2.prepare;

import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class PluginEntrance$updateFirst$6 extends FunctionReferenceImpl implements Function4<Integer, String, Integer, Throwable, Unit> {
    public PluginEntrance$updateFirst$6(Object obj) {
        super(4, obj, LoadStrategy.class, "onFail", "onFail(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Throwable;)V", 0);
    }

    public final void invoke(int i, String str, Integer num, Throwable th) {
        ((LoadStrategy) this.receiver).LIZIZ(i, str, num, th);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Integer num2, Throwable th) {
        invoke(num.intValue(), str, num2, th);
        return Unit.INSTANCE;
    }
}
