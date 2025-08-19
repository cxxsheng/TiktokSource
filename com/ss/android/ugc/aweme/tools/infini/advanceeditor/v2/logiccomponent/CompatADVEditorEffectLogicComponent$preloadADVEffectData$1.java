package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0RVP;
import X.C1G59;
import X.C718060RzN;
import X.C725490SRc;
import X.InterfaceC725530SRg;
import Y.AConsumerS104S0100000_17;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$preloadADVEffectData$1", f = "CompatADVEditorEffectLogicApi.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CompatADVEditorEffectLogicComponent$preloadADVEffectData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CompatADVEditorEffectLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompatADVEditorEffectLogicComponent$preloadADVEffectData$1(CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent, Continuation<? super CompatADVEditorEffectLogicComponent$preloadADVEffectData$1> continuation) {
        super(2, continuation);
        this.this$0 = compatADVEditorEffectLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompatADVEditorEffectLogicComponent$preloadADVEffectData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$preloadADVEffectData$1$1", f = "CompatADVEditorEffectLogicApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.CompatADVEditorEffectLogicComponent$preloadADVEffectData$1$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CompatADVEditorEffectLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = compatADVEditorEffectLogicComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C718060RzN c718060RzN = C718060RzN.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadADVEffectData dataApi:");
                sb.append(this.this$0.s0());
                C1G59.LJIILIIL(c718060RzN, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0SRc] */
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
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent = this.this$0;
        ((InterfaceC725530SRg) compatADVEditorEffectLogicComponent.b.getValue(compatADVEditorEffectLogicComponent, CompatADVEditorEffectLogicComponent.j[0])).M31().setCategoryInfoFetchTime(Boxing.boxLong(System.currentTimeMillis()));
        this.this$0.s0().Il0().LJIILIIL();
        String[] strArr = new String[3];
        ADVEditorSupportEffect.LIZ.getClass();
        strArr[0] = ADVEditorSupportEffect.LIZIZ();
        String strLJIIJJI = ADVEditorSupportEffect.LIZ().LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "basis";
        }
        strArr[1] = strLJIIJJI;
        String strLIZ = ADVEditorSupportEffect.LIZ().LIZ();
        if (strLIZ == null) {
            strLIZ = "ins";
        }
        strArr[2] = strLIZ;
        Set of = SetsKt__SetsKt.setOf((Object[]) strArr);
        final CompatADVEditorEffectLogicComponent compatADVEditorEffectLogicComponent2 = this.this$0;
        Disposable disposableSubscribe = compatADVEditorEffectLogicComponent2.s0().Il0().LJIIL().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS240S0300000_17(of, (Set<String>) this.this$0, (CompatADVEditorEffectLogicComponent) new C0RVP() { // from class: X.0SRc
            @Override // X.C0RVP
            public final void onDownloading(Effect effect, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect, int i2, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect, Bundle bundle) {
                String name;
                compatADVEditorEffectLogicComponent2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download ");
                if (effect != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" success!");
                StringBuilderCache.release(sb);
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
                String name;
                C718060RzN c718060RzN = C718060RzN.LIZIZ;
                compatADVEditorEffectLogicComponent2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download ");
                String msg = null;
                if (effect != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" failed! cause:");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                }
                sb.append(msg);
                C1G59.LJII(c718060RzN, "CompatADVEditorEffectLogicComponent", StringBuilderCache.release(sb));
            }
        }, (C725490SRc) 48), 15), new AConsumerS104S0100000_17(AFLambdaS362S0000000_9.get$arr$(473), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.this$0.f.add(disposableSubscribe);
        Disposable disposableSubscribe2 = this.this$0.s0().Il0().LJIIJJI().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this.this$0, 299), 15), new AConsumerS104S0100000_17(AFLambdaS362S0000000_9.get$arr$(474), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.this$0.f.add(disposableSubscribe2);
        return Unit.INSTANCE;
    }
}
