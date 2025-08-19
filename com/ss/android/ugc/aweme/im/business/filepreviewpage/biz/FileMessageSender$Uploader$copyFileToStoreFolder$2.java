package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$copyFileToStoreFolder$2", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FileMessageSender$Uploader$copyFileToStoreFolder$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$copyFileToStoreFolder$2(FileMessageSender.Uploader uploader, Continuation<? super FileMessageSender$Uploader$copyFileToStoreFolder$2> continuation) {
        super(2, continuation);
        this.this$0 = uploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileMessageSender$Uploader$copyFileToStoreFolder$2 fileMessageSender$Uploader$copyFileToStoreFolder$2 = new FileMessageSender$Uploader$copyFileToStoreFolder$2(this.this$0, continuation);
        fileMessageSender$Uploader$copyFileToStoreFolder$2.L$0 = obj;
        return fileMessageSender$Uploader$copyFileToStoreFolder$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0101 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$copyFileToStoreFolder$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
