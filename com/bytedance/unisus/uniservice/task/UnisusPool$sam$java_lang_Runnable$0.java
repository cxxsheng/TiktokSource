package com.bytedance.unisus.uniservice.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UnisusPool$sam$java_lang_Runnable$0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 function;

    public UnisusPool$sam$java_lang_Runnable$0(Function0 function0) {
        this.function = function0;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        Intrinsics.checkExpressionValueIsNotNull(this.function.invoke(), "invoke(...)");
    }
}
