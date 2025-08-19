package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C2274291DtI;
import X.InterfaceC679930Qey;
import Y.ACListenerS18S0200000_4;
import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {145, 146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public int label;
    public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1(LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, Ref.ObjectRef<Job> objectRef, Continuation<? super LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitSwitchPanelComponent;
        this.$job = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1(this.this$0, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public int label;
        public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, Ref.ObjectRef<Job> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = loraMultiPortraitSwitchPanelComponent;
            this.$job = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$job, continuation);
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
                LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent = this.this$0;
                Activity activityLJ = C2274291DtI.LJ(loraMultiPortraitSwitchPanelComponent);
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                Ref.ObjectRef<Job> objectRef = this.$job;
                LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent2 = this.this$0;
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS18S0200000_4(objectRef, loraMultiPortraitSwitchPanelComponent2, 320);
                loraMultiPortraitSwitchPanelComponent.h = CreativeStyleProgressFactory.LIZ(activityLJ, 1804, creativeStyleProgressBuilder);
                InterfaceC679930Qey interfaceC679930Qey = this.this$0.h;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.show();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$job, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
