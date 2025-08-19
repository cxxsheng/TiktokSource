package com.ss.android.ugc.aweme.external;

import com.ss.android.ugc.aweme.services.external.ImageUploadOptions;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl$uploadImage$1$1$1", f = "ECommerceIMServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ECommerceIMServiceImpl$uploadImage$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<JSONObject, Unit> $allCompleteCallback;
    public final /* synthetic */ UploadImageConfig $imageConfig;
    public final /* synthetic */ ImageUploadOptions $imageUploadOptions;
    public final /* synthetic */ String $path;
    public final /* synthetic */ AtomicInteger $restCount;
    public final /* synthetic */ Function1<JSONObject, Unit> $singleCompleteCallback;
    public final /* synthetic */ Function1<JSONObject, Unit> $singleFailedCallback;
    public int label;
    public final /* synthetic */ ECommerceIMServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECommerceIMServiceImpl$uploadImage$1$1$1(ECommerceIMServiceImpl eCommerceIMServiceImpl, String str, UploadImageConfig uploadImageConfig, ImageUploadOptions imageUploadOptions, Function1<? super JSONObject, Unit> function1, AtomicInteger atomicInteger, Function1<? super JSONObject, Unit> function12, Function1<? super JSONObject, Unit> function13, Continuation<? super ECommerceIMServiceImpl$uploadImage$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = eCommerceIMServiceImpl;
        this.$path = str;
        this.$imageConfig = uploadImageConfig;
        this.$imageUploadOptions = imageUploadOptions;
        this.$singleCompleteCallback = function1;
        this.$restCount = atomicInteger;
        this.$allCompleteCallback = function12;
        this.$singleFailedCallback = function13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECommerceIMServiceImpl$uploadImage$1$1$1(this.this$0, this.$path, this.$imageConfig, this.$imageUploadOptions, this.$singleCompleteCallback, this.$restCount, this.$allCompleteCallback, this.$singleFailedCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException, FileNotFoundException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ECommerceIMServiceImpl eCommerceIMServiceImpl = this.this$0;
            String str = this.$path;
            eCommerceIMServiceImpl.LIZIZ(str, this.$imageConfig, this.$imageUploadOptions, new ALambdaS44S1300000_12((Function1) this.$singleCompleteCallback, (Function1<? super JSONObject, Unit>) str, (String) this.$restCount, (AtomicInteger) this.$allCompleteCallback, (Function1<? super JSONObject, Unit>) 5), new ALambdaS44S1300000_12((Function1) this.$singleFailedCallback, (Function1<? super JSONObject, Unit>) this.$path, (String) this.$restCount, (AtomicInteger) this.$allCompleteCallback, (Function1<? super JSONObject, Unit>) 6));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
