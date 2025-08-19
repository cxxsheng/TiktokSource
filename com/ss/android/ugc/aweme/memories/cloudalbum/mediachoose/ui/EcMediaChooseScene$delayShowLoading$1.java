package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui;

import X.C0MDO;
import X.InterfaceC679930Qey;
import android.view.View;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene$delayShowLoading$1", f = "EcMediaChooseScene.kt", i = {}, l = {317, 318}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcMediaChooseScene$delayShowLoading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View.OnClickListener $cancelListener;
    public final /* synthetic */ long $delayTime;
    public final /* synthetic */ String $message;
    public int label;
    public final /* synthetic */ EcMediaChooseScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcMediaChooseScene$delayShowLoading$1(long j, EcMediaChooseScene ecMediaChooseScene, String str, View.OnClickListener onClickListener, Continuation<? super EcMediaChooseScene$delayShowLoading$1> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.this$0 = ecMediaChooseScene;
        this.$message = str;
        this.$cancelListener = onClickListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcMediaChooseScene$delayShowLoading$1(this.$delayTime, this.this$0, this.$message, this.$cancelListener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene$delayShowLoading$1$1", f = "EcMediaChooseScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene$delayShowLoading$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View.OnClickListener $cancelListener;
        public final /* synthetic */ String $message;
        public int label;
        public final /* synthetic */ EcMediaChooseScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EcMediaChooseScene ecMediaChooseScene, String str, View.OnClickListener onClickListener, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = ecMediaChooseScene;
            this.$message = str;
            this.$cancelListener = onClickListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$message, this.$cancelListener, continuation);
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
                EcMediaChooseScene ecMediaChooseScene = this.this$0;
                if (ecMediaChooseScene.h == null) {
                    EcMediaChooseActivity ecMediaChooseActivity = ecMediaChooseScene.a;
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    String str = this.$message;
                    View.OnClickListener onClickListener = this.$cancelListener;
                    creativeStyleProgressBuilder.LIZ.LIZJ = str;
                    if (onClickListener != null) {
                        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                        creativeStyleProgressBuilder.LIZ.LJII = onClickListener;
                    }
                    ecMediaChooseScene.h = CreativeStyleProgressFactory.LIZ(ecMediaChooseActivity, 1518, creativeStyleProgressBuilder);
                }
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
            long j = this.$delayTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$message, this.$cancelListener, null);
        this.label = 2;
        if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
