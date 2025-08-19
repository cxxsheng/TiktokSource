package com.ss.android.ugc.aweme.wavepublish.infini.utils;

import X.C531260Kll;
import X.C765500Tth;
import com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.utils.ImageUtilsKt$livePhotoSaveLocal$1", f = "ImageUtils.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageUtilsKt$livePhotoSaveLocal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CountDownLatch $countDownLatch;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ InfiniPackData $pack;
    public final /* synthetic */ Ref.ObjectRef<Pair<C531260Kll, C531260Kll>> $result;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageUtilsKt$livePhotoSaveLocal$1(Ref.ObjectRef<Pair<C531260Kll, C531260Kll>> objectRef, CreationData creationData, InfiniPackData infiniPackData, CountDownLatch countDownLatch, Continuation<? super ImageUtilsKt$livePhotoSaveLocal$1> continuation) {
        super(2, continuation);
        this.$result = objectRef;
        this.$creationData = creationData;
        this.$pack = infiniPackData;
        this.$countDownLatch = countDownLatch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageUtilsKt$livePhotoSaveLocal$1(this.$result, this.$creationData, this.$pack, this.$countDownLatch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Ref.ObjectRef<Pair<C531260Kll, C531260Kll>> objectRef;
        T t2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$result;
            InfiniEditSceneSaveLocalTask infiniEditSceneSaveLocalTask = new InfiniEditSceneSaveLocalTask(C765500Tth.LIZIZ(), this.$creationData.getEditContextModel().getCreationId());
            CreationData creationData = this.$creationData;
            InfiniPackData infiniPackData = this.$pack;
            this.L$0 = objectRef;
            this.label = 1;
            Object objLJIJI = infiniEditSceneSaveLocalTask.LJIJI(creationData, infiniPackData, this);
            t2 = objLJIJI;
            if (objLJIJI == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        this.$countDownLatch.countDown();
        return Unit.INSTANCE;
    }
}
