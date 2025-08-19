package com.bytedance.locallife.tempo2.pipeline.task;

import X.C0CVD;
import X.C1869250ydM;
import X.C1869320ydT;
import X.InterfaceC996620bvt;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.ViewLoadStatus;
import com.bytedance.locallife.tempo2.debug.module.log.Level;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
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

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.task.NotificationsTaskKt$notificationsTask$2", f = "NotificationsTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class NotificationsTaskKt$notificationsTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1869320ydT $loadConfig;
    public final /* synthetic */ C0CVD $loadResult;
    public final /* synthetic */ TempoView $rootView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsTaskKt$notificationsTask$2(C1869320ydT c1869320ydT, TempoView tempoView, C0CVD c0cvd, Continuation<? super NotificationsTaskKt$notificationsTask$2> continuation) {
        super(2, continuation);
        this.$loadConfig = c1869320ydT;
        this.$rootView = tempoView;
        this.$loadResult = c0cvd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationsTaskKt$notificationsTask$2(this.$loadConfig, this.$rootView, this.$loadResult, continuation);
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
            C1869320ydT c1869320ydT = this.$loadConfig;
            if (c1869320ydT.LJII.b) {
                this.$rootView.LJIILIIL(this.$loadResult);
                C1869250ydM c1869250ydM = this.$loadConfig.LJI;
                if (c1869250ydM != null) {
                    Level level = Level.Info;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String name = ThreadMethodProxy.currentThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
                    c1869250ydM.LIZIZ(jCurrentTimeMillis, level, TrackLoadSettingsAtom.TYPE, "卡片加载失败", name, String.valueOf(ThreadMethodProxy.currentThread().getId()));
                }
            } else {
                TempoView tempoView = this.$rootView;
                C0CVD loadResult = this.$loadResult;
                JSONObject metricsInfo = c1869320ydT.LJFF.LIZJ();
                tempoView.getClass();
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                if (tempoView.C != ViewLoadStatus.LOADED_FAIL) {
                    tempoView.setStatus(ViewLoadStatus.LOADED_SUCCESS);
                    String str = tempoView.c;
                    Iterator<InterfaceC996620bvt> it = tempoView.l.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(str, loadResult, metricsInfo);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
