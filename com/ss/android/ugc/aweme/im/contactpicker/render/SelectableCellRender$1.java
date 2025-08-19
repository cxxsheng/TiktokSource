package com.ss.android.ugc.aweme.im.contactpicker.render;

import X.C375230Egg;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1", f = "SelectableCellRender.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SelectableCellRender$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C375230Egg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableCellRender$1(C375230Egg c375230Egg, Continuation<? super SelectableCellRender$1> continuation) {
        super(2, continuation);
        this.this$0 = c375230Egg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectableCellRender$1(this.this$0, continuation);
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
            C375230Egg c375230Egg = this.this$0;
            SharedFlow<IMContact> sharedFlow = c375230Egg.LIZIZ;
            if (sharedFlow != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(c375230Egg);
                this.label = 1;
                if (sharedFlow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }

    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ C375230Egg a;

        public AnonymousClass1(C375230Egg c375230Egg) {
            this.a = c375230Egg;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.ss.android.ugc.aweme.im.service.model.IMContact r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1$emit$1
                if (r0 == 0) goto L69
                r4 = r9
                com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1$emit$1 r4 = (com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L69
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r6 = 2
                r5 = 1
                if (r0 == 0) goto L30
                if (r0 == r5) goto L28
                if (r0 != r6) goto L6f
                kotlin.ResultKt.throwOnFailure(r1)
            L25:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L28:
                java.lang.Object r0 = r4.L$0
                com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1 r0 = (com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto L4e
            L30:
                kotlin.ResultKt.throwOnFailure(r1)
                X.0Egg r0 = r7.a
                com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$cellCheckBoxRender$1 r0 = r0.LJII
                kotlinx.coroutines.flow.MutableSharedFlow<java.lang.String> r2 = r0.LIZ
                java.lang.String r1 = r8.getSingleId()
                java.lang.String r0 = "getSingleId(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r4.L$0 = r7
                r4.label = r5
                java.lang.Object r0 = r2.emit(r1, r4)
                if (r0 != r3) goto L4d
                return r3
            L4d:
                r0 = r7
            L4e:
                X.0Egg r0 = r0.a
                com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$cellCheckBoxRender$1 r1 = r0.LJII
                r0 = 0
                r4.L$0 = r0
                r4.label = r6
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r1.LIZIZ
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r0.emit(r2, r4)
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 != r0) goto L66
                r2 = r1
            L66:
                if (r2 != r3) goto L25
                return r3
            L69:
                com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1$emit$1 r4 = new com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1$1$emit$1
                r4.<init>(r7, r9)
                goto L12
            L6f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1.AnonymousClass1.emit(com.ss.android.ugc.aweme.im.service.model.IMContact, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
