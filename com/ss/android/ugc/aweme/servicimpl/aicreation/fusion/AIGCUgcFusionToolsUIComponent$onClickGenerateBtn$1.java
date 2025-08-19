package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GL0;
import X.C0GMA;
import X.C419480GQd;
import X.InterfaceC419650GQu;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1", f = "AIGCUgcFusionToolsUIComponent.kt", i = {}, l = {850, 852}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, Continuation<? super AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1$1", f = "AIGCUgcFusionToolsUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIGCUgcFusionToolsUIComponent;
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
                this.this$0.X0(17, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String modeIdImpl;
        C419480GQd c419480GQd;
        C419480GQd c419480GQd2;
        AiPortraitModelStruct aiPortraitModelStruct;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = this.this$0;
            this.label = 1;
            obj = aIGCUgcFusionToolsUIComponent.t0(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0GL0 c0gl0 = (C0GL0) obj;
        AiPortraitModelStruct aiPortraitModelStruct2 = null;
        if (c0gl0 == null) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
        InterfaceC419650GQu interfaceC419650GQu = this.this$0.getState().LIZ;
        if (!(interfaceC419650GQu instanceof C419480GQd) || (c419480GQd2 = (C419480GQd) interfaceC419650GQu) == null || (aiPortraitModelStruct = c419480GQd2.a) == null || (modeIdImpl = aiPortraitModelStruct.getModeIdImpl()) == null) {
            modeIdImpl = "";
        }
        InterfaceC419650GQu interfaceC419650GQu2 = this.this$0.getState().LIZ;
        if ((interfaceC419650GQu2 instanceof C419480GQd) && (c419480GQd = (C419480GQd) interfaceC419650GQu2) != null) {
            aiPortraitModelStruct2 = c419480GQd.a;
        }
        new AIGCUgcFusionToEditPageJumper(c0gl0, new C0GMA(lifecycleScope, aiPortraitModelStruct2, modeIdImpl)).LIZIZ();
        return Unit.INSTANCE;
    }
}
