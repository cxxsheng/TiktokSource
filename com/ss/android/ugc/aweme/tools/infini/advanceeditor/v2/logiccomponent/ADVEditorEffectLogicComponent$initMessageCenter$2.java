package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C714730Ru0;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS35S1100100_17;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent$initMessageCenter$2", f = "ADVEditorEffectLogicApi.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ADVEditorEffectLogicComponent$initMessageCenter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ADVEditorEffectLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorEffectLogicComponent$initMessageCenter$2(ADVEditorEffectLogicComponent aDVEditorEffectLogicComponent, Continuation<? super ADVEditorEffectLogicComponent$initMessageCenter$2> continuation) {
        super(2, continuation);
        this.this$0 = aDVEditorEffectLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ADVEditorEffectLogicComponent$initMessageCenter$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final ADVEditorEffectLogicComponent aDVEditorEffectLogicComponent = this.this$0;
            MutableSharedFlow<C714730Ru0> mutableSharedFlow = aDVEditorEffectLogicComponent.j;
            FlowCollector<? super C714730Ru0> flowCollector = new FlowCollector() { // from class: X.0Shf
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Pair pair;
                    Effect effect;
                    Integer num;
                    C714730Ru0 c714730Ru0 = (C714730Ru0) obj2;
                    Effect effect2 = aDVEditorEffectLogicComponent.l;
                    if (effect2 != null && !GenericTemplateExtKt.isTemplateTypeOfGeneric(effect2)) {
                        Integer num2 = c714730Ru0.LIZIZ;
                        if (num2 != null && num2.intValue() == 6 && (num = c714730Ru0.LIZJ) != null && num.intValue() == 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            EditSlideGenericPerfMonitor.LIZLLL(aDVEditorEffectLogicComponent.l, jCurrentTimeMillis);
                            ThreadExtensionKt.LIZIZ(new ALambdaS35S1100100_17(aDVEditorEffectLogicComponent, jCurrentTimeMillis, "main_panel", 0));
                        } else {
                            Integer num3 = c714730Ru0.LIZIZ;
                            if (num3 != null && num3.intValue() == 3) {
                                Effect effect3 = aDVEditorEffectLogicComponent.l;
                                if (effect3 != null) {
                                    EffectPlatformExtension.LJFF(effect3, "edit", true);
                                }
                            } else {
                                Integer num4 = c714730Ru0.LIZIZ;
                                if (num4 != null && num4.intValue() == 4 && (effect = aDVEditorEffectLogicComponent.l) != null) {
                                    EffectPlatformExtension.LJFF(effect, "edit", false);
                                }
                            }
                        }
                    }
                    C694510R5y c694510R5yCK0 = aDVEditorEffectLogicComponent.s0().cK0();
                    if ((c694510R5yCK0 instanceof C694510R5y) && c694510R5yCK0 != null) {
                        Effect effect4 = aDVEditorEffectLogicComponent.l;
                        if (effect4 == null) {
                            C0SRW.I1.getClass();
                            pair = TuplesKt.to(effect4, Boxing.boxInt(-1));
                        } else {
                            C0SRW.I1.getClass();
                            pair = TuplesKt.to(effect4, Boxing.boxInt(2));
                        }
                        c694510R5yCK0.LJI(pair);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
