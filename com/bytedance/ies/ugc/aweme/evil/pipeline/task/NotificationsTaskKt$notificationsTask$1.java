package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1017240cT9;
import X.C1868540ycD;
import X.C1868610ycK;
import X.C438710H2c;
import X.InterfaceC1868850yci;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.EvilViewStatus;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.log.Level;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.NotificationsTaskKt$notificationsTask$1", f = "NotificationsTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class NotificationsTaskKt$notificationsTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1868540ycD $loadConfig;
    public final /* synthetic */ C1017240cT9 $loadResult;
    public final /* synthetic */ EvilView $rootView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsTaskKt$notificationsTask$1(C1868540ycD c1868540ycD, EvilView evilView, C1017240cT9 c1017240cT9, Continuation continuation) {
        super(2, continuation);
        this.$loadConfig = c1868540ycD;
        this.$rootView = evilView;
        this.$loadResult = c1017240cT9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new NotificationsTaskKt$notificationsTask$1(this.$loadConfig, this.$rootView, this.$loadResult, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868540ycD c1868540ycD = this.$loadConfig;
            if (c1868540ycD.LJIIJJI.a) {
                EvilView evilView = this.$rootView;
                final C1017240cT9 loadResult = this.$loadResult;
                evilView.getClass();
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                EvilViewStatus evilViewStatus = evilView.k;
                EvilViewStatus evilViewStatus2 = EvilViewStatus.LOADED_FAIL;
                if (evilViewStatus != evilViewStatus2) {
                    evilView.setStatus(evilViewStatus2);
                    Iterator<InterfaceC1868850yci> it = evilView.h.iterator();
                    while (it.hasNext()) {
                        final InterfaceC1868850yci next = it.next();
                        TransmitHandler transmitHandler = C438710H2c.LIZ;
                        C438710H2c.LIZ.post(new Runnable() { // from class: X.0ych
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                next.LIZIZ(loadResult);
                            }
                        });
                    }
                }
                C1868610ycK c1868610ycK = this.$loadConfig.LJIIJ;
                if (c1868610ycK != null) {
                    Level level = Level.Info;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                    String name = threadCurrentThread.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                    Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread2, "Thread.currentThread()");
                    c1868610ycK.LIZIZ(jCurrentTimeMillis, level, TrackLoadSettingsAtom.TYPE, "卡片加载失败", name, String.valueOf(threadCurrentThread2.getId()));
                }
            } else {
                EvilView evilView2 = this.$rootView;
                C1017240cT9 loadResult2 = this.$loadResult;
                JSONObject metricsInfo = c1868540ycD.LJIIIZ.LIZIZ();
                evilView2.getClass();
                Intrinsics.checkNotNullParameter(loadResult2, "loadResult");
                Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                if (evilView2.k != EvilViewStatus.LOADED_FAIL) {
                    evilView2.setStatus(EvilViewStatus.LOADED_SUCCESS);
                    evilView2.LJIIL("onLoad");
                    String str = evilView2.b;
                    Iterator<InterfaceC1868850yci> it2 = evilView2.h.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZJ(str, loadResult2, metricsInfo);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
