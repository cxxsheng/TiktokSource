package com.ss.android.ugc.aweme.sticker.common.lynx;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVTypeFaceService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader$init$1$loadFont$1$1", f = "LynxFontLoader.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LynxFontLoader$init$1$loadFont$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Ref.BooleanRef $isLoaded;
    public final /* synthetic */ IExternalService $this_execute;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxFontLoader$init$1$loadFont$1$1(IExternalService iExternalService, Context context, Ref.BooleanRef booleanRef, Continuation<? super LynxFontLoader$init$1$loadFont$1$1> continuation) {
        super(2, continuation);
        this.$this_execute = iExternalService;
        this.$context = context;
        this.$isLoaded = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LynxFontLoader$init$1$loadFont$1$1(this.$this_execute, this.$context, this.$isLoaded, continuation);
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
            IAVTypeFaceService iAVTypeFaceServiceTypeFaceService = this.$this_execute.typeFaceService();
            Context context = this.$context;
            this.label = 1;
            obj = iAVTypeFaceServiceTypeFaceService.downloadTypefaceByEffectId(context, "1014058", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            this.$isLoaded.element = true;
        }
        return Unit.INSTANCE;
    }
}
