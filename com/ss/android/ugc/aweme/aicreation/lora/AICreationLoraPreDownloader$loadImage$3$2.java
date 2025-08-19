package com.ss.android.ugc.aweme.aicreation.lora;

import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$3$2", f = "AICreationLoraPreDownloader.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AICreationLoraPreDownloader$loadImage$3$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $forceStaticImage;
    public final /* synthetic */ File $imageFile;
    public final /* synthetic */ String $imageUrl;
    public final /* synthetic */ File $preloadDir;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraPreDownloader$loadImage$3$2(String str, File file, boolean z, File file2, Continuation<? super AICreationLoraPreDownloader$loadImage$3$2> continuation) {
        super(2, continuation);
        this.$imageUrl = str;
        this.$imageFile = file;
        this.$forceStaticImage = z;
        this.$preloadDir = file2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraPreDownloader$loadImage$3$2(this.$imageUrl, this.$imageFile, this.$forceStaticImage, this.$preloadDir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
            String str = this.$imageUrl;
            File file = this.$imageFile;
            boolean z = this.$forceStaticImage;
            this.label = 1;
            aICreationLoraPreDownloader.getClass();
            if (AICreationLoraPreDownloader.LIZJ(str, file, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AICreationLoraPreDownloader aICreationLoraPreDownloader2 = AICreationLoraPreDownloader.LIZ;
        File file2 = this.$preloadDir;
        aICreationLoraPreDownloader2.getClass();
        AICreationLoraPreDownloader.LIZ(file2);
        return Unit.INSTANCE;
    }
}
