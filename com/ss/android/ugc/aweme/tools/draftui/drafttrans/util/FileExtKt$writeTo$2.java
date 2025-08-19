package com.ss.android.ugc.aweme.tools.draftui.drafttrans.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt$writeTo$2", f = "FileExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FileExtKt$writeTo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $bufferSize;
    public final /* synthetic */ boolean $closeInput;
    public final /* synthetic */ boolean $closeOutput;
    public final /* synthetic */ OutputStream $outputStream;
    public final /* synthetic */ InputStream $this_writeTo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileExtKt$writeTo$2(int i, InputStream inputStream, OutputStream outputStream, boolean z, boolean z2, Continuation<? super FileExtKt$writeTo$2> continuation) {
        super(2, continuation);
        this.$bufferSize = i;
        this.$this_writeTo = inputStream;
        this.$outputStream = outputStream;
        this.$closeInput = z;
        this.$closeOutput = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileExtKt$writeTo$2(this.$bufferSize, this.$this_writeTo, this.$outputStream, this.$closeInput, this.$closeOutput, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] bArr = new byte[this.$bufferSize];
            InputStream inputStream = this.$this_writeTo;
            if (inputStream instanceof BufferedInputStream) {
                bufferedInputStream = (BufferedInputStream) inputStream;
            } else {
                bufferedInputStream = new BufferedInputStream(inputStream, 8192);
            }
            OutputStream outputStream = this.$outputStream;
            if (outputStream instanceof BufferedOutputStream) {
                bufferedOutputStream = (BufferedOutputStream) outputStream;
            } else {
                bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
            }
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i);
            }
            bufferedOutputStream.flush();
            if (this.$closeInput) {
                this.$this_writeTo.close();
            }
            if (this.$closeOutput) {
                this.$outputStream.close();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
