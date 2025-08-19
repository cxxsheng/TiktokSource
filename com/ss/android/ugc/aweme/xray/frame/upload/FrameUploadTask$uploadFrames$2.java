package com.ss.android.ugc.aweme.xray.frame.upload;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$2", f = "FrameUploadTask.kt", i = {1}, l = {81, 87, 94}, m = "invokeSuspend", n = {"authKey"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class FrameUploadTask$uploadFrames$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $files;
    public final /* synthetic */ Function2<String, String, Unit> $onFailed;
    public final /* synthetic */ Ref.ObjectRef<String> $zipUri;
    public Object L$0;
    public int label;
    public final /* synthetic */ FrameUploadTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FrameUploadTask$uploadFrames$2(FrameUploadTask frameUploadTask, Function2<? super String, ? super String, Unit> function2, List<String> list, Ref.ObjectRef<String> objectRef, Continuation<? super FrameUploadTask$uploadFrames$2> continuation) {
        super(2, continuation);
        this.this$0 = frameUploadTask;
        this.$onFailed = function2;
        this.$files = list;
        this.$zipUri = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FrameUploadTask$uploadFrames$2(this.this$0, this.$onFailed, this.$files, this.$zipUri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0239  */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
