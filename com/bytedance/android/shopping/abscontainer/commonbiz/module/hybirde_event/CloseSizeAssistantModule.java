package com.bytedance.android.shopping.abscontainer.commonbiz.module.hybirde_event;

import X.AbstractC356710Dru;
import X.C354860Dov;
import X.C355550Dq2;
import X.C355810DqS;
import X.InterfaceC355760DqN;
import X.InterfaceC356500DrZ;
import X.InterfaceC356840Ds7;
import androidx.core.view.MotionEventCompat;
import java.util.Map;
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
import kotlinx.coroutines.DelayKt;

/* loaded from: classes53.dex */
public final class CloseSizeAssistantModule<STATE extends InterfaceC355760DqN, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> implements InterfaceC356840Ds7 {
    public InterfaceC356500DrZ LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC356840Ds7
    public final String getEventName() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseSizeAssistantModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZJ = "CloseSizeAssistantModule";
        this.LIZLLL = "CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE";
    }

    @DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.module.hybirde_event.CloseSizeAssistantModule$onReceivedEvent$1", f = "CloseSizeAssistantModule.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.abscontainer.commonbiz.module.hybirde_event.CloseSizeAssistantModule$onReceivedEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CloseSizeAssistantModule<STATE, PROPS> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CloseSizeAssistantModule<STATE, PROPS> closeSizeAssistantModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = closeSizeAssistantModule;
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
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C354860Dov.LIZ(this.this$0.LIZ.LIZLLL.LIZJ(), (InterfaceC355760DqN) this.this$0.LIZ.LIZ, "clothes_size_assistant");
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC356840Ds7
    public void onReceivedEvent(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC356500DrZ interfaceC356500DrZ = this.LIZIZ;
        if (interfaceC356500DrZ != null) {
            interfaceC356500DrZ.cancel();
        }
        this.LIZIZ = this.LIZ.LIZLLL.LJI().LIZIZ(new AnonymousClass1(this, null));
    }
}
