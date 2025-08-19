package com.ss.android.ugc.aweme.aicreation.lora;

import X.C0GE0;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$preloadPortraitImage$1", f = "AICreationLoraPreDownloader.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraPreDownloader$preloadPortraitImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AiPortraitModelStruct $aiLoraModel;
    public final /* synthetic */ List<String> $imageUrls;
    public final /* synthetic */ String $modelId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraPreDownloader$preloadPortraitImage$1(AiPortraitModelStruct aiPortraitModelStruct, String str, List<String> list, Continuation<? super AICreationLoraPreDownloader$preloadPortraitImage$1> continuation) {
        super(2, continuation);
        this.$aiLoraModel = aiPortraitModelStruct;
        this.$modelId = str;
        this.$imageUrls = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraPreDownloader$preloadPortraitImage$1(this.$aiLoraModel, this.$modelId, this.$imageUrls, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Object objDownloadImage = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objDownloadImage);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objDownloadImage);
            AiPortraitModelStruct aiPortraitModelStruct = this.$aiLoraModel;
            if (aiPortraitModelStruct != null && aiPortraitModelStruct.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str = AICreationLoraPreDownloader.LJFF;
                    new File(str).mkdirs();
                    AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
                    String str2 = this.$modelId;
                    aICreationLoraPreDownloader.getClass();
                    String strLJ = AICreationLoraPreDownloader.LJ(str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(strLJ);
                    if (new File(StringBuilderCache.release(sb)).exists()) {
                        C1G59.LJIILJJIL(C0GE0.LIZIZ, "LoraPortraitFetcher", "preload aigc sync: exists, skip");
                        return Unit.INSTANCE;
                    }
                    Long lBoxLong = Boxing.boxLong(jCurrentTimeMillis);
                    List<String> list = this.$imageUrls;
                    this.label = 1;
                    objDownloadImage = iAICreationQueueServiceAiCreationQueueService.downloadImage("lora_sync", 5, null, 4, lBoxLong, list, str, strLJ, null, this);
                    if (objDownloadImage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        if (((Boolean) objDownloadImage).booleanValue()) {
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload aigc sync: true  mediasList: ");
            sb2.append(this.$imageUrls);
            C1G59.LJIILJJIL(c0ge0, "LoraPortraitFetcher", StringBuilderCache.release(sb2));
        } else {
            C1G59.LJII(C0GE0.LIZIZ, "LoraPortraitFetcher", "preload aigc sync failed");
        }
        return Unit.INSTANCE;
    }
}
