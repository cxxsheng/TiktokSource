package com.ss.android.ugc.aweme.feedback;

import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService$uploadScreenShot$2$1", f = "PlayerFeedbackKmpService.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PlayerFeedbackKmpService$uploadScreenShot$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<UploadImageResponse> $continuation;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PlayerFeedbackKmpService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerFeedbackKmpService$uploadScreenShot$2$1(PlayerFeedbackKmpService playerFeedbackKmpService, Continuation<? super UploadImageResponse> continuation, Continuation<? super PlayerFeedbackKmpService$uploadScreenShot$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = playerFeedbackKmpService;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerFeedbackKmpService$uploadScreenShot$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0178 A[PHI: r3 r5 r12
      0x0178: PHI (r3v3 android.database.Cursor) = 
      (r3v9 android.database.Cursor)
      (r3v10 android.database.Cursor)
      (r3v11 android.database.Cursor)
      (r3v12 android.database.Cursor)
      (r3v13 android.database.Cursor)
     binds: [B:58:0x0139, B:47:0x0123, B:38:0x0106, B:33:0x00f4, B:78:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x0178: PHI (r5v2 android.net.Uri) = 
      (r5v16 android.net.Uri)
      (r5v17 android.net.Uri)
      (r5v18 android.net.Uri)
      (r5v19 android.net.Uri)
      (r5v20 android.net.Uri)
     binds: [B:58:0x0139, B:47:0x0123, B:38:0x0106, B:33:0x00f4, B:78:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x0178: PHI (r12v5 android.database.Cursor) = 
      (r12v6 android.database.Cursor)
      (r12v9 android.database.Cursor)
      (r12v9 android.database.Cursor)
      (r12v9 android.database.Cursor)
      (r12v9 android.database.Cursor)
     binds: [B:58:0x0139, B:47:0x0123, B:38:0x0106, B:33:0x00f4, B:78:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [Y.AConsumerS122S0100000_35, io.reactivex.functions.Consumer] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [io.reactivex.Observable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0133 -> B:80:0x017b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0139 -> B:80:0x017b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0178 -> B:80:0x017b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService$uploadScreenShot$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
