package com.ss.ugc.clientai.train;

import X.C13A8;
import X.C13AH;
import X.C200070139t;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class AITrainManager {
    public C200070139t LIZ;
    public volatile boolean LIZLLL;
    public volatile boolean LJFF;
    public final ConcurrentLinkedQueue<TrainTaskInfo> LIZIZ = new ConcurrentLinkedQueue<>();
    public final Map<TrainTaskInfo, C13A8> LIZJ = new LinkedHashMap();
    public final C13AH LJ = new C13AH(this);
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 285));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy((AITrainManager$frontHandler$2) new Function0<Handler>() { // from class: com.ss.ugc.clientai.train.AITrainManager$frontHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AITrainManager$frontHandler$2_invoke");
            return transmitHandler;
        }
    });
}
