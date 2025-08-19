package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getDownloadedResourceResultByOld$2", f = "AICreationQueueServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8}, l = {3432, 3437, 3443, 3461, 3472, 3484, 3510, 3517, 3571}, m = "invokeSuspend", n = {"multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "fileName", "aiType", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "aiType", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "fileName", "aiType", "index$iv", "index", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "aiType", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "fileName", "aiType", "index$iv", "index", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "aiType", "imageResult", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "fileName", "aiType", "multiImageList", "taskId", "mediaType", "effectId", "savePath", "localAigcResultResult", "downloadResult", "fileName", "rawMediaList", "aiType", "index$iv", "index", "savePath", "localAigcResultResult", "fileName"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$9", "I$0", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$9", "I$0", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$2", "I$3", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$getDownloadedResourceResultByOld$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LocalAigcProcessResponse>, Object> {
    public final /* synthetic */ int $actionType;
    public final /* synthetic */ String $aiLoraStaticCoverUrl;
    public final /* synthetic */ String $coverUrl;
    public final /* synthetic */ boolean $fromIM;
    public final /* synthetic */ String $imageUrl;
    public final /* synthetic */ List<String> $mediaUrlList;
    public final /* synthetic */ List<String> $multiImageUrlList;
    public final /* synthetic */ String $originFileName;
    public final /* synthetic */ String $originUrl;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public final /* synthetic */ String $videoUrl;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$getDownloadedResourceResultByOld$2(AICreationTaskInfo aICreationTaskInfo, String str, String str2, List<String> list, boolean z, int i, String str3, C0GNG c0gng, String str4, String str5, List<String> list2, String str6, Continuation<? super AICreationQueueServiceImpl$getDownloadedResourceResultByOld$2> continuation) {
        super(2, continuation);
        this.$taskInfo = aICreationTaskInfo;
        this.$imageUrl = str;
        this.$originUrl = str2;
        this.$multiImageUrlList = list;
        this.$fromIM = z;
        this.$actionType = i;
        this.$originFileName = str3;
        this.$procedure = c0gng;
        this.$videoUrl = str4;
        this.$coverUrl = str5;
        this.$mediaUrlList = list2;
        this.$aiLoraStaticCoverUrl = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$getDownloadedResourceResultByOld$2(this.$taskInfo, this.$imageUrl, this.$originUrl, this.$multiImageUrlList, this.$fromIM, this.$actionType, this.$originFileName, this.$procedure, this.$videoUrl, this.$coverUrl, this.$mediaUrlList, this.$aiLoraStaticCoverUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LocalAigcProcessResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x008c, code lost:
    
        r13 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03b3, code lost:
    
        r13 = r16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:107:0x0459, B:109:0x045f], limit reached: 175 */
    /* JADX WARN: Path cross not found for [B:31:0x013a, B:41:0x0193], limit reached: 175 */
    /* JADX WARN: Path cross not found for [B:46:0x01c0, B:48:0x0208], limit reached: 175 */
    /* JADX WARN: Path cross not found for [B:48:0x0208, B:46:0x01c0], limit reached: 175 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031a A[PHI: r1 r2 r3 r4 r5 r6 r7 r9 r10 r15 r18
      0x031a: PHI (r1v29 java.util.List) = (r1v30 java.util.List), (r1v59 java.util.List) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r2v17 java.util.Map<com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey, ? extends java.util.List<com.ss.android.ugc.aweme.aigc.LocalAigcResource>>) = 
      (r2v18 java.util.Map<com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey, ? extends java.util.List<com.ss.android.ugc.aweme.aigc.LocalAigcResource>>)
      (r2v40 java.util.Map<com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey, ? extends java.util.List<com.ss.android.ugc.aweme.aigc.LocalAigcResource>>)
     binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r3v20 java.lang.String) = (r3v22 java.lang.String), (r3v39 java.lang.String) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r4v19 com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse) = 
      (r4v20 com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse)
      (r4v37 com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse)
     binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r5v17 java.lang.String) = (r5v20 java.lang.String), (r5v35 java.lang.String) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r6v17 java.lang.String) = (r6v18 java.lang.String), (r6v33 java.lang.String) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r7v9 java.lang.Object) = (r7v74 java.lang.Object), (r7v75 java.lang.Object) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r9v12 java.lang.String) = (r9v13 java.lang.String), (r9v39 java.lang.String) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r10v7 int) = (r10v8 int), (r10v54 int) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r15v8 int) = (r15v9 int), (r15v25 int) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r18v7 int) = (r18v8 int), (r18v21 int) binds: [B:76:0x0318, B:73:0x02e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03b9  */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v32, types: [com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum, java.lang.Enum, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x051f -> B:122:0x053e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0521 -> B:122:0x053e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getDownloadedResourceResultByOld$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
