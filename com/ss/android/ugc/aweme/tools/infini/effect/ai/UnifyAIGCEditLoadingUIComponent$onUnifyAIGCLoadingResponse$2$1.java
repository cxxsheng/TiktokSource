package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GIZ;
import X.C0GK0;
import X.C0GPW;
import X.C417370GIa;
import X.C417380GIb;
import X.C418540GMn;
import X.C418690GNc;
import X.C418700GNd;
import X.C418760GNj;
import X.InterfaceC418710GNe;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingUpdateRealTime;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$onUnifyAIGCLoadingResponse$2$1", f = "UnifyAIGCEditLoadingUIComponent.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingUIComponent$onUnifyAIGCLoadingResponse$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessResponse $response;
    public final /* synthetic */ AigcAsyncProcessResponseJson $result;
    public int label;
    public final /* synthetic */ UnifyAIGCEditLoadingUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditLoadingUIComponent$onUnifyAIGCLoadingResponse$2$1(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, AigcProcessResponse aigcProcessResponse, AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson, Continuation<? super UnifyAIGCEditLoadingUIComponent$onUnifyAIGCLoadingResponse$2$1> continuation) {
        super(1, continuation);
        this.this$0 = unifyAIGCEditLoadingUIComponent;
        this.$response = aigcProcessResponse;
        this.$result = aigcAsyncProcessResponseJson;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UnifyAIGCEditLoadingUIComponent$onUnifyAIGCLoadingResponse$2$1(this.this$0, this.$response, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolInvoke;
        C417380GIb c417380GIb;
        C417370GIa c417370GIa;
        C0GPW c0gpwLJFF;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayInvoke;
        C418690GNc c418690GNcLJIIIIZZ;
        C418760GNj c418760GNj;
        Function0<? extends UnifyAIGCLoadingSceneDisplay> function0;
        C418690GNc c418690GNcLJIIIIZZ2;
        C418690GNc c418690GNcLJIIIIZZ3;
        C418690GNc c418690GNcLJIIIIZZ4;
        C418700GNd c418700GNd;
        Function0<Boolean> function02;
        long jLongValue;
        C418690GNc c418690GNcLJIIIIZZ5;
        C418760GNj c418760GNj2;
        Function0<Long> function03;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = this.this$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onUnifyAIGCLoadingResponse] success taskId: ");
            sb.append(this.$response.getTaskIdImpl());
            unifyAIGCEditLoadingUIComponent.N0(StringBuilderCache.release(sb));
            this.this$0.RC0(this.$response.getTaskIdImpl(), null, false);
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent2 = this.this$0;
            String str = unifyAIGCEditLoadingUIComponent2.p;
            this.label = 1;
            if (unifyAIGCEditLoadingUIComponent2.h1(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (SupportUnifyAIGCEditLoadingUpdateRealTime.INSTANCE.getEnable()) {
            AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson = this.$result;
            if (aigcAsyncProcessResponseJson != null && aigcAsyncProcessResponseJson.getWaitingMinutes() > 0) {
                UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent3 = this.this$0;
                long waitingMinutes = this.$result.getWaitingMinutes() * 60 * 1000;
                unifyAIGCEditLoadingUIComponent3.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[setDuration] duration: ");
                sb2.append(waitingMinutes);
                unifyAIGCEditLoadingUIComponent3.N0(StringBuilderCache.release(sb2));
                unifyAIGCEditLoadingUIComponent3.postState(new ALambdaS16S0000100_9(waitingMinutes, 8));
            } else {
                UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent4 = this.this$0;
                InterfaceC418710GNe interfaceC418710GNe = unifyAIGCEditLoadingUIComponent4.v;
                if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ5 = interfaceC418710GNe.LJIIIIZZ()) != null && (c418760GNj2 = c418690GNcLJIIIIZZ5.LIZ) != null && (function03 = c418760GNj2.LIZJ) != null) {
                    jLongValue = function03.invoke().longValue();
                } else {
                    jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[setDuration] duration: ");
                sb3.append(jLongValue);
                unifyAIGCEditLoadingUIComponent4.N0(StringBuilderCache.release(sb3));
                unifyAIGCEditLoadingUIComponent4.postState(new ALambdaS16S0000100_9(jLongValue, 8));
            }
        }
        String strValueOf = String.valueOf(this.$response.getStatusCodeImpl());
        InfiniEditEffectData infiniEditEffectDataA0 = this.this$0.A0();
        if (infiniEditEffectDataA0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataA0, new ALambdaS91S1200000_9(strValueOf, this.$response, this.this$0, 44));
        }
        String taskIdImpl = this.$response.getTaskIdImpl();
        if (taskIdImpl != null && taskIdImpl.length() != 0) {
            C0GK0 c0gk0B0 = this.this$0.B0();
            String taskIdImpl2 = this.$response.getTaskIdImpl();
            Intrinsics.checkNotNull(taskIdImpl2);
            Long lBoxLong = Boxing.boxLong(this.this$0.e);
            InterfaceC418710GNe interfaceC418710GNe2 = this.this$0.v;
            if (interfaceC418710GNe2 != null && (c418690GNcLJIIIIZZ4 = interfaceC418710GNe2.LJIIIIZZ()) != null && (c418700GNd = c418690GNcLJIIIIZZ4.LJ) != null && (function02 = c418700GNd.LIZ) != null) {
                boolInvoke = function02.invoke();
            } else {
                boolInvoke = null;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.this$0.Ml());
            InterfaceC418710GNe interfaceC418710GNe3 = this.this$0.v;
            if (interfaceC418710GNe3 != null && (c418690GNcLJIIIIZZ3 = interfaceC418710GNe3.LJIIIIZZ()) != null) {
                c417380GIb = c418690GNcLJIIIIZZ3.LIZLLL;
            } else {
                c417380GIb = null;
            }
            InterfaceC418710GNe interfaceC418710GNe4 = this.this$0.v;
            if (interfaceC418710GNe4 != null && (c418690GNcLJIIIIZZ2 = interfaceC418710GNe4.LJIIIIZZ()) != null) {
                c417370GIa = c418690GNcLJIIIIZZ2.LIZJ;
            } else {
                c417370GIa = null;
            }
            InterfaceC418710GNe interfaceC418710GNe5 = this.this$0.v;
            if (interfaceC418710GNe5 != null) {
                c0gpwLJFF = interfaceC418710GNe5.LJFF();
            } else {
                c0gpwLJFF = null;
            }
            InterfaceC418710GNe interfaceC418710GNe6 = this.this$0.v;
            if (interfaceC418710GNe6 != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe6.LJIIIIZZ()) != null && (c418760GNj = c418690GNcLJIIIIZZ.LIZ) != null && (function0 = c418760GNj.LJ) != null) {
                unifyAIGCLoadingSceneDisplayInvoke = function0.invoke();
            } else {
                unifyAIGCLoadingSceneDisplayInvoke = null;
            }
            c0gk0B0.I70(new C0GIZ(taskIdImpl2, lBoxLong, boolInvoke, boolBoxBoolean, c417380GIb, c417370GIa, c0gpwLJFF, unifyAIGCLoadingSceneDisplayInvoke, new ALambdaS893S0100000_9(this.this$0, 874), new ALambdaS893S0100000_9(this.this$0, 875)));
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "query", null, null);
        return Unit.INSTANCE;
    }
}
