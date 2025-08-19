package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0GU1;
import X.C0SRW;
import X.C189300hM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1", f = "CompatADVEditorEffectLogicApi.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Effect>>, Object> {
    public final /* synthetic */ List<String> $idList;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ CompatADVEditorEffectLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1(CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent, List<String> list, Continuation<? super CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = compatADVEditorEffectLogicComponent;
        this.$idList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompatADVEditorEffectLogicComponent$onLaunchFromComposerAtFirstTime$1$result$1(this.this$0, this.$idList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Effect>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent = this.this$0;
            List<String> list = this.$idList;
            this.L$0 = compatADVEditorEffectLogicComponent;
            this.L$1 = list;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            C0GU1 effectPlatform = compatADVEditorEffectLogicComponent.s0().getEffectPlatform();
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            C0SRW.I1.getClass();
            Intrinsics.areEqual(C189300hM.LIZ(), "");
            mutableList.add("102373295");
            effectPlatform.LIZJ(mutableList, true, null, new IFetchEffectListListener() { // from class: X.0G9f
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list2) {
                    CancellableContinuation<List<? extends Effect>> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(list2);
                    cancellableContinuation.resumeWith(list2);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    String msg;
                    Integer numValueOf;
                    Exception exception;
                    C718060RzN c718060RzN = C718060RzN.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onLaunchFromComposerAtFirstTime] download effect fail! msg:");
                    if (exceptionResult != null) {
                        msg = exceptionResult.getMsg();
                    } else {
                        msg = null;
                    }
                    sb.append(msg);
                    sb.append(" code:");
                    if (exceptionResult != null) {
                        numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    C1G59.LJI(c718060RzN, StringBuilderCache.release(sb));
                    if (exceptionResult != null) {
                        exception = exceptionResult.getException();
                    } else {
                        exception = null;
                    }
                    C1G59.LJIIIZ(c718060RzN, exception);
                    CancellableContinuation<List<? extends Effect>> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation.resumeWith(null);
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
