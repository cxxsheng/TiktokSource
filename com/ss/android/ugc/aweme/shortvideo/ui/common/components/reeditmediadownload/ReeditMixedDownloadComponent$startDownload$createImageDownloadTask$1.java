package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C428040Gjf;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS330S0300000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1", f = "ReeditMixedDownloadComponent.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>>, Object> {
    public final /* synthetic */ ImageUrlStruct $imageUrlStruct;
    public final /* synthetic */ Function2<Integer, String, Unit> $successCallBack;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C428040Gjf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1(C428040Gjf c428040Gjf, ImageUrlStruct imageUrlStruct, Function2<? super Integer, ? super String, Unit> function2, Continuation<? super ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1> continuation) {
        super(2, continuation);
        this.this$0 = c428040Gjf;
        this.$imageUrlStruct = imageUrlStruct;
        this.$successCallBack = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1(this.this$0, this.$imageUrlStruct, this.$successCallBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, Integer>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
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
            C428040Gjf c428040Gjf = this.this$0;
            ImageUrlStruct imageUrlStruct = this.$imageUrlStruct;
            Function2<Integer, String, Unit> function2 = this.$successCallBack;
            this.L$0 = c428040Gjf;
            this.L$1 = imageUrlStruct;
            this.L$2 = function2;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            c428040Gjf.c.LIZJ(CollectionsKt__CollectionsKt.arrayListOf(imageUrlStruct), new ALambdaS893S0100000_9(c428040Gjf, 571), new ALambdaS330S0300000_9(c428040Gjf, (C428040Gjf) cancellableContinuationImpl, (CancellableContinuation<? super Pair<String, Integer>>) function2, (Function2<? super Integer, ? super String, Unit>) 2));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
