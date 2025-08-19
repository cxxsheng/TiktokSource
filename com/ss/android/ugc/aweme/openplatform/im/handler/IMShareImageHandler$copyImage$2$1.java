package com.ss.android.ugc.aweme.openplatform.im.handler;

import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareImageHandler$copyImage$2$1", f = "IMShareImageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IMShareImageHandler$copyImage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<String> $con;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Uri $imageUri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMShareImageHandler$copyImage$2$1(Context context, Uri uri, Continuation<? super String> continuation, Continuation<? super IMShareImageHandler$copyImage$2$1> continuation2) {
        super(2, continuation2);
        this.$context = context;
        this.$imageUri = uri;
        this.$con = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMShareImageHandler$copyImage$2$1(this.$context, this.$imageUri, this.$con, continuation);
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
            List<String> list = Utils.LIZ;
            ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(this.$context, (Context) this.$imageUri, (Uri) this.$con, (Continuation<? super String>) 41);
            final Continuation<String> continuation = this.$con;
            Utils.LJII(aLambdaS235S0300000_12, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareImageHandler$copyImage$2$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Continuation<String> continuation2 = continuation;
                    Result.m1866constructorimpl(null);
                    continuation2.resumeWith(null);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
