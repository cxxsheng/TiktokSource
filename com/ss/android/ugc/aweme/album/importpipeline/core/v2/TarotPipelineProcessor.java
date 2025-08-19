package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.C1880220yv3;
import X.C1880290yvA;
import X.InterfaceC376400EiZ;
import X.InterfaceC376410Eia;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskInstrumentation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public abstract class TarotPipelineProcessor<T> implements InterfaceC376410Eia<T> {
    public TarotPipelineProcessor<T> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 122));

    public TaskInstrumentation LIZIZ() {
        return (TaskInstrumentation) this.LIZIZ.getValue();
    }

    public Object LIZJ(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, List<Pair<TarotProcessorScene, Deferred<Object>>> list, InterfaceC376400EiZ<T> interfaceC376400EiZ, Continuation<? super T> continuation) {
        TarotPipelineProcessor<T> tarotPipelineProcessor = this.LIZ;
        if (tarotPipelineProcessor != null) {
            return tarotPipelineProcessor.LIZJ(c1880290yvA, c1880220yv3, list, interfaceC376400EiZ, continuation);
        }
        return null;
    }
}
