package com.bytedance.jedi.arch;

import com.bytedance.jedi.arch.internal.SerialExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class JediArchPlugins$serialWorkerInternal$1 extends Lambda implements Function0<ThreadPoolExecutor> {
    public JediArchPlugins$serialWorkerInternal$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ThreadPoolExecutor invoke() {
        SerialExecutor.c.getClass();
        return SerialExecutor.e.getValue();
    }
}
