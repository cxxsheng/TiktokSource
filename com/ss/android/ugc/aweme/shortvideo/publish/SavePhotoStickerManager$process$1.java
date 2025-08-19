package com.ss.android.ugc.aweme.shortvideo.publish;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager$process$1", f = "SavePhotoStickerManager.kt", i = {0, 0, 0, 0, 0}, l = {74}, m = "invokeSuspend", n = {"successSavePhotos", "needProcessPhotos", "videoInfo", "watermarkPath", "stickerPhotoList"}, s = {"L$0", "L$1", "L$5", "L$6", "L$7"})
/* loaded from: classes2.dex */
public final class SavePhotoStickerManager$process$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ SavePhotoStickerManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavePhotoStickerManager$process$1(AwemeDraft awemeDraft, SavePhotoStickerManager savePhotoStickerManager, Continuation<? super SavePhotoStickerManager$process$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.this$0 = savePhotoStickerManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SavePhotoStickerManager$process$1(this.$draft, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x002d, code lost:
    
        if (r1 != r9) goto L6;
     */
    /* JADX WARN: Path cross not found for [B:13:0x0041, B:24:0x0089], limit reached: 72 */
    /* JADX WARN: Path cross not found for [B:8:0x0033, B:10:0x0039], limit reached: 72 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01aa  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ea -> B:54:0x0185). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager$process$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
