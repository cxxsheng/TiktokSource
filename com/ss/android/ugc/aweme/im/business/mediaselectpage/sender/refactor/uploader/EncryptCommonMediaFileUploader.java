package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader;

import X.C1744480vO7;
import X.C1744610vOK;
import X.C1848800y6N;
import X.C559630LqQ;
import X.InterfaceC1745090vP6;
import X.InterfaceC1745130vPA;
import X.InterfaceC558370LoO;
import X.RunnableC504100Jj3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.ImTaskQueueManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S0300100_34;
import kotlin.jvm.internal.ALambdaS42S0200100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class EncryptCommonMediaFileUploader implements InterfaceC1745090vP6 {
    public Function1<? super Boolean, Unit> LIZ;

    public void LIZIZ(C1744610vOK c1744610vOK, InterfaceC558370LoO interfaceC558370LoO) {
        throw null;
    }

    public final void LIZJ(C1744610vOK uploadContext, InterfaceC558370LoO uploadCallback) {
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        Function1<? super Boolean, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(IMExtensionsKt.isNonNullOrEmpty(uploadContext.LIZ.LJIIIZ)));
        }
        InterfaceC1745130vPA interfaceC1745130vPA = uploadContext.LJ;
        if (interfaceC1745130vPA != null) {
            interfaceC1745130vPA.LIZ(uploadContext);
        }
        LIZIZ(uploadContext, uploadCallback);
    }

    @Override // X.InterfaceC1745090vP6
    public void LIZ(C1744610vOK uploadContext, InterfaceC558370LoO uploadCallback) {
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb compileOnBackground start originPath ");
        sb.append(uploadContext.LIZ.LJIIIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (IMExtensionsKt.isNonNullOrEmpty(uploadContext.LIZ.LJIIIZ)) {
            IMLog2.LJIIJ(iMModuleTag, "ch.kb has originPath", null);
            LIZJ(uploadContext, uploadCallback);
            return;
        }
        C1744480vO7 uploadInputParams = uploadContext.LIZ;
        ALambdaS22S0300100_34 aLambdaS22S0300100_34 = new ALambdaS22S0300100_34(jCurrentTimeMillis, this, uploadContext, uploadCallback, 3);
        Intrinsics.checkNotNullParameter(uploadInputParams, "uploadInputParams");
        IMLog2.LJIIJ(iMModuleTag, "ch.kb infiniCompile start", null);
        Serializable serializable = uploadInputParams.LJIILJJIL;
        if (serializable == null) {
            C1848800y6N.LJJLIIIJJI(-1, 0L, false);
            IMLog2.LJIIJ(iMModuleTag, "ch.kb uploadInputParams.creationData == null", null);
            C559630LqQ.LJFF("originPath is null and creationData is null", false, false, false, 14);
            aLambdaS22S0300100_34.invoke(null);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        RunnableC504100Jj3 runnableC504100Jj3 = new RunnableC504100Jj3(this, serializable, jCurrentTimeMillis2);
        runnableC504100Jj3.c = new ALambdaS42S0200100_34((Function1) aLambdaS22S0300100_34, (Function1<? super String, Unit>) jCurrentTimeMillis2, (long) runnableC504100Jj3, (RunnableC504100Jj3) 1);
        IMLog2.LJIIJ(iMModuleTag, "ch.kb addTask ", null);
        ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = ImTaskQueueManager.LIZ;
        ImTaskQueueManager.LIZ(QueueType.QUEUE_MEDIA_COMPILE_SCENE, runnableC504100Jj3);
    }
}
