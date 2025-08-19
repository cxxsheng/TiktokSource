package com.ss.android.ugc.aweme.aicreation.utils;

import X.C0GE0;
import X.C1898770zOy;
import X.C1G59;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkUtils$preloadWatermarkImage$1", f = "AILivePhotoWatermarkUtils.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"watermarkImageUrl"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AILivePhotoWatermarkUtils$preloadWatermarkImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;

    public AILivePhotoWatermarkUtils$preloadWatermarkImage$1(Continuation<? super AILivePhotoWatermarkUtils$preloadWatermarkImage$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AILivePhotoWatermarkUtils$preloadWatermarkImage$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        Object objDownloadImage = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                strLIZIZ = (String) this.L$0;
                ResultKt.throwOnFailure(objDownloadImage);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objDownloadImage);
            String str = AILivePhotoWatermarkUtils.LIZIZ;
            C1898770zOy.LIZ(str, false).mkdirs();
            File fileLIZ = C1898770zOy.LIZ(AILivePhotoWatermarkUtils.LIZJ, false);
            if (fileLIZ.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            strLIZIZ = AILivePhotoWatermarkConfig.LIZ().LIZIZ();
            IAICreationQueueService iAICreationQueueService = (IAICreationQueueService) AILivePhotoWatermarkUtils.LIZ.getValue();
            if (iAICreationQueueService != null) {
                Long lBoxLong = Boxing.boxLong(jCurrentTimeMillis);
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ);
                this.L$0 = strLIZIZ;
                this.label = 1;
                objDownloadImage = iAICreationQueueService.downloadImage("ai_live_photo_watermark", 5, null, 4, lBoxLong, listListOf, str, "ai_live_photo_watermark.png", null, this);
                if (objDownloadImage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                objDownloadImage = null;
            }
        }
        if (Intrinsics.areEqual(objDownloadImage, Boxing.boxBoolean(true))) {
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload ai livephoto watermark sync: true, url = ");
            sb.append(strLIZIZ);
            C1G59.LJIILJJIL(c0ge0, "AILivePhotoWatermark", StringBuilderCache.release(sb));
        } else {
            C1G59.LJII(C0GE0.LIZIZ, "AILivePhotoWatermark", "preload ai livephoto watermark failed");
        }
        return Unit.INSTANCE;
    }
}
