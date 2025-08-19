package com.ss.android.ugc.aweme.tools.external.duet;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS23S2200000_28;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper$goDuetWithMovie$2", f = "DuetWithMovieComposerHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DuetWithMovieComposerHelper$goDuetWithMovie$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Activity $context;
    public final /* synthetic */ String $enterFrom;
    public int label;
    public final /* synthetic */ DuetWithMovieComposerHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuetWithMovieComposerHelper$goDuetWithMovie$2(DuetWithMovieComposerHelper duetWithMovieComposerHelper, Activity activity, String str, String str2, Continuation<? super DuetWithMovieComposerHelper$goDuetWithMovie$2> continuation) {
        super(2, continuation);
        this.this$0 = duetWithMovieComposerHelper;
        this.$context = activity;
        this.$enterFrom = str;
        this.$aid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DuetWithMovieComposerHelper$goDuetWithMovie$2(this.this$0, this.$context, this.$enterFrom, this.$aid, continuation);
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
            DuetWithMovieComposerHelper duetWithMovieComposerHelper = this.this$0;
            Activity activity = this.$context;
            String str = this.$enterFrom;
            duetWithMovieComposerHelper.LJIIJ(activity, str, new ALambdaS23S2200000_28(duetWithMovieComposerHelper, this.$aid, activity, str, 2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
