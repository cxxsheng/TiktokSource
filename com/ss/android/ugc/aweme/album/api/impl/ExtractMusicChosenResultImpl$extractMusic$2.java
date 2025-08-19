package com.ss.android.ugc.aweme.album.api.impl;

import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$extractMusic$2", f = "ExtractMusicChosenResultImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ExtractMusicChosenResultImpl$extractMusic$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $inFile;
    public final /* synthetic */ String $outFileName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractMusicChosenResultImpl$extractMusic$2(String str, String str2, Continuation<? super ExtractMusicChosenResultImpl$extractMusic$2> continuation) {
        super(2, continuation);
        this.$inFile = str;
        this.$outFileName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExtractMusicChosenResultImpl$extractMusic$2(this.$inFile, this.$outFileName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return VEUtils.getFileBestStreamAudio(this.$inFile, this.$outFileName);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
