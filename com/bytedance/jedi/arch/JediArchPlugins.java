package com.bytedance.jedi.arch;

import com.bytedance.jedi.arch.internal.SerialExecutor;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public final class JediArchPlugins {
    public static final JediArchPlugins INSTANCE = new JediArchPlugins();
    public static final JediArchPlugins$storeFactoryInternal$1 LIZ = new JediArchPlugins$storeFactoryInternal$1();
    public static final JediArchPlugins$storeExecutorFactory$1 LIZIZ = (JediArchPlugins$storeExecutorFactory$1) new Function0<SerialExecutor>() { // from class: com.bytedance.jedi.arch.JediArchPlugins$storeExecutorFactory$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SerialExecutor invoke() {
            return new SerialExecutor();
        }
    };
    public static final JediArchPlugins$storeSchedulerInternal$1 LIZJ = new JediArchPlugins$storeSchedulerInternal$1();
    public static final JediArchPlugins$serialWorkerInternal$1 LIZLLL = new JediArchPlugins$serialWorkerInternal$1();

    public final Function0<Executor> getStoreExecutorFactory() {
        return LIZIZ;
    }
}
