package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.C0GE0;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.services.IExternalService;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent$preloadLoraImage$1", f = "AICreationLoraCustomPanelComponent.kt", i = {}, l = {547}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraCustomPanelComponent$preloadLoraImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ List<String> $imageUrls;
    public final /* synthetic */ String $savePath;
    public int label;
    public final /* synthetic */ AICreationLoraCustomPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraCustomPanelComponent$preloadLoraImage$1(List<String> list, String str, String str2, AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent, Continuation<? super AICreationLoraCustomPanelComponent$preloadLoraImage$1> continuation) {
        super(2, continuation);
        this.$imageUrls = list;
        this.$savePath = str;
        this.$fileName = str2;
        this.this$0 = aICreationLoraCustomPanelComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraCustomPanelComponent$preloadLoraImage$1(this.$imageUrls, this.$savePath, this.$fileName, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                Long lBoxLong = Boxing.boxLong(System.currentTimeMillis());
                List<String> list = this.$imageUrls;
                String str = this.$savePath;
                String str2 = this.$fileName;
                this.label = 1;
                obj = iAICreationQueueServiceAiCreationQueueService.downloadImage("lora_sync", 5, null, 4, lBoxLong, list, str, str2, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload aigc sync: true  mediasList: ");
            sb.append(this.$imageUrls);
            C1G59.LJIILJJIL(c0ge0, "AICreationCustomLoraPanelComponent", StringBuilderCache.release(sb));
            AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent = this.this$0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.$savePath);
            sb2.append(this.$fileName);
            StringBuilderCache.release(sb2);
            aICreationLoraCustomPanelComponent.getClass();
        } else {
            C1G59.LJII(C0GE0.LIZIZ, "AICreationCustomLoraPanelComponent", "preload aigc sync failed");
        }
        return Unit.INSTANCE;
    }
}
