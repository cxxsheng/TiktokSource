package com.ss.android.ugc.aweme.livephoto;

import X.AbstractC684070Qle;
import X.C1339120kqJ;
import X.C1G59;
import X.C705360Ret;
import X.InterfaceC688720Qt9;
import com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$tryClearLivePhotoCache$1", f = "AwemeLivePhotoComponent.kt", i = {}, l = {746}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AwemeLivePhotoComponent$tryClearLivePhotoCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $force;
    public int label;
    public final /* synthetic */ AwemeLivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeLivePhotoComponent$tryClearLivePhotoCache$1(AwemeLivePhotoComponent awemeLivePhotoComponent, boolean z, Continuation<? super AwemeLivePhotoComponent$tryClearLivePhotoCache$1> continuation) {
        super(2, continuation);
        this.this$0 = awemeLivePhotoComponent;
        this.$force = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeLivePhotoComponent$tryClearLivePhotoCache$1(this.this$0, this.$force, continuation);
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
            ThrottleUtils throttleUtils = ThrottleUtils.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$force, null);
            this.label = 1;
            if (throttleUtils.LIZ(300L, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$tryClearLivePhotoCache$1$1", f = "AwemeLivePhotoComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$tryClearLivePhotoCache$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $force;
        public int label;
        public final /* synthetic */ AwemeLivePhotoComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AwemeLivePhotoComponent awemeLivePhotoComponent, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = awemeLivePhotoComponent;
            this.$force = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$force, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC684070Qle abstractC684070QleQ1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AwemeLivePhotoComponent awemeLivePhotoComponent = this.this$0;
                InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) awemeLivePhotoComponent.findReadyComponent(awemeLivePhotoComponent, InterfaceC688720Qt9.class);
                if (interfaceC688720Qt9 != null) {
                    abstractC684070QleQ1 = interfaceC688720Qt9.Q1();
                } else {
                    abstractC684070QleQ1 = null;
                }
                if (!Intrinsics.areEqual(abstractC684070QleQ1, this.this$0.W) && this.this$0.a1()) {
                    this.this$0.f11088m = false;
                    return Unit.INSTANCE;
                }
                if (this.this$0.e.LIZJ.getValue() == LivePhotoState.PRE_RECORDING || this.$force) {
                    this.this$0.f11088m = true;
                    C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "livephoto: real clear cache");
                    this.this$0.l0().getMediaController().refreshMotionPhoto();
                    C705360Ret c705360Ret = (C705360Ret) this.this$0.getCameraApiComponent().Ep();
                    c705360Ret.LJII();
                    ScheduledExecutorService scheduledExecutorService = c705360Ret.LJJ;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdownNow();
                    }
                    c705360Ret.LJIIZILJ.clearAllFramesAndFiles();
                    c705360Ret.LJI();
                }
                this.this$0.f11088m = false;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
