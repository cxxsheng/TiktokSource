package com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$response$1", f = "DirectPictureUploader.kt", i = {0, 0, 0, 0}, l = {124}, m = "invokeSuspend", n = {"$this$withContext", "typedFile", "policySet", "callCount"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes32.dex */
public final class DirectPictureUploader$doUpload$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SsResponse<DirectPictureUploader.UploadResult>>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $apiException;
    public final /* synthetic */ MutableSharedFlow<Integer> $progressFlow;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ DirectPictureUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectPictureUploader$doUpload$response$1(DirectPictureUploader directPictureUploader, MutableSharedFlow<Integer> mutableSharedFlow, Ref.ObjectRef<String> objectRef, Continuation<? super DirectPictureUploader$doUpload$response$1> continuation) {
        super(2, continuation);
        this.this$0 = directPictureUploader;
        this.$progressFlow = mutableSharedFlow;
        this.$apiException = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DirectPictureUploader$doUpload$response$1 directPictureUploader$doUpload$response$1 = new DirectPictureUploader$doUpload$response$1(this.this$0, this.$progressFlow, this.$apiException, continuation);
        directPictureUploader$doUpload$response$1.L$0 = obj;
        return directPictureUploader$doUpload$response$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SsResponse<DirectPictureUploader.UploadResult>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x0027, code lost:
    
        if (0 != 0) goto L165;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0361 A[Catch: all -> 0x0372, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0372, blocks: (B:54:0x01bb, B:56:0x01c5, B:60:0x01d3, B:62:0x01db, B:64:0x0206, B:66:0x020c, B:68:0x0218, B:75:0x0225, B:81:0x0245, B:94:0x029e, B:96:0x02a6, B:100:0x02d8, B:103:0x02df, B:105:0x02e3, B:106:0x02e7, B:107:0x02ee, B:99:0x02ce, B:121:0x0361, B:97:0x02c0), top: B:181:0x01bb, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x014e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014b A[PHI: r7
      0x014b: PHI (r7v19 int) = (r7v17 int), (r7v16 int), (r7v16 int) binds: [B:46:0x0174, B:43:0x0167, B:36:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0084 A[Catch: all -> 0x00f9, TryCatch #5 {all -> 0x00f9, blocks: (B:7:0x003c, B:9:0x0084, B:10:0x008e), top: B:188:0x003c }] */
    /* JADX WARN: Type inference failed for: r0v112, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x04b6 -> B:6:0x0027). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$response$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
