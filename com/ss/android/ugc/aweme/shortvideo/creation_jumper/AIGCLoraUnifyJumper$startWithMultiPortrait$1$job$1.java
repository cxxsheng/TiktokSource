package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL1;
import X.InterfaceC679930Qey;
import android.content.Context;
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
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1", f = "AIGCLoraUnifyJumper.kt", i = {}, l = {129, 130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
    public int label;
    public final /* synthetic */ C0GL1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, C0GL1 c0gl1, Continuation<? super AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1> continuation) {
        super(2, continuation);
        this.$loadingDialog = objectRef;
        this.this$0 = c0gl1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1(this.$loadingDialog, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1$1", f = "AIGCLoraUnifyJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$job$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ C0GL1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, C0GL1 c0gl1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = c0gl1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0Qey] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<InterfaceC679930Qey> objectRef = this.$loadingDialog;
                Context context = this.this$0.LIZ.LIZ;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.GONE);
                objectRef.element = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loadingDialog, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
