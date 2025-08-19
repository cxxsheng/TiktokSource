package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C537720KwB;
import android.app.Activity;
import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareImageHandler$doShare$mediaExist$1", f = "IMShareImageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IMShareImageHandler$doShare$mediaExist$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Activity $activity;
    public int label;
    public final /* synthetic */ IMShareImageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareImageHandler$doShare$mediaExist$1(Activity activity, IMShareImageHandler iMShareImageHandler, Continuation<? super IMShareImageHandler$doShare$mediaExist$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.this$0 = iMShareImageHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMShareImageHandler$doShare$mediaExist$1(this.$activity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.$activity;
            Uri uri = Uri.parse(this.this$0.LIZLLL());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return Boxing.boxBoolean(C537720KwB.LJ(activity, uri));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
